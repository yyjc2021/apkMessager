package p000X;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.mac.plugins.mesettings.messagingaudiencecontrolssettings.MessagingAudienceControlsSettingsImplementation;
import com.facebook.messaging.rtc.safetywarning.BlockedParticipantAddedDialogFragment;
import com.facebook.messaging.rtc.safetywarning.SafetyWarningInterstitialDialogFragment;
import com.google.common.base.Preconditions;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TimeZone;

/* loaded from: classes5.dex */
public final class AEJ implements UBW {

    /* renamed from: $t */
    public final int f780$t;
    public final Object A00;

    public AEJ(Object obj, int i) {
        this.f780$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:142:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:143:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0095  */
    @Override // p000X.UBW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        InterfaceC22112Afu interfaceC22112Afu;
        InterfaceC22112Afu interfaceC22112Afu2;
        switch (this.f780$t) {
            case 0:
                F4L f4l = (F4L) this.A00;
                Context context = view.getContext();
                TimeZone timeZone = Calendar.getInstance().getTimeZone();
                f4l.A0B.get();
                C1BN.A0A();
                if (!C18N.A1X(C1CO.A08(), 36313570535153026L)) {
                    C44827L7j c44827L7j = (C44827L7j) AbstractC272018e.A05(131714);
                    N3I n3iA0D = AbstractC165607oQ.A0D(AbstractC76793hO.A00(408));
                    n3iA0D.A02("client_time_zone", timeZone.getID());
                    AbstractC165607oQ.A1F(context, c44827L7j, n3iA0D);
                    return;
                }
                Preconditions.checkNotNull(f4l.A00);
                Map mapA0z = AbstractC165637oT.A0z("jump_to_time_zone_picker", null, C18N.A17("client_provided_page_id", null), C18N.A17("client_time_zone", timeZone.getID()));
                LinkedHashMap linkedHashMapA10 = C18N.A10();
                if (AbstractC165637oT.A09(linkedHashMapA10, mapA0z) < 0) {
                    throw AbstractC165607oQ.A0z();
                }
                LinkedHashMap linkedHashMapA102 = C18N.A10();
                Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
                while (itA10.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                    AbstractC165637oT.A1R(entryA13.getKey(), linkedHashMapA102, entryA13, AbstractC21114A8v.A00);
                }
                C48944Ndo c48944Ndo = new C48944Ndo(true, "com.bloks.www.screen_query.PageCallHoursScreenQuery", null, C05A.A0A(linkedHashMapA10), linkedHashMapA102, 719983200, 0L, true);
                HXU.A00(context);
                HYA hyaA00 = AbstractC40364JBh.A00(context, null, true);
                LFO lfo = new LFO();
                C24750yX.A0G(context, 0);
                c48944Ndo.A01(context, lfo, hyaA00);
                return;
            case 1:
                C24750yX.A0G(view, 0);
                LinkedHashMap linkedHashMapA103 = C18N.A10();
                if (AbstractC93734aB.A1D(0).nextClearBit(0) < 0) {
                    throw AbstractC165607oQ.A0z();
                }
                LinkedHashMap linkedHashMapA104 = C18N.A10();
                Iterator itA102 = AnonymousClass001.A10(linkedHashMapA103);
                while (itA102.hasNext()) {
                    Map.Entry entryA132 = AnonymousClass001.A13(itA102);
                    AbstractC165637oT.A1R(entryA132.getKey(), linkedHashMapA104, entryA132, AbstractC21105A8m.A00);
                }
                new C48944Ndo(true, "com.bloks.www.screen_query.creator_messaging.BloksMessageAccessControlScreenQuery", null, C05A.A0A(linkedHashMapA103), linkedHashMapA104, 719983200, 0L, true).A01(AbstractC93734aB.A0B(view), new LFO(null, null, null, null, null, false), AbstractC40364JBh.A00(((MessagingAudienceControlsSettingsImplementation) this.A00).A00, null, true));
                return;
            case 2:
                C9A4 c9a4 = (C9A4) this.A00;
                c9a4.A06.A0e(AbstractC165627oS.A0o(c9a4.A0A));
                return;
            case 3:
                C9A4 c9a42 = (C9A4) this.A00;
                c9a42.A06.A0d(AbstractC165627oS.A0o(c9a42.A0A));
                return;
            case 4:
                C176308Kz c176308Kz = (C176308Kz) ((C9A4) this.A00).A06;
                if (C8r3.A0S(c176308Kz)) {
                    C208259uf c208259ufA00 = C176308Kz.A00(c176308Kz);
                    c208259ufA00.A0J = true;
                    C186868qk.A00(c208259ufA00, c176308Kz);
                    return;
                }
                return;
            case 5:
                C176308Kz c176308Kz2 = (C176308Kz) ((C9A4) this.A00).A06;
                if (C8r3.A0S(c176308Kz2)) {
                    C273318u.A05(c176308Kz2.A00, 66974);
                    Object objA0N = C8r3.A0N(c176308Kz2);
                    C24750yX.A0K(objA0N, "null cannot be cast to non-null type android.view.View");
                    FbUserSession fbUserSession = c176308Kz2.A01;
                    C8r3.A0L(c176308Kz2).A0I();
                    GFX.A00((View) objA0N, fbUserSession);
                    return;
                }
                return;
            case 6:
                C176308Kz c176308Kz3 = (C176308Kz) ((C9A4) this.A00).A06;
                if (C8r3.A0S(c176308Kz3)) {
                    ((InterfaceC22289Aj9) AbstractC29061Hl.A04(c176308Kz3.A00, c176308Kz3.A01, 68165)).DAQ(13);
                    return;
                }
                return;
            case 7:
                interfaceC22112Afu2 = ((BlockedParticipantAddedDialogFragment) this.A00).A00;
                if (interfaceC22112Afu2 == null) {
                    interfaceC22112Afu2.CLI();
                    return;
                }
                return;
            case 8:
                interfaceC22112Afu = ((BlockedParticipantAddedDialogFragment) this.A00).A00;
                if (interfaceC22112Afu == null) {
                    interfaceC22112Afu.CGv();
                    return;
                }
                return;
            case 9:
                SafetyWarningInterstitialDialogFragment safetyWarningInterstitialDialogFragment = (SafetyWarningInterstitialDialogFragment) this.A00;
                Dialog dialog = safetyWarningInterstitialDialogFragment.A00;
                if (dialog != null && dialog.isShowing()) {
                    dialog.dismiss();
                }
                interfaceC22112Afu2 = safetyWarningInterstitialDialogFragment.A01;
                if (interfaceC22112Afu2 == null) {
                }
                break;
            case 10:
                SafetyWarningInterstitialDialogFragment safetyWarningInterstitialDialogFragment2 = (SafetyWarningInterstitialDialogFragment) this.A00;
                Dialog dialog2 = safetyWarningInterstitialDialogFragment2.A00;
                if (dialog2 != null && dialog2.isShowing()) {
                    dialog2.dismiss();
                }
                interfaceC22112Afu = safetyWarningInterstitialDialogFragment2.A01;
                if (interfaceC22112Afu == null) {
                }
                break;
            default:
                return;
        }
    }
}
