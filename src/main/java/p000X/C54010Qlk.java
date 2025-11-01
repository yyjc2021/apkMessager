package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;
import kotlin.enums.EnumEntries;

/* renamed from: X.Qlk, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54010Qlk {
    public final C273418w A00 = AbstractC165607oQ.A0L();

    public static final QuickPerformanceLogger A00(C54010Qlk c54010Qlk) {
        return C273418w.A0C(c54010Qlk.A00);
    }

    public static final void A01(C54010Qlk c54010Qlk, Integer num, String str, String str2) {
        String str3;
        C24750yX.A0G(num, 0);
        if (C273418w.A0C(c54010Qlk.A00).isMarkerOn(351798365, 0)) {
            QuickPerformanceLogger quickPerformanceLoggerA0C = C273418w.A0C(c54010Qlk.A00);
            switch (num.intValue()) {
                case 0:
                    str3 = "MUSIC_FETCH_FAIL";
                    break;
                case 1:
                    str3 = "MUSIC_BEAT_DOWNLOAD_FAIL";
                    break;
                case 2:
                    str3 = "BEAT_DETECTION_FAIL";
                    break;
                case 3:
                    str3 = "TEMPLATE_FAIL";
                    break;
                case 4:
                    str3 = "TRANSCODING_FAIL";
                    break;
                default:
                    str3 = "MAGIC_MONTAGE_FAIL";
                    break;
            }
            quickPerformanceLoggerA0C.markerAnnotate(351798365, 0, AbstractC36434HSp.A00(309), AbstractC10760Rg.A0k(str3, ": ", str));
            if (str2 != null) {
                C273418w.A0C(c54010Qlk.A00).markerAnnotate(351798365, 0, "error_stack_trace", str2);
            }
            C273418w.A0C(c54010Qlk.A00).markerEnd(351798365, 0, (short) 3);
        }
    }

    public static final void A02(C54010Qlk c54010Qlk, String str) {
        if (C273418w.A0C(c54010Qlk.A00).isMarkerOn(351798365, 0)) {
            C273418w.A0C(c54010Qlk.A00).markerPoint(351798365, 0, str);
        }
    }

    public static final void A03(C54010Qlk c54010Qlk, String str, int i, int i2, int i3, boolean z, boolean z2) {
        C24750yX.A0G(str, 9);
        C273418w.A0C(c54010Qlk.A00).markerStart(351798365, 0);
        C273418w.A0C(c54010Qlk.A00).markerAnnotate(351798365, 0, "is_pre_generation", false);
        C273418w.A0C(c54010Qlk.A00).markerAnnotate(351798365, 0, AbstractC36434HSp.A00(130), i);
        C273418w.A0C(c54010Qlk.A00).markerAnnotate(351798365, 0, "photo_count", i2);
        C273418w.A0C(c54010Qlk.A00).markerAnnotate(351798365, 0, "template_id", i3);
        QuickPerformanceLogger quickPerformanceLoggerA0C = C273418w.A0C(c54010Qlk.A00);
        EnumEntries enumEntries = EnumC52259PjE.A01;
        quickPerformanceLoggerA0C.markerAnnotate(351798365, 0, AbstractC56223RyW.A00(45), PxR.A00(i3).templateName);
        C273418w.A0C(c54010Qlk.A00).markerAnnotate(351798365, 0, "composer_session_id", str);
        C273418w.A0C(c54010Qlk.A00).markerAnnotate(351798365, 0, "is_vvp_enabled", z);
        C273418w.A0C(c54010Qlk.A00).markerAnnotate(351798365, 0, "is_regeneration", z2);
        C273418w.A0C(c54010Qlk.A00).markerAnnotate(351798365, 0, "is_beat_prefetched", true);
    }
}
