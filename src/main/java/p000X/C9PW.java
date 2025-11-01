package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.9PW */
/* loaded from: classes5.dex */
public final class C9PW extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A02;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A03;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A04;

    public C9PW() {
        super("Rectangle");
        this.A00 = 0;
        this.A01 = 0;
        this.A02 = 0;
        this.A03 = 0;
        this.A04 = 15;
    }

    public static C195319Je A05(C41681s6 c41681s6) {
        C9PW c9pw = new C9PW();
        C195319Je c195319Je = new C195319Je(c9pw, c41681s6, 0, 0);
        c195319Je.A00 = c9pw;
        c195319Je.A01 = c41681s6;
        return c195319Je;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        int i = this.A02;
        int i2 = this.A01;
        int i3 = this.A03;
        int i4 = this.A00;
        int i5 = this.A04;
        C24750yX.A0G(c41681s6, 0);
        AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
        c49312FhA05.A2S(new HXF(i3, i4, i5, i, i2, false));
        c49312FhA05.A0R();
        c49312FhA05.A0Q();
        c49312FhA05.A1y(AnonymousClass277.LEFT, 0);
        c49312FhA05.A1y(AnonymousClass277.TOP, 0);
        c49312FhA05.A1y(AnonymousClass277.RIGHT, 0);
        c49312FhA05.A1y(AnonymousClass277.BOTTOM, 0);
        anonymousClass273A00.A2P(c49312FhA05.A2N());
        if (C18P.A0K() == null || !C18N.A1X(C1CO.A03(), 72341809206402798L)) {
            anonymousClass273A00.A15(0);
        }
        return anonymousClass273A00.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Integer.valueOf(this.A00), 0, 0, 0, 0, Integer.valueOf(this.A01), Integer.valueOf(this.A02), Integer.valueOf(this.A03), 0, Integer.valueOf(this.A04)};
    }
}
