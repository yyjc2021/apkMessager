package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.concurrent.TimeUnit;

/* renamed from: X.1zZ */
/* loaded from: classes2.dex */
public final class C45651zZ {
    public final C273418w A00;
    public final C273418w A01 = C273518x.A00(16494);
    public final boolean A02;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C45651zZ() {
        boolean z;
        C273418w c273418wA00 = C273518x.A00(16709);
        this.A00 = c273418wA00;
        if (((AbstractC18840mw) c273418wA00.A00.get()).A01("com.facebook.katana", 0) == null) {
            z = ((AbstractC18840mw) this.A00.A00.get()).A01("com.facebook.wakizashi", 0) != null;
        }
        this.A02 = z;
    }

    public static C1FJ A00(C45611zV c45611zV, long j) {
        C45611zV.A03(c45611zV).A03(j, true);
        C45611zV.A00(c45611zV).A08();
        return new C1FJ(true);
    }

    public static void A01(Context context, Intent intent, C45611zV c45611zV, Integer num) {
        boolean zA0A = AbstractC10200Or.A0A(context, intent);
        C45611zV.A00(c45611zV).A08();
        C62162rm c62162rmA02 = C45611zV.A02(c45611zV);
        Integer num2 = C0RG.A00;
        C24750yX.A0G(num2, 1);
        if (num == C0RG.A0Y) {
            C62162rm.A04(c62162rmA02, num2, zA0A);
        }
    }

    public static final void A02(C45651zZ c45651zZ, Integer num, Integer num2, String str, String str2, boolean z) {
        String str3;
        C24750yX.A0I(num, num2);
        if (str.length() <= 0 || A05(c45651zZ)) {
            return;
        }
        A04(c45651zZ, str, str2);
        A03(c45651zZ, "deeplink_source", AbstractC34255GEz.A00(num));
        String strA00 = AbstractC44809L6o.A00(113);
        switch (num2.intValue()) {
            case 1:
                str3 = "story_creation";
                break;
            case 2:
                str3 = "profile";
                break;
            case 3:
                str3 = "reels";
                break;
            case 4:
                str3 = "notifications";
                break;
            default:
                str3 = XplatRemoteAsset.UNKNOWN;
                break;
        }
        A03(c45651zZ, strA00, str3);
        A03(c45651zZ, "is_fb_installed", String.valueOf(z));
    }

    public static final void A03(C45651zZ c45651zZ, String str, String str2) {
        if (A05(c45651zZ)) {
            C273418w.A0C(c45651zZ.A01).markerAnnotate(727843830, str, str2);
        }
    }

    public static final void A04(C45651zZ c45651zZ, String str, String str2) {
        AbstractC85643yp.A00(C273418w.A0C(c45651zZ.A01), new C85633yo(str, true), TimeUnit.NANOSECONDS, 727843830, 0, -1L, false);
        A03(c45651zZ, "start_source", str2);
    }

    public static final boolean A05(C45651zZ c45651zZ) {
        return C273418w.A0C(c45651zZ.A01).isMarkerOn(727843830);
    }

    public final void A06() {
        if (A05(this)) {
            C273418w.A0C(this.A01).markerEnd(727843830, (short) 3);
        }
    }

    public final void A07() {
        if (A05(this)) {
            A03(this, "is_fb_min_app_version", String.valueOf(true));
        }
    }

    public final void A08() {
        if (A05(this)) {
            C273418w.A0C(this.A01).markerEnd(727843830, (short) 2);
        }
    }

    public final void A09(Integer num) {
        String str;
        C24750yX.A0G(num, 0);
        if (A05(this)) {
            QuickPerformanceLogger quickPerformanceLoggerA0C = C273418w.A0C(this.A01);
            switch (num.intValue()) {
                case 0:
                    str = "auto_login_start";
                    break;
                case 1:
                    str = "auto_login_complete";
                    break;
                case 2:
                    str = "launch_iab";
                    break;
                case 3:
                    str = "launch_external_browser";
                    break;
                case 4:
                    str = "launch_app_store";
                    break;
                case 5:
                    str = "start_app_switch";
                    break;
                default:
                    str = "outgoing_intent_plugin_handled";
                    break;
            }
            quickPerformanceLoggerA0C.markerPoint(727843830, str);
        }
    }

    public final void A0A(boolean z) {
        if (A05(this)) {
            A03(this, "auto_login_enabled", String.valueOf(z));
        }
    }

    public final void A0B(boolean z) {
        if (A05(this)) {
            A03(this, "is_user_logged_in_same_account", String.valueOf(z));
        }
    }
}
