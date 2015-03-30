package com.satecha.tankassault;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;

public class HTTPMethods {
    /**
     * GET
     */
    public static String get(final String endpoint, final HashMap<String, String> params)
    {
        try {
            // Prepare query parameters if any
            String query = "";
            if (params != null)
                query = queryFromParameters(params);

            // Setup the connection
            HttpURLConnection conn = connect(
                    "http://galaxycore.vandev.ca/" + endpoint + query, "GET", true
            );

            // Check for errors
            if (conn.getResponseCode() != 200)
                throw new IOException("Connection error: HTTP error code : " + conn.getResponseCode());

            InputStream is = conn.getInputStream();
            ByteArrayOutputStream buffer = new ByteArrayOutputStream();

            int nRead;
            byte[] data = new byte[128]; // Read 128 bytes at a time

            while ((nRead = is.read(data, 0, data.length)) != -1) {
                buffer.write(data, 0, nRead);
            }

            buffer.flush();

            String responseData = new String(buffer.toByteArray());

            return responseData;

        } catch (Exception e) {
            return "Error|Connection problem.";
        }
    }


    /**
     * Creates a connection and returns it
     */
    private static HttpURLConnection connect(String url, String httpMethod, boolean doOutput) throws IOException
    {
        // Get rid of SSL error - look into this more
        System.setProperty("jsse.enableSNIExtension", "false");

        HttpURLConnection conn;
        URL connUrl = new URL(url);
        conn = (HttpURLConnection)connUrl.openConnection();
        conn.setRequestMethod(httpMethod);
        conn.setRequestProperty("Content-Type", "application/json; charset=utf8");
        conn.setConnectTimeout(10000);
        conn.setDoOutput(true);

        return conn;
    }

    /**
     * Creates a query string from the keys/values in a hashmap.
     * eg. ?name=jeff&pet=cat
     */
    private static String queryFromParameters(HashMap<String, String> params) throws UnsupportedEncodingException
    {
        String parameters = null;
        if (params != null) {
            parameters = "?";
            boolean first = true;
            for (String paramKey : params.keySet()) {
                if (!first) {
                    parameters += "&";
                } else {
                    first = false;
                }
                parameters += paramKey + "=" + params.get(paramKey);
            }
        }
        return parameters;
    }
}
