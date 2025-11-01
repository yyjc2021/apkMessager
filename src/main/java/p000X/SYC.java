package p000X;

/* loaded from: classes11.dex */
public enum SYC implements InterfaceC24470xs {
    Facebook(1),
    Messenger(2),
    Instagram(3),
    /* JADX INFO: Fake field, exist only in values array */
    Threads(4);

    public final int value;

    SYC(int i) {
        this.value = i;
    }

    @Override // p000X.InterfaceC24470xs
    public int getValue() {
        return this.value;
    }
}
