package p000X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import com.meta.metaai.task.core.viewmodel.TaskViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IR1 extends C1H4 {
    public C29X A00;
    public IOZ A01;
    public TaskViewModel A02;
    public Function1 A03;
    public Function1 A04;
    public boolean A05;
    public boolean A06;

    private final AnonymousClass271 A05(C2H4 c2h4, Function0 function0, int i, boolean z) {
        EnumC40032Iyw enumC40032Iyw;
        double d;
        Integer numA0B;
        C29X c29xA0O;
        boolean z2 = this.A02.A04.A0F;
        if (z2) {
            enumC40032Iyw = EnumC40032Iyw.A1j;
            d = 24.0d;
        } else {
            enumC40032Iyw = EnumC40032Iyw.A0i;
            d = 36.0d;
        }
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d);
        C29Y c29y = C29X.A02;
        long jA05 = AbstractC42038JuL.A05(c2h4, EnumC40029Iyt.A1O);
        Integer num = C0RG.A0C;
        C29X c29xA0P = AbstractC22361AkM.A0P(C61682qx.A00(null, num, 0, jA05), C43982KoZ.A00(function0, 11));
        C41681s6 c41681s6 = c2h4.A00;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        String strA08 = AbstractC480029j.A08(c2h4A0V, i);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        EnumC40028Iys enumC40028Iys = EnumC40028Iys.A0a;
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A2Q;
        EnumC65342xb enumC65342xb = EnumC65342xb.TEXT_START;
        C28u c28u = C28u.CENTER;
        Integer num2 = C0RG.A00;
        c2h4A0V.A00(new IQY(truncateAt, C61692qy.A01(null, num2, c28u, 1), enumC65342xb, null, enumC40033Iyx, enumC40028Iys, C39687ItF.A00, strA08, null, null, null, 1, 0, false));
        if (!z) {
            if (z2) {
                enumC40032Iyw = EnumC40032Iyw.A1k;
                numA0B = AbstractC42038JuL.A0B(c2h4A0V, EnumC40033Iyx.A2O, null);
                long jA0E = AbstractC165627oS.A0E();
                c29xA0O = AbstractC22362AkN.A0O(C61682qx.A00(C61682qx.A00(null, num, 0, jA0E), num2, 0, jA0E), 12.0d, 0);
            }
            return C2H5.A0b(c41681s6, c2h4A0V, c29xA0P);
        }
        numA0B = AbstractC42038JuL.A0B(c2h4A0V, EnumC40033Iyx.A2O, null);
        c29xA0O = AbstractC22362AkN.A0O(C61682qx.A00(C61682qx.A00(null, num, 0, jDoubleToRawLongBits), num2, 0, jDoubleToRawLongBits), 12.0d, 0);
        AbstractC36440HSv.A16(c2h4A0V, C61692qy.A01(c29xA0O, num2, c28u, 1), enumC40032Iyw, numA0B);
        return C2H5.A0b(c41681s6, c2h4A0V, c29xA0P);
    }

    private final C29X A06(InterfaceC881248q interfaceC881248q, EnumC40033Iyx enumC40033Iyx) {
        C29Y c29y = C29X.A02;
        GradientDrawable gradientDrawableA0c = AbstractC36435HSq.A0c();
        gradientDrawableA0c.setShape(0);
        if (enumC40033Iyx != null) {
            AbstractC42038JuL.A0C(gradientDrawableA0c, interfaceC881248q, enumC40033Iyx);
        }
        gradientDrawableA0c.setCornerRadius(AbstractC22360AkL.A05(interfaceC881248q, AbstractC42038JuL.A00(interfaceC881248q, EnumC40024Iyo.A0Q)));
        C29X c29xA0T = AbstractC165637oT.A0T(null, C0RG.A00, gradientDrawableA0c);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(16.0d);
        return AbstractC22362AkN.A0I(C61672qw.A00(AbstractC22362AkN.A0X(c29xA0T, AbstractC22353AkE.A0n(0, jDoubleToRawLongBits), 0, jDoubleToRawLongBits), C0RG.A0C, 0.0f, 1), enumC40033Iyx == null ? 0.0d : 16.0d, 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0272, code lost:
    
        if (r25 != false) goto L39;
     */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        C29X c29xA0P;
        C29X c29x;
        String str;
        C1GB c1gbA16;
        boolean z;
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        Context context = c41681s6A0N.A0C;
        KPS kpsA00 = AbstractC40516JHj.A00(context);
        Integer num = C0RG.A00;
        EnumC39955Ixc enumC39955Ixc = EnumC39955Ixc.A02;
        C24750yX.A0C(context);
        enumC39955Ixc.A00(context);
        C24750yX.A0G(num, 0);
        Integer num2 = (Integer) AbstractC165627oS.A0o(kpsA00.A00).CsK(kpsA00.A01);
        C36894Hf4 c36894Hf4A00 = JGQ.A00(c479229a);
        C43763Kkl.A01(c479229a, c36894Hf4A00, this, new Object[]{C0Es.A00}, 26);
        TaskViewModel taskViewModel = this.A02;
        HT5 ht5 = (HT5) AbstractC51082Nu.A00(c479229a, taskViewModel.A08);
        C40945JZa c40945JZa = ht5.A01;
        C40982JaC c40982JaC = taskViewModel.A04;
        boolean z2 = c40982JaC.A01 == CKR.A04;
        if (C24750yX.areEqual(ht5.A04, C39684ItC.A00)) {
            C29Y c29y = C29X.A02;
            Integer num3 = C0RG.A01;
            return AbstractC165607oQ.A0Y(new C38527IOu(AbstractC22362AkN.A0M(C61672qw.A00(null, num3, 1.0f, 1), 200.0d, 0), KP8.A00, false), c41681s6A0N, AbstractC165627oS.A0V(c41681s6A0N), C61672qw.A00(null, num3, 1.0f, 1));
        }
        if (this.A06) {
            c29x = C29X.A02;
            c29xA0P = AbstractC165637oT.A0P(null, C0RG.A01, 0);
        } else {
            c29xA0P = C29X.A02;
            c29x = c29xA0P;
        }
        C29X c29xA00 = this.A00.A00(c29xA0P);
        Integer num4 = C0RG.A01;
        C29X c29xA002 = c29xA00.A00(C61692qy.A01(C61682qx.A00(C61672qw.A00(null, num4, 1.0f, 1), C0RG.A03, 0, AbstractC165627oS.A0E()), num, new C480229l(kpsA00.AGo(EnumC40033Iyx.A1i, enumC39955Ixc.A00(context))), 2));
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        IOZ ioz = this.A01;
        if (ioz != null) {
            c2h4A0V.A00(ioz);
        }
        J1F j1f = ht5.A03;
        if (j1f instanceof C39681It9) {
            C29X c29xA06 = A06(c2h4A0V, c40982JaC.A02.A03.A00);
            EnumC40029Iyt enumC40029Iyt = EnumC40029Iyt.A1N;
            C29X c29xA0M = AbstractC22362AkN.A0M(c29xA06, kpsA00.DAv(enumC40029Iyt), 0);
            C41681s6 c41681s6 = c2h4A0V.A00;
            AbstractC22358AkJ.A1E(new C38527IOu(AbstractC165637oT.A0J(null, kpsA00.DAv(enumC40029Iyt), 0), KP8.A00, false), c41681s6, AbstractC165627oS.A0V(c41681s6), c2h4A0V, c29xA0M);
        } else {
            if ((j1f instanceof C39680It8) && (c40945JZa == null || c40945JZa.A04.length() == 0)) {
                C24750yX.A0K(j1f, "null cannot be cast to non-null type com.meta.metaai.task.core.viewmodel.PromptSummarizedContentState.Created");
                str = ((C39680It8) j1f).A00;
            } else {
                str = null;
            }
            C24750yX.A0G(c36894Hf4A00, 2);
            IMX imx = new IMX();
            imx.A02 = taskViewModel;
            imx.A00 = c36894Hf4A00;
            imx.A01 = c40945JZa;
            imx.A03 = str;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V.A00(imx);
        }
        EnumC40033Iyx enumC40033Iyx = c40982JaC.A02.A03.A00;
        C29X c29xA062 = A06(c2h4A0V, enumC40033Iyx);
        INE ine = new INE();
        ine.A02 = taskViewModel;
        ine.A01 = c40945JZa;
        ine.A03 = num2;
        ine.A00 = c29xA062;
        ine.A05 = AbstractC36440HSv.A0k("HH:mm");
        ine.A04 = AbstractC36440HSv.A0k("h:mm a");
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(ine);
        boolean z3 = this.A05;
        if (!z3 && !taskViewModel.A0D() && !z2) {
            c2h4A0V.A00(new IQY(null, AbstractC22362AkN.A0Z(null, AbstractC22353AkE.A0n(0, AbstractC165627oS.A0D()), 0, AbstractC165627oS.A0B()), EnumC65342xb.TEXT_START, null, EnumC40033Iyx.A2w, EnumC40028Iys.A06, C39687ItF.A00, AbstractC480029j.A08(c2h4A0V, 2132026729), null, null, null, 0, 0, false));
        }
        C29X c29xA063 = A06(c2h4A0V, enumC40033Iyx);
        IMY imy = new IMY();
        imy.A02 = taskViewModel;
        imy.A00 = c29xA063;
        imy.A01 = c40945JZa;
        imy.A03 = num2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(imy);
        if (z3) {
            if (!z2) {
                if (C18N.A1X(AbstractC93734aB.A0o(taskViewModel.A01, 0), 72341736190516829L)) {
                    C29X c29xA064 = A06(c2h4A0V, enumC40033Iyx);
                    Integer num5 = ht5.A07;
                    C29X c29xA0J = AbstractC165637oT.A0J(c29xA064, AbstractC42038JuL.A01(c2h4A0V, EnumC40029Iyt.A1O), 0);
                    C41681s6 c41681s62 = c2h4A0V.A00;
                    C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
                    C29X c29x2 = c29x;
                    c2h4A0V.A00(AbstractC36435HSq.A16(AbstractC165617oR.A0J(new IQY(null, C61692qy.A01(null, num, C28u.CENTER, 1), EnumC65342xb.TEXT_START, null, EnumC40033Iyx.A02, EnumC40028Iys.A0a, C39687ItF.A00, AbstractC480029j.A08(c2h4A0V2, 2132026769), null, null, null, 0, 0, false), c41681s62, c2h4A0V2, c29xA0J), c29x2, new KKZ(num4, num4, num4), C43763Kkl.A00(num5, this, 27), null));
                }
                C29X c29xA065 = A06(c2h4A0V, enumC40033Iyx);
                Integer num6 = ht5.A07;
                C29X c29xA0J2 = AbstractC165637oT.A0J(c29xA065, AbstractC42038JuL.A01(c2h4A0V, EnumC40029Iyt.A1O), 0);
                C41681s6 c41681s63 = c2h4A0V.A00;
                C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
                C29X c29x3 = c29x;
                c1gbA16 = AbstractC36435HSq.A16(AbstractC165617oR.A0J(new IQY(null, C61692qy.A01(null, num, C28u.CENTER, 1), EnumC65342xb.TEXT_START, null, EnumC40033Iyx.A1I, EnumC40028Iys.A0a, C39687ItF.A00, AbstractC480029j.A08(c2h4A0V3, 2132026733), null, null, null, 0, 0, false), c41681s63, c2h4A0V3, c29xA0J2), c29x3, new KKZ(num4, num4, num4), C43763Kkl.A00(num6, this, 22), null);
            }
            c2h4A0V.A00(c1gbA16);
            return C2H5.A0F(c41681s6A0N, c2h4A0V, c29xA002);
        }
        if (taskViewModel.A0D()) {
            String strA08 = AbstractC480029j.A08(c2h4A0V, 2132026753);
            EnumC40028Iys enumC40028Iys = EnumC40028Iys.A04;
            EnumC40033Iyx enumC40033Iyx2 = EnumC40033Iyx.A2w;
            EnumC65342xb enumC65342xb = EnumC65342xb.TEXT_START;
            long jA06 = AbstractC165617oR.A06();
            long jA0D = AbstractC165627oS.A0D();
            Integer num7 = C0RG.A0G;
            C29X c29xA0X = AbstractC22362AkN.A0X(null, AbstractC165607oQ.A0s(num7, 0, jA0D), 0, jA06);
            C39687ItF c39687ItF = C39687ItF.A00;
            c2h4A0V.A00(new IQY(null, c29xA0X, enumC65342xb, null, enumC40033Iyx2, enumC40028Iys, c39687ItF, strA08, null, null, null, 0, 0, false));
            C29X c29xA066 = A06(c2h4A0V, enumC40033Iyx);
            EnumC39752IuL enumC39752IuL = c40945JZa != null ? c40945JZa.A02 : EnumC39752IuL.A02;
            C41681s6 c41681s64 = c2h4A0V.A00;
            C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s64);
            c2h4A0V4.A00(A05(c2h4A0V4, C43763Kkl.A00(enumC39752IuL, this, 23), 2132026754, C18O.A1W(enumC39752IuL, EnumC39752IuL.A03)));
            if (this.A02.A04.A02.A03.A03) {
                AbstractC22355AkG.A1K(c2h4A0V4.A00, c2h4A0V4, AbstractC165637oT.A0J(AbstractC22362AkN.A0a(null, AbstractC22358AkJ.A0n(num, AbstractC42038JuL.A03(c2h4A0V4, EnumC40033Iyx.A0y, null)), num, 0), 0.5d, 0));
            }
            c2h4A0V4.A00(A05(c2h4A0V4, C43763Kkl.A00(enumC39752IuL, this, 24), 2132026723, enumC39752IuL == EnumC39752IuL.A02));
            c2h4A0V.A00(AbstractC36435HSq.A16(C2H5.A0C(c41681s64, c2h4A0V4, c29xA066), c29x, new KKZ(num4, num4, num4), C43709Kjr.A00, null));
            c2h4A0V.A00(new IQY(null, AbstractC22362AkN.A0Z(null, AbstractC165607oQ.A0s(num7, 0, jA0D), 0, AbstractC165627oS.A0B()), enumC65342xb, null, enumC40033Iyx2, EnumC40028Iys.A06, c39687ItF, AbstractC480029j.A08(c2h4A0V, 2132026728), null, null, null, 0, 0, false));
        }
        C29X c29xA0T = AbstractC22362AkN.A0T(C61692qy.A01(null, num, C28u.STRETCH, 1), AbstractC165607oQ.A0q(num4, 1.0f, 1), 1);
        C41681s6 c41681s65 = c2h4A0V.A00;
        C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s65);
        String strA082 = AbstractC480029j.A08(c2h4A0V5, 2132026746);
        C0WC c0wc = taskViewModel.A06;
        C40945JZa c40945JZaA00 = HT5.A00(c0wc);
        if (c40945JZaA00 == null) {
            z = false;
        } else {
            J1E j1e = ((HT5) c0wc.getValue()).A02;
            C24750yX.A0K(j1e, AbstractC22351AkC.A00(662));
            z = !c40945JZaA00.equals(((C39678It6) j1e).A00.BI3());
        }
        EnumC40028Iys enumC40028Iys2 = EnumC40028Iys.A0G;
        long jA062 = AbstractC165617oR.A06();
        C29X c29x4 = new C29X(null, null);
        Integer num8 = C0RG.A0G;
        C29X c29xA003 = C61682qx.A00(null, num8, 0, jA062);
        Integer num9 = C0RG.A0A;
        C29X c29xA004 = c29x4.A00(C61682qx.A00(c29xA003, num9, 0, jA062));
        C43745KkT c43745KkTA00 = C43745KkT.A00(this, 20);
        Integer numA0n = AbstractC36436HSr.A0n();
        c2h4A0V5.A00(new C38563IQe(c29xA004, null, null, null, null, null, enumC40028Iys2, strA082, num4, num, num4, numA0n, numA0n, c43745KkTA00, z));
        c2h4A0V5.A00(new C38563IQe(new C29X(null, null).A00(C61682qx.A00(C61682qx.A00(null, num8, 0, jA062), num9, 0, AbstractC165627oS.A0B())), null, EnumC40033Iyx.A2q, EnumC40033Iyx.A2s, null, null, enumC40028Iys2, AbstractC480029j.A08(c2h4A0V5, 2132026734), num4, num, num4, numA0n, numA0n, C43745KkT.A00(this, 22), true));
        c1gbA16 = C2H5.A05(c41681s65, c2h4A0V5, c29xA0T);
        c2h4A0V.A00(c1gbA16);
        return C2H5.A0F(c41681s6A0N, c2h4A0V, c29xA002);
    }
}
