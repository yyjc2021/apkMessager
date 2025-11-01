package p000X;

/* renamed from: X.PjX, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public enum EnumC52265PjX implements InterfaceC55761Ro5 {
    GLASSES_HINGE_STATE_UNKNOWN(0),
    GLASSES_HINGE_STATE_OPENED(1),
    GLASSES_HINGE_STATE_CLOSED(2),
    UNRECOGNIZED(-1);

    public final int value;

    EnumC52265PjX(int i) {
        this.value = i;
    }

    public static EnumC52265PjX forNumber(int i) {
        if (i == 0) {
            return GLASSES_HINGE_STATE_UNKNOWN;
        }
        if (i == 1) {
            return GLASSES_HINGE_STATE_OPENED;
        }
        if (i != 2) {
            return null;
        }
        return GLASSES_HINGE_STATE_CLOSED;
    }

    @Override // p000X.InterfaceC55761Ro5
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw AbstractC50863Ofy.A0e();
    }
}
