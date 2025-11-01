package p000X;

import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.Jnh */
/* loaded from: classes8.dex */
public abstract class AbstractC41794Jnh {
    public C40802JTd A00;
    public C29X A01;

    public static AbstractC41794Jnh A0H(AbstractC41794Jnh abstractC41794Jnh, Integer num, Object obj, int i) {
        return abstractC41794Jnh.A0J(null, new C29X(null, new C61692qy(num, obj, i)));
    }

    public static void A0I(C40802JTd c40802JTd, AbstractC41794Jnh abstractC41794Jnh, C29X c29x) {
        abstractC41794Jnh.A01 = c29x;
        abstractC41794Jnh.A00 = c40802JTd;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public AbstractC41794Jnh A0J(C40802JTd c40802JTd, C29X c29x) {
        if (this instanceof I1K) {
            C24750yX.A0G(c29x, 0);
            C29X c29xA00 = this.A01.A00(c29x);
            if (c40802JTd == null) {
                c40802JTd = this.A00;
            }
            I1J i1j = I1K.A00;
            C24750yX.A0G(c40802JTd, 2);
            I1K i1k = new I1K();
            A0I(c40802JTd, i1k, c29xA00);
            return i1k;
        }
        boolean z = this instanceof HTO;
        C24750yX.A0G(c29x, 0);
        C29X c29xA002 = this.A01.A00(c29x);
        if (z) {
            if (c40802JTd == null) {
                c40802JTd = this.A00;
            }
            I1H i1h = HTO.A00;
            C24750yX.A0G(c40802JTd, 2);
            HTO hto = new HTO();
            A0I(c40802JTd, hto, c29xA002);
            return hto;
        }
        if (c40802JTd == null) {
            c40802JTd = this.A00;
        }
        I1G i1g = I1L.A00;
        C24750yX.A0G(c40802JTd, 2);
        I1L i1l = new I1L();
        A0I(c40802JTd, i1l, c29xA002);
        return i1l;
    }

    public final AbstractC41794Jnh A0K(EnumC49692Gu enumC49692Gu) {
        C29Y c29y = C29X.A02;
        return A0H(this, C0RG.A0j, Integer.valueOf(enumC49692Gu.asInt), 0);
    }

    public final AbstractC41794Jnh A0L(CharSequence charSequence) {
        C29Y c29y = C29X.A02;
        C29X c29xA01 = C61692qy.A01(null, C0RG.A0N, charSequence, 0);
        C40802JTd c40802JTd = this.A00;
        Map map = c40802JTd.A04;
        CharSequence charSequence2 = c40802JTd.A02;
        C11760Vo c11760Vo = c40802JTd.A00;
        Boolean bool = c40802JTd.A01;
        C40802JTd c40802JTd2 = new C40802JTd();
        c40802JTd2.A04 = map;
        c40802JTd2.A03 = charSequence;
        c40802JTd2.A02 = charSequence2;
        c40802JTd2.A00 = c11760Vo;
        c40802JTd2.A01 = bool;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return A0J(c40802JTd2, c29xA01);
    }

    public final AbstractC41794Jnh A0M(Object obj) {
        C29Y c29y = C29X.A02;
        return A0H(this, C0RG.A0D, obj, 2);
    }

    public final AbstractC41794Jnh A0N(String str) {
        C29Y c29y = C29X.A02;
        return A0H(this, C0RG.A08, str, 2);
    }
}
