package p000X;

import com.facebook.video.common.playerorigin.PlayerOrigin;

/* renamed from: X.7Zh, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C7Zh {
    public static final PlayerOrigin A00(String str, String str2) {
        EnumC131616Hn enumC131616HnA00 = str != null ? C7V6.A00(str) : EnumC131616Hn.A0A;
        if (str2 == null) {
            str2 = "bloks_shopping";
        }
        return new PlayerOrigin(enumC131616HnA00, str2);
    }

    public static final String A01(C6IX c6ix) {
        if (c6ix == null) {
            return null;
        }
        switch (c6ix.ordinal()) {
            case 2:
                return "prepared";
            case 3:
                return "attempt_to_play";
            case 4:
                return "playing";
            case 5:
                return "seeking";
            case 6:
                return "attempt_to_pause";
            case 7:
                return "paused";
            case 8:
            default:
                return null;
            case 9:
                return "playback_complete";
            case 10:
                return "error";
        }
    }
}
