package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.meta.metaai.task.core.viewmodel.TaskViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.IPq */
/* loaded from: classes8.dex */
public final class C38549IPq extends C1H4 {
    public float A00;
    public IOZ A01;
    public TaskViewModel A02;
    public Function0 A03;
    public Function1 A04;
    public Function1 A05;

    public static final IQY A05(String str) {
        EnumC40028Iys enumC40028Iys = EnumC40028Iys.A04;
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A2w;
        EnumC65342xb enumC65342xb = EnumC65342xb.TEXT_START;
        C39688ItG c39688ItGA00 = C39688ItG.A00(AbstractC165617oR.A03());
        C29Y c29y = C29X.A02;
        return new IQY(null, C61682qx.A00(null, C0RG.A0D, 0, AbstractC165617oR.A05()), enumC65342xb, null, enumC40033Iyx, enumC40028Iys, c39688ItGA00, str, null, null, null, 0, 0, false);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c1gbA00;
        String strA0k;
        Cloneable cloneableA16;
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        Context context = c41681s6A0N.A0C;
        KPS kpsA00 = AbstractC40516JHj.A00(context);
        HT5 ht5 = (HT5) AbstractC51082Nu.A00(c479229a, this.A02.A08);
        int i = 0;
        Drawable drawableA00 = AbstractC41132Jch.A00(c479229a, C43745KkT.A00(c479229a, 23), new Object[]{EnumC40032Iyw.A24});
        long jA06 = AbstractC22357AkI.A06();
        Integer num = C0RG.A0G;
        C29X c29xA00 = C61682qx.A00(null, num, 0, jA06);
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A1i;
        EnumC39955Ixc enumC39955Ixc = EnumC39955Ixc.A02;
        C24750yX.A0C(context);
        int iAGo = kpsA00.AGo(enumC40033Iyx, enumC39955Ixc.A00(context));
        Integer num2 = C0RG.A00;
        C29X c29xA01 = C61692qy.A01(c29xA00, num2, new C480229l(iAGo), 2);
        float f = this.A00;
        Integer num3 = C0RG.A01;
        C29X c29xA002 = C61672qw.A00(c29xA01, num3, f, 0);
        J1H j1h = ht5.A05;
        if (j1h instanceof C39685ItD) {
            List list = ((C39685ItD) j1h).A00;
            ArrayList arrayListA1R = AnonymousClass177.A1R(list);
            int i2 = 0;
            for (Object obj : list) {
                i++;
                if (i2 < 0) {
                    AbstractC16250gj.A1L();
                    throw C0RU.createAndThrow();
                }
                InterfaceC44398Kw1 interfaceC44398Kw1 = (InterfaceC44398Kw1) obj;
                if (interfaceC44398Kw1 instanceof KPI) {
                    long jA0B = AbstractC165627oS.A0B();
                    Integer num4 = C0RG.A0H;
                    C29X c29xA003 = C61682qx.A00(null, num4, 0, jA0B);
                    cloneableA16 = AbstractC165607oQ.A0Y(new IQJ(new C29X(null, null).A00(C61682qx.A00(null, num4, 0, jA0B)), null, null, null, null, null, null, num2, i2), c41681s6A0N, AbstractC165627oS.A0V(c41681s6A0N), c29xA003);
                } else if (interfaceC44398Kw1 instanceof KPH) {
                    cloneableA16 = A05(AbstractC480029j.A08(c479229a, 2132026747));
                } else if (interfaceC44398Kw1 instanceof KPJ) {
                    cloneableA16 = A05(AbstractC480029j.A08(c479229a, 2132026748));
                } else {
                    if (!(interfaceC44398Kw1 instanceof KPK)) {
                        throw C18N.A16();
                    }
                    KPK kpk = (KPK) interfaceC44398Kw1;
                    int i3 = kpk.A00;
                    C40945JZa c40945JZa = kpk.A01;
                    boolean z = kpk.A02;
                    long j = C38582IQy.A07;
                    String str = c40945JZa.A04;
                    EnumC39894Iwd enumC39894Iwd = c40945JZa.A01;
                    if (enumC39894Iwd == EnumC39894Iwd.A05) {
                        strA0k = AbstractC40565JJg.A00.format(c40945JZa.A05);
                        C24750yX.A0C(strA0k);
                    } else {
                        strA0k = AbstractC10760Rg.A0k(AbstractC480029j.A08(c479229a, enumC39894Iwd.displayNameRes), ", ", AbstractC40565JJg.A01.format(c40945JZa.A05));
                    }
                    cloneableA16 = AbstractC36435HSq.A16(new C38582IQy(EnumC40032Iyw.A0m, str, strA0k, C43711Kjt.A00, true, z), AbstractC22362AkN.A0X(null, AbstractC165607oQ.A0s(num, 0, jA06), 0, AbstractC165617oR.A05()), new KKZ(num3, num3, num3), new C43373KeL(this, i3, 3, z), new C43367KeF(i3, 3, this));
                }
                arrayListA1R.add(cloneableA16);
                i2 = i;
            }
            C29X c29xA004 = C61682qx.A00(AbstractC22361AkM.A0O(null, num3, 1), num, 0, jA06);
            long jA04 = AbstractC165617oR.A04();
            C4FK c4fk = C120885mr.A0S;
            AnonymousClass050 anonymousClass050 = c41681s6A0N.A03.A01;
            C77983jn c77983jn = anonymousClass050.A02;
            boolean z2 = anonymousClass050.A0Y;
            AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s6A0N);
            AnonymousClass655.A02(anonymousClass655A0Y, arrayListA1R, C43958KoB.A00, C44044Kpg.A00);
            c1gbA00 = new C120995n2(c4fk, null, null, null, null, c29xA004, null, AnonymousClass657.A06(c41681s6A0N, c77983jn, AbstractC165617oR.A02(c479229a, jA04), z2), anonymousClass655A0Y.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false);
        } else if (j1h instanceof C39686ItE) {
            C29X c29xA0O = AbstractC22361AkM.A0O(null, num3, 1);
            C28u c28u = C28u.CENTER;
            C29X c29xA012 = C61692qy.A01(c29xA0O, num2, c28u, 1);
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
            c2h4A0V.A00(new C25269BtP(drawableA00, ImageView.ScaleType.CENTER_INSIDE, C61692qy.A01(AbstractC165647oU.A0P(null, num2, 0, Double.doubleToRawLongBits(174.0d)), num2, c28u, 1)));
            String strA08 = AbstractC480029j.A08(c2h4A0V, 2132026752);
            EnumC40028Iys enumC40028Iys = EnumC40028Iys.A0S;
            EnumC40033Iyx enumC40033Iyx2 = EnumC40033Iyx.A2Q;
            EnumC65342xb enumC65342xb = EnumC65342xb.CENTER;
            long jA03 = AbstractC165617oR.A03();
            c2h4A0V.A00(new IQY(null, null, enumC65342xb, null, enumC40033Iyx2, enumC40028Iys, C39688ItG.A00(jA03), strA08, null, null, null, 0, 0, false));
            String strA082 = AbstractC480029j.A08(c2h4A0V, 2132026751);
            EnumC40028Iys enumC40028Iys2 = EnumC40028Iys.A04;
            c2h4A0V.A00(new IQY(null, AbstractC22362AkN.A0I(AbstractC22362AkN.A0X(null, AbstractC165607oQ.A0s(num, 0, jA06), 0, jA06), 24.0d, 0), enumC65342xb, null, EnumC40033Iyx.A2w, enumC40028Iys2, C39688ItG.A00(jA03), strA082, null, null, null, 0, 0, false));
            String strA083 = AbstractC480029j.A08(c2h4A0V, 2132026750);
            c2h4A0V.A00(new IQY(null, AbstractC22360AkL.A0W(AbstractC165637oT.A0R(null, num3, 2, true), C43982KoZ.A00(this, 12), 2), enumC65342xb, null, EnumC40033Iyx.A1k, enumC40028Iys2, C39688ItG.A00(jA03), strA083, null, null, null, 0, 0, false));
            c1gbA00 = C2H5.A0C(c41681s6A0N, c2h4A0V, c29xA012);
        } else {
            c1gbA00 = C2H5.A00(c41681s6A0N);
        }
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6A0N);
        c2h4A0V2.A00(this.A01);
        return AbstractC165607oQ.A0Y(c1gbA00, c41681s6A0N, c2h4A0V2, c29xA002);
    }
}
