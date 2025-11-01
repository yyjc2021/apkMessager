package p000X;

/* loaded from: classes7.dex */
public enum FPC implements InterfaceC24470xs {
    HIDDEN(0),
    DISCOVERABLE(1);

    public final int value;

    FPC(int i) {
        this.value = i;
    }

    @Override // p000X.InterfaceC24470xs
    public int getValue() {
        return this.value;
    }
}
