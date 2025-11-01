package p000X;

/* renamed from: X.Oop, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public enum EnumC51260Oop implements InterfaceC55761Ro5 {
    PHONE_APPLICATION_LIFECYCLE_STATE_UNKNOWN(0),
    PHONE_APPLICATION_LIFECYCLE_STATE_FOREGROUND(1),
    PHONE_APPLICATION_LIFECYCLE_STATE_BACKGROUND(2),
    UNRECOGNIZED(-1);

    public final int value;

    EnumC51260Oop(int i) {
        this.value = i;
    }

    public static EnumC51260Oop forNumber(int i) {
        if (i == 0) {
            return PHONE_APPLICATION_LIFECYCLE_STATE_UNKNOWN;
        }
        if (i == 1) {
            return PHONE_APPLICATION_LIFECYCLE_STATE_FOREGROUND;
        }
        if (i != 2) {
            return null;
        }
        return PHONE_APPLICATION_LIFECYCLE_STATE_BACKGROUND;
    }

    @Override // p000X.InterfaceC55761Ro5
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw AbstractC50863Ofy.A0e();
    }
}
