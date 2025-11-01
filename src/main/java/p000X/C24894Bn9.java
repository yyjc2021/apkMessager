package p000X;

import android.graphics.Typeface;
import android.text.format.DateUtils;
import com.facebook.orca.R$dimen.C01882;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bn9, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24894Bn9 extends C1H4 {
    public long A00;
    public C29X A01;

    public C24894Bn9(C29X c29x, long j) {
        this.A00 = j;
        this.A01 = c29x;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        String elapsedTime = DateUtils.formatElapsedTime(TimeUnit.MILLISECONDS.toSeconds(this.A00));
        Object objA00 = C2J4.A00(c479229a, new C22462Am2(this, 2), new Object[0]);
        C03R[] c03rArrA1Q = AbstractC165647oU.A1Q();
        C29Y c29y = C29X.A02;
        long jA05 = AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190008);
        C29X c29xA0K = AbstractC165637oT.A0K(AbstractC22362AkN.A0W(null, AbstractC165607oQ.A0s(C0RG.A1G, 0, AbstractC480029j.A03(c479229a)), 0, jA05), AbstractC165607oQ.A0s(C0RG.A02, 0, AbstractC480029j.A03(c479229a)), 0, AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190008));
        C28u c28u = C28u.CENTER;
        Integer num = C0RG.A00;
        C29X c29xA00 = AbstractC165637oT.A0N(c29xA0K, AbstractC165607oQ.A0t(num, c28u, 1), num, objA00, 2).A00(this.A01);
        long jA052 = AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f19001d);
        Typeface typeface = Typeface.DEFAULT;
        long jA04 = AbstractC165617oR.A04();
        C2IM c2imA0h = AbstractC165607oQ.A0h(c479229a.A06, elapsedTime, 0);
        c2imA0h.A2z(null);
        c2imA0h.A2o(-1);
        AbstractC165637oT.A1D(c479229a, c2imA0h, 0, jA052);
        AbstractC165647oU.A0r(typeface, c479229a, c2imA0h, jA04);
        c2imA0h.A30(null);
        AbstractC165647oU.A18(c2imA0h, false);
        AbstractC165647oU.A17(c2imA0h, AbstractC165627oS.A07(c479229a, c2imA0h, jA04), true, false);
        return AbstractC22352AkD.A0V(AbstractC165627oS.A0Z(c29xA00, c2imA0h), c03rArrA1Q, null);
    }
}
