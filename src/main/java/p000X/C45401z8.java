package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.prefs.shared.FbSharedPreferences;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.1z8 */
/* loaded from: classes2.dex */
public final class C45401z8 {
    public final C273418w A02 = C273518x.A00(65663);
    public final C273418w A00 = C273518x.A00(66011);
    public final C273418w A01 = C273518x.A00(65750);

    public static final int A00(C45401z8 c45401z8, String str) {
        return A03(c45401z8).Atr(A05(c45401z8).A00(str), 0);
    }

    public static final long A01(C45401z8 c45401z8, String str) {
        return A03(c45401z8).AxM(A05(c45401z8).A00(str), 0L);
    }

    @NeverInline
    public static C48c A02(C45401z8 c45401z8) {
        return A03(c45401z8).edit();
    }

    public static final FbSharedPreferences A03(C45401z8 c45401z8) {
        return (FbSharedPreferences) c45401z8.A02.A00.get();
    }

    @NeverInline
    public static C28051Cd A04(C45401z8 c45401z8, String str) {
        return A05(c45401z8).A00(str);
    }

    public static final C29071Hm A05(C45401z8 c45401z8) {
        return (C29071Hm) AbstractC29061Hl.A06(((C19p) c45401z8.A00.A00.get()).A02(), 131496);
    }

    public static final String A06() {
        C1BN.A09();
        return C18O.A0l(C1CO.A08(), "ai_bot_chat_inline_blocking_nux_consent_accepted", 36884002333656576L);
    }

    public static final String A07() {
        C1BN.A09();
        return C18O.A0l(C1CO.A08(), "ai_bot_picker_nux_accepted", 36884002333591039L);
    }

    @NeverInline
    public static void A08(C45401z8 c45401z8, String str, long j) {
        C48c c48cEdit = A03(c45401z8).edit();
        c48cEdit.CkB(A05(c45401z8).A00(str), j);
        c48cEdit.commit();
    }

    public static final void A09(C45401z8 c45401z8, String str, String str2) {
        long jA01 = A01(c45401z8, str2);
        long jA012 = C273418w.A01(c45401z8.A01);
        if (jA012 - jA01 > 86400000 || jA01 == 0) {
            C18O.A1H(A02(c45401z8), A04(c45401z8, str), A00(c45401z8, str));
            A08(c45401z8, str2, jA012);
        }
    }

    public static final void A0A(C45401z8 c45401z8, String str, String str2) {
        C48c c48cA02 = A02(c45401z8);
        c48cA02.Ck8(A04(c45401z8, str), 0);
        c48cA02.CkB(A04(c45401z8, str2), 0L);
        c48cA02.commit();
    }

    public final void A0B() {
        long jA01 = C273418w.A01(this.A01);
        String strA00 = AbstractC165597oP.A00(430);
        C18O.A1H(A02(this), A04(this, strA00), A00(this, strA00));
        A08(this, "c50_imagine_contextual_mustache_last_impression_time", jA01);
    }

    public final void A0C() {
        C48c c48cA02 = A02(this);
        c48cA02.CkB(A05(this).A00("ai_bot_memu_retake_photos_mustache_last_impression_time_ms"), C273418w.A01(this.A01) + 10000);
        c48cA02.commit();
    }

    public final void A0D() {
        C18N.A1I(A02(this), A05(this).A00(AbstractC22351AkC.A00(174)), true);
    }

    public final void A0E(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        C48c c48cA02 = A02(this);
        c48cA02.Cph(A04(this, C18O.A0l(C1CO.A08(), "meta_ai_feature_nux_consent_accepted", 36884002340931078L)));
        c48cA02.commit();
    }

    public final void A0F(FbUserSession fbUserSession, EnumC170477xf enumC170477xf) {
        C18N.A1I(A02(this), C18O.A0K(A04(this, C18O.A0l(C1CO.A08(), "meta_ai_feature_nux_consent_accepted", 36884002340931078L)), enumC170477xf.toString()), C24750yX.A0V(fbUserSession, enumC170477xf));
    }

    public final void A0G(String str, boolean z) {
        C24750yX.A0G(str, 0);
        C28051Cd c28051Cd = C1DM.A4D;
        C18N.A1I(A02(this), C18O.A0K(C1DM.A0B, Uri.encode(str)), z);
    }

    public final void A0H(boolean z) {
        C18N.A1I(A02(this), A05(this).A00("ai_bot_has_onboarded_memu"), z);
    }

    public final boolean A0I() {
        return C18N.A1W(A03(this), A05(this).A00(A06()));
    }

    public final boolean A0J() {
        return C18N.A1W(A03(this), A05(this).A00(A07()));
    }

    public final boolean A0K() {
        return A03(this).Ac7(A05(this).A00("meta_ai_thread_has_auto_pinned"), false);
    }

    @NeverInline
    public final boolean A0L() {
        return C18N.A1W(A03(this), A05(this).A00("ai_bot_has_onboarded_memu"));
    }

    public final boolean A0M(float f) {
        long jA01 = A01(this, "c50_imagine_contextual_mustache_last_impression_time");
        return ((float) (((C0Js) this.A01.A00.get()).now() - jA01)) > 8.64E7f * f || jA01 == 0;
    }

    public final boolean A0N(int i) {
        return C273418w.A01(this.A01) - C18O.A06(A03(this), A05(this).A00("ai_bot_memu_retake_photos_mustache_last_impression_time_ms")) > ((long) (i * 3600000));
    }

    public final boolean A0O(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        Boolean boolAsBooleanObject = A03(this).AcA(A05(this).A00(AbstractC22351AkC.A00(637))).asBooleanObject();
        return boolAsBooleanObject != null ? boolAsBooleanObject.booleanValue() : C18N.A1X(C1CO.A08(), 36323964354843699L) || C18N.A1X(C1CO.A03(), 72341950942093328L);
    }

    @NeverInline
    public final boolean A0P(ThreadKey threadKey) {
        if (threadKey == null) {
            return false;
        }
        return A03(this).Ac7(A05(this).A00(threadKey.A1H() ? "mc_ai_bot_mention_nux_accepted" : "ai_bot_mention_nux_accepted"), false);
    }

    public final boolean A0Q(EnumC170477xf enumC170477xf) {
        return A03(this).Ac7(C18O.A0K(A04(this, C18O.A0l(C1CO.A08(), "meta_ai_feature_nux_consent_accepted", 36884002340931078L)), enumC170477xf.toString()), false);
    }

    @NeverInline
    public final boolean A0R(String str) {
        C24750yX.A0G(str, 1);
        C28051Cd c28051Cd = C1DM.A4D;
        return C18N.A1W(A03(this), C18O.A0K(C1DM.A0B, Uri.encode(str)));
    }
}
