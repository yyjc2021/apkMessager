package p000X;

/* loaded from: classes7.dex */
public enum FPE implements InterfaceC24470xs {
    NOT_MUTED(0),
    MUTED(1);

    public final int value;

    FPE(int i) {
        this.value = i;
    }

    @Override // p000X.InterfaceC24470xs
    public int getValue() {
        return this.value;
    }
}
