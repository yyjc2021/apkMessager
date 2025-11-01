package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Pfv, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class EnumC52206Pfv {
    public static final C53516QLk A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ EnumC52206Pfv[] A02;
    public static final EnumC52206Pfv A03;
    public static final EnumC52206Pfv A04;
    public static final EnumC52206Pfv A05;
    public static final EnumC52206Pfv A06;
    public static final EnumC52206Pfv A07;
    public static final EnumC52206Pfv A08;
    public static final EnumC52206Pfv A09;
    public static final EnumC52206Pfv A0A;
    public static final EnumC52206Pfv A0B;
    public static final EnumC52206Pfv A0C;
    public static final EnumC52206Pfv A0D;
    public static final EnumC52206Pfv A0E;
    public static final EnumC52206Pfv A0F;
    public static final EnumC52206Pfv A0G;
    public static final EnumC52206Pfv A0H;
    public static final EnumC52206Pfv A0I;
    public static final EnumC52206Pfv A0J;
    public static final EnumC52206Pfv A0K;
    public static final EnumC52206Pfv A0L;
    public static final EnumC52206Pfv A0M;
    public static final EnumC52206Pfv A0N;
    public static final EnumC52206Pfv A0O;
    public static final EnumC52206Pfv A0P;
    public static final EnumC52206Pfv A0Q;
    public static final EnumC52206Pfv A0R;
    public final String value;

    static {
        EnumC52206Pfv enumC52206Pfv = new EnumC52206Pfv(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 0, XplatRemoteAsset.UNKNOWN);
        A0P = enumC52206Pfv;
        EnumC52206Pfv enumC52206Pfv2 = new EnumC52206Pfv("INVALID_VIDEO_SOURCE", 1, "invalid_video_source");
        A0G = enumC52206Pfv2;
        EnumC52206Pfv enumC52206Pfv3 = new EnumC52206Pfv("SERVER_DIED", 2, "server_died");
        A0M = enumC52206Pfv3;
        EnumC52206Pfv enumC52206Pfv4 = new EnumC52206Pfv("MALFORMED", 3, "malformed");
        A0I = enumC52206Pfv4;
        EnumC52206Pfv enumC52206Pfv5 = new EnumC52206Pfv("ERROR_IO", 4, "error_io");
        A0B = enumC52206Pfv5;
        EnumC52206Pfv enumC52206Pfv6 = new EnumC52206Pfv("TIMED_OUT", 5, "timed_out");
        A0O = enumC52206Pfv6;
        EnumC52206Pfv enumC52206Pfv7 = new EnumC52206Pfv("UNSUPPORTED", 6, "unsupported");
        A0Q = enumC52206Pfv7;
        EnumC52206Pfv enumC52206Pfv8 = new EnumC52206Pfv("PLAYBACK_EXCEPTION", 7, "playback_exception");
        A0K = enumC52206Pfv8;
        EnumC52206Pfv enumC52206Pfv9 = new EnumC52206Pfv("DEAD_PLAYER_SERVICE", 8, "dead_player_service");
        A08 = enumC52206Pfv9;
        EnumC52206Pfv enumC52206Pfv10 = new EnumC52206Pfv("BLACKSCREEN", 9, "blackscreen");
        A04 = enumC52206Pfv10;
        EnumC52206Pfv enumC52206Pfv11 = new EnumC52206Pfv("DISMISS", 10, "dismiss");
        A09 = enumC52206Pfv11;
        EnumC52206Pfv enumC52206Pfv12 = new EnumC52206Pfv("DRM_ERROR", 11, "drm_error");
        A0A = enumC52206Pfv12;
        EnumC52206Pfv enumC52206Pfv13 = new EnumC52206Pfv("CODEC_INITIALIZATION_ERROR", 12, "codec_initialization_error");
        A06 = enumC52206Pfv13;
        EnumC52206Pfv enumC52206Pfv14 = new EnumC52206Pfv("AUDIO_TRACK_INIT_FAILED", 13, "audio_track_init_failed");
        A03 = enumC52206Pfv14;
        EnumC52206Pfv enumC52206Pfv15 = new EnumC52206Pfv("ILLEGAL_STATE_EXCEPTION", 14, "illegal_state_exception");
        A0F = enumC52206Pfv15;
        EnumC52206Pfv enumC52206Pfv16 = new EnumC52206Pfv("URL_EXPIRED", 15, "url_expired");
        A0R = enumC52206Pfv16;
        EnumC52206Pfv enumC52206Pfv17 = new EnumC52206Pfv("FAILOVER", 16, "failover");
        A0D = enumC52206Pfv17;
        EnumC52206Pfv enumC52206Pfv18 = new EnumC52206Pfv("FAILOVER_STREAM_DRY", 17, "failover_stream_dry");
        A0E = enumC52206Pfv18;
        EnumC52206Pfv enumC52206Pfv19 = new EnumC52206Pfv("CLICK_TO_PLAY_FAILED", 18, "click_to_play_failed");
        A05 = enumC52206Pfv19;
        EnumC52206Pfv enumC52206Pfv20 = new EnumC52206Pfv("RETRY_CLICK_TO_PLAY", 19, "retry_click_to_play");
        A0L = enumC52206Pfv20;
        EnumC52206Pfv enumC52206Pfv21 = new EnumC52206Pfv("LIVE_BROADCAST_INTERRUPT", 20, "live_broadcast_interrupt");
        A0H = enumC52206Pfv21;
        EnumC52206Pfv enumC52206Pfv22 = new EnumC52206Pfv("EXCESSIVE_LOOPING", 21, "excessive_looping");
        A0C = enumC52206Pfv22;
        EnumC52206Pfv enumC52206Pfv23 = new EnumC52206Pfv("CONTENT_NOT_AVAILABLE", 22, "content_not_available");
        A07 = enumC52206Pfv23;
        EnumC52206Pfv enumC52206Pfv24 = new EnumC52206Pfv("SMART_PLAYER_CONSTRAINT", 23, "smart_player_constraint");
        A0N = enumC52206Pfv24;
        EnumC52206Pfv enumC52206Pfv25 = new EnumC52206Pfv("NETWORK_ERROR", 24, "network_error");
        A0J = enumC52206Pfv25;
        EnumC52206Pfv[] enumC52206PfvArr = {enumC52206Pfv, enumC52206Pfv2, enumC52206Pfv3, enumC52206Pfv4, enumC52206Pfv5, enumC52206Pfv6, enumC52206Pfv7, enumC52206Pfv8, enumC52206Pfv9, enumC52206Pfv10, enumC52206Pfv11, enumC52206Pfv12, enumC52206Pfv13, enumC52206Pfv14, enumC52206Pfv15, enumC52206Pfv16, enumC52206Pfv17, enumC52206Pfv18, enumC52206Pfv19, enumC52206Pfv20, enumC52206Pfv21, enumC52206Pfv22, enumC52206Pfv23, enumC52206Pfv24, enumC52206Pfv25};
        A02 = enumC52206PfvArr;
        A01 = AbstractC269016z.A00(enumC52206PfvArr);
        A00 = new C53516QLk();
    }

    public EnumC52206Pfv(String str, int i, String str2) {
        this.value = str2;
    }

    public static EnumC52206Pfv valueOf(String str) {
        return (EnumC52206Pfv) Enum.valueOf(EnumC52206Pfv.class, str);
    }

    public static EnumC52206Pfv[] values() {
        return (EnumC52206Pfv[]) A02.clone();
    }
}
