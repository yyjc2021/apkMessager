package p000X;

/* renamed from: X.Pjf, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public enum EnumC52273Pjf implements InterfaceC55761Ro5 {
    DEVICE_PEAK_POWER_STATE_UNKNOWN(0),
    DEVICE_PEAK_POWER_STATE_NORMAL(1),
    DEVICE_PEAK_POWER_STATE_THROTTLE_LEVEL_1(2),
    DEVICE_PEAK_POWER_STATE_THROTTLE_LEVEL_2(3),
    DEVICE_PEAK_POWER_STATE_THROTTLE_LEVEL_3(4),
    DEVICE_PEAK_POWER_STATE_SHUTDOWN(5),
    UNRECOGNIZED(-1);

    public final int value;

    EnumC52273Pjf(int i) {
        this.value = i;
    }

    public static EnumC52273Pjf forNumber(int i) {
        if (i == 0) {
            return DEVICE_PEAK_POWER_STATE_UNKNOWN;
        }
        if (i == 1) {
            return DEVICE_PEAK_POWER_STATE_NORMAL;
        }
        if (i == 2) {
            return DEVICE_PEAK_POWER_STATE_THROTTLE_LEVEL_1;
        }
        if (i == 3) {
            return DEVICE_PEAK_POWER_STATE_THROTTLE_LEVEL_2;
        }
        if (i == 4) {
            return DEVICE_PEAK_POWER_STATE_THROTTLE_LEVEL_3;
        }
        if (i != 5) {
            return null;
        }
        return DEVICE_PEAK_POWER_STATE_SHUTDOWN;
    }

    @Override // p000X.InterfaceC55761Ro5
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw AbstractC50863Ofy.A0e();
    }
}
