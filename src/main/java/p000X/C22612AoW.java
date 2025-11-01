package p000X;

import com.facebook.orca.R$dimen.C01882;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.AoW */
/* loaded from: classes6.dex */
public final class C22612AoW extends C1H4 {
    public final int A00;
    public final int A01;

    @NeverInline
    public C22612AoW(int i, int i2) {
        this.A00 = i;
        this.A01 = i2;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        Object objA0k = AbstractC22357AkI.A0k(c479229a, this, AnonymousClass001.A1Z(this.A00), 19);
        C29Y c29y = C29X.A02;
        long jA05 = AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190014);
        Integer num = C0RG.A0C;
        C29X c29xA00 = C61682qx.A00(null, num, 0, jA05);
        Integer num2 = C0RG.A00;
        C29X c29xA01 = C61692qy.A01(AbstractC165637oT.A0P(c29xA00, num2, 0), num2, AbstractC165607oQ.A0f(this.A01), 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        return AbstractC22354AkF.A0b(C2H5.A0q(c2h4A0V.A00, AbstractC165637oT.A0N(AbstractC22361AkM.A0N(null, c2h4A0V, num2, C01882._name_removed__res_0x7f190015, 0), AbstractC165607oQ.A0s(num, 0, AbstractC480029j.A02(c2h4A0V)), num2, objA0k, 2)), c41681s6, c2h4A0V, c29xA01);
    }
}
