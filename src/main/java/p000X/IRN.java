package p000X;

import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.imagine.service.model.ImagineSuggestion;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IRN extends C1H4 {
    public final C29X A00;
    public final AnonymousClass473 A01;
    public final ImageAspectRatio A02;
    public final Integer A03;
    public final List A04;
    public final Function0 A05;
    public final Function0 A06;
    public final Function0 A07;
    public final Function0 A08;
    public final Function1 A09;
    public final Function1 A0A;
    public final Function2 A0B;
    public final Function2 A0C;
    public final Function3 A0D;
    public final C08Q A0E;
    public final boolean A0F;
    public final int A0G;
    public final String A0H;
    public final Function0 A0I;
    public final Function0 A0J;
    public final boolean A0K;
    public final boolean A0L;

    public IRN(C29X c29x, AnonymousClass473 anonymousClass473, ImageAspectRatio imageAspectRatio, Integer num, String str, List list, Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function0 function05, Function0 function06, Function1 function1, Function1 function12, Function2 function2, Function2 function22, Function3 function3, C08Q c08q, int i, boolean z, boolean z2, boolean z3) {
        AbstractC93764aE.A0k(2, list, imageAspectRatio, function1);
        AbstractC93744aC.A1L(function12, 6, num);
        C24750yX.A0G(function03, 17);
        C24750yX.A0G(c29x, 23);
        this.A01 = anonymousClass473;
        this.A04 = list;
        this.A02 = imageAspectRatio;
        this.A09 = function1;
        this.A0E = c08q;
        this.A0A = function12;
        this.A0B = function2;
        this.A0D = function3;
        this.A0C = function22;
        this.A03 = num;
        this.A0F = z;
        this.A0K = z2;
        this.A07 = function0;
        this.A08 = function02;
        this.A0H = str;
        this.A0J = function03;
        this.A0L = z3;
        this.A0G = i;
        this.A06 = function04;
        this.A0I = function05;
        this.A05 = function06;
        this.A00 = c29x;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x000d  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final AnonymousClass271 A05(InterfaceC881248q interfaceC881248q, C29X c29x, C29X c29x2, IRN irn, JWN jwn, Function3 function3, boolean z, boolean z2) {
        boolean z3;
        String str;
        C1GB c1gb;
        boolean z4;
        if (A06(irn)) {
            z3 = jwn.A00 < 3;
        } else {
            List list = irn.A04;
            if (list.size() != 4 ? list.size() != 6 || jwn.A00 >= 4 : jwn.A00 >= 2) {
            }
        }
        boolean zA06 = A06(irn);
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
        boolean z5 = irn.A0K;
        String str2 = i == A06(irn) ? irn.A0H : null;
        Function0 function0 = irn.A0J;
        boolean z6 = irn.A0L;
        C43987Koe c43987KoeA00 = C43987Koe.A00(jwn, irn, 7);
        E42 e42 = new E42(i3, 8, function3);
        C43987Koe c43987KoeA002 = C43987Koe.A00(jwn, irn, 8);
        C36627Hac c36627Hac = new C36627Hac(27, jwn, irn);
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
        c38502INv.A02 = str2;
        c38502INv.A0B = z6;
        c38502INv.A03 = function0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC22354AkF.A0b(c38502INv, c41681s6AgU, c2h4A0V, c29x2);
    }

    public static final boolean A06(IRN irn) {
        List list = irn.A04;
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
        C2JG c2jgA00 = C2JB.A00(c479229a, C43597Ki2.A00);
        ImageAspectRatio imageAspectRatio = this.A02;
        int i = 6;
        if (imageAspectRatio == ImageAspectRatio.A03) {
            int i2 = this.A0G;
            if (i2 > 0 && i2 <= 6) {
                i = i2;
            }
        } else {
            i = 4;
        }
        List list = this.A04;
        List list2 = (List) C2J4.A00(c479229a, new C43367KeF(i, 0, this), new Object[]{list});
        C2JG c2jgA002 = C2JB.A00(c479229a, C43596Ki1.A00);
        c2jgA002.A00();
        C120855mo c120855mo = (C120855mo) C2J4.A00(c479229a, C43595Ki0.A00, new Object[0]);
        C36749Hce c36749Hce = new C36749Hce(this, 11);
        Object objA00 = C2J4.A00(c479229a, C43593Khy.A00, AbstractC22352AkD.A1a());
        C24750yX.A0C(objA00);
        C2JG c2jgA003 = C2JB.A00(c479229a, C43594Khz.A00);
        AbstractC51102Nw.A00(c479229a, new C29049DmB(c2jgA003, this, c120855mo, list2, null, 39), AnonymousClass001.A1Z(list2.size()));
        Integer numA0y = AbstractC36437HSs.A0y(list);
        JWN jwn = (JWN) AbstractC12100Xa.A0V(list);
        C2JI.A00(c479229a, C43764Kkm.A00(c120855mo, c2jgA003, this, 6), new Object[]{numA0y, jwn != null ? Boolean.valueOf(jwn.A01) : null, c2jgA003.A00()});
        Function3 function3A03 = AbstractC76923hg.A03(c479229a, new HT6(this, 41));
        Function1 function1A01 = AbstractC76923hg.A01(c479229a, C43992Kon.A01(this, 35));
        Function0 function0 = this.A0I;
        Function1 function1A012 = function0 != null ? AbstractC76923hg.A01(c479229a, C43992Kon.A01(function0, 36)) : null;
        Object objA002 = C2J4.A00(c479229a, C43750KkY.A00(this, 44), new Object[]{list});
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
            return new C81573qV(AbstractC22363AkO.A0Q(AbstractC22362AkN.A0Y(null, AbstractC165607oQ.A0r(0, jA0B2), 0, jA0B2), C0RG.A00, 100.0f, 0), new E4K(this, c2jgA00, c36749Hce, c120855mo, c2jgA003, c2jgA002, list2, 1, jA05));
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
        C43750KkY c43750KkYA00 = C43750KkY.A00(c2jgA003, 41);
        C2H6 c2h6A0f = AbstractC22352AkD.A0f(jA05);
        long jA04 = AbstractC165617oR.A04();
        C4FK c4fk = C120885mr.A0S;
        C41681s6 c41681s6 = c479229a.A06;
        AnonymousClass050 anonymousClass050 = c41681s6.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z = anonymousClass050.A0Y;
        C120895ms c120895ms = new C120895ms(c41681s6);
        C120895ms.A03(c120895ms, list, C43911KnL.A00, C43912KnM.A00, null, new C44006Kp1(1, c29xA003, this, function3A03, function1A01, function1A012, c2jgA002, objA002, objA00));
        return new C120995n2(c4fk, null, null, c36749Hce, null, c29xA0X, null, AnonymousClass657.A02(c41681s6, c77983jn, AbstractC165617oR.A02(c479229a, jA04), z), c120895ms.A01, c120855mo, null, null, null, null, null, c2h6A0f, null, null, null, 2, null, null, null, null, c43750KkYA00, null, null, true, true, true, false, true, false, false);
    }
}
