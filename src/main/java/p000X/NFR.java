package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.provider.Settings;
import com.facebook.facecast.display.debugoverlay.FacecastDebugOverlayService;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NFR {
    public static final C28051Cd A08;
    public static final C28051Cd A09;
    public static final C28051Cd A0A;
    public FacecastDebugOverlayService A00;
    public boolean A01;
    public boolean A02;
    public final Context A03 = C18N.A0D();
    public final C273418w A05 = C18N.A0L();
    public final Handler A07 = AnonymousClass001.A09();
    public final NR0 A04 = new NR0(this);
    public final List A06 = AnonymousClass001.A0t();

    static {
        C28051Cd c28051CdA0K = C18O.A0K(AbstractC28041Cc.A02, "facecastdisplay.debugoverlay");
        A0A = c28051CdA0K;
        A08 = C18O.A0K(c28051CdA0K, "positionX");
        A09 = C18O.A0K(c28051CdA0K, "positionY");
    }

    public final void A00(CharSequence charSequence, CharSequence charSequence2, String str) {
        M2I m2i;
        C0M4 c0m4 = this.A05.A00;
        FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m4);
        C28051Cd c28051Cd = AbstractC29191Ia.A0L;
        if (fbSharedPreferencesA0R.Ac7(c28051Cd, false)) {
            if (AbstractC36437HSs.A15() != Thread.currentThread()) {
                this.A07.post(new RunnableC50147OEh(this, charSequence, charSequence2, str));
                return;
            }
            FacecastDebugOverlayService facecastDebugOverlayService = this.A00;
            if (facecastDebugOverlayService != null && (m2i = facecastDebugOverlayService.A00) != null) {
                String strA13 = AbstractC10760Rg.A13("StackType: ", "legacy", "\nBroadcastId: ", null, "\nEngine Status: ", null);
                M2I.A00(m2i, charSequence, charSequence2, str);
                if (strA13 != null) {
                    M2I.A00(m2i, "LiveWith", strA13, str);
                    return;
                }
                return;
            }
            List list = this.A06;
            MS9 ms9 = new MS9();
            ms9.A01 = charSequence;
            ms9.A00 = charSequence2;
            ms9.A02 = str;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            list.add(ms9);
            C1BN.A09();
            if (!C18N.A0R(c0m4).Ac7(c28051Cd, false) || this.A01) {
                return;
            }
            FacecastDebugOverlayService facecastDebugOverlayService2 = this.A00;
            if (facecastDebugOverlayService2 == null || facecastDebugOverlayService2.A00 == null) {
                Context context = this.A03;
                if (Settings.canDrawOverlays(context)) {
                    this.A01 = context.bindService(C18N.A0E(context, FacecastDebugOverlayService.class), this.A04, 513);
                    return;
                }
                if (this.A02) {
                    return;
                }
                Intent intentA08 = AnonymousClass001.A08("android.settings.action.MANAGE_OVERLAY_PERMISSION");
                AbstractC36436HSr.A12(intentA08, AbstractC10760Rg.A0Z("package:", context.getPackageName()));
                AbstractC165607oQ.A1G(context, "[FB-Only] Need overlay permission to show the facecast debug overlay.", 1);
                AbstractC10200Or.A02(context, intentA08);
                this.A02 = true;
            }
        }
    }
}
