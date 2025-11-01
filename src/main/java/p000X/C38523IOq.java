package p000X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.meta.metaai.imagine.canvas.viewmodel.CanvasCreationViewModel;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import java.util.ArrayList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.IOq */
/* loaded from: classes8.dex */
public final class C38523IOq extends C1H4 {
    public C29X A00;
    public CanvasCreationViewModel A01;
    public boolean A02;

    public static final String A05(String str, String str2) {
        if (!AbstractC18130li.A0V(str, "{subject}", false)) {
            return AbstractC18140lj.A0Z(str2, str, "");
        }
        List listA0w = C18O.A0w(str, "{subject}", 0);
        String str3 = (String) listA0w.get(0);
        return AbstractC18140lj.A0Z(AbstractC18140lj.A0Z(str2, str3, ""), C18N.A0w(listA0w, 1), "");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:72:0x02f5  */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r5v18, types: [X.1H4, X.IQc] */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        C1GB c1gbA0b;
        C24750yX.A0G(c479229a, 0);
        CanvasCreationViewModel canvasCreationViewModel = this.A01;
        C40963JZs c40963JZs = (C40963JZs) AbstractC51082Nu.A00(c479229a, canvasCreationViewModel.A0L);
        C36894Hf4 c36894Hf4A00 = JGQ.A00(c479229a);
        C2JG c2jgA00 = C2JB.A00(c479229a, C43585Khq.A00);
        C2JG c2jgA002 = C2JB.A00(c479229a, C43586Khr.A00);
        String str = (String) C2J4.A00(c479229a, C43750KkY.A00(c479229a, 23), new Object[0]);
        String str2 = c40963JZs.A03;
        JZ2 jz2 = c40963JZs.A00;
        List list = jz2 != null ? jz2.A01 : null;
        C2JG c2jgA003 = C2JB.A00(c479229a, C43584Khp.A00);
        boolean z = c40963JZs.A07;
        Boolean boolValueOf = Boolean.valueOf(z);
        Boolean boolValueOf2 = Boolean.valueOf(c40963JZs.A09);
        Boolean boolValueOf3 = Boolean.valueOf(c40963JZs.A0B);
        C2J4.A00(c479229a, C43764Kkm.A00(c2jgA003, list, c40963JZs, 0), new Object[]{list, boolValueOf, boolValueOf2, boolValueOf3});
        AbstractC51102Nw.A00(c479229a, new C43331KdY(c40963JZs, c36894Hf4A00, null, 24), new Object[]{boolValueOf3});
        C2S1.A01(c479229a, C43905KnF.A00, new Object[]{c40963JZs});
        C2S1.A01(c479229a, C43906KnG.A00, new Object[]{c40963JZs});
        Object objA00 = c2jgA00.A00();
        List list2 = c40963JZs.A06;
        Object objA002 = C2J4.A00(c479229a, C43751KkZ.A00(c2jgA00, c40963JZs, 46), new Object[]{objA00, list2});
        List list3 = (List) C2J4.A00(c479229a, C43764Kkm.A00(c2jgA00, objA002, c2jgA002, 2), new Object[]{objA002, c2jgA00.A00(), c2jgA002.A00()});
        EnumC39811IvI enumC39811IvI = (EnumC39811IvI) C2J4.A00(c479229a, C43750KkY.A00(objA002, 22), new Object[]{objA002});
        List list4 = (List) C2J4.A00(c479229a, new C22534AnD(40, objA002, c2jgA00, c40963JZs, this, c479229a), new Object[]{c2jgA00.A00(), list2});
        C2JI.A00(c479229a, C43751KkZ.A00(c479229a, c40963JZs, 44), new Object[]{boolValueOf2});
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.FLEX_END;
        C29X c29x = this.A00;
        C43992Kon c43992KonA01 = C43992Kon.A01(this, 5);
        Integer num = C0RG.A00;
        C50192Ix c50192Ix = new C50192Ix(num, c43992KonA01);
        C29Y c29y = C29X.A02;
        if (c29x == c29y) {
            c29x = null;
        }
        C29X c29xA0d = AbstractC165607oQ.A0d(c29x, c50192Ix);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (c40963JZs.A0A) {
            C29X c29xA0Q = AbstractC165647oU.A0Q(null, C0RG.A01, num, 100.0f, 0);
            C41681s6 c41681s62 = c2h4A0V.A00;
            C29X c29xA0X = AbstractC165627oS.A0X(c41681s62, c29xA0Q, EnumC51922Rv.GLOBAL, "keyboard_up_visibility");
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            EnumC40032Iyw enumC40032Iyw = EnumC40032Iyw.A1N;
            C24750yX.A0I(c2h4A0V2, enumC40032Iyw);
            Drawable drawableA09 = AbstractC42038JuL.A09(c2h4A0V2, enumC40032Iyw, null, null);
            C24750yX.A0G(drawableA09, 0);
            c2h4A0V.A00(AbstractC36439HSu.A0R(new C38594IRl(null, null, null, ImageView.ScaleType.CENTER_CROP, null, null, new C5M2(drawableA09), null, AbstractC165647oU.A0P(null, num, 0, Double.doubleToRawLongBits(112.0d)), "CanvasLandingPageNullStateDonut", 0, false, true), c41681s62, c2h4A0V2, c29xA0X));
        } else {
            C29X c29xA00 = C61672qw.A00(null, num, 100.0f, 0);
            Integer num2 = C0RG.A01;
            C29X c29xA002 = C61672qw.A00(c29xA00, num2, 1.0f, 1);
            C41681s6 c41681s63 = c2h4A0V.A00;
            C29X c29xA0X2 = AbstractC165627oS.A0X(c41681s63, c29xA002, EnumC51922Rv.GLOBAL, "keyboard_down_visibility");
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
            C29X c29xA003 = C61672qw.A00(null, num2, 1.0f, 1);
            C41681s6 c41681s64 = c2h4A0V3.A00;
            C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s64);
            if (z) {
                if (list == null) {
                    c1gbA0b = new IOX(c29y, C43750KkY.A00(this, 20));
                } else {
                    ImageAspectRatio imageAspectRatio = c40963JZs.A02;
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    for (Object obj : list) {
                        C41906JrU c41906JrU = (C41906JrU) obj;
                        if (c41906JrU.A02 != num || !c41906JrU.A03) {
                            arrayListA0t.add(obj);
                        }
                    }
                    ArrayList arrayListA1S = AnonymousClass177.A1S(arrayListA0t);
                    int i = 0;
                    for (Object obj2 : arrayListA0t) {
                        int i2 = i + 1;
                        if (i < 0) {
                            AbstractC16250gj.A1L();
                            throw C0RU.createAndThrow();
                        }
                        C41906JrU c41906JrU2 = (C41906JrU) obj2;
                        C24750yX.A0G(c41906JrU2, 2);
                        J9S j9s = new J9S();
                        j9s.A00 = i;
                        j9s.A01 = c41906JrU2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA1S.add(j9s);
                        i = i2;
                    }
                    boolean z2 = this.A02;
                    C43345Kdp c43345KdpA1L = AbstractC36435HSq.A1L(canvasCreationViewModel, 24);
                    boolean z3 = canvasCreationViewModel.A0N;
                    C43992Kon c43992KonA012 = C43992Kon.A01(this, 9);
                    C43987Koe c43987KoeA00 = C43987Koe.A00(list, this, 3);
                    C43992Kon c43992KonA013 = C43992Kon.A01(this, 10);
                    C43992Kon c43992KonA014 = C43992Kon.A01(this, 11);
                    C43992Kon c43992KonA015 = C43992Kon.A01(this, 6);
                    C43992Kon c43992KonA016 = C43992Kon.A01(this, 7);
                    C43992Kon c43992KonA017 = C43992Kon.A01(this, 8);
                    AbstractC22357AkI.A1Q(imageAspectRatio, 1, c29y);
                    ?? c38561IQc = new C38561IQc();
                    c38561IQc.A01 = imageAspectRatio;
                    c38561IQc.A02 = arrayListA1S;
                    c38561IQc.A07 = c43992KonA012;
                    c38561IQc.A05 = c43987KoeA00;
                    c38561IQc.A0B = z2;
                    c38561IQc.A04 = c43992KonA013;
                    c38561IQc.A09 = c43992KonA014;
                    c38561IQc.A08 = c43992KonA015;
                    c38561IQc.A0A = c43992KonA016;
                    c38561IQc.A06 = c43992KonA017;
                    c38561IQc.A03 = c43345KdpA1L;
                    c38561IQc.A0C = z3;
                    c38561IQc.A00 = c29y;
                    c38561IQc.A0D = true;
                    c38561IQc.A0E = true;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c1gbA0b = c38561IQc;
                }
                AbstractC22358AkJ.A1C(c1gbA0b, c41681s64, c2h4A0V4, c2h4A0V3, c29xA003);
                E4C e4c = new E4C(7, c2jgA002, this, c2jgA003, str2, objA002);
                C36627Hac c36627Hac = new C36627Hac(26, objA002, this);
                C43751KkZ c43751KkZA00 = C43751KkZ.A00(objA002, this, 45);
                C29X c29xA004 = C61672qw.A00(null, num, 100.0f, 0);
                long jDoubleToRawLongBits = Double.doubleToRawLongBits(160.0d);
                C29X c29xA0K = AbstractC22362AkN.A0K(AbstractC165637oT.A0R(C61682qx.A00(AbstractC36438HSt.A0i(c29xA004, 0, jDoubleToRawLongBits), C0RG.A0u, 0, jDoubleToRawLongBits), C0RG.A0N, 2, false), 8.0d, 0);
                C24750yX.A0G(list4, 1);
                C24750yX.A0G(enumC39811IvI, 2);
                C24750yX.A0G(list3, 3);
                INP inp = new INP();
                inp.A03 = list4;
                inp.A01 = enumC39811IvI;
                inp.A02 = list3;
                inp.A05 = e4c;
                inp.A06 = c36627Hac;
                inp.A04 = c43751KkZA00;
                inp.A00 = c29xA0K;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c2h4A0V3.A00(inp);
                c2h4A0V.A00(C2H5.A08(c41681s63, c2h4A0V3, c29xA0X2));
            } else {
                if (list == null) {
                    C29X c29xA0P = AbstractC22362AkN.A0P(AbstractC165637oT.A0R(C61672qw.A00(C61672qw.A00(null, num, 80.0f, 0), C0RG.A0Y, c40963JZs.A02.value, 1), C0RG.A0N, 2, true), 16.0d, 0);
                    C41681s6 c41681s65 = c2h4A0V4.A00;
                    c1gbA0b = AbstractC22354AkF.A0b(new C38589IRf(new C41760Jn5(C0C4.A04(C82V.A00(JJS.A00).A02), AbstractC165647oU.A0Q(null, num, num2, 100.0f, 0), null, num, 270, null)), c41681s65, AbstractC165627oS.A0V(c41681s65), c29xA0P);
                }
                AbstractC22358AkJ.A1C(c1gbA0b, c41681s64, c2h4A0V4, c2h4A0V3, c29xA003);
                E4C e4c2 = new E4C(7, c2jgA002, this, c2jgA003, str2, objA002);
                C36627Hac c36627Hac2 = new C36627Hac(26, objA002, this);
                C43751KkZ c43751KkZA002 = C43751KkZ.A00(objA002, this, 45);
                C29X c29xA0042 = C61672qw.A00(null, num, 100.0f, 0);
                long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(160.0d);
                C29X c29xA0K2 = AbstractC22362AkN.A0K(AbstractC165637oT.A0R(C61682qx.A00(AbstractC36438HSt.A0i(c29xA0042, 0, jDoubleToRawLongBits2), C0RG.A0u, 0, jDoubleToRawLongBits2), C0RG.A0N, 2, false), 8.0d, 0);
                C24750yX.A0G(list4, 1);
                C24750yX.A0G(enumC39811IvI, 2);
                C24750yX.A0G(list3, 3);
                INP inp2 = new INP();
                inp2.A03 = list4;
                inp2.A01 = enumC39811IvI;
                inp2.A02 = list3;
                inp2.A05 = e4c2;
                inp2.A06 = c36627Hac2;
                inp2.A04 = c43751KkZA002;
                inp2.A00 = c29xA0K2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c2h4A0V3.A00(inp2);
                c2h4A0V.A00(C2H5.A08(c41681s63, c2h4A0V3, c29xA0X2));
            }
        }
        if (AbstractC165627oS.A1Y(c2jgA003)) {
            str2 = str;
        }
        return AbstractC22354AkF.A0Z(new IQU(AbstractC165637oT.A0Q(C61672qw.A00(null, num, 100.0f, 0), num, AbstractC42038JuL.A03(c2h4A0V, EnumC40033Iyx.A1i, null), 2), c36894Hf4A00, EnumC40024Iyo.A06, str2, c40963JZs.A05, C43764Kkm.A00(c36894Hf4A00, c2jgA002, this, 1), C43750KkY.A00(this, 21), null, AbstractC36435HSq.A1L(canvasCreationViewModel, 25), AbstractC165617oR.A04(), !AbstractC165627oS.A1Y(c2jgA003), false), c41681s6, c2h4A0V, c29xA0d, enumC49622Gn);
    }
}
