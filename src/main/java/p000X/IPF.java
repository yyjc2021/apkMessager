package p000X;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IPF extends C1H4 {
    public AnonymousClass473 A00;
    public C41780JnQ A01;
    public C42866KOo A02;
    public Function1 A03;

    private final C38581IQx A05(InterfaceC881248q interfaceC881248q, C42866KOo c42866KOo) {
        String string;
        List list = c42866KOo.A01;
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A37;
        EnumC40028Iys enumC40028Iys = EnumC40028Iys.A0s;
        EnumC40033Iyx enumC40033Iyx2 = EnumC40033Iyx.A3C;
        float fA01 = AbstractC42038JuL.A01(interfaceC881248q, EnumC40029Iyt.A1F);
        C29Y c29y = C29X.A02;
        C29X c29xA0K = AbstractC165637oT.A0K(C61682qx.A00(null, C0RG.A06, 0, AbstractC42038JuL.A06(interfaceC881248q, EnumC40030Iyu.A1U)), AbstractC22353AkE.A0l(0, AbstractC42038JuL.A06(interfaceC881248q, EnumC40030Iyu.A0r)), 0, AbstractC42038JuL.A06(interfaceC881248q, EnumC40030Iyu.A0p));
        Float fValueOf = Float.valueOf(fA01);
        ArrayList arrayListA0t = null;
        C40949JZe c40949JZe = new C40949JZe();
        c40949JZe.A05 = null;
        c40949JZe.A06 = false;
        c40949JZe.A01 = enumC40033Iyx;
        c40949JZe.A02 = enumC40033Iyx2;
        c40949JZe.A03 = enumC40028Iys;
        c40949JZe.A04 = fValueOf;
        c40949JZe.A00 = c29xA0K;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        List list2 = c42866KOo.A00;
        if (list2 != null) {
            arrayListA0t = AnonymousClass001.A0t();
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                String strA00 = C41767JnC.A00((C41767JnC) it.next());
                if (strA00 != null) {
                    try {
                        Uri uriA04 = C0C4.A04(strA00);
                        if (uriA04 != null && (string = uriA04.toString()) != null && string.length() > 0) {
                            arrayListA0t.add(string);
                        }
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                }
            }
        }
        C41766JnB c41766JnB = new C41766JnB();
        c41766JnB.A01 = false;
        c41766JnB.A02 = false;
        c41766JnB.A04 = true;
        c41766JnB.A03 = true;
        c41766JnB.A05 = true;
        c41766JnB.A00 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AnonymousClass473 anonymousClass473 = this.A00;
        C38581IQx c38581IQx = new C38581IQx();
        c38581IQx.A04 = list;
        c38581IQx.A02 = c40949JZe;
        c38581IQx.A03 = arrayListA0t;
        c38581IQx.A01 = c41766JnB;
        c38581IQx.A00 = anonymousClass473;
        c38581IQx.A05 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c38581IQx;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        C29Y c29y = C29X.A02;
        C29X c29xA0J = AbstractC165637oT.A0J(null, AbstractC42038JuL.A01(c2h4A0V, EnumC40029Iyt.A1E), 0);
        C41780JnQ c41780JnQ = this.A01;
        long jA04 = AbstractC22352AkD.A04(AbstractC42038JuL.A02(c2h4A0V, EnumC40030Iyu.A11) * (-1.0f));
        long jA06 = AbstractC42038JuL.A06(c2h4A0V, EnumC40030Iyu.A0q);
        C29X c29xA00 = C61682qx.A00(c29xA0J, C0RG.A0G, 0, jA04);
        Integer num = C0RG.A0A;
        C29X c29xA002 = C61682qx.A00(c29xA00, num, 0, jA06);
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A3J;
        int iA03 = AbstractC42038JuL.A03(c2h4A0V, enumC40033Iyx, c41780JnQ.A04);
        Integer num2 = C0RG.A00;
        C29X c29xA01 = C61692qy.A01(c29xA002, num2, new C480229l(iA03), 2);
        C41681s6 c41681s6 = c2h4A0V.A00;
        AbstractC22355AkG.A1J(c41681s6, AbstractC165627oS.A0V(c41681s6), c2h4A0V, c29xA01);
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.SPACE_BETWEEN;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        EnumC49622Gn enumC49622Gn2 = EnumC49622Gn.FLEX_START;
        C41681s6 c41681s62 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        int iIntValue = c41780JnQ.A03.intValue();
        if (iIntValue == 0) {
            c2h4A0V3.A00(A05(c2h4A0V3, this.A02));
        } else {
            if (iIntValue != 1) {
                throw C18N.A16();
            }
            Function1 function1 = this.A03;
            if (function1 != null) {
                C42866KOo c42866KOo = this.A02;
                c2h4A0V3.A00(new IR4(null, AbstractC165637oT.A0O(AbstractC22362AkN.A0I(null, AbstractC42038JuL.A02(c2h4A0V3, EnumC40030Iyu.A1U), 0), num, AbstractC42038JuL.A02(c2h4A0V3, EnumC40030Iyu.A1V), 0), EnumC40033Iyx.A2Q, EnumC40033Iyx.A0H, EnumC40033Iyx.A09, AbstractC480029j.A08(c2h4A0V3, 2132026683), null, C43763Kkl.A00(function1, c42866KOo, 0), 3986));
            } else {
                c2h4A0V3.A00(A05(c2h4A0V3, this.A02));
            }
        }
        c2h4A0V2.A00(C2H5.A0p(c41681s62, c2h4A0V3, enumC49622Gn2));
        c2h4A0V.A00(C2H5.A0n(c41681s6, c2h4A0V2, null, enumC49622Gn));
        AnonymousClass271 anonymousClass271A0J = null;
        if (C18N.A1X(C1CO.A0B(this.A00, 0), 36325351626266919L)) {
            C2GD c2gd = C2GD.ABSOLUTE;
            Integer num3 = C0RG.A0Y;
            C29X c29xA012 = C61692qy.A01(null, num3, c2gd, 1);
            long jA042 = AbstractC165617oR.A04();
            anonymousClass271A0J = AbstractC165617oR.A0J(new IQY(null, null, EnumC65342xb.TEXT_START, null, EnumC40033Iyx.A2w, EnumC40028Iys.A0i, C39687ItF.A00, "[UR][S]", null, null, null, 0, 0, false), c41681s6, AbstractC165627oS.A0V(c41681s6), AbstractC165637oT.A0Q(C61682qx.A00(C61682qx.A00(c29xA012, C0RG.A0N, 1, jA042), num3, 1, jA042), num2, AbstractC42038JuL.A03(c2h4A0V, enumC40033Iyx, this.A01.A04), 2));
        }
        return AbstractC165617oR.A0H(anonymousClass271A0J, c41681s6A0N, c2h4A0V);
    }
}
