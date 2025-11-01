package p000X;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.IPg, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38539IPg extends C1H4 {
    public final long A00;
    public final C29X A01;
    public final C28u A02;
    public final EnumC49622Gn A03;
    public final Integer A04;
    public final Function1 A05;

    public C38539IPg(C29X c29x, C28u c28u, EnumC49622Gn enumC49622Gn, Integer num, Function1 function1, long j) {
        C24750yX.A0G(num, 3);
        this.A02 = c28u;
        this.A04 = num;
        this.A03 = enumC49622Gn;
        this.A00 = j;
        this.A01 = c29x;
        this.A05 = function1;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) throws IOException {
        AnonymousClass271 anonymousClass271A0q;
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C42497K9v c42497K9v = new C42497K9v();
        c42497K9v.A00 = c41681s6A0N;
        c42497K9v.A01 = arrayListA0t;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A05.invoke(c42497K9v);
        C03G c03gA0x = AbstractC22352AkD.A0x();
        List listA0j = AbstractC12100Xa.A0j(c42497K9v.A01);
        c03gA0x.element = listA0j;
        if (listA0j.isEmpty()) {
            return null;
        }
        long j = this.A00;
        if (AbstractC165617oR.A02(c479229a, j) > 0) {
            int iIntValue = this.A04.intValue();
            if (iIntValue == 0) {
                C29Y c29y = C29X.A02;
                Integer num = C0RG.A0C;
                anonymousClass271A0q = C2H5.A0q(c41681s6A0N, C61682qx.A00(C61672qw.A00(null, num, 0.0f, 1), num, 0, j));
            } else {
                if (iIntValue != 1) {
                    throw C18N.A16();
                }
                C29Y c29y2 = C29X.A02;
                anonymousClass271A0q = C2H5.A0q(c41681s6A0N, C61682qx.A00(C61672qw.A00(null, C0RG.A0C, 0.0f, 1), C0RG.A00, 0, j));
            }
            Iterable iterable = (Iterable) c03gA0x.element;
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            int i = 0;
            for (Object obj : iterable) {
                int i2 = i + 1;
                if (i < 0) {
                    AbstractC16250gj.A1L();
                    throw C0RU.createAndThrow();
                }
                AbstractC11850Vz.A05(i == 0 ? C24750yX.A07(obj) : AbstractC16250gj.A1H(anonymousClass271A0q, (C1GB) obj), arrayListA0t2);
                i = i2;
            }
            c03gA0x.element = arrayListA0t2;
        }
        HV6 hv6 = new HV6(c03gA0x, 44);
        C29X c29x = this.A01;
        C61692qy c61692qyA0t = AbstractC165607oQ.A0t(C0RG.A0C, false, 2);
        if (c29x == C29X.A02) {
            c29x = null;
        }
        C29X c29xA0d = AbstractC165607oQ.A0d(c29x, c61692qyA0t);
        int iIntValue2 = this.A04.intValue();
        if (iIntValue2 == 0) {
            C28u c28u = this.A02;
            EnumC49622Gn enumC49622Gn = this.A03;
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
            hv6.invoke(c2h4A0V);
            return C2H5.A0L(c41681s6A0N, c2h4A0V, c29xA0d, c28u, enumC49622Gn);
        }
        if (iIntValue2 != 1) {
            throw C18N.A16();
        }
        C28u c28u2 = this.A02;
        EnumC49622Gn enumC49622Gn2 = this.A03;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6A0N);
        hv6.invoke(c2h4A0V2);
        return C2H5.A0m(c41681s6A0N, c2h4A0V2, c29xA0d, c28u2, enumC49622Gn2);
    }
}
