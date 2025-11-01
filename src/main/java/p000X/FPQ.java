package p000X;

/* loaded from: classes7.dex */
public enum FPQ implements InterfaceC24470xs {
    CREATE(0),
    UPDATE(1),
    DELETE(2);

    public final int value;

    FPQ(int i) {
        this.value = i;
    }

    @Override // p000X.InterfaceC24470xs
    public int getValue() {
        return this.value;
    }
}
