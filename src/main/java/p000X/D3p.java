package p000X;

import android.content.Context;
import androidx.lifecycle.MediatorLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.profile.bottomsheet.model.ProfileSheet;
import com.facebook.msys.mca.MailboxFutureImpl;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class D3p {
    public static final ProfileSheet A00(CCW ccw) {
        if (ccw == null || C18N.A04(ccw) <= 0) {
            return null;
        }
        long jA06 = AbstractC22353AkE.A06(ccw);
        String strA0n = AbstractC22357AkI.A0n(ccw, 0);
        if (strA0n == null) {
            strA0n = "";
        }
        String strA0o = AbstractC22357AkI.A0o(ccw, 0);
        if (strA0o == null) {
            strA0o = "";
        }
        String strA0p = AbstractC22357AkI.A0p(ccw, 0);
        if (strA0p == null) {
            strA0p = "";
        }
        String strA0q = AbstractC22357AkI.A0q(ccw, 0);
        if (strA0q == null) {
            strA0q = "";
        }
        String strA0r = AbstractC22357AkI.A0r(ccw, 0);
        if (strA0r == null) {
            strA0r = "";
        }
        String strA0s = AbstractC22357AkI.A0s(ccw, 0);
        if (strA0s == null) {
            strA0s = "";
        }
        String strA0t = AbstractC22357AkI.A0t(ccw, 0);
        if (strA0t == null) {
            strA0t = "";
        }
        String strA0u = AbstractC22357AkI.A0u(ccw, 0);
        if (strA0u == null) {
            strA0u = "";
        }
        String strA0v = AbstractC22357AkI.A0v(ccw, 0);
        if (strA0v == null) {
            strA0v = "";
        }
        String string = ccw.mResultSet.getString(0, 10);
        if (string == null) {
            string = "";
        }
        String strA0w = AbstractC22357AkI.A0w(ccw, 0);
        String str = strA0w != null ? strA0w : "";
        String strA0x = AbstractC22357AkI.A0x(ccw, 0);
        Integer nullableInteger = ccw.mResultSet.getNullableInteger(0, 13);
        ProfileSheet profileSheet = new ProfileSheet();
        C2N6.A07(strA0q, "bio");
        profileSheet.A02 = strA0q;
        profileSheet.A03 = strA0x;
        C2N6.A07(strA0p, "coverPhotoUrl");
        profileSheet.A04 = strA0p;
        profileSheet.A01 = nullableInteger;
        C2N6.A07(strA0n, "name");
        profileSheet.A05 = strA0n;
        C2N6.A07(strA0o, "profilePhotoUrl");
        profileSheet.A06 = strA0o;
        C2N6.A07(strA0s, "section1Icon1");
        profileSheet.A07 = strA0s;
        C2N6.A07(strA0u, "section1Icon2");
        profileSheet.A08 = strA0u;
        profileSheet.A09 = str;
        C2N6.A07(string, "section1SubText3");
        profileSheet.A0A = string;
        C2N6.A07(strA0r, "section1Text1");
        profileSheet.A0B = strA0r;
        C2N6.A07(strA0t, "section1Text2");
        profileSheet.A0C = strA0t;
        C2N6.A07(strA0v, "section1Text3");
        profileSheet.A0D = strA0v;
        profileSheet.A00 = jA06;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return profileSheet;
    }

    public final MediatorLiveData A01(Context context, FbUserSession fbUserSession, Long l, Long l2, long j) {
        C24750yX.A0G(fbUserSession, 0);
        CB8 cb8 = new CB8((C4GJ) C1C7.A02(context, fbUserSession, 16585));
        if (l != null) {
            long jLongValue = l.longValue();
            long jA0A = AbstractC93754aD.A0A(l2);
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(cb8, 0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new DTC(1, jLongValue, jA0A, j, cb8, mailboxFutureImplA04), false);
        }
        C5Rt c5RtA00 = C5Rs.A00(new C29105DnE(cb8, j, 9), C22404Al4.A0B(this, 13));
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        DGL.A01(c5RtA00, mediatorLiveData, new C43769Kkr(mediatorLiveData, 27), 0);
        return mediatorLiveData;
    }
}
