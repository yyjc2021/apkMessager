package p000X;

/* loaded from: classes7.dex */
public enum FPN implements InterfaceC24470xs {
    AVAILABLE(0),
    SOLD(1),
    PENDING(2);

    public final int value;

    FPN(int i) {
        this.value = i;
    }

    @Override // p000X.InterfaceC24470xs
    public int getValue() {
        return this.value;
    }
}
