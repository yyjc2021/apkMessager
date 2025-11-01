package p000X;

import android.graphics.Typeface;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;
import kotlin.jvm.functions.Function1;

/* renamed from: X.9LI, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9LI extends C1H4 {
    public FbUserSession A00;
    public C45761zk A01;
    public InterfaceC187048r6 A02;
    public C27237CrB A03;
    public boolean A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C29X c29xA01;
        long jA05;
        Integer num;
        C24750yX.A0G(c479229a, 0);
        Function1 function1A01 = AbstractC76923hg.A01(c479229a, new C22597AoG(this, 44));
        InterfaceC187048r6 interfaceC187048r6 = this.A02;
        int iBOW = interfaceC187048r6.BOW();
        String strA08 = AbstractC480029j.A08(c479229a, 2132033888);
        long jA052 = AbstractC480029j.A05(c479229a, AbstractC49822Hj.A03(C29T.A05).textSizeResId);
        Typeface typeface = Typeface.DEFAULT;
        long jA04 = AbstractC165617oR.A04();
        C41681s6 c41681s6 = c479229a.A06;
        C2IM c2imA0h = AbstractC165607oQ.A0h(c41681s6, strA08, 0);
        c2imA0h.A2z(null);
        c2imA0h.A2o(iBOW);
        AbstractC165637oT.A1D(c479229a, c2imA0h, 0, jA052);
        AbstractC165647oU.A0r(typeface, c479229a, c2imA0h, jA04);
        c2imA0h.A30(null);
        AbstractC165647oU.A18(c2imA0h, false);
        AbstractC165637oT.A1E(c479229a, c2imA0h, jA04);
        AbstractC165637oT.A1I(c2imA0h, false);
        C2IK c2ikA0i = AbstractC165607oQ.A0i(null, c2imA0h);
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A07, 0, C18O.A05(EnumC45451zD.A07));
        if (this.A04) {
            c29xA01 = C61692qy.A01(c29xA00, C0RG.A00, C28u.FLEX_END, 1);
            jA05 = AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190015);
            num = C0RG.A0B;
        } else {
            c29xA01 = C61692qy.A01(c29xA00, C0RG.A00, C28u.FLEX_START, 1);
            jA05 = AbstractC480029j.A05(c479229a, 2132344848);
            num = C0RG.A09;
        }
        C29X c29xA0Y = AbstractC165627oS.A0Y(C61682qx.A00(c29xA01, num, 0, jA05), C0RG.A0Y, function1A01);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C45761zk c45761zk = this.A01;
        C2GG c2ggA05 = C2GF.A05(c41681s62);
        AbstractC165617oR.A16(c2ggA05, EnumC34131dQ.A62, c45761zk);
        c2ggA05.A0p(16.0f);
        c2ggA05.A2P(interfaceC187048r6.BOW());
        c2ggA05.A1s(AnonymousClass277.RIGHT, 2.0f);
        c2h4A0V.A00(AbstractC165617oR.A0C(c2ggA05));
        return AbstractC165617oR.A0J(c2ikA0i, c41681s6, c2h4A0V, c29xA0Y);
    }
}
