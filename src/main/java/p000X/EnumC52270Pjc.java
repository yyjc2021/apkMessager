package p000X;

/* renamed from: X.Pjc, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public enum EnumC52270Pjc implements InterfaceC55761Ro5 {
    EMPTY(0),
    IPV4(1),
    IPV6(2),
    BTC(3),
    UNRECOGNIZED(-1);

    public final int value;

    EnumC52270Pjc(int i) {
        this.value = i;
    }

    public static EnumC52270Pjc forNumber(int i) {
        if (i == 0) {
            return EMPTY;
        }
        if (i == 1) {
            return IPV4;
        }
        if (i == 2) {
            return IPV6;
        }
        if (i != 3) {
            return null;
        }
        return BTC;
    }

    @Override // p000X.InterfaceC55761Ro5
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw AbstractC50863Ofy.A0e();
    }
}
