package p000X;

/* loaded from: classes11.dex */
public enum SYF implements InterfaceC24470xs {
    UNKNOWN(0),
    FOCUSING(1),
    AWAY(2),
    AVAILABLE(3);

    public final int value;

    SYF(int i) {
        this.value = i;
    }

    @Override // p000X.InterfaceC24470xs
    public int getValue() {
        return this.value;
    }
}
