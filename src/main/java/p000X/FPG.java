package p000X;

/* loaded from: classes7.dex */
public enum FPG implements InterfaceC24470xs {
    NON_VIDEO_ROOM(0),
    VIDEO_ROOM(1);

    public final int value;

    FPG(int i) {
        this.value = i;
    }

    @Override // p000X.InterfaceC24470xs
    public int getValue() {
        return this.value;
    }
}
