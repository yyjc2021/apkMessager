package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.endtoend.EndToEnd;
import com.facebook.messaging.aibot.nux.MetaAIVoiceNuxFragment;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger;
import com.meta.metaai.voicecard.nux.impl.p131fb.fragment.FbMetaAIVoiceNuxFragment;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Cu3 */
/* loaded from: classes6.dex */
public final class C27385Cu3 {
    /* JADX WARN: Removed duplicated region for block: B:103:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0088 A[PHI: r11
      0x0088: PHI (r11v4 boolean) = (r11v0 boolean), (r11v5 boolean) binds: [B:87:0x0086, B:85:0x0083] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x008b A[PHI: r11
      0x008b: PHI (r11v3 boolean) = (r11v0 boolean), (r11v4 boolean) binds: [B:87:0x0086, B:89:0x0089] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00(Context context, C0X0 c0x0, C2ON c2on, FbUserSession fbUserSession, FOAMessagingAiVoiceLogger fOAMessagingAiVoiceLogger, Function1 function1, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        CKE cke;
        boolean zA1a = AbstractC22361AkM.A1a(context, fbUserSession, c0x0);
        C143036mS c143036mSA0Y = AbstractC22358AkJ.A0Y(context);
        C273418w c273418wA0Q = AbstractC22354AkF.A0Q();
        C40501pk c40501pk = (C40501pk) C272118f.A01(67782);
        if (C40501pk.A03(fbUserSession)) {
            z2 = ((C45401z8) C272118f.A01(67779)).A0O(fbUserSession) ? false : true;
        }
        if (!C18N.A1X(C1CO.A08(), 36323964353467431L)) {
            z3 = C18N.A1X(C1CO.A03(), 72341950939865085L);
        }
        C45401z8 c45401z8A04 = C143036mS.A04(c143036mSA0Y);
        FbSharedPreferences fbSharedPreferencesA03 = C45401z8.A03(c45401z8A04);
        C29071Hm c29071HmA05 = C45401z8.A05(c45401z8A04);
        String strA00 = AbstractC93724aA.A00(1385);
        boolean zA1X = AbstractC22355AkG.A1X(fbSharedPreferencesA03, c29071HmA05, strA00);
        if (z3) {
            C45401z8 c45401z8A042 = C143036mS.A04(c143036mSA0Y);
            if (!AbstractC22355AkG.A1X(C45401z8.A03(c45401z8A042), C45401z8.A05(c45401z8A042), "meta_ai_voice_new_nux_accepted")) {
                z4 = true;
                if (!z) {
                    z4 = false;
                    if (z) {
                        z5 = z2;
                    }
                }
            }
        }
        if (z3) {
            C45401z8 c45401z8A043 = C143036mS.A04(c143036mSA0Y);
            if (AbstractC22355AkG.A1X(C45401z8.A03(c45401z8A043), C45401z8.A05(c45401z8A043), "meta_ai_voice_new_nux_accepted")) {
                C45401z8 c45401z8A044 = C143036mS.A04(c143036mSA0Y);
                if (!AbstractC22355AkG.A1X(C45401z8.A03(c45401z8A044), C45401z8.A05(c45401z8A044), "meta_ai_voice_new_nux_voice_selector_shown")) {
                    z6 = z5;
                }
            }
        }
        String property = System.getProperty("allowNux");
        if (property != null) {
            z7 = property.equals("false");
        }
        if ((EndToEnd.isRunningEndToEndTest() && z7) || (zA1X && !z4 && !z6)) {
            AbstractC165617oR.A1Z(function1, zA1a);
            fOAMessagingAiVoiceLogger.annotateIsConsentFlow(false);
            return;
        }
        fOAMessagingAiVoiceLogger.markerPointConsentFlowStart();
        fOAMessagingAiVoiceLogger.annotateIsConsentFlow(zA1a);
        if (z6) {
            cke = CKE.A06;
        } else {
            if (!z4) {
                fOAMessagingAiVoiceLogger.markerPointShowVoiceNux();
                C27344Ct3 c27344Ct3 = new C27344Ct3(context, c0x0, c2on, fbUserSession, c273418wA0Q, c40501pk, fOAMessagingAiVoiceLogger, function1);
                MetaAIVoiceNuxFragment metaAIVoiceNuxFragment = new MetaAIVoiceNuxFragment();
                metaAIVoiceNuxFragment.A00 = c27344Ct3;
                metaAIVoiceNuxFragment.A0x(c0x0, "MetaAIVoiceNuxFragment");
                C2J8.A0F(c2on, AbstractC22357AkI.A0d(c273418wA0Q), 38);
                EnumC25928CKa enumC25928CKa = EnumC25928CKa.A0F;
                C45401z8 c45401z8A045 = C143036mS.A04(c143036mSA0Y);
                AbstractC22360AkL.A1K(C45401z8.A02(c45401z8A045), C45401z8.A05(c45401z8A045), strA00, zA1a);
                c143036mSA0Y.A0Q(context, enumC25928CKa, C5On.A00, false, false);
            }
            C45401z8 c45401z8A046 = C143036mS.A04(c143036mSA0Y);
            cke = C45401z8.A03(c45401z8A046).Ac7(C45401z8.A04(c45401z8A046, strA00), false) ? CKE.A02 : C143036mS.A04(c143036mSA0Y).A0J() ? CKE.A05 : CKE.A04;
        }
        fOAMessagingAiVoiceLogger.markerPointShowNewVoiceNux();
        boolean zA00 = AbstractC31971Xk.A00(context);
        C29979E3u c29979E3uA00 = C29979E3u.A00(fbUserSession, fOAMessagingAiVoiceLogger, function1, c143036mSA0Y, 15);
        FbMetaAIVoiceNuxFragment fbMetaAIVoiceNuxFragment = new FbMetaAIVoiceNuxFragment();
        AbstractC22362AkN.A1B(fbMetaAIVoiceNuxFragment, "AI_AGENT_ENTRY_POINT", c2on, AbstractC22357AkI.A13("SKIP_PERMISSION_REQUEST", zA00), C18N.A17("VOICE_NUX_TYPE", cke));
        fbMetaAIVoiceNuxFragment.A00 = new C27080CoX(c29979E3uA00);
        fbMetaAIVoiceNuxFragment.A0x(c0x0, "MetaAIVoiceNuxFragment");
        C45401z8 c45401z8A047 = C143036mS.A04(c143036mSA0Y);
        AbstractC22360AkL.A1K(C45401z8.A02(c45401z8A047), C45401z8.A05(c45401z8A047), "meta_ai_voice_new_nux_accepted", zA1a);
        EnumC25928CKa enumC25928CKa2 = EnumC25928CKa.A0F;
        C45401z8 c45401z8A0452 = C143036mS.A04(c143036mSA0Y);
        AbstractC22360AkL.A1K(C45401z8.A02(c45401z8A0452), C45401z8.A05(c45401z8A0452), strA00, zA1a);
        c143036mSA0Y.A0Q(context, enumC25928CKa2, C5On.A00, false, false);
    }
}
