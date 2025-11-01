package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.Bv1, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25339Bv1 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC21943Ad2 A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C6Xc A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C8X8 A04;

    public C25339Bv1() {
        super("ContactNullStateMerlinComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        CS7[] cs7Arr;
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == 1611659444) {
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq = c1gf.A01;
            C41681s6 c41681s6 = c1gf.A00;
            C25339Bv1 c25339Bv1 = (C25339Bv1) c4aq;
            FbUserSession fbUserSession = c25339Bv1.A00;
            InterfaceC21943Ad2 interfaceC21943Ad2 = c25339Bv1.A02;
            C8X8 c8x8 = c25339Bv1.A04;
            C6Xc c6Xc = c25339Bv1.A03;
            C24750yX.A0G(c41681s6, 0);
            AbstractC165637oT.A11(1, fbUserSession, interfaceC21943Ad2, c6Xc);
            if (c8x8 != null) {
                cs7Arr = !c8x8.A03 ? new CS7[]{C8X8.A00(c8x8)} : null;
            }
            String strBLr = interfaceC21943Ad2.BLr();
            c6Xc.A05(new C28042DJn(CKK.A02, strBLr, null, C17700kr.A00, cs7Arr, 0, ((InterfaceC17960lN) C272118f.A01(131160)).now()));
            return null;
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C1GB c1gb = this.A01;
        C24750yX.A0I(c41681s6, c1gb);
        C2GO c2goA0e = AbstractC165607oQ.A0e(c1gb, c41681s6);
        c2goA0e.A1l(c41681s6.A0E(C25339Bv1.class, "ContactNullStateMerlinComponent", 1611659444));
        return c2goA0e.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A00, this.A04, this.A03, this.A02};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C25339Bv1 c25339Bv1 = (C25339Bv1) super.makeShallowCopy();
        c25339Bv1.A01 = AbstractC93754aD.A0R(c25339Bv1.A01);
        return c25339Bv1;
    }
}
