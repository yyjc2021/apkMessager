package p000X;

/* renamed from: X.Onp */
/* loaded from: classes10.dex */
public enum EnumC51229Onp implements InterfaceC55761Ro5 {
    DEVICE_TYPE_UNSPECIFIED(0),
    DEVICE_TYPE_SMART_GLASSES(1),
    DEVICE_TYPE_WATCH(2),
    DEVICE_TYPE_PHONE(3),
    UNRECOGNIZED(-1);

    public final int value;

    EnumC51229Onp(int i) {
        this.value = i;
    }

    public static EnumC51229Onp forNumber(int i) {
        if (i == 0) {
            return DEVICE_TYPE_UNSPECIFIED;
        }
        if (i == 1) {
            return DEVICE_TYPE_SMART_GLASSES;
        }
        if (i == 2) {
            return DEVICE_TYPE_WATCH;
        }
        if (i != 3) {
            return null;
        }
        return DEVICE_TYPE_PHONE;
    }

    @Override // p000X.InterfaceC55761Ro5
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw AbstractC50863Ofy.A0e();
    }
}
