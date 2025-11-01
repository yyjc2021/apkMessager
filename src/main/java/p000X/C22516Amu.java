package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import redex.C$StoreFenceHelper;

/* renamed from: X.Amu, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22516Amu extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.COLOR)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A02;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A03;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A04;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A05;
    public C52052Sj A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C22423AlN A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C22423AlN A09;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C22423AlN A0A;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C142506lZ A0B;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0C;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0D;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0E;

    public C22516Amu() {
        super("GalleryActionButtonsContainer");
    }

    public static final AnonymousClass271 A05(C41681s6 c41681s6, @Prop FbUserSession fbUserSession, @Prop(resType = EnumC680238d.COLOR) int i, @Prop boolean z, @Prop boolean z2, @Prop MigColorScheme migColorScheme, @Prop boolean z3, @Prop(optional = true) C89744Gn c89744Gn, @Prop(optional = true) C89744Gn c89744Gn2, @Prop(optional = true) C89744Gn c89744Gn3, @Prop(optional = true) C89744Gn c89744Gn4, boolean z4, boolean z5, boolean z6, int i2) throws Resources.NotFoundException {
        boolean z7;
        long jA04;
        int iAk6;
        int iB7S;
        long jA042;
        C24656BjJ c24656BjJ;
        C24709BkA c24709BkA;
        C24709BkA c24709BkA2;
        String strA0Q;
        C18O.A1N(fbUserSession, 1, migColorScheme);
        long jA08 = AbstractC165617oR.A08(c41681s6, C01882._name_removed__res_0x7f19001f);
        if (z && z4 && c89744Gn4 != null) {
            z7 = true;
            jA04 = jA08;
        } else {
            z7 = false;
            jA04 = AbstractC165617oR.A04();
        }
        long jA043 = z7 ? jA08 : AbstractC165617oR.A04();
        long jA044 = (z6 || z4) ? jA08 : AbstractC165617oR.A04();
        long jA045 = z5 ? jA08 : AbstractC165617oR.A04();
        long jA046 = z4 ? jA08 : AbstractC165617oR.A04();
        if (!z5 && !z6 && !z7) {
            jA08 = AbstractC165617oR.A04();
        }
        if (z3) {
            iAk6 = migColorScheme.Ak6();
            iB7S = migColorScheme.B7S();
            jA042 = AbstractC22359AkK.A06();
        } else {
            iAk6 = -1;
            iB7S = C0BV.A01(-1) ? -1 : -16777216;
            jA042 = AbstractC165617oR.A04();
        }
        C24709BkA c24709BkA3 = null;
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A21(AnonymousClass277.HORIZONTAL, C01882._name_removed__res_0x7f190014);
        anonymousClass273A01.A0T();
        if (!z7) {
            c24656BjJ = null;
        } else {
            if (c89744Gn4 == null) {
                throw AnonymousClass001.A0O();
            }
            C29Y c29y = C29X.A02;
            C29X c29xA00 = C61682qx.A00(C61682qx.A00(null, C0RG.A0H, 0, jA042), C0RG.A0F, 0, jA04);
            c24656BjJ = new C24656BjJ();
            c24656BjJ.A05 = z2;
            c24656BjJ.A02 = c89744Gn4;
            c24656BjJ.A04 = migColorScheme;
            c24656BjJ.A00 = iAk6;
            c24656BjJ.A01 = iB7S;
            c24656BjJ.A03 = c29xA00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        anonymousClass273A01.A2P(c24656BjJ);
        if (z5) {
            String strA0k = AbstractC93744aC.A0k(AbstractC165607oQ.A09(c41681s6), 2132022994);
            C29Y c29y2 = C29X.A02;
            C29X c29xA0X = AbstractC165627oS.A0X(c41681s6, AbstractC165637oT.A0T(AbstractC22362AkN.A0S(C61682qx.A00(C61682qx.A00(null, C0RG.A0H, 0, jA042), C0RG.A0E, 0, jA043), AbstractC165607oQ.A0s(C0RG.A0F, 0, jA044), 1.0f, 1), C0RG.A08, "container_view_key"), EnumC51922Rv.LOCAL, "edit_button");
            c24709BkA = new C24709BkA();
            c24709BkA.A03 = fbUserSession;
            c24709BkA.A06 = strA0k;
            c24709BkA.A04 = c89744Gn;
            c24709BkA.A05 = c29xA0X;
            c24709BkA.A00 = iAk6;
            c24709BkA.A02 = iB7S;
            c24709BkA.A01 = 503316480;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            c24709BkA = null;
        }
        anonymousClass273A01.A2P(c24709BkA);
        if (z6) {
            String strA0k2 = AbstractC93744aC.A0k(AbstractC165607oQ.A09(c41681s6), 2132022986);
            C29Y c29y3 = C29X.A02;
            C29X c29xA0X2 = AbstractC165627oS.A0X(c41681s6, AbstractC165637oT.A0T(AbstractC22361AkM.A0I(C61682qx.A00(C61682qx.A00(C61682qx.A00(null, C0RG.A0H, 0, jA042), C0RG.A0E, 0, jA045), C0RG.A0F, 0, jA046)), C0RG.A08, "add_to_key"), EnumC51922Rv.LOCAL, "add_to_button");
            c24709BkA2 = new C24709BkA();
            c24709BkA2.A03 = fbUserSession;
            c24709BkA2.A06 = strA0k2;
            c24709BkA2.A04 = c89744Gn3;
            c24709BkA2.A05 = c29xA0X2;
            c24709BkA2.A00 = iAk6;
            c24709BkA2.A02 = iB7S;
            c24709BkA2.A01 = 503316480;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            c24709BkA2 = null;
        }
        anonymousClass273A01.A2P(c24709BkA2);
        if (z4) {
            if (i2 <= 1) {
                strA0Q = AbstractC22353AkE.A0w(c41681s6, 2132023002);
            } else {
                strA0Q = c41681s6.A0Q(2132023003, AnonymousClass001.A1Z(i2));
                C24750yX.A0F(strA0Q);
            }
            C29Y c29y4 = C29X.A02;
            C29X c29xA0X3 = AbstractC165627oS.A0X(c41681s6, AbstractC165637oT.A0T(AbstractC22361AkM.A0I(C61682qx.A00(C61682qx.A00(null, C0RG.A0H, 0, jA042), C0RG.A0E, 0, jA08)), C0RG.A08, "send_button_key"), EnumC51922Rv.LOCAL, "send_button");
            int i3 = C0BV.A01(i) ? -1 : -16777216;
            c24709BkA3 = new C24709BkA();
            c24709BkA3.A03 = fbUserSession;
            c24709BkA3.A06 = strA0Q;
            c24709BkA3.A04 = c89744Gn2;
            c24709BkA3.A05 = c29xA0X3;
            c24709BkA3.A00 = i;
            c24709BkA3.A02 = i3;
            c24709BkA3.A01 = Integer.MAX_VALUE;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        return AbstractC22352AkD.A0S(c24709BkA3, anonymousClass273A01);
    }

    @Override // p000X.AbstractC63432tz
    public AbstractC51872Rq A0P(C41681s6 c41681s6) {
        EnumC51922Rv enumC51922Rv = AbstractC51872Rq.A04;
        C51932Rw c51932RwA01 = AbstractC51872Rq.A01(enumC51922Rv, "add_to_button", "edit_button", "send_button");
        AbstractC22352AkD.A1L(c51932RwA01);
        AbstractC22358AkJ.A1J(c51932RwA01);
        C51932Rw c51932RwA012 = AbstractC51872Rq.A01(enumC51922Rv, "send_button", "add_to_button");
        c51932RwA012.A06(C2IU.A06, C2IU.A07);
        return AbstractC22357AkI.A0K(c51932RwA01, c51932RwA012);
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC165637oT.A0W(c45111yW);
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C22519Amx c22519Amx = (C22519Amx) C1GB.A01(c41681s6).A00();
        return A05(c41681s6, this.A01, this.A00, this.A0E, this.A0C, this.A07, this.A0D, this.A03, this.A04, this.A02, this.A05, c22519Amx.A03, c22519Amx.A02, c22519Amx.A01, c22519Amx.A00);
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C22519Amx();
    }

    @Override // p000X.AbstractC63432tz
    public Object A0o(C52052Sj c52052Sj, Object obj, Object[] objArr) {
        if (c52052Sj.A02 == -1203683575) {
            C41681s6 c41681s6 = c52052Sj.A00;
            C4BA c4ba = c52052Sj.A01;
            int i = ((C27197CqS) obj).A00;
            C22516Amu c22516Amu = (C22516Amu) c4ba;
            C142506lZ c142506lZ = c22516Amu.A0B;
            C22423AlN c22423AlN = c22516Amu.A09;
            C22423AlN c22423AlN2 = c22516Amu.A08;
            C22423AlN c22423AlN3 = c22516Amu.A0A;
            C24750yX.A0G(c41681s6, 0);
            AbstractC22363AkO.A1U(c142506lZ, c22423AlN, c22423AlN2, c22423AlN3);
            if (c41681s6.A02 != null) {
                c41681s6.A0S(AbstractC22352AkD.A0U(new Object[]{c142506lZ, Integer.valueOf(i), c22423AlN, c22423AlN2, c22423AlN3}, 0), "updateState:GalleryActionButtonsContainer.onUpdateSelectionState");
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public void A0q(C41681s6 c41681s6, C44501xT c44501xT) {
        C52052Sj c52052Sj = this.A06;
        if (c52052Sj != null) {
            AbstractC22355AkG.A1I(c41681s6, c52052Sj, this, c44501xT);
        }
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A03, this.A01, this.A0B, Boolean.valueOf(this.A0C), this.A08, this.A09, this.A0A, this.A07, this.A04, Boolean.valueOf(this.A0D), Boolean.valueOf(this.A0E), Integer.valueOf(this.A00), this.A05};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
