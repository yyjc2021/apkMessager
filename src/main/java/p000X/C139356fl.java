package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.video.exoserviceclient.FbVpsController;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: X.6fl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C139356fl implements CallerContextable {
    public static final String __redex_internal_original_name = "SimpleVideoPrefetchHelper";
    public final C273418w A00 = C273518x.A00(49291);
    public final C273418w A01 = C273518x.A00(147565);
    public final C273418w A02 = C273518x.A00(16691);
    public final Set A03 = new LinkedHashSet();

    public final void A00(Uri uri, FbUserSession fbUserSession, InterfaceC165187nV interfaceC165187nV, EnumC139346fk enumC139346fk, String str, String str2) {
        boolean zContains;
        C24750yX.A0G(fbUserSession, 0);
        C0M4 c0m4 = this.A01.A00;
        if (((MobileConfigUnsafeContext) ((C115145bL) c0m4.get()).A01).Ac4(36310894791886490L)) {
            if (((MobileConfigUnsafeContext) ((C115145bL) c0m4.get()).A01).Ac4(36310632784921592L)) {
                zContains = ((Boolean) C273318u.A00(114732).A00.get()).booleanValue();
            } else {
                if (((Boolean) AbstractC272018e.A05(114733)).booleanValue() || ((C40691qE) this.A02.A00.get()).A06("play_video_interstitial")) {
                    return;
                }
                Set set = this.A03;
                synchronized (set) {
                    zContains = set.contains(enumC139346fk);
                }
            }
            if (zContains) {
                return;
            }
            FbVpsController fbVpsController = (FbVpsController) this.A00.A00.get();
            EnumC139366fm enumC139366fm = EnumC139366fm.Unspecified;
            String string = enumC139346fk.toString();
            EnumC131996Jc enumC131996Jc = (str2 == null || str2.length() == 0) ? EnumC131996Jc.PROGRESSIVE : EnumC131996Jc.DASH_VOD;
            fbVpsController.A0F(new C139376fn(null, interfaceC165187nV, EnumC115975cr.PREFETCH, new C103414sZ(), enumC139366fm, new C131986Jb(uri, null, EnumC115985cs.GENERAL, enumC131996Jc, str, str2, string, null, OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, C6J3.AUDIO_VIDEO.toString(), null, null, C05A.A0E(), -1, -1, -1, -1L, -1L, false, false, false, false, false, false), C0RG.A00, null, "", __redex_internal_original_name, "", "", 0, -1, 0, 0, 0, 0L, -1L, -1L, false, false, false, false, false, false, false), null);
        }
    }
}
