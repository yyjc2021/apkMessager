package p000X;

/* renamed from: X.Onx, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public enum EnumC51235Onx implements InterfaceC55761Ro5 {
    PHONE_CAMERA_PERMISSION_STATE_UNKNOWN(0),
    PHONE_CAMERA_PERMISSION_STATE_DENIED(1),
    PHONE_CAMERA_PERMISSION_STATE_GRANTED(2),
    UNRECOGNIZED(-1);

    public final int value;

    EnumC51235Onx(int i) {
        this.value = i;
    }

    public static EnumC51235Onx forNumber(int i) {
        if (i == 0) {
            return PHONE_CAMERA_PERMISSION_STATE_UNKNOWN;
        }
        if (i == 1) {
            return PHONE_CAMERA_PERMISSION_STATE_DENIED;
        }
        if (i != 2) {
            return null;
        }
        return PHONE_CAMERA_PERMISSION_STATE_GRANTED;
    }

    @Override // p000X.InterfaceC55761Ro5
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw AbstractC50863Ofy.A0e();
    }
}
