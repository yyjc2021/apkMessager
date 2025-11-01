package p000X;

/* loaded from: classes11.dex */
public enum SYI implements InterfaceC24470xs {
    UNKNOWN(0),
    FOCUSING(1),
    BUSY(2),
    AWAY(3),
    AVAILABLE(4);

    public final int value;

    SYI(int i) {
        this.value = i;
    }

    @Override // p000X.InterfaceC24470xs
    public int getValue() {
        return this.value;
    }
}
