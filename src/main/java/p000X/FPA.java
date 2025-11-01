package p000X;

/* loaded from: classes7.dex */
public enum FPA implements InterfaceC24470xs {
    PIN(0),
    UNPIN(1);

    public final int value;

    FPA(int i) {
        this.value = i;
    }

    @Override // p000X.InterfaceC24470xs
    public int getValue() {
        return this.value;
    }
}
