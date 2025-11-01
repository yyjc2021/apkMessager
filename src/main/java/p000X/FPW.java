package p000X;

/* loaded from: classes7.dex */
public enum FPW implements InterfaceC24470xs {
    EXPIRED(1),
    CANCELED(2),
    ARRIVED(3);

    public final int value;

    FPW(int i) {
        this.value = i;
    }

    @Override // p000X.InterfaceC24470xs
    public int getValue() {
        return this.value;
    }
}
