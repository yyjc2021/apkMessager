package p000X;

import com.meta.metaai.imagine.model.ImageAspectRatio;
import kotlin.jvm.functions.Function2;

/* loaded from: classes6.dex */
public final class E4K extends C0RQ implements Function2 {

    /* renamed from: $t */
    public final int f1587$t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final Object A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E4K(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, int i, long j) {
        super(2);
        this.f1587$t = i;
        this.A07 = obj;
        this.A06 = obj2;
        this.A04 = obj3;
        this.A02 = obj4;
        this.A00 = j;
        this.A01 = obj5;
        this.A03 = obj6;
        this.A05 = obj7;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        C29X c29xA00;
        C29X c29xA002;
        C29X c29xA003;
        C29X c29xA004;
        int i = this.f1587$t;
        C479229a c479229a = (C479229a) obj;
        long j = ((C49502Gb) obj2).A00;
        C24750yX.A0G(c479229a, 0);
        Object obj3 = this.A07;
        if (i != 0) {
            IRN irn = (IRN) obj3;
            ImageAspectRatio imageAspectRatio = irn.A02;
            ImageAspectRatio imageAspectRatio2 = ImageAspectRatio.A02;
            C29Y c29y = C29X.A02;
            if (imageAspectRatio == imageAspectRatio2) {
                c29xA003 = C61672qw.A00(null, C0RG.A01, 100.0f, 0);
            } else {
                c29xA003 = C61672qw.A00(null, C0RG.A0Y, imageAspectRatio.value, 1);
            }
            Integer num = C0RG.A00;
            C29X c29xA005 = C61672qw.A00(c29xA003, num, 100.0f, 0);
            if (imageAspectRatio == imageAspectRatio2) {
                C2JG c2jg = (C2JG) this.A06;
                c2jg.A05(new C29698Dwr(j, 9));
                c29xA004 = C61682qx.A00(null, C0RG.A15, 0, AbstractC165617oR.A07(AbstractC165627oS.A08(c2jg)));
            } else {
                c29xA004 = C61672qw.A00(null, C0RG.A0Y, 1.0f, 1);
            }
            C29X c29xA006 = C61682qx.A00(C61672qw.A00(c29xA004, num, 100.0f, 0), C0RG.A08, 0, AbstractC165627oS.A0B());
            C29X c29x = irn.A00;
            Integer numA0s = AbstractC22354AkF.A0s();
            C43750KkY c43750KkY = new C43750KkY(this.A01, 39);
            AbstractC89334Eq abstractC89334Eq = (AbstractC89334Eq) this.A04;
            C120855mo c120855mo = (C120855mo) this.A02;
            C2H6 c2h6A0f = AbstractC22352AkD.A0f(this.A00);
            C2JG c2jg2 = (C2JG) this.A03;
            Iterable iterable = (Iterable) this.A05;
            long jA04 = AbstractC165617oR.A04();
            EnumC44251wz enumC44251wz = EnumC44251wz.A04;
            C4FK c4fk = C120885mr.A0S;
            C41681s6 c41681s6AgU = c479229a.AgU();
            AnonymousClass050 anonymousClass050 = c41681s6AgU.A03.A01;
            C77983jn c77983jn = anonymousClass050.A02;
            boolean z = anonymousClass050.A0Y;
            AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s6AgU);
            AnonymousClass655.A02(anonymousClass655A0Y, iterable, E3Q.A00, new E4E(c2jg2, irn, c29xA005, c29xA006, 1, j, AnonymousClass001.A1S(c2jg2.A00())));
            return new C120995n2(c4fk, null, null, abstractC89334Eq, null, c29x, null, AnonymousClass657.A09(c41681s6AgU, c77983jn, enumC44251wz, 1, Integer.MAX_VALUE, AbstractC165617oR.A02(c479229a, jA04), z), anonymousClass655A0Y.A01, c120855mo, null, null, null, null, null, c2h6A0f, null, null, null, numA0s, null, null, null, null, c43750KkY, null, null, true, true, true, false, true, false, false);
        }
        IRA ira = (IRA) obj3;
        ImageAspectRatio imageAspectRatio3 = ira.A02;
        ImageAspectRatio imageAspectRatio4 = ImageAspectRatio.A02;
        C29Y c29y2 = C29X.A02;
        if (imageAspectRatio3 == imageAspectRatio4) {
            c29xA00 = C61672qw.A00(null, C0RG.A01, 100.0f, 0);
        } else {
            c29xA00 = C61672qw.A00(null, C0RG.A0Y, imageAspectRatio3.value, 1);
        }
        Integer num2 = C0RG.A00;
        C29X c29xA007 = C61672qw.A00(c29xA00, num2, 100.0f, 0);
        if (imageAspectRatio3 == imageAspectRatio4) {
            C2JG c2jg3 = (C2JG) this.A06;
            c2jg3.A05(new C29698Dwr(j, 8));
            c29xA002 = C61682qx.A00(null, C0RG.A15, 0, AbstractC165617oR.A07(AbstractC165627oS.A08(c2jg3)));
        } else {
            c29xA002 = C61672qw.A00(null, C0RG.A0Y, 1.0f, 1);
        }
        C29X c29xA008 = C61682qx.A00(C61672qw.A00(c29xA002, num2, 100.0f, 0), C0RG.A08, 0, AbstractC165627oS.A0B());
        C29X c29x2 = ira.A00;
        Integer numA0s2 = AbstractC22354AkF.A0s();
        C43750KkY c43750KkY2 = new C43750KkY(this.A01, 15);
        AbstractC89334Eq abstractC89334Eq2 = (AbstractC89334Eq) this.A04;
        C120855mo c120855mo2 = (C120855mo) this.A02;
        C2H6 c2h6A0f2 = AbstractC22352AkD.A0f(this.A00);
        C2JG c2jg4 = (C2JG) this.A03;
        Iterable iterable2 = (Iterable) this.A05;
        long jA042 = AbstractC165617oR.A04();
        EnumC44251wz enumC44251wz2 = EnumC44251wz.A04;
        C4FK c4fk2 = C120885mr.A0S;
        C41681s6 c41681s6AgU2 = c479229a.AgU();
        AnonymousClass050 anonymousClass0502 = c41681s6AgU2.A03.A01;
        C77983jn c77983jn2 = anonymousClass0502.A02;
        boolean z2 = anonymousClass0502.A0Y;
        AnonymousClass655 anonymousClass655A0Y2 = AbstractC22352AkD.A0Y(c41681s6AgU2);
        AnonymousClass655.A02(anonymousClass655A0Y2, iterable2, E3P.A00, new E4E(c2jg4, ira, c29xA007, c29xA008, 0, j, AnonymousClass001.A1S(c2jg4.A00())));
        return new C120995n2(c4fk2, null, null, abstractC89334Eq2, null, c29x2, null, AnonymousClass657.A09(c41681s6AgU2, c77983jn2, enumC44251wz2, 1, Integer.MAX_VALUE, AbstractC165617oR.A02(c479229a, jA042), z2), anonymousClass655A0Y2.A01, c120855mo2, null, null, null, null, null, c2h6A0f2, null, null, null, numA0s2, null, null, null, null, c43750KkY2, null, null, true, true, true, false, true, false, false);
    }
}
