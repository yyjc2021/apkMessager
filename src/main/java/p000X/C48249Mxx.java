package p000X;

import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.io.Serializable;

/* renamed from: X.Mxx, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48249Mxx {
    public final C273418w A00 = C273318u.A00(131786);

    public C62082rd A00(FbUserSession fbUserSession, String str) {
        C60962pa c60962paA0U;
        C24750yX.A0G(fbUserSession, 0);
        C60842pM c60842pM = (C60842pM) C272118f.A01(16880);
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        C60942pY c60942pYA0N = AbstractC44811L6q.A0N(new C2pS(c60842pM, mobileConfigUnsafeContext.Ac4(36314781712655152L) ? EnumC60882pR.A05 : EnumC60882pR.A04), "fb4a_stories_homebase");
        try {
            AnonymousClass517.A01(c60942pYA0N, mobileConfigUnsafeContext.AxI(36596256689425528L));
            if (c60942pYA0N.A08() && c60942pYA0N.A09() && (c60962paA0U = AbstractC44810L6p.A0U(c60942pYA0N)) != null && c60962paA0U.A04) {
                C47718Mn3 c47718Mn3 = (C47718Mn3) C273418w.A0D(this.A00);
                if (C18N.A1X(C1CO.A08(), 36314781711934253L)) {
                    C2pS c2pS = new C2pS((C60842pM) C273418w.A0D(c47718Mn3.A00), EnumC60882pR.A08);
                    c2pS.A01("fb4a_stories_editor");
                    c2pS.A01("fb4a_stories_homebase");
                    c2pS.A00();
                }
                Intent intentA03 = AbstractC76803hP.A03();
                Object obj = str;
                if (str == null) {
                    Object objA00 = AbstractC066106z.A00();
                    C24750yX.A0C(objA00);
                    obj = objA00;
                }
                intentA03.putExtra("extra_session_id", (Serializable) obj);
                C62082rd vyp = new Vyp();
                vyp.A1X(intentA03);
                return vyp;
            }
        } catch (InterruptedException unused) {
        }
        return null;
    }
}
