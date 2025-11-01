package p000X;

/* renamed from: X.PjW, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public enum EnumC52264PjW implements InterfaceC55761Ro5 {
    DEVICE_CONNECTIVITY_QUALITY_STATE_UNKNOWN(0),
    DEVICE_CONNECTIVITY_QUALITY_STATE_NORMAL(1),
    DEVICE_CONNECTIVITY_QUALITY_STATE_LOW_BANDWIDTH(2),
    UNRECOGNIZED(-1);

    public final int value;

    EnumC52264PjW(int i) {
        this.value = i;
    }

    public static EnumC52264PjW forNumber(int i) {
        if (i == 0) {
            return DEVICE_CONNECTIVITY_QUALITY_STATE_UNKNOWN;
        }
        if (i == 1) {
            return DEVICE_CONNECTIVITY_QUALITY_STATE_NORMAL;
        }
        if (i != 2) {
            return null;
        }
        return DEVICE_CONNECTIVITY_QUALITY_STATE_LOW_BANDWIDTH;
    }

    @Override // p000X.InterfaceC55761Ro5
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw AbstractC50863Ofy.A0e();
    }
}
