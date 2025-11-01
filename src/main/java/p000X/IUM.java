package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$dimen.C01882;

/* loaded from: classes8.dex */
public final class IUM extends AbstractC63432tz {
    public static final int A03 = AbstractC81593qX.A02(24.0f);
    public static final EnumC49622Gn A04 = EnumC49622Gn.CENTER;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC49622Gn A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A02;

    public IUM() {
        super("ProgressSpinnerDupComponent");
        this.A01 = A04;
        this.A00 = A03;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        AbstractC36437HSs.A1R(c45111yWA00, 262644498145293L);
        return c45111yWA00;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        C56272fF c56272fF;
        int i;
        int i2 = c89744Gn.A01;
        if (i2 != -1932591986) {
            if (i2 == -1048037474) {
                C1GB.A04(c89744Gn, obj);
                return null;
            }
            if (i2 == 1803022739) {
                c56272fF = (C56272fF) c89744Gn.A03[0];
                i = c56272fF.A00 + 1;
            }
            return null;
        }
        c56272fF = (C56272fF) c89744Gn.A03[0];
        i = c56272fF.A00 - 1;
        c56272fF.A00 = i;
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        int i = this.A00;
        EnumC49622Gn enumC49622Gn = this.A01;
        String str = this.A02;
        Object objA01 = C272118f.A01(67648);
        C26u c26uA0g = AbstractC36436HSr.A0g(c41681s6, 0);
        c26uA0g.A0L();
        c26uA0g.A2Q(C28u.FLEX_START);
        c26uA0g.A2S(enumC49622Gn);
        c26uA0g.A2U();
        c26uA0g.A1r(AnonymousClass277.VERTICAL);
        c26uA0g.A2A(str);
        IV8 iv8 = new IV8();
        IG1 ig1 = new IG1(iv8, c41681s6, 0, 0);
        ig1.A01 = iv8;
        ig1.A00 = c41681s6;
        ig1.A0L();
        ig1.A1J(i);
        ig1.A19(i);
        ig1.A1l(c41681s6.A0G(IUM.class, "ProgressSpinnerDupComponent", new Object[]{objA01}, 1803022739));
        ig1.A1f(c41681s6.A0G(IUM.class, "ProgressSpinnerDupComponent", new Object[]{objA01}, -1932591986));
        ig1.A0D();
        return AbstractC165607oQ.A0X(c26uA0g, ig1.A01);
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{AbstractC93734aB.A10(), this.A01, Integer.valueOf(this.A00), this.A02, Integer.valueOf(C01882._name_removed__res_0x7f19001b)};
    }
}
