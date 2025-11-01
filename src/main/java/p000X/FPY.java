package p000X;

/* loaded from: classes7.dex */
public enum FPY implements InterfaceC24470xs {
    NORMAL(0),
    LOW(1),
    HIGH(2);

    public final int value;

    FPY(int i) {
        this.value = i;
    }

    @Override // p000X.InterfaceC24470xs
    public int getValue() {
        return this.value;
    }
}
