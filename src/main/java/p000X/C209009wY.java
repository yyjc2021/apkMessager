package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.translation.nux.bottomsheetnux.TranslationNuxFragment;

/* renamed from: X.9wY */
/* loaded from: classes5.dex */
public final class C209009wY {
    public final C273418w A00 = C18N.A0L();
    public final C273418w A02 = AbstractC29061Hl.A02(((C19p) C271818c.A00(66011).get()).A02(), 131496);
    public final C273418w A01 = C273318u.A00(69321);

    /* JADX WARN: Removed duplicated region for block: B:28:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A00(C0X0 c0x0, FbUserSession fbUserSession, ThreadKey threadKey, C207649tL c207649tL) {
        boolean z;
        C24750yX.A0G(fbUserSession, 0);
        if (threadKey != null) {
            z = threadKey.A15();
        }
        C28051Cd c28051CdA00 = ((C29071Hm) C273418w.A0D(this.A02)).A00(z ? "translation_bottom_sheet_nux_in_e2ee_impression_count" : "translation_bottom_sheet_nux_impression_count");
        if (c0x0 == null || C273418w.A0B(this.A00).Atr(c28051CdA00, 0) >= 1) {
            return false;
        }
        TranslationNuxFragment translationNuxFragment = new TranslationNuxFragment();
        translationNuxFragment.A00 = threadKey;
        translationNuxFragment.A01 = c207649tL;
        translationNuxFragment.A0x(c0x0, "TranslationNuxFragment");
        if (threadKey != null) {
            C273418w.A0G(this.A01);
            A2F.A00(fbUserSession, threadKey, C0RG.A02);
        }
        if (!z) {
            C0M4 c0m4 = this.A00.A00;
            int iAtr = C18N.A0R(c0m4).Atr(c28051CdA00, 0) + 1;
            C48c c48cA0U = C18P.A0U(c0m4);
            c48cA0U.Ck8(c28051CdA00, iAtr);
            c48cA0U.commit();
        }
        return true;
    }
}
