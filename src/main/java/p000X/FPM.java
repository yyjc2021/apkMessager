package p000X;

/* loaded from: classes7.dex */
public enum FPM implements InterfaceC24470xs {
    WHITELIST(0),
    BLACKLIST(1);

    public final int value;

    FPM(int i) {
        this.value = i;
    }

    @Override // p000X.InterfaceC24470xs
    public int getValue() {
        return this.value;
    }
}
