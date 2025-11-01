package p000X;

/* renamed from: X.Oph, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public enum EnumC51294Oph implements InterfaceC55761Ro5 {
    VIDEO_STREAM_STATE_UNSPECIFIED(0),
    VIDEO_STREAM_STATE_DISABLED(1),
    VIDEO_STREAM_STATE_REQUESTING_APPROVAL(2),
    VIDEO_STREAM_STATE_STREAMING_OFF(3),
    VIDEO_STREAM_STATE_ENABLED(4),
    VIDEO_STREAM_STATE_PAUSED(5),
    UNRECOGNIZED(-1);

    public final int value;

    EnumC51294Oph(int i) {
        this.value = i;
    }

    public static EnumC51294Oph forNumber(int i) {
        if (i == 0) {
            return VIDEO_STREAM_STATE_UNSPECIFIED;
        }
        if (i == 1) {
            return VIDEO_STREAM_STATE_DISABLED;
        }
        if (i == 2) {
            return VIDEO_STREAM_STATE_REQUESTING_APPROVAL;
        }
        if (i == 3) {
            return VIDEO_STREAM_STATE_STREAMING_OFF;
        }
        if (i == 4) {
            return VIDEO_STREAM_STATE_ENABLED;
        }
        if (i != 5) {
            return null;
        }
        return VIDEO_STREAM_STATE_PAUSED;
    }

    @Override // p000X.InterfaceC55761Ro5
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw AbstractC50863Ofy.A0e();
    }
}
