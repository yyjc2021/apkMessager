package p000X;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import kotlin.jvm.functions.Function0;

/* loaded from: classes8.dex */
public final class IMI extends C1H4 {
    public Uri A00;
    public C29X A01;
    public KKS A02;
    public Function0 A03;

    /* JADX WARN: Removed duplicated region for block: B:115:0x01c8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0177  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        C29X c29x;
        C29X c29xA01;
        C53V c53vA00;
        C29X c29x2;
        double d;
        float fA01;
        InterfaceC44222Kt4 interfaceC44222Kt4A02 = AbstractC41986JtH.A02(c479229a);
        KKS kks = this.A02;
        C40336JAf c40336JAf = (C40336JAf) AbstractC41986JtH.A04(c479229a, kks);
        AbstractC40095J0j abstractC40095J0j = c40336JAf.A04;
        String str = c40336JAf.A06;
        int i = c40336JAf.A00;
        AbstractC40094J0i abstractC40094J0i = c40336JAf.A03;
        AbstractC40096J0k abstractC40096J0k = c40336JAf.A05;
        Object objA00 = C2J4.A00(c479229a, new C22687Apn(35, abstractC40095J0j, this, null, c479229a), new Object[]{null, abstractC40095J0j});
        if (objA00 == null) {
            c29xA01 = C29X.A02;
            c29x = c29xA01;
        } else {
            c29x = C29X.A02;
            c29xA01 = C61692qy.A01(null, C0RG.A00, objA00, 2);
        }
        C29X c29xA0d = null;
        if (!C24750yX.areEqual(abstractC40094J0i, C39400IoQ.A00)) {
            if (!(abstractC40094J0i instanceof C39399IoP)) {
                throw C18N.A16();
            }
            C39399IoP c39399IoP = (C39399IoP) abstractC40094J0i;
            int i2 = c39399IoP.A01;
            Integer numValueOf = Integer.valueOf(i2);
            long jA04 = AbstractC22352AkD.A04(c39399IoP.A00);
            if (C24750yX.areEqual(abstractC40095J0j, C39402IoS.A00)) {
                fA01 = AbstractC36435HSq.A01(i);
            } else if (abstractC40095J0j instanceof C39401IoR) {
                fA01 = ((C39401IoR) abstractC40095J0j).A00;
            } else {
                if (!C24750yX.areEqual(abstractC40095J0j, C39403IoT.A00)) {
                    throw C18N.A16();
                }
                d = 0.0d;
                long jDoubleToRawLongBits = Double.doubleToRawLongBits(d);
                C1287564u c1287564uA0K = AbstractC22356AkH.A0K(c479229a.A06, 0);
                AnonymousClass277 anonymousClass277 = AnonymousClass277.ALL;
                AbstractC22355AkG.A1B(c1287564uA0K, AbstractC22359AkK.A0o(c1287564uA0K, c479229a, anonymousClass277, numValueOf, i2), anonymousClass277, jA04);
                c1287564uA0K.A04(AbstractC165617oR.A02(c479229a, jDoubleToRawLongBits));
                c29xA0d = AbstractC165607oQ.A0d(C61692qy.A01(null, C0RG.A01, c1287564uA0K.A01(), 1), AbstractC165607oQ.A0s(C0RG.A08, 0, 9221401712017801217L));
            }
            d = fA01;
            long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(d);
            C1287564u c1287564uA0K2 = AbstractC22356AkH.A0K(c479229a.A06, 0);
            AnonymousClass277 anonymousClass2772 = AnonymousClass277.ALL;
            AbstractC22355AkG.A1B(c1287564uA0K2, AbstractC22359AkK.A0o(c1287564uA0K2, c479229a, anonymousClass2772, numValueOf, i2), anonymousClass2772, jA04);
            c1287564uA0K2.A04(AbstractC165617oR.A02(c479229a, jDoubleToRawLongBits2));
            c29xA0d = AbstractC165607oQ.A0d(C61692qy.A01(null, C0RG.A01, c1287564uA0K2.A01(), 1), AbstractC165607oQ.A0s(C0RG.A08, 0, 9221401712017801217L));
        }
        C29X c29xA00 = c29xA01.A00(c29xA0d);
        long jA05 = AbstractC22352AkD.A05(i);
        Integer num = C0RG.A00;
        C29X c29xA002 = C61682qx.A00(null, num, 0, jA05);
        Integer num2 = C0RG.A0C;
        C29X c29xA003 = c29xA00.A00(C61682qx.A00(c29xA002, num2, 0, jA05));
        Drawable drawableA01 = AbstractC41132Jch.A01(c479229a, C43748KkW.A00(c40336JAf, 0), new Object[]{kks, interfaceC44222Kt4A02});
        C24750yX.A0G(abstractC40095J0j, 1);
        if (abstractC40095J0j instanceof C39402IoS) {
            c53vA00 = C53V.A06;
        } else if (abstractC40095J0j instanceof C39401IoR) {
            c53vA00 = C53U.A00(AbstractC165637oT.A05(c479229a, ((C39401IoR) abstractC40095J0j).A00));
        } else {
            if (!(abstractC40095J0j instanceof C39403IoT)) {
                throw C18N.A16();
            }
            c53vA00 = null;
        }
        boolean z = abstractC40096J0k instanceof C39404IoU;
        Function0 function0 = this.A03;
        C29X c29x3 = function0 == null ? this.A01 : c29x;
        if (!z) {
            c29xA003 = c29xA003.A00(c29x3);
        }
        C1GB c38594IRl = new C38594IRl(null, null, drawableA01, ImageView.ScaleType.CENTER_CROP, null, c53vA00, C5LL.A01(this.A00, null), null, c29xA003, str, 0, false, true);
        boolean z2 = abstractC40094J0i instanceof C39399IoP;
        if (function0 == null || !z2) {
            if (function0 == null) {
                c29x2 = this.A01;
            }
            C18O.A1M(abstractC40096J0k, 2, c29x2);
            if (!abstractC40096J0k.equals(C39405IoV.A00)) {
                if (!z) {
                    throw C18N.A16();
                }
                C39404IoU c39404IoU = (C39404IoU) abstractC40096J0k;
                long jA07 = AbstractC165617oR.A07(AbstractC165617oR.A02(c479229a, jA05) + (c39404IoU.A00 * 2));
                C61682qx c61682qxA0s = AbstractC165607oQ.A0s(num, 0, jA07);
                if (c29x2 == c29x) {
                    c29x2 = null;
                }
                C29X c29xA0U = AbstractC22360AkL.A0U(C61692qy.A01(C61682qx.A00(AbstractC165607oQ.A0d(c29x2, c61682qxA0s), num2, 0, jA07), num, c39404IoU.A01, 2), num2, 1);
                C41681s6 c41681s6 = c479229a.A06;
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
                C29X c29xA0L = AbstractC22361AkM.A0L(null, 1);
                C2GO c2goA0e = AbstractC165607oQ.A0e(c38594IRl, c2h4A0V.A00);
                AbstractC49322Fi.A00(c2goA0e, c29xA0L);
                c2h4A0V.A00(c2goA0e.A2N());
                c38594IRl = C2H5.A0c(c41681s6, c2h4A0V, c29xA0U);
            }
            if (function0 == null) {
                return AbstractC36435HSq.A16(c38594IRl, this.A01, c40336JAf.A02, function0, null);
            }
            return c38594IRl;
        }
        C41681s6 c41681s62 = c479229a.A06;
        c38594IRl = C2H5.A0T(c41681s62, AbstractC22360AkL.A0O(c38594IRl, c41681s62));
        c29x2 = c29x;
        C18O.A1M(abstractC40096J0k, 2, c29x2);
        if (!abstractC40096J0k.equals(C39405IoV.A00)) {
        }
        if (function0 == null) {
        }
    }
}
