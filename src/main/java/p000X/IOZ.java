package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public final class IOZ extends C1H4 {
    public final C42023Ju0 A00;
    public final InterfaceC44395Kvy A01;

    public IOZ(C42023Ju0 c42023Ju0, InterfaceC44395Kvy interfaceC44395Kvy) {
        C18P.A1I(c42023Ju0, interfaceC44395Kvy);
        this.A00 = c42023Ju0;
        this.A01 = interfaceC44395Kvy;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0171  */
    /* JADX WARN: Type inference failed for: r5v12, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v13, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v16, types: [X.0kr] */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        boolean z;
        C25269BtP c25269BtP;
        C25269BtP c25269BtP2;
        IQY iqy;
        ?? A1S;
        Cloneable c38550IPr;
        C1GB c38550IPr2;
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        if (c41681s6A0N.A0M(JAC.class) == null) {
            throw AnonymousClass001.A0O();
        }
        C42023Ju0 c42023Ju0 = this.A00;
        C41778JnO c41778JnO = c42023Ju0.A05;
        EnumC40032Iyw enumC40032Iyw = c42023Ju0.A0M ? EnumC40032Iyw.A1q : EnumC40032Iyw.A12;
        Drawable drawableA00 = AbstractC41132Jch.A00(c479229a, C43754Kkc.A00(enumC40032Iyw, c479229a, 27), new Object[]{enumC40032Iyw});
        EnumC40029Iyt enumC40029Iyt = c42023Ju0.A08;
        if (enumC40029Iyt == null) {
            CharSequence charSequence = c42023Ju0.A0A;
            enumC40029Iyt = (charSequence == null || charSequence.length() == 0) ? EnumC40029Iyt.A02 : EnumC40029Iyt.A03;
        }
        long jA05 = AbstractC42038JuL.A05(c479229a, enumC40029Iyt);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(c42023Ju0.A0D ? AbstractC42038JuL.A02(c479229a, EnumC40030Iyu.A02) : 0.0d);
        boolean z2 = c42023Ju0.A0L;
        C29X c29xA0M = C29X.A02;
        C29X c29xA0i = !z2 ? AbstractC36438HSt.A0i(null, 0, jA05) : c29xA0M;
        Integer num = C0RG.A00;
        C29X c29xA0P = AbstractC165637oT.A0P(null, num, 0);
        Integer num2 = C0RG.A0C;
        C29X c29xA00 = C61672qw.A00(c29xA0P, num2, 0.0f, 1);
        Integer num3 = C0RG.A0A;
        C29X c29xA002 = C61682qx.A00(c29xA00, num3, 0, jDoubleToRawLongBits).A00(c42023Ju0.A03).A00(c29xA0i);
        EnumC40033Iyx enumC40033Iyx = c42023Ju0.A07;
        if (enumC40033Iyx != null) {
            new C480229l(AbstractC42038JuL.A03(c479229a, enumC40033Iyx, null));
            C24750yX.A0G(num, 1);
        }
        boolean z3 = c41778JnO != null && c42023Ju0.A0E;
        C28u c28u = C28u.CENTER;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        if (z3) {
            Context contextA00 = AbstractC480329m.A00(c2h4A0V);
            if (c41778JnO.A09 == num) {
                EnumC40032Iyw enumC40032Iyw2 = c41778JnO.A01;
                String strA0t = C18N.A0t(contextA00, c41778JnO.A00);
                int iA03 = AbstractC42038JuL.A03(c2h4A0V, c41778JnO.A04, null);
                EnumC40033Iyx enumC40033Iyx2 = c41778JnO.A03;
                Integer numA0B = enumC40033Iyx2 != null ? AbstractC42038JuL.A0B(c2h4A0V, enumC40033Iyx2, null) : null;
                int iA00 = (int) AbstractC42038JuL.A00(c2h4A0V, EnumC40024Iyo.A0H);
                EnumC40032Iyw enumC40032Iyw3 = c41778JnO.A02;
                EnumC40029Iyt enumC40029Iyt2 = c41778JnO.A05;
                EnumC40029Iyt enumC40029Iyt3 = enumC40029Iyt2;
                if (enumC40029Iyt2 == null) {
                    enumC40029Iyt3 = EnumC40029Iyt.A0v;
                }
                C29X c29xA0O = AbstractC165637oT.A0O(null, num, AbstractC42038JuL.A01(c2h4A0V, enumC40029Iyt3), 0);
                if (enumC40029Iyt2 == null) {
                    enumC40029Iyt2 = EnumC40029Iyt.A0v;
                }
                C29X c29xA0O2 = AbstractC165637oT.A0O(c29xA0O, num2, AbstractC42038JuL.A01(c2h4A0V, enumC40029Iyt2), 0);
                CharSequence charSequence2 = c42023Ju0.A0A;
                C29X c29xA0Y = AbstractC22362AkN.A0Y(AbstractC22362AkN.A0Q(c29xA0O2, AbstractC42038JuL.A02(c2h4A0V, EnumC40030Iyu.A19), 0), AbstractC165607oQ.A0s(num3, 0, Double.doubleToRawLongBits((charSequence2 == null || charSequence2.length() == 0) ? 0.0d : 12.0d)), 0, Double.doubleToRawLongBits((charSequence2 == null || charSequence2.length() == 0) ? 0.0d : 12.0d));
                EnumC40030Iyu enumC40030Iyu = c41778JnO.A06;
                if (enumC40030Iyu == null) {
                    enumC40030Iyu = EnumC40030Iyu.A1A;
                }
                c38550IPr2 = new IQN(AbstractC22362AkN.A0P(c29xA0Y, AbstractC42038JuL.A02(c2h4A0V, enumC40030Iyu), 0), enumC40032Iyw2, enumC40032Iyw3, numA0B, Integer.valueOf(iA03), strA0t, C43754Kkc.A00(c41778JnO, this, 25), iA00, true);
            } else {
                CharSequence charSequence3 = c41778JnO.A08;
                if (charSequence3 != null) {
                    c38550IPr2 = new C38550IPr(null, EnumC40033Iyx.A1T, charSequence3, C0RG.A01, C43754Kkc.A00(c41778JnO, this, 26));
                }
            }
            c2h4A0V.A00(c38550IPr2);
        }
        Integer num4 = C0RG.A01;
        C29X c29xA003 = C61672qw.A00(null, num4, 1.0f, 1);
        C41681s6 c41681s6 = c2h4A0V.A00;
        AbstractC22353AkE.A1J(c41681s6, AbstractC165627oS.A0V(c41681s6), c2h4A0V, c29xA003);
        boolean z4 = c42023Ju0.A0J;
        int i = z3 ? 16 : 12;
        CharSequence charSequence4 = c42023Ju0.A0A;
        if (charSequence4 != null) {
            z = AbstractC18130li.A0Q(charSequence4);
        }
        C29X c29xA0H = (z3 && (c42023Ju0.A06 instanceof C39673It1)) ? AbstractC22362AkN.A0H(null, AbstractC42038JuL.A02(c2h4A0V, EnumC40030Iyu.A1B), 0) : c29xA0M;
        if (!z2) {
            c29xA0M = AbstractC22362AkN.A0M(AbstractC22361AkM.A0L(null, 1), 20.0d, 0);
        }
        C29X c29xA004 = c29xA0H.A00(c29xA0M).A00(AbstractC22362AkN.A0I(AbstractC165637oT.A0P(null, num, 0), i, 0));
        boolean z5 = c42023Ju0.A06 instanceof C39673It1;
        EnumC49622Gn enumC49622Gn = z5 ? EnumC49622Gn.FLEX_START : EnumC49622Gn.CENTER;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        boolean z6 = c42023Ju0.A0G;
        if (!z6 || c42023Ju0.A0H) {
            c25269BtP = null;
        } else {
            long jA08 = AbstractC22358AkJ.A08();
            c25269BtP = new C25269BtP(drawableA00, ImageView.ScaleType.CENTER_CROP, AbstractC22362AkN.A0O(C61682qx.A00(C61682qx.A00(null, num, 0, jA08), num2, 0, jA08), 6.0d, 0));
        }
        c2h4A0V2.A00(c25269BtP);
        if (z5) {
            c28u = C28u.FLEX_START;
        }
        C41681s6 c41681s62 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        C29X c29xA0U = AbstractC22360AkL.A0U(C61672qw.A00(null, num4, 1.0f, 1), num2, 1);
        C41681s6 c41681s63 = c2h4A0V3.A00;
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s63);
        if (z6 && !z && c42023Ju0.A0H) {
            long jA082 = AbstractC22358AkJ.A08();
            c25269BtP2 = new C25269BtP(drawableA00, ImageView.ScaleType.CENTER_CROP, AbstractC22362AkN.A0O(C61682qx.A00(C61682qx.A00(null, num, 0, jA082), num2, 0, jA082), 6.0d, 0));
        } else {
            c25269BtP2 = null;
        }
        c2h4A0V4.A00(c25269BtP2);
        if (c42023Ju0.A0I) {
            CharSequence charSequence5 = c42023Ju0.A0B;
            iqy = new IQY(null, null, EnumC65342xb.CENTER, null, EnumC40033Iyx.A2Q, c42023Ju0.A09, c42023Ju0.A0K ? C39687ItF.A00 : new C39688ItG(AbstractC165627oS.A0H(), c42023Ju0.A00), charSequence5, null, null, null, 0, 0, false);
        } else {
            iqy = null;
        }
        c2h4A0V4.A00(iqy);
        if (z4) {
            EnumC40032Iyw enumC40032Iyw4 = EnumC40032Iyw.A2Z;
            Integer numA0B2 = AbstractC42038JuL.A0B(c2h4A0V4, EnumC40033Iyx.A3k, null);
            long jA052 = AbstractC22356AkH.A05();
            AbstractC36440HSv.A16(c2h4A0V4, AbstractC22362AkN.A0H(C61682qx.A00(C61682qx.A00(null, num, 0, jA052), num2, 0, jA052), 4.0d, 0), enumC40032Iyw4, numA0B2);
        }
        c2h4A0V3.A00(C2H5.A0W(c41681s63, c2h4A0V4, c29xA0U));
        if (!z) {
            if (charSequence4 == null) {
                charSequence4 = "";
            }
            c2h4A0V3.A00(new IQY(null, null, EnumC65342xb.TEXT_START, null, EnumC40033Iyx.A2w, EnumC40028Iys.A08, c42023Ju0.A0K ? C39687ItF.A00 : C39688ItG.A00(AbstractC165627oS.A0F()), charSequence4, null, null, null, 0, 0, false));
        }
        c2h4A0V2.A00(C2H5.A0P(c41681s62, c2h4A0V3, c28u));
        c2h4A0V.A00(C2H5.A0n(c41681s6, c2h4A0V2, c29xA004, enumC49622Gn));
        C41744Jmp c41744JmpA00 = C41744Jmp.A00("metaai_bottomsheet_header_action_button");
        List list = c42023Ju0.A0C;
        int size = list.size();
        ArrayList<C1GB> arrayListA1S = AnonymousClass177.A1S(list);
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            C41775JnL c41775JnL = (C41775JnL) obj;
            if (c41775JnL.A05 != num) {
                CharSequence charSequence6 = c41775JnL.A04;
                if (charSequence6 == null) {
                    A1S = C17700kr.A00;
                    break;
                }
                c38550IPr = new C38550IPr(new C29X(null, null).A00(C61692qy.A01(null, C0RG.A0D, "metaai_bottomsheet_header_action_button", 2)), c41775JnL.A01, charSequence6, num4, C43764Kkm.A00(c41681s6, c41744JmpA00, c41775JnL, 35));
                arrayListA1S.add(c38550IPr);
                i2 = i3;
            } else {
                EnumC40032Iyw enumC40032Iyw5 = c41775JnL.A00;
                if (enumC40032Iyw5 == null) {
                    A1S = C17700kr.A00;
                    break;
                }
                EnumC40033Iyx enumC40033Iyx3 = c41775JnL.A02;
                float fA02 = i2 == size + (-1) ? AbstractC42038JuL.A02(c2h4A0V, EnumC40030Iyu.A18) : 0.0f;
                String str = c41775JnL.A06;
                Integer numA0B3 = AbstractC42038JuL.A0B(c2h4A0V, enumC40033Iyx3, null);
                C43764Kkm c43764KkmA00 = C43764Kkm.A00(c41681s6, c41744JmpA00, c41775JnL, 34);
                long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(42.0d);
                c38550IPr = new IQN(C61692qy.A01(AbstractC22362AkN.A0U(C61682qx.A00(C61682qx.A00(null, num, 0, jDoubleToRawLongBits2), num2, 0, jDoubleToRawLongBits2), AbstractC165607oQ.A0s(C0RG.A08, 0, AbstractC165627oS.A0B()), 0, AbstractC22352AkD.A04(fA02 + 8.0f)), C0RG.A0D, "metaai_bottomsheet_header_action_button", 2), enumC40032Iyw5, null, null, numA0B3, str, c43764KkmA00, 12, true);
                arrayListA1S.add(c38550IPr);
                i2 = i3;
            }
        }
        A1S = AnonymousClass177.A1S(arrayListA1S);
        for (C1GB c1gb : arrayListA1S) {
            AbstractC138016dJ.A00(c1gb, c41744JmpA00.A00);
            A1S.add(c1gb);
        }
        Iterator it = A1S.iterator();
        while (it.hasNext()) {
            AbstractC22357AkI.A1J(c2h4A0V, it);
        }
        C1H4 c1h4 = c42023Ju0.A02;
        if (c1h4 != null) {
            c2h4A0V.A00(c1h4);
        }
        return C2H5.A0W(c41681s6A0N, c2h4A0V, c29xA002);
    }
}
