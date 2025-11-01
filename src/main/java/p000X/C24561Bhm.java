package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.List;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bhm */
/* loaded from: classes6.dex */
public final class C24561Bhm extends C1H4 {
    public FbUserSession A00;
    public Function2 A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        boolean z = this.A04;
        String[] strArr = new String[6];
        strArr[0] = "\u2764\ufe0f";
        if (z) {
            strArr[1] = "\u1f44d";
            strArr[2] = "\u1f606";
            strArr[3] = "\u1f62e";
            strArr[4] = "\u1f622";
            strArr[5] = "\u1f621";
        } else {
            strArr[1] = "\u1f606";
            strArr[2] = "\u1f62e";
            strArr[3] = "\u1f622";
            strArr[4] = "\u1f621";
            strArr[5] = "\u1f44d";
        }
        List listA1H = AbstractC16250gj.A1H(strArr);
        C2JG c2jgA0T = AbstractC22352AkD.A0T(c479229a, C29538DuH.A00);
        long jA0G = AbstractC165627oS.A0G();
        Integer num = C0RG.A1G;
        C29X c29xA0Y = AbstractC165627oS.A0Y(C61682qx.A00(null, num, 0, jA0G), C0RG.A0j, C22663ApP.A01(c2jgA0T, 23));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        int size = listA1H.size();
        for (int i = 0; i < size; i++) {
            boolean zA1O = AnonymousClass001.A1O(i);
            boolean zA1P = AnonymousClass001.A1P(i, AbstractC22353AkE.A05(listA1H, 1));
            if (this.A03) {
                FbUserSession fbUserSession = this.A00;
                String str = (String) listA1H.get(i);
                float f = this.A02 ? 30.0f : 32.0f;
                boolean zA1Y = AbstractC165627oS.A1Y(c2jgA0T);
                C29X c29xA0M = AbstractC165637oT.A0M(C61682qx.A00(null, C0RG.A0H, 0, AbstractC480029j.A02(c2h4A0V)), AbstractC22354AkF.A0o(0, zA1O ? AbstractC165617oR.A04() : AbstractC480029j.A02(c2h4A0V)), 0, zA1P ? AbstractC165617oR.A04() : AbstractC480029j.A02(c2h4A0V));
                Object obj = listA1H.get(i);
                if (obj != null) {
                    c29xA0M = AbstractC165637oT.A0U(c29xA0M, obj, 0);
                }
                c2h4A0V.A00(new C123705s5(fbUserSession, C61692qy.A01(AbstractC22361AkM.A0K(c29xA0M, 0), num, new C22563Ani(i, 17, this, listA1H), 2), null, null, 500L, str, f, 0.002f, zA1Y));
            } else {
                FbUserSession fbUserSession2 = this.A00;
                String strA0w = C18N.A0w(listA1H, i);
                Function2 function2 = this.A01;
                C24750yX.A0G(fbUserSession2, 1);
                C24750yX.A0G(strA0w, 2);
                C24750yX.A0G(function2, 3);
                C24297BdW c24297BdW = new C24297BdW();
                c24297BdW.A00 = fbUserSession2;
                c24297BdW.A01 = strA0w;
                c24297BdW.A02 = function2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c2h4A0V.A00(c24297BdW);
            }
        }
        return C2H5.A0a(c41681s6, c2h4A0V, c29xA0Y);
    }
}
