package p000X;

/* renamed from: X.Pjd, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public enum EnumC52271Pjd implements InterfaceC55761Ro5 {
    DEVICE_BATTERY_STATE_UNKNOWN(0),
    DEVICE_BATTERY_STATE_HIGH(1),
    DEVICE_BATTERY_STATE_NORMAL(2),
    DEVICE_BATTERY_STATE_LOW(3),
    DEVICE_BATTERY_STATE_SHUTDOWN(4),
    UNRECOGNIZED(-1);

    public final int value;

    EnumC52271Pjd(int i) {
        this.value = i;
    }

    public static EnumC52271Pjd forNumber(int i) {
        if (i == 0) {
            return DEVICE_BATTERY_STATE_UNKNOWN;
        }
        if (i == 1) {
            return DEVICE_BATTERY_STATE_HIGH;
        }
        if (i == 2) {
            return DEVICE_BATTERY_STATE_NORMAL;
        }
        if (i == 3) {
            return DEVICE_BATTERY_STATE_LOW;
        }
        if (i != 4) {
            return null;
        }
        return DEVICE_BATTERY_STATE_SHUTDOWN;
    }

    @Override // p000X.InterfaceC55761Ro5
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw AbstractC50863Ofy.A0e();
    }
}
