package p000X;

/* renamed from: X.PjZ, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public enum EnumC52267PjZ implements InterfaceC55761Ro5 {
    CODEC_AVATAR_STREAM_STATE_UNSPECIFIED(0),
    CODEC_AVATAR_STREAM_STATE_DISABLED(1),
    CODEC_AVATAR_STREAM_STATE_ENABLED(2),
    UNRECOGNIZED(-1);

    public final int value;

    EnumC52267PjZ(int i) {
        this.value = i;
    }

    public static EnumC52267PjZ forNumber(int i) {
        if (i == 0) {
            return CODEC_AVATAR_STREAM_STATE_UNSPECIFIED;
        }
        if (i == 1) {
            return CODEC_AVATAR_STREAM_STATE_DISABLED;
        }
        if (i != 2) {
            return null;
        }
        return CODEC_AVATAR_STREAM_STATE_ENABLED;
    }

    @Override // p000X.InterfaceC55761Ro5
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw AbstractC50863Ofy.A0e();
    }
}
