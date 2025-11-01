package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.bloks.messenger.launcher.MSGBloksBottomSheetBehavior;

/* renamed from: X.9uk */
/* loaded from: classes5.dex */
public final class C208309uk {
    public void A00(Context context, C0X0 c0x0, FbUserSession fbUserSession, String str) {
        C24750yX.A0G(fbUserSession, 0);
        C18P.A1I(context, c0x0);
        AbstractC272018e.A05(147700);
        N3I n3iA0D = AbstractC165607oQ.A0D("com.bloks.www.ctm.p2b.privacy.disclosure");
        C271918d c271918dA00 = C271918d.A00(131714);
        if (AbstractC119615kT.A01(false)) {
            AbstractC202299ii.A00(context, c0x0, "THREAD_SETTINGS".equals(str) ? C9ZT.THREAD_DETAILS_PAGE : ("ADMIN_TEXT".equals(str) || "NULL_STATE".equals(str)) ? C9ZT.IN_THREAD_ADMIN_TEXT : C9ZT.UNKNOWN);
            return;
        }
        try {
            C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(1957));
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A0J("page_id");
                c62112rgA0A.A0J("consumer_id");
                AbstractC93734aB.A1M(c62112rgA0A, str);
                c62112rgA0A.Beo();
            }
        } catch (Exception e) {
            C18960nH.A0I("PrivacyDisclosure", "Error logging Privacy Disclosure Open Click", e);
        }
        ((C44827L7j) c271918dA00.get()).A0A(context, c0x0, new MSGBloksBottomSheetBehavior(true, true, true), null, n3iA0D.A00(), 100, 75);
    }
}
