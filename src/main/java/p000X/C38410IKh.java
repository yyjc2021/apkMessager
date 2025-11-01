package p000X;

import android.content.Context;
import com.facebook.common.callercontext.CallerContext;

/* renamed from: X.IKh */
/* loaded from: classes8.dex */
public final class C38410IKh extends C1H4 {
    public C89744Gn A00;
    public boolean A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        Context contextA00 = C41681s6.A00(c41681s6A0N);
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(AbstractC41929Jru.A01(contextA00));
        int iA03 = AbstractC22353AkE.A03(AbstractC41929Jru.A01(contextA00), this.A01 ? EnumC41571rt.A0X : EnumC41571rt.A29);
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A01;
        C29X c29xA0S = AbstractC93754aD.A0S(num, 1.0f, 1);
        Integer num2 = C0RG.A0C;
        C29X c29xA0U = AbstractC22360AkL.A0U(c29xA0S, num2, 1);
        long jA0E = AbstractC165627oS.A0E();
        C29X c29xA0Q = AbstractC165637oT.A0Q(C61692qy.A01(AbstractC22360AkL.A0T(c29xA0U, 0, jA0E), num2, false, 2), C0RG.A00, iA03, 2);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        I1A i1aA00 = AbstractC40400JCr.A00(c41681s6A0L);
        i1aA00.A00 = EnumC39791Iuy.A02;
        i1aA00.A0D = true;
        i1aA00.A0F = false;
        i1aA00.A0r(new C37937I1h(EnumC39870IwF.A03, AbstractC480029j.A08(c2h4A0V, 2132022358), false));
        C41921Jrm c41921JrmA00 = C41921Jrm.A00();
        c41921JrmA00.A06(EnumC41571rt.A1X);
        C41921Jrm.A01(c41921JrmA00, i1aA00.A0G);
        i1aA00.A0p(AbstractC879047q.A00(c2h4A0V.A00.A0C));
        AbstractC42040JuP.A0C(CallerContext.A08, i1aA00, c2h4A0V);
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132022359);
        return AbstractC36439HSu.A0R(new C38567IQi(SY2.AGg, (I1L) I1I.A07(I1L.A00, AbstractC22352AkD.A0f(jA0E)), EnumC39762IuV.A02, EnumC39829Iva.A05, num, strA08, new C22611AoV(this, 1), true), c41681s6A0N, c2h4A0V, c29xA0Q);
    }
}
