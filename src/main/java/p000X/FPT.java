package p000X;

/* loaded from: classes7.dex */
public enum FPT implements InterfaceC24470xs {
    TOTAL(1),
    UNREAD(2),
    UNSEEN(3);

    public final int value;

    FPT(int i) {
        this.value = i;
    }

    @Override // p000X.InterfaceC24470xs
    public int getValue() {
        return this.value;
    }
}
