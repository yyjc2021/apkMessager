package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;

/* renamed from: X.CvI */
/* loaded from: classes6.dex */
public final class C27449CvI {
    public final /* synthetic */ EVe A00;

    public C27449CvI(EVe eVe) {
        this.A00 = eVe;
    }

    public void A00(User user) {
        String strA0g;
        EVe eVe = this.A00;
        C51S c51s = (C51S) AbstractC22356AkH.A0l(eVe, 65901);
        C273418w c273418wA0W = AbstractC93734aB.A0W();
        C271918d c271918dA0J = AbstractC22352AkD.A0J(eVe.requireContext(), 82912);
        UserKey userKey = user.A0n;
        C24750yX.A0C(userKey);
        ThreadKey threadKeyA00 = C51S.A00(c51s, userKey);
        AbstractC272018e.A05(68485);
        if (!C31481Sx.A00() || threadKeyA00 == null) {
            C112695Px c112695Px = (C112695Px) c271918dA0J.get();
            FbUserSession fbUserSession = eVe.A01;
            if (fbUserSession != null) {
                C1E6.A0E(new C28533DcN(c273418wA0W, eVe, 14), c112695Px.A04(fbUserSession, user, false), AbstractC93734aB.A1F(16436));
            }
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        EVe.A01(eVe, threadKeyA00);
        ThreadKey threadKeyA002 = C51S.A00((C51S) AbstractC22356AkH.A0l(eVe, 65901), userKey);
        C27569Cxn c27569Cxn = (C27569Cxn) C273418w.A0D(eVe.A0F);
        FbUserSession fbUserSession2 = eVe.A01;
        if (fbUserSession2 != null) {
            long jA06 = AbstractC22355AkG.A06(fbUserSession2);
            if (threadKeyA002 == null || (strA0g = C18O.A0g(threadKeyA002)) == null) {
                strA0g = "";
            }
            c27569Cxn.A00(jA06, strA0g);
            return;
        }
        C18N.A1A();
        throw C0RU.createAndThrow();
    }
}
