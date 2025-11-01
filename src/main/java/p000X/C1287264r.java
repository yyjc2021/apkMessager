package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.64r */
/* loaded from: classes4.dex */
public final class C1287264r extends AbstractC63432tz {
    public static final int A03 = AbstractC81593qX.A02(24.0f);
    public static final EnumC49622Gn A04 = EnumC49622Gn.CENTER;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC49622Gn A02;

    public C1287264r() {
        super("ProgressSpinnerComponent");
        this.A02 = A04;
        this.A01 = A03;
    }

    public static C1287364s A05(C41681s6 c41681s6) {
        C1287264r c1287264r = new C1287264r();
        C1287364s c1287364s = new C1287364s(c1287264r, c41681s6, 0, 0);
        c1287364s.A01 = c1287264r;
        c1287364s.A00 = c41681s6;
        return c1287364s;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        c45111yWA00.A03(C53582a8.class, new C53582a8(262644498145293L));
        return c45111yWA00;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        int i = this.A01;
        EnumC49622Gn enumC49622Gn = this.A02;
        int i2 = this.A00;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A0Z(0.0f);
        c26uA01.A2Q(C28u.FLEX_START);
        c26uA01.A2S(enumC49622Gn);
        c26uA01.A2R(C28u.CENTER);
        c26uA01.A21(AnonymousClass277.VERTICAL, C01882._name_removed__res_0x7f19001b);
        C1071951t c1071951tA05 = C1071851s.A05(c41681s6, 0);
        c1071951tA05.A2P(i2);
        c1071951tA05.A0Z(0.0f);
        c1071951tA05.A1J(i);
        c1071951tA05.A19(i);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            c1071951tA05.A0D();
        }
        c26uA01.A2P(c1071951tA05.A01);
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Integer.valueOf(this.A00), this.A02, Integer.valueOf(this.A01), Integer.valueOf(C01882._name_removed__res_0x7f19001b)};
    }
}
