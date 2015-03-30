package com.satecha.tankassault;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.graphics.g2d.ParticleEffect;
import com.badlogic.gdx.graphics.g2d.ParticleEffectPool;
import com.badlogic.gdx.graphics.g2d.ParticleEffectPool.PooledEffect;

public class Particles
{
    public static Array<PooledEffect> particles;
    public static ParticleEffectPool explosionEffectPool;
    public static ParticleEffect explosionParticles;

    private Particles() {}

    static
    {
        particles = new Array<PooledEffect>();

        // Initialize explosion particles
        explosionParticles = new ParticleEffect();
        explosionParticles.load(Gdx.files.internal("particles/explosion.p"), Gdx.files.internal("particles"));
        explosionEffectPool = new ParticleEffectPool(explosionParticles, 1, 25);
        explosionParticles.scaleEffect(0.15f);
    }

    public static void draw()
    {
        // Draw explosions:
        for (int i = particles.size - 1; i >= 0; i--) {
            PooledEffect effect = particles.get(i);
            effect.draw(TAGame.batch, Gdx.graphics.getDeltaTime());
            effect.update(Gdx.graphics.getDeltaTime());
            if (effect.isComplete()) {
                effect.free();
                particles.removeIndex(i);
            }
        }
    }
}
