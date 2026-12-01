package ru.ozarakhsh.worldvision.glove;

public final class VirtualGlove {
    private GloveState state = GloveState.ОЖИДАНИЕ;
    private boolean visible = true;
    private final GloveAnimation animation = new GloveAnimation();

    public void toggle() {
        visible = !visible;
    }

    public void setVisible(boolean visible) {
        this.visible = visible;
    }

    public boolean isVisible() {
        return visible;
    }

    public void setState(GloveState state) {
        this.state = state == null ? GloveState.ОЖИДАНИЕ : state;
    }

    public GloveState getState() {
        return state;
    }

    public void tick() {
        if (visible) {
            animation.tick(state);
        }
    }

    public float getGlow() {
        return animation.getGlow();
    }
}
