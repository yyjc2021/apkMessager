package p000X;

/* loaded from: classes7.dex */
public enum FPP implements InterfaceC24470xs {
    NONE(0),
    PHONE_CALL(1),
    VIEW_PRODUCT(2);

    public final int value;

    FPP(int i) {
        this.value = i;
    }

    @Override // p000X.InterfaceC24470xs
    public int getValue() {
        return this.value;
    }
}
