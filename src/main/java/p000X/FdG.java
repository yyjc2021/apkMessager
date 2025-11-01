package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;
import com.facebook.user.profilepic.PicSquare;
import com.facebook.user.profilepic.PicSquareUrlWithSize;

/* loaded from: classes7.dex */
public final class FdG {
    public FbUserSession A00;

    public final User A00(Context context, C32265F8q c32265F8q, int i) {
        C24750yX.A0G(context, 0);
        C30761Pn c30761Pn = (C30761Pn) AbstractC29061Hl.A04(context, this.A00, 65851);
        C0C9 c0c9 = (C0C9) C272118f.A01(284);
        C1CP c1cpA0g = AbstractC22352AkD.A0g();
        c1cpA0g.A04(AbstractC22356AkH.A0s(c32265F8q.mResultSet, i, 0));
        c1cpA0g.A0v = AbstractC93734aB.A16(c32265F8q, i, 1);
        c1cpA0g.A0w = AbstractC22357AkI.A0q(c32265F8q, i);
        Integer numA01 = c30761Pn.A02().A01();
        C24750yX.A0C(numA01);
        c1cpA0g.A0h = new PicSquare(new PicSquareUrlWithSize(numA01.intValue(), c0c9.A03(c32265F8q.mResultSet.getNullableLong(i, 7), AbstractC22357AkI.A0r(c32265F8q, i), AbstractC22357AkI.A0s(c32265F8q, i))), null, null);
        c1cpA0g.A1q = AbstractC93754aD.A1T(c32265F8q.mResultSet.getInteger(i, 8), 1);
        Boolean nullableBoolean = c32265F8q.mResultSet.getNullableBoolean(i, 10);
        if (nullableBoolean != null) {
            c1cpA0g.A1f = nullableBoolean.booleanValue();
        }
        if (c32265F8q.mResultSet.getNullableInteger(i, 11) != null) {
            c1cpA0g.A0E = r0.intValue();
        }
        Long nullableLong = c32265F8q.mResultSet.getNullableLong(i, 12);
        if (nullableLong != null) {
            c1cpA0g.A0F = nullableLong.longValue();
        }
        return ECF.A11(c1cpA0g);
    }
}
