package p000X;

import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IQS extends C1H4 {
    public C29X A00;
    public C36894Hf4 A01;
    public C41854JqZ A02;
    public C41770JnF A03;
    public AbstractC40253J6q A04;
    public Integer A05;
    public String A06;
    public Function0 A07;
    public Function1 A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;

    /* JADX WARN: Removed duplicated region for block: B:68:0x0027 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:98:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean A05() {
        C39509IqC c39509IqC;
        JZE jze;
        boolean z;
        Iterator it;
        Boolean bool;
        boolean z2;
        AbstractC40253J6q abstractC40253J6q = this.A04;
        if ((abstractC40253J6q instanceof C39509IqC) && (c39509IqC = (C39509IqC) abstractC40253J6q) != null && (jze = c39509IqC.A00) != null) {
            List list = jze.A02;
            boolean z3 = list instanceof Collection;
            if (z3 && list.isEmpty()) {
                z = false;
                if (!z3) {
                    it = list.iterator();
                    while (it.hasNext()) {
                    }
                    z2 = true;
                    if (z) {
                    }
                }
            } else {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    if (((C41754Jmz) it2.next()).A02 == C0RG.A00) {
                        z = true;
                        break;
                    }
                }
                z = false;
                if (!z3 && list.isEmpty()) {
                    z2 = true;
                    return z ? false : false;
                }
                it = list.iterator();
                while (it.hasNext()) {
                    ImagineGeneratedMedia imagineGeneratedMedia = ((C41754Jmz) it.next()).A01;
                    if (imagineGeneratedMedia != null && (bool = imagineGeneratedMedia.A05) != null && !bool.booleanValue()) {
                        z2 = false;
                        break;
                    }
                }
                z2 = true;
                if (z || !z2) {
                }
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0015  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        boolean z;
        float f;
        EnumC40032Iyw enumC40032Iyw;
        JAF jaf;
        Function0 function0;
        C39513IqG c39513IqG;
        JZE jze;
        C39509IqC c39509IqC;
        JZE jze2;
        C24750yX.A0G(c479229a, 0);
        if (this.A09) {
            z = this.A03.A03;
        }
        C41770JnF c41770JnF = this.A03;
        String str = c41770JnF.A00;
        if (str == null) {
            str = c41770JnF.A01;
        }
        C0BN c0bn = new C0BN();
        c0bn.element = c41770JnF.A04;
        C41681s6 c41681s6 = c479229a.A06;
        Object objA0M = c41681s6.A0M(InterfaceC44164Ks8.class);
        Object obj = null;
        if (objA0M instanceof KKK) {
            obj = objA0M;
        }
        C2JG c2jgA00 = C2JB.A00(c479229a, C43600Ki5.A00);
        C2JI.A00(c479229a, new C43376KeO(c0bn, this, str, 19), AbstractC36436HSr.A1b(str, c0bn.element));
        C2JI.A00(c479229a, C43743KkR.A00(this, 0), AbstractC93744aC.A1a(c41770JnF.A05));
        C2JI.A00(c479229a, C43753Kkb.A00(c2jgA00, obj, 8), AbstractC22352AkD.A1a());
        AbstractC40253J6q abstractC40253J6q = this.A04;
        boolean z2 = abstractC40253J6q instanceof C39509IqC;
        Integer numA0y = (!z2 || (c39509IqC = (C39509IqC) abstractC40253J6q) == null || (jze2 = c39509IqC.A00) == null) ? null : AbstractC36437HSs.A0y(jze2.A02);
        String str2 = null;
        if ((abstractC40253J6q instanceof C39509IqC) && (jze = ((C39509IqC) abstractC40253J6q).A00) != null) {
            str2 = jze.A01;
        }
        C2JI.A00(c479229a, new C22430AlU(31, this, z2), new Object[]{Boolean.valueOf(z2), numA0y, str2});
        boolean z3 = abstractC40253J6q instanceof C39513IqG;
        String str3 = (String) C2J4.A00(c479229a, C43753Kkb.A00(this, c479229a, 10), new Object[]{this.A06, Boolean.valueOf(z3), (!z3 || (c39513IqG = (C39513IqG) abstractC40253J6q) == null) ? null : c39513IqG.A02});
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0P = AbstractC165637oT.A0P(null, num, 0);
        C43992Kon c43992KonA01 = C43992Kon.A01(this, 43);
        Integer num2 = C0RG.A0Y;
        C29X c29xA00 = AbstractC165627oS.A0Y(c29xA0P, num2, c43992KonA01).A00(this.A00);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        boolean z4 = c41770JnF.A03;
        boolean z5 = !z4;
        if (z4) {
            f = z ? 1.0f : 0.6f;
        }
        C29X c29xA002 = AbstractC120875mq.A00(c29y, f);
        EnumC40033Iyx enumC40033Iyx = z ? EnumC40033Iyx.A1D : EnumC40033Iyx.A04;
        if (c41770JnF.A07 || !z) {
            C41681s6 c41681s62 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            C36894Hf4 c36894Hf4 = this.A01;
            EnumC40029Iyt enumC40029Iyt = EnumC40029Iyt.A0c;
            EnumC22924Atw enumC22924Atw = EnumC22924Atw.A05;
            C42274K1f c42274K1f = new C42274K1f(this, 7);
            C43743KkR c43743KkRA00 = C43743KkR.A00(this, 1);
            Integer num3 = AbstractC42038JuL.A0E(c2h4A0V2, EnumC40025Iyp.A0h) ? C0RG.A0C : C0RG.A01;
            AbstractC40253J6q abstractC40253J6q2 = this.A04;
            if (abstractC40253J6q2 instanceof C39513IqG) {
                enumC40032Iyw = EnumC40032Iyw.A16;
            } else if (abstractC40253J6q2 instanceof C39509IqC) {
                EnumC40032Iyw enumC40032Iyw2 = EnumC40032Iyw.A1o;
                EnumC40033Iyx enumC40033Iyx2 = EnumC40033Iyx.A1W;
                EnumC40033Iyx enumC40033Iyx3 = EnumC40033Iyx.A1X;
                C43750KkY c43750KkYA00 = C43750KkY.A00(c43743KkRA00, 49);
                jaf = new JAF();
                jaf.A00 = enumC40032Iyw2;
                jaf.A01 = enumC40033Iyx2;
                jaf.A02 = enumC40033Iyx3;
                jaf.A03 = c43750KkYA00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                EnumC40032Iyw enumC40032Iyw3 = jaf.A00;
                EnumC40033Iyx enumC40033Iyx4 = jaf.A01;
                EnumC40033Iyx enumC40033Iyx5 = jaf.A02;
                EnumC40029Iyt enumC40029Iyt2 = EnumC40029Iyt.A1Q;
                boolean zA05 = A05();
                Function0 function02 = jaf.A03;
                if (!this.A03.A02) {
                    num = C0RG.A0u;
                }
                EnumC40024Iyo enumC40024Iyo = EnumC40024Iyo.A0S;
                EnumC40030Iyu enumC40030Iyu = EnumC40030Iyu.A1i;
                C39689ItH c39689ItH = new C39689ItH(enumC40032Iyw3, enumC40033Iyx4, enumC40033Iyx5, enumC40024Iyo, EnumC40025Iyp.A0i, enumC40029Iyt2, EnumC40029Iyt.A1P, enumC40030Iyu, enumC40030Iyu, num, num3, "Search Images", function02, zA05);
                C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC165637oT.A0T(c29xA002, C0RG.A02, C43953Ko1.A00), num2, C43992Kon.A01(this, 44));
                EnumC40033Iyx enumC40033Iyx6 = this.A0A ? EnumC40033Iyx.A1j : null;
                c2h4A0V2.A00(new C38566IQh(c42274K1f, c29xA0Y, c36894Hf4, enumC22924Atw, enumC40033Iyx, enumC40033Iyx6, enumC40033Iyx6, enumC40033Iyx6, EnumC40024Iyo.A0R, enumC40029Iyt, C42760KKh.A0F, C42760KKh.A0G, c39689ItH, null, str3, "", C43753Kkb.A00(this, c0bn, 9), C43743KkR.A00(this, 2), null, 3, z5));
                if (z3 && (function0 = this.A07) != null && AbstractC165627oS.A1Y(c2jgA00)) {
                    C24750yX.A0G(function0, 1);
                    IKE ike = new IKE();
                    ike.A00 = function0;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c2h4A0V2.A00(ike);
                }
                c2h4A0V.A00(C2H5.A03(c41681s62, c2h4A0V2));
            } else {
                enumC40032Iyw = EnumC40032Iyw.A1E;
            }
            EnumC40033Iyx enumC40033Iyx7 = EnumC40033Iyx.A3X;
            EnumC40033Iyx enumC40033Iyx8 = EnumC40033Iyx.A3Y;
            jaf = new JAF();
            jaf.A00 = enumC40032Iyw;
            jaf.A01 = enumC40033Iyx7;
            jaf.A02 = enumC40033Iyx8;
            jaf.A03 = c43743KkRA00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            EnumC40032Iyw enumC40032Iyw32 = jaf.A00;
            EnumC40033Iyx enumC40033Iyx42 = jaf.A01;
            EnumC40033Iyx enumC40033Iyx52 = jaf.A02;
            EnumC40029Iyt enumC40029Iyt22 = EnumC40029Iyt.A1Q;
            boolean zA052 = A05();
            Function0 function022 = jaf.A03;
            if (!this.A03.A02) {
            }
            EnumC40024Iyo enumC40024Iyo2 = EnumC40024Iyo.A0S;
            EnumC40030Iyu enumC40030Iyu2 = EnumC40030Iyu.A1i;
            C39689ItH c39689ItH2 = new C39689ItH(enumC40032Iyw32, enumC40033Iyx42, enumC40033Iyx52, enumC40024Iyo2, EnumC40025Iyp.A0i, enumC40029Iyt22, EnumC40029Iyt.A1P, enumC40030Iyu2, enumC40030Iyu2, num, num3, "Search Images", function022, zA052);
            C29X c29xA0Y2 = AbstractC165627oS.A0Y(AbstractC165637oT.A0T(c29xA002, C0RG.A02, C43953Ko1.A00), num2, C43992Kon.A01(this, 44));
            if (this.A0A) {
            }
            c2h4A0V2.A00(new C38566IQh(c42274K1f, c29xA0Y2, c36894Hf4, enumC22924Atw, enumC40033Iyx, enumC40033Iyx6, enumC40033Iyx6, enumC40033Iyx6, EnumC40024Iyo.A0R, enumC40029Iyt, C42760KKh.A0F, C42760KKh.A0G, c39689ItH2, null, str3, "", C43753Kkb.A00(this, c0bn, 9), C43743KkR.A00(this, 2), null, 3, z5));
            if (z3) {
                C24750yX.A0G(function0, 1);
                IKE ike2 = new IKE();
                ike2.A00 = function0;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c2h4A0V2.A00(ike2);
            }
            c2h4A0V.A00(C2H5.A03(c41681s62, c2h4A0V2));
        } else {
            if (str == null) {
                str = "";
            }
            AbstractC40492JGl.A00(c2h4A0V, str, new C43369KeH(str, this, 4), A05());
        }
        return C2H5.A0W(c41681s6, c2h4A0V, c29xA00);
    }
}
