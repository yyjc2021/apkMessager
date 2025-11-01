package p000X;

/* loaded from: classes7.dex */
public enum FPB implements InterfaceC24470xs {
    VOICE_EVENT(1),
    VIDEO_EVENT(2);

    public final int value;

    FPB(int i) {
        this.value = i;
    }

    @Override // p000X.InterfaceC24470xs
    public int getValue() {
        return this.value;
    }
}
