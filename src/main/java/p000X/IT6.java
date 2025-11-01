package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* loaded from: classes8.dex */
public final class IT6 extends AbstractC63432tz {

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A01;

    public IT6() {
        super("TTRCAwareLoadingComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1932591986) {
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq = c1gf.A01;
            C41681s6 c41681s6 = c1gf.A00;
            c41681s6.A0I();
            String str = ((IT6) c4aq).A01;
            C4D5 c4d5 = (C4D5) c41681s6.A0L(InterfaceC140006gt.class);
            if (c4d5 != null) {
                c4d5.DD5(str);
                return null;
            }
        } else if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        c41681s6.A0I();
        C2GO c2goA0e = AbstractC165607oQ.A0e(this.A00, c41681s6);
        c2goA0e.A0L();
        c2goA0e.A1f(c41681s6.A09(IT6.class, "TTRCAwareLoadingComponent"));
        c2goA0e.A0Q();
        return c2goA0e.A2N();
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new IW6();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        String str = this.A01;
        C4D5 c4d5 = (C4D5) c41681s6.A0L(InterfaceC140006gt.class);
        if (c4d5 != null) {
            c4d5.A7e(str);
        }
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A00};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        IT6 it6 = (IT6) super.makeShallowCopy();
        it6.A00 = AbstractC93754aD.A0R(it6.A00);
        return it6;
    }
}
