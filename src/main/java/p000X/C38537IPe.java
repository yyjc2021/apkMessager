package p000X;

import android.content.Context;
import android.text.TextUtils;
import android.view.animation.Interpolator;
import com.facebook.fds.text.FDSText;

/* renamed from: X.IPe, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38537IPe extends C1H4 {
    public final InterfaceC44090Kqv A00;
    public final J69 A01;
    public final EnumC39951IxY A02;
    public final I1L A03;
    public final JWS A04;
    public final String A05;

    public C38537IPe(InterfaceC44090Kqv interfaceC44090Kqv, J69 j69, EnumC39951IxY enumC39951IxY, I1L i1l, JWS jws, String str) {
        C18Q.A0W(enumC39951IxY, j69, str);
        this.A02 = enumC39951IxY;
        this.A01 = j69;
        this.A05 = str;
        this.A04 = jws;
        this.A00 = interfaceC44090Kqv;
        this.A03 = i1l;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        AnonymousClass271 anonymousClass271A0Y;
        C1GB irb;
        int i = 0;
        C24750yX.A0G(c479229a, 0);
        InterfaceC44090Kqv interfaceC44090Kqv = this.A00;
        boolean z = interfaceC44090Kqv instanceof IFZ;
        int i2 = 1;
        boolean z2 = z;
        C2JG c2jgA00 = C2JB.A00(c479229a, new AXI(false, 0));
        C2JI.A00(c479229a, new C22431AlV(2, c2jgA00, this, z2), AbstractC36436HSr.A1b(false, z2));
        Integer num = C0RG.A0j;
        int iA00 = JCN.A00(num);
        EnumC39907Iwq enumC39907Iwq = EnumC39907Iwq.A0A;
        Interpolator interpolator = enumC39907Iwq.value;
        EnumC51922Rv enumC51922Rv = AbstractC51872Rq.A04;
        C2S0 c2s0 = new C2S0(interpolator, iA00);
        C2S0 c2s02 = new C2S0(enumC39907Iwq.value, JCN.A00(num));
        Integer num2 = C0RG.A0u;
        C2S0 c2s03 = new C2S0(EnumC39907Iwq.A0B.value, JCN.A00(num2));
        EnumC51922Rv enumC51922Rv2 = AbstractC51872Rq.A04;
        C51932Rw c51932RwA00 = AbstractC51872Rq.A00(enumC51922Rv2, "width-transition");
        AnonymousClass488 anonymousClass488 = C2IU.A06;
        c51932RwA00.A03(anonymousClass488);
        c51932RwA00.A02 = c2s0;
        C51932Rw c51932RwA002 = AbstractC51872Rq.A00(enumC51922Rv2, "left-addon-transition");
        c51932RwA002.A03(C2IU.A07);
        c51932RwA002.A02 = c2s0;
        C51932Rw c51932RwA003 = AbstractC51872Rq.A00(enumC51922Rv2, "label-alpha-transition");
        AbstractC22352AkD.A1L(c51932RwA003);
        c51932RwA003.A01(0.0f);
        c51932RwA003.A02 = c2s02;
        c51932RwA003.A02(0.0f);
        c51932RwA003.A02 = c2s03;
        c51932RwA003.A03(anonymousClass488);
        c51932RwA003.A01(0.0f);
        c51932RwA003.A02 = c2s02;
        c51932RwA003.A02(0.0f);
        c51932RwA003.A02 = c2s03;
        boolean z3 = false != AbstractC165627oS.A1Y(c2jgA00);
        TextUtils.TruncateAt truncateAt = null;
        if (!z3) {
            c51932RwA00 = null;
        }
        C2S1.A00(c479229a, c51932RwA00);
        if (!z3) {
            c51932RwA002 = null;
        }
        C2S1.A00(c479229a, c51932RwA002);
        if (!z3) {
            c51932RwA003 = null;
        }
        C2S1.A00(c479229a, c51932RwA003);
        J69 j69 = this.A01;
        float f = j69.A03;
        float fA00 = AbstractC36436HSr.A00(44.0f, f);
        C29X c29x = C29X.A02;
        I1L i1l = this.A03;
        C29X c29xA00 = c29x.A00(i1l != null ? i1l.A01 : null);
        C41681s6 c41681s6 = c479229a.A06;
        Context contextA00 = C41681s6.A00(c41681s6);
        C62O c62oA0T = AbstractC22353AkE.A0T();
        EnumC39951IxY enumC39951IxY = this.A02;
        EnumC41571rt enumC41571rt = enumC39951IxY.backgroundColor;
        C41611rx c41611rx = C41601rw.A02;
        if (enumC41571rt == null) {
            throw AnonymousClass001.A0O();
        }
        AbstractC36436HSr.A0x(contextA00, c62oA0T, enumC41571rt, c41611rx);
        c62oA0T.setCornerRadius(AbstractC36435HSq.A02(contextA00, 99.0f));
        if (enumC39951IxY.strokeColor != null) {
            int iA01 = c41681s6.A0E.A01(1.0f);
            EnumC41571rt enumC41571rt2 = enumC39951IxY.strokeColor;
            if (enumC41571rt2 == null) {
                throw AnonymousClass001.A0O();
            }
            c62oA0T.setStroke(iA01, c41611rx.A03(contextA00, enumC41571rt2));
        }
        Integer num3 = C0RG.A00;
        C61692qy c61692qyA0t = AbstractC165607oQ.A0t(num3, c62oA0T, 2);
        if (c29xA00 == c29x) {
            c29xA00 = null;
        }
        C29X c29xA002 = C80U.A00(AbstractC165637oT.A0O(C61692qy.A01(AbstractC165607oQ.A0d(c29xA00, c61692qyA0t), num3, C28u.FLEX_START, 1), num2, f, 0), C0RG.A15, AbstractC22352AkD.A04(fA00));
        EnumC51922Rv enumC51922Rv3 = EnumC51922Rv.LOCAL;
        C29X c29xA0X = AbstractC165627oS.A0X(c41681s6, c29xA002, enumC51922Rv3, "width-transition");
        boolean z4 = interfaceC44090Kqv instanceof C38290IFa;
        long jA04 = !z4 ? AbstractC22352AkD.A04(j69.A02) : AbstractC22352AkD.A04(j69.A01);
        long jA042 = AbstractC22352AkD.A04(j69.A02);
        C29X c29xA003 = C61682qx.A00(c29xA0X, C0RG.A1G, 0, jA04);
        Integer num4 = C0RG.A02;
        C29X c29xA004 = C61682qx.A00(c29xA003, num4, 0, jA042);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (interfaceC44090Kqv != null) {
            if (z) {
                irb = new IRE(((IFZ) interfaceC44090Kqv).A00, j69.A04, j69.A05, enumC39951IxY.addOnIconColor, (HTO) I1I.A04(HTO.A00, c2h4A0V.A00, enumC51922Rv3, "left-addon-transition"));
            } else if (z4) {
                C38290IFa c38290IFa = (C38290IFa) interfaceC44090Kqv;
                irb = new IRB(null, c38290IFa.A00, EnumC41571rt.A29, (I1L) I1I.A04(I1L.A00, c2h4A0V.A00, enumC51922Rv3, "left-addon-transition"), j69.A07, c38290IFa.A01, c38290IFa.A02, null, c38290IFa.A04, c38290IFa.A03, null, c38290IFa.A05);
            } else {
                irb = null;
            }
            C29X c29xA005 = C61672qw.A00(AbstractC165637oT.A0O(null, num4, j69.A00, 0), C0RG.A0C, 0.0f, 1);
            C41681s6 c41681s62 = c2h4A0V.A00;
            anonymousClass271A0Y = C2H5.A0Y(c41681s62, AbstractC22360AkL.A0O(irb, c41681s62), c29xA005);
        } else {
            anonymousClass271A0Y = null;
        }
        c2h4A0V.A00(anonymousClass271A0Y);
        return AbstractC41013Jak.A01(AbstractC41981JtC.A02(new C41605JkL(enumC39951IxY.overlayType, num3, null), this.A04, new K7J(Double.doubleToRawLongBits(99.0d)), new C41590Jk6(EnumC39763IuW.A04, K7M.A00), AbstractC22354AkF.A0b(new FDSText(enumC39951IxY.textColor, (HTO) I1I.A04(HTO.A00, c2h4A0V.A00, enumC51922Rv3, "label-alpha-transition"), j69.A06, null, new IF1(truncateAt, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, i, i2, 524223, 0 == true ? 1 : 0, 0 == true ? 1 : 0), this.A05), c41681s6, c2h4A0V, c29xA004), c479229a, "android.widget.Button", null, false), c41681s6, "FDSActionChip");
    }
}
