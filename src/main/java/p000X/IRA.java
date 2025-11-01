package p000X;

import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.imagine.service.model.ImagineSuggestion;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IRA extends C1H4 {
    public C29X A00;
    public AnonymousClass473 A01;
    public ImageAspectRatio A02;
    public Integer A03;
    public List A04;
    public Function0 A05;
    public Function0 A06;
    public Function0 A07;
    public Function0 A08;
    public Function1 A09;
    public Function1 A0A;
    public Function1 A0B;
    public Function1 A0C;
    public Function1 A0D;
    public Function1 A0E;
    public Function2 A0F;
    public Function3 A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;

    /* JADX WARN: Removed duplicated region for block: B:43:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final AnonymousClass271 A05(InterfaceC881248q interfaceC881248q, C29X c29x, C29X c29x2, IRA ira, JWN jwn, Function3 function3, boolean z, boolean z2) {
        boolean z3;
        String str;
        C1GB c1gb;
        boolean z4;
        if (A06(ira)) {
            z3 = jwn.A00 < 3;
        } else {
            List list = ira.A04;
            if (list.size() != 4 ? list.size() != 6 || jwn.A00 >= 4 : jwn.A00 >= 2) {
            }
        }
        boolean zA06 = A06(ira);
        int i = jwn.A00;
        int i2 = i % 2;
        int i3 = (z3 ? 80 : 48) | (!zA06 ? i2 == 0 : i2 == 1 ? 3 : 5);
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        if (jwn instanceof C39505Iq8) {
            C39505Iq8 c39505Iq8 = (C39505Iq8) jwn;
            ImagineSuggestion imagineSuggestion = c39505Iq8.A01;
            str = imagineSuggestion != null ? imagineSuggestion.A07 : null;
            c1gb = c39505Iq8.A00;
            z4 = false;
        } else {
            if (!(jwn instanceof C39504Iq7)) {
                throw AnonymousClass001.A0L("Unsupported ImagineContentListItem type");
            }
            C39504Iq7 c39504Iq7 = (C39504Iq7) jwn;
            ImagineGeneratedMedia imagineGeneratedMedia = c39504Iq7.A01.A01;
            str = imagineGeneratedMedia != null ? imagineGeneratedMedia.A0F : null;
            c1gb = c39504Iq7.A00;
            z4 = c39504Iq7.A02;
        }
        J5Q j5q = new J5Q();
        j5q.A00 = i;
        j5q.A02 = str;
        j5q.A01 = c1gb;
        j5q.A03 = z4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        boolean z5 = ira.A0H;
        A06(ira);
        Function0 function0 = ira.A08;
        boolean z6 = ira.A0J;
        C43987Koe c43987KoeA00 = C43987Koe.A00(jwn, ira, 1);
        E42 e42 = new E42(i3, 7, function3);
        C43987Koe c43987KoeA002 = C43987Koe.A00(jwn, ira, 2);
        C36627Hac c36627Hac = new C36627Hac(25, jwn, ira);
        C24750yX.A0G(function0, 12);
        C38502INv c38502INv = new C38502INv();
        c38502INv.A01 = j5q;
        c38502INv.A04 = c43987KoeA00;
        c38502INv.A07 = e42;
        c38502INv.A05 = c43987KoeA002;
        c38502INv.A06 = c36627Hac;
        c38502INv.A00 = c29x;
        c38502INv.A08 = z;
        c38502INv.A0A = z2;
        c38502INv.A09 = z5;
        c38502INv.A02 = null;
        c38502INv.A0B = z6;
        c38502INv.A03 = function0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC22354AkF.A0b(c38502INv, c41681s6AgU, c2h4A0V, c29x2);
    }

    public static final boolean A06(IRA ira) {
        List list = ira.A04;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((JWN) it.next()).A01) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        float f;
        C24750yX.A0G(c479229a, 0);
        long jA05 = AbstractC42038JuL.A05(c479229a, EnumC40029Iyt.A0E);
        C2JG c2jgA00 = C2JB.A00(c479229a, C43583Kho.A00);
        ImageAspectRatio imageAspectRatio = this.A02;
        int i = imageAspectRatio != ImageAspectRatio.A03 ? 4 : 6;
        List list = this.A04;
        List list2 = (List) C2J4.A00(c479229a, new C22457Alx(i, 49, this), new Object[]{list});
        C2JG c2jgA002 = C2JB.A00(c479229a, C43582Khn.A00);
        C120855mo c120855mo = (C120855mo) C2J4.A00(c479229a, C43581Khm.A00, new Object[0]);
        C36749Hce c36749Hce = new C36749Hce(this, 10);
        Object objA00 = C2J4.A00(c479229a, C43579Khk.A00, AbstractC22352AkD.A1a());
        C24750yX.A0C(objA00);
        InterfaceC44190KsY interfaceC44190KsY = (InterfaceC44190KsY) objA00;
        C2JG c2jgA003 = C2JB.A00(c479229a, C43580Khl.A00);
        AbstractC51102Nw.A00(c479229a, new C29049DmB(c2jgA003, this, c120855mo, list2, null, 38), AnonymousClass001.A1Z(list2.size()));
        Integer numA0y = AbstractC36437HSs.A0y(list);
        JWN jwn = (JWN) AbstractC12100Xa.A0V(list);
        C2JI.A00(c479229a, new HU8(47, c2jgA003, c120855mo, this), new Object[]{numA0y, jwn != null ? Boolean.valueOf(jwn.A01) : null, c2jgA003.A00()});
        Function3 function3A03 = AbstractC76923hg.A03(c479229a, new HT6(this, 39));
        Function1 function1A01 = AbstractC76923hg.A01(c479229a, C43992Kon.A01(this, 1));
        Function1 function1 = this.A0D;
        Function1 function1A012 = function1 != null ? AbstractC76923hg.A01(c479229a, C43992Kon.A01(function1, 4)) : null;
        Function1 function12 = this.A0A;
        Function1 function1A013 = function12 != null ? AbstractC76923hg.A01(c479229a, C43992Kon.A01(function12, 2)) : null;
        Function1 function13 = this.A0E;
        Function1 function1A014 = function13 != null ? AbstractC76923hg.A01(c479229a, C43992Kon.A01(function13, 3)) : null;
        Map map = (Map) C2J4.A00(c479229a, C43750KkY.A00(this, 19), new Object[]{list});
        JWN jwn2 = (JWN) AbstractC12100Xa.A0V(list);
        if (list.size() == 1 && jwn2 != null && ((jwn2 instanceof C39505Iq8) || (jwn2 instanceof C39504Iq7))) {
            C29Y c29y = C29X.A02;
            C29X c29xA0S = AbstractC22362AkN.A0S(null, AbstractC165607oQ.A0q(C0RG.A0Y, imageAspectRatio.value, 1), 100.0f, 0);
            C29X c29x = this.A00;
            long jA06 = AbstractC165617oR.A06();
            long jA0B = AbstractC165627oS.A0B();
            C61682qx c61682qxA0m = AbstractC22353AkE.A0m(0, jA06);
            if (c29x == c29y) {
                c29x = null;
            }
            return A05(c479229a, c29xA0S, C61672qw.A00(AbstractC22362AkN.A0Y(c29x, c61682qxA0m, 0, jA0B), C0RG.A00, 100.0f, 0), this, jwn2, null, false, false);
        }
        int iIntValue = this.A03.intValue();
        if (iIntValue == 0) {
            C29Y c29y2 = C29X.A02;
            long jA0B2 = AbstractC165627oS.A0B();
            return new C81573qV(AbstractC22363AkO.A0Q(AbstractC22362AkN.A0Y(null, AbstractC165607oQ.A0r(0, jA0B2), 0, jA0B2), C0RG.A00, 100.0f, 0), new E4K(this, c2jgA00, c36749Hce, c120855mo, c2jgA003, c2jgA002, list2, 0, jA05));
        }
        if (iIntValue != 1) {
            throw C18N.A16();
        }
        int iOrdinal = imageAspectRatio.ordinal();
        if (iOrdinal == 0) {
            f = 0.65f;
        } else {
            if (iOrdinal != 1) {
                throw C18N.A16();
            }
            f = imageAspectRatio.value;
        }
        C29Y c29y3 = C29X.A02;
        long jA0B3 = AbstractC165627oS.A0B();
        C29X c29xA00 = C61672qw.A00(C61682qx.A00(null, C0RG.A0I, 0, jA0B3), C0RG.A0Y, f, 1);
        Integer num = C0RG.A01;
        C29X c29xA002 = C61672qw.A00(c29xA00, num, 100.0f, 0);
        Integer num2 = C0RG.A00;
        C29X c29xA003 = C61672qw.A00(c29xA002, num2, 100.0f, 0);
        C29X c29x2 = this.A00;
        C61672qw c61672qwA0q = AbstractC165607oQ.A0q(num2, 100.0f, 0);
        if (c29x2 == c29y3) {
            c29x2 = null;
        }
        C29X c29xA0X = AbstractC22362AkN.A0X(AbstractC22361AkM.A0M(c29x2, c61672qwA0q, num, 100.0f, 0), AbstractC22353AkE.A0n(0, jA0B3), 0, jA0B3);
        C43750KkY c43750KkYA00 = C43750KkY.A00(c2jgA003, 17);
        C2H6 c2h6A0f = AbstractC22352AkD.A0f(jA05);
        long jA04 = AbstractC165617oR.A04();
        C4FK c4fk = C120885mr.A0S;
        C41681s6 c41681s6 = c479229a.A06;
        AnonymousClass050 anonymousClass050 = c41681s6.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z = anonymousClass050.A0Y;
        C120895ms c120895ms = new C120895ms(c41681s6);
        C120895ms.A03(c120895ms, list, C43902KnC.A00, C43903KnD.A00, null, new C44007Kp2(c2jgA002, c29xA003, this, interfaceC44190KsY, map, function1A01, function1A012, function1A013, function1A014, function3A03));
        return new C120995n2(c4fk, null, null, c36749Hce, null, c29xA0X, null, AnonymousClass657.A02(c41681s6, c77983jn, AbstractC165617oR.A02(c479229a, jA04), z), c120895ms.A01, c120855mo, null, null, null, null, null, c2h6A0f, null, null, null, 2, null, null, null, null, c43750KkYA00, null, null, true, true, true, false, true, false, false);
    }
}
