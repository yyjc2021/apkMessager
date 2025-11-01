package p000X;

/* renamed from: X.FPm, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public enum EnumC32562FPm implements InterfaceC24470xs {
    P2P(0),
    MULTIWAY(1),
    CUSTOM(2),
    PASSTHROUGH(3);

    public final int value;

    EnumC32562FPm(int i) {
        this.value = i;
    }

    @Override // p000X.InterfaceC24470xs
    public int getValue() {
        return this.value;
    }
}
