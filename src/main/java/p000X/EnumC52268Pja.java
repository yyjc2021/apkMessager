package p000X;

/* renamed from: X.Pja, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public enum EnumC52268Pja implements InterfaceC55761Ro5 {
    LOG_LEVEL_UNSPECIFIED(0),
    LOG_LEVEL_DEBUG(1),
    LOG_LEVEL_WARN(2),
    LOG_LEVEL_ERROR(3),
    UNRECOGNIZED(-1);

    public final int value;

    EnumC52268Pja(int i) {
        this.value = i;
    }

    public static EnumC52268Pja forNumber(int i) {
        if (i == 0) {
            return LOG_LEVEL_UNSPECIFIED;
        }
        if (i == 1) {
            return LOG_LEVEL_DEBUG;
        }
        if (i == 2) {
            return LOG_LEVEL_WARN;
        }
        if (i != 3) {
            return null;
        }
        return LOG_LEVEL_ERROR;
    }

    @Override // p000X.InterfaceC55761Ro5
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw AbstractC50863Ofy.A0e();
    }
}
