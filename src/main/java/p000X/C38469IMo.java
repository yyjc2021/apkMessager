package p000X;

import android.view.animation.LinearInterpolator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.IMo */
/* loaded from: classes8.dex */
public final class C38469IMo extends C1H4 {
    public C29X A00;
    public C36894Hf4 A01;
    public C41995JtQ A02;
    public Function1 A03;
    public boolean A04;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0155  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        C26T c26tA0F;
        C26T c26t;
        C24750yX.A0G(c479229a, 0);
        C41995JtQ c41995JtQ = this.A02;
        List list = c41995JtQ.A08;
        C2JI.A00(c479229a, C43758Kkg.A01(this, 41), AnonymousClass001.A1Z(list.size()));
        C51932Rw c51932RwA0P = AbstractC22359AkK.A0P("suggestions-appear-disappear-transition");
        c51932RwA0P.A01(0.0f);
        AbstractC22358AkJ.A14(new LinearInterpolator(), c479229a, c51932RwA0P, 250);
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC22355AkG.A0f(num, 0));
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(162.0d);
        Integer num2 = C0RG.A0C;
        C29X c29xA0g = AbstractC22362AkN.A0g(C61682qx.A00(C61682qx.A00(c29xA0d, num2, 0, jDoubleToRawLongBits), C0RG.A0u, 0, jDoubleToRawLongBits), C0RG.A0N, false);
        long jA0B = AbstractC165627oS.A0B();
        Integer num3 = C0RG.A0A;
        C29X c29xA00 = C61682qx.A00(c29xA0g, num3, 0, jA0B);
        C29X c29x = this.A00;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C36627Hac c36627Hac = new C36627Hac(32, c2h4A0V, this);
        Function1 function1 = this.A03;
        boolean z = this.A04;
        Integer num4 = C0RG.A01;
        C29X c29xA0O = AbstractC22361AkM.A0O(null, num4, 1);
        C24750yX.A0G(function1, 3);
        IPX ipx = new IPX();
        ipx.A01 = c41995JtQ;
        ipx.A03 = c36627Hac;
        ipx.A02 = function1;
        ipx.A04 = z;
        ipx.A00 = c29xA0O;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(ipx);
        boolean zA0E = AbstractC42038JuL.A0E(c2h4A0V, EnumC40025Iyp.A0d);
        String str = c41995JtQ.A07;
        EnumC39904Iwn enumC39904Iwn = c41995JtQ.A05;
        if (z) {
            if (zA0E) {
                if (c41995JtQ.A0I) {
                    C43990Kol c43990KolA01 = C43990Kol.A01(this, 35);
                    C29X c29xA002 = C61682qx.A00(AbstractC22361AkM.A0M(AbstractC165637oT.A0P(null, num, 0), AbstractC165607oQ.A0s(num2, 0, Double.doubleToRawLongBits(42.0d)), num2, 0.0f, 1), num3, 0, jA0B);
                    C38444ILp c38444ILp = new C38444ILp();
                    c38444ILp.A02 = c43990KolA01;
                    c38444ILp.A01 = function1;
                    c38444ILp.A00 = c29xA002;
                    c26t = c38444ILp;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c26tA0F = c26t;
                c2h4A0V.A00(c26tA0F);
            }
        } else if (c41995JtQ.A06 == num4) {
            IOM iom = new IOM();
            iom.A00 = c29xA00;
            c26t = iom;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c26tA0F = c26t;
            c2h4A0V.A00(c26tA0F);
        } else {
            if (enumC39904Iwn == null || list.isEmpty()) {
                C41681s6 c41681s62 = c2h4A0V.A00;
                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
                new C479929i();
                c26tA0F = C2H5.A0F(c41681s62, c2h4A0V2, c29xA00);
            } else {
                List list2 = (List) c41995JtQ.A09.get(enumC39904Iwn);
                if (c41995JtQ.A0J) {
                    ArrayList arrayListA1S = AnonymousClass177.A1S(list);
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayListA1S.add(((C40331JAa) it.next()).A02);
                    }
                    boolean z2 = arrayListA1S.indexOf(enumC39904Iwn) == 0;
                    if (c41995JtQ.A0L) {
                        ArrayList arrayListA1S2 = AnonymousClass177.A1S(list);
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            arrayListA1S2.add(((C40331JAa) it2.next()).A02);
                        }
                        boolean z3 = arrayListA1S2.indexOf(enumC39904Iwn) == 0;
                        boolean z4 = !c41995JtQ.A0C;
                        boolean z5 = !C24750yX.areEqual(c41995JtQ.A01, KM0.A00);
                        C29X c29xA0X = AbstractC165627oS.A0X(c2h4A0V.A00, c29xA00, EnumC51922Rv.LOCAL, "suggestions-appear-disappear-transition");
                        long j = IQZ.A0E;
                        E52 e52 = new E52(this, 7);
                        HT6 ht6 = new HT6(this, 43);
                        C43758Kkg c43758KkgA01 = C43758Kkg.A01(this, 42);
                        C43758Kkg c43758KkgA012 = C43758Kkg.A01(this, 43);
                        IQZ iqz = new IQZ();
                        iqz.A04 = list;
                        iqz.A02 = str;
                        iqz.A01 = enumC39904Iwn;
                        iqz.A03 = list2;
                        iqz.A09 = e52;
                        iqz.A08 = ht6;
                        iqz.A0C = z2;
                        iqz.A05 = c43758KkgA01;
                        iqz.A0D = z3;
                        iqz.A06 = c43758KkgA012;
                        iqz.A07 = function1;
                        iqz.A00 = c29xA0X;
                        iqz.A0A = z4;
                        iqz.A0B = z5;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c26tA0F = iqz;
                    }
                }
            }
            c2h4A0V.A00(c26tA0F);
        }
        return C2H5.A0B(c41681s6, c2h4A0V, c29x);
    }
}
