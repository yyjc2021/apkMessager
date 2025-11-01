package p000X;

/* loaded from: classes7.dex */
public enum FP9 implements InterfaceC24470xs {
    PausedThread(0),
    UnpausedThread(1);

    public final int value;

    FP9(int i) {
        this.value = i;
    }

    @Override // p000X.InterfaceC24470xs
    public int getValue() {
        return this.value;
    }
}
