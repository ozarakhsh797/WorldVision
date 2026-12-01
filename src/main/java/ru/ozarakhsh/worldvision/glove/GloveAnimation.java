package ru.ozarakhsh.worldvision.glove;

/** Лёгкая анимация свечения, не завязанная на кадры. */
public final class GloveAnimation {
    private float glow;
    private float direction = 1.0f;

    public void tick(GloveState state) {
        float speed = state == GloveState.СКАНИРОВАНИЕ ? 0.04f : 0.018f;
        glow += speed * direction;
        if (glow >= 1.0f) {
            glow = 1.0f;
            direction = -1.0f;
        } else if (glow <= 0.15f) {
            glow = 0.15f;
            direction = 1.0f;
        }
    }

    public float getGlow() {
        return glow;
    }
}
