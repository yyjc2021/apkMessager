package p000X;

/* renamed from: X.Pjb, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public enum EnumC52269Pjb implements InterfaceC55761Ro5 {
    DEVICE_CONNECTION_TYPE_UNSPECIFIED(0),
    DEVICE_CONNECTION_TYPE_ENGINE(1),
    DEVICE_CONNECTION_TYPE_BLUETOOTH_CLASSIC(2),
    DEVICE_CONNECTION_TYPE_WIFI_DIRECT(3),
    UNRECOGNIZED(-1);

    public final int value;

    EnumC52269Pjb(int i) {
        this.value = i;
    }

    public static EnumC52269Pjb forNumber(int i) {
        if (i == 0) {
            return DEVICE_CONNECTION_TYPE_UNSPECIFIED;
        }
        if (i == 1) {
            return DEVICE_CONNECTION_TYPE_ENGINE;
        }
        if (i == 2) {
            return DEVICE_CONNECTION_TYPE_BLUETOOTH_CLASSIC;
        }
        if (i != 3) {
            return null;
        }
        return DEVICE_CONNECTION_TYPE_WIFI_DIRECT;
    }

    @Override // p000X.InterfaceC55761Ro5
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw AbstractC50863Ofy.A0e();
    }
}
