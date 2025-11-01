package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$style.C01942;

@Deprecated
/* loaded from: classes8.dex */
public final class IUD extends AbstractC63432tz {
    public static final CallerContext A08 = CallerContext.A0B("FigCardFooterComponentSpec.class");
    public static final EnumC39738Iu7 A09 = EnumC39738Iu7.A02;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public J0H A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC39738Iu7 A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public CharSequence A05;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A06;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A07;

    public IUD() {
        super("FigCardFooterComponent");
        this.A00 = 0;
        this.A07 = true;
        this.A01 = 0;
        this.A04 = A09;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC22364AkP.A0P(c45111yW);
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0127  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        boolean z;
        C1GB c1gbA0T;
        C1GB c1gbA0T2;
        EnumC39738Iu7 enumC39738Iu7;
        FbUserSession fbUserSession = this.A02;
        CharSequence charSequence = this.A05;
        int i = this.A01;
        int i2 = this.A00;
        EnumC39738Iu7 enumC39738Iu72 = this.A04;
        J0H j0h = this.A03;
        boolean z2 = this.A07;
        boolean z3 = this.A06;
        C24750yX.A0G(c41681s6, 0);
        C18O.A1N(fbUserSession, 1, enumC39738Iu72);
        if (charSequence != null && charSequence.length() != 0 && (i == 1 || i == 2)) {
            ((C0NH) C272118f.A01(65727)).DBR("FDS CL", "SEE_ALL and SEE_MORE card footer types should not include a 'title'");
        }
        if (j0h == null || !(i == 1 || i == 2)) {
            z = true;
            if (i != 0) {
            }
            String strA0t = "";
            if (i != 0) {
                if (charSequence == null) {
                }
                AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
                anonymousClass273A00.A16(C01903.fig_transparent_background_with_pressed_state);
                anonymousClass273A00.A0K();
                anonymousClass273A00.A2Q(C28u.FLEX_START);
                anonymousClass273A00.A2U();
                anonymousClass273A00.A2V();
                anonymousClass273A00.A10(12.0f);
                anonymousClass273A00.A1A(C01882._name_removed__res_0x7f19001a);
                if (z2) {
                    C37912I0f c37912I0f = new C37912I0f(c41681s6);
                    c37912I0f.AUx(0.0f);
                    c37912I0f.A0j(C2GD.ABSOLUTE);
                    c37912I0f.A0f(AnonymousClass277.TOP, 0.0f);
                    c37912I0f.A0f(AnonymousClass277.START, 0.0f);
                    c37912I0f.A0f(AnonymousClass277.END, 0.0f);
                    c1gbA0T = c37912I0f.A0T(A08);
                } else {
                    c1gbA0T = null;
                }
                anonymousClass273A00.A2P(c1gbA0T);
                if (z3) {
                    C37912I0f c37912I0f2 = new C37912I0f(c41681s6);
                    c37912I0f2.AUx(0.0f);
                    c37912I0f2.A0j(C2GD.ABSOLUTE);
                    c37912I0f2.A0f(AnonymousClass277.BOTTOM, 0.0f);
                    c37912I0f2.A0f(AnonymousClass277.START, 0.0f);
                    c37912I0f2.A0f(AnonymousClass277.END, 0.0f);
                    c1gbA0T2 = c37912I0f2.A0T(A08);
                } else {
                    c1gbA0T2 = null;
                }
                anonymousClass273A00.A2P(c1gbA0T2);
                anonymousClass273A00.A2O(z ? AbstractC40403JCu.A00(j0h, enumC39738Iu72, c41681s6, i, i2) : null);
                enumC39738Iu7 = EnumC39738Iu7.A03;
                int i3 = C01942._name_removed__res_0x7f1f0406;
                if (enumC39738Iu72 == enumC39738Iu7) {
                    i3 = C01942._name_removed__res_0x7f1f03fb;
                }
                C2IM c2imA05 = C2IK.A05(c41681s6, i3);
                c2imA05.A36(false);
                c2imA05.A34(charSequence);
                c2imA05.A2W();
                c2imA05.A31(EnumC49722Gy.A03);
                c2imA05.A37(true);
                c2imA05.A39(false);
                c2imA05.A2R();
                c2imA05.A0Z(0.0f);
                c2imA05.A0Y(0.0f);
                c2imA05.A2q(0);
                c2imA05.A1A(C01882._name_removed__res_0x7f19001a);
                c2imA05.A1B(4);
                anonymousClass273A00.A2O(c2imA05);
                anonymousClass273A00.A2O(z ? null : AbstractC40403JCu.A00(j0h, enumC39738Iu72, c41681s6, i, i2));
                anonymousClass273A00.A2L(charSequence);
                AbstractC165607oQ.A1M(anonymousClass273A00);
                C1GB c1gbA2N = anonymousClass273A00.A2N();
                C24750yX.A0C(c1gbA2N);
                return c1gbA2N;
            }
            strA0t = C18N.A0t(c41681s6.A0C, i != 1 ? 2132022770 : 2132022769);
            charSequence = strA0t;
            AnonymousClass273 anonymousClass273A002 = AbstractC474926y.A00(c41681s6);
            anonymousClass273A002.A16(C01903.fig_transparent_background_with_pressed_state);
            anonymousClass273A002.A0K();
            anonymousClass273A002.A2Q(C28u.FLEX_START);
            anonymousClass273A002.A2U();
            anonymousClass273A002.A2V();
            anonymousClass273A002.A10(12.0f);
            anonymousClass273A002.A1A(C01882._name_removed__res_0x7f19001a);
            if (z2) {
            }
            anonymousClass273A002.A2P(c1gbA0T);
            if (z3) {
            }
            anonymousClass273A002.A2P(c1gbA0T2);
            anonymousClass273A002.A2O(z ? AbstractC40403JCu.A00(j0h, enumC39738Iu72, c41681s6, i, i2) : null);
            enumC39738Iu7 = EnumC39738Iu7.A03;
            int i32 = C01942._name_removed__res_0x7f1f0406;
            if (enumC39738Iu72 == enumC39738Iu7) {
            }
            C2IM c2imA052 = C2IK.A05(c41681s6, i32);
            c2imA052.A36(false);
            c2imA052.A34(charSequence);
            c2imA052.A2W();
            c2imA052.A31(EnumC49722Gy.A03);
            c2imA052.A37(true);
            c2imA052.A39(false);
            c2imA052.A2R();
            c2imA052.A0Z(0.0f);
            c2imA052.A0Y(0.0f);
            c2imA052.A2q(0);
            c2imA052.A1A(C01882._name_removed__res_0x7f19001a);
            c2imA052.A1B(4);
            anonymousClass273A002.A2O(c2imA052);
            anonymousClass273A002.A2O(z ? null : AbstractC40403JCu.A00(j0h, enumC39738Iu72, c41681s6, i, i2));
            anonymousClass273A002.A2L(charSequence);
            AbstractC165607oQ.A1M(anonymousClass273A002);
            C1GB c1gbA2N2 = anonymousClass273A002.A2N();
            C24750yX.A0C(c1gbA2N2);
            return c1gbA2N2;
        }
        j0h = null;
        z = false;
        String strA0t2 = "";
        if (i != 0) {
        }
        charSequence = strA0t2;
        AnonymousClass273 anonymousClass273A0022 = AbstractC474926y.A00(c41681s6);
        anonymousClass273A0022.A16(C01903.fig_transparent_background_with_pressed_state);
        anonymousClass273A0022.A0K();
        anonymousClass273A0022.A2Q(C28u.FLEX_START);
        anonymousClass273A0022.A2U();
        anonymousClass273A0022.A2V();
        anonymousClass273A0022.A10(12.0f);
        anonymousClass273A0022.A1A(C01882._name_removed__res_0x7f19001a);
        if (z2) {
        }
        anonymousClass273A0022.A2P(c1gbA0T);
        if (z3) {
        }
        anonymousClass273A0022.A2P(c1gbA0T2);
        anonymousClass273A0022.A2O(z ? AbstractC40403JCu.A00(j0h, enumC39738Iu72, c41681s6, i, i2) : null);
        enumC39738Iu7 = EnumC39738Iu7.A03;
        int i322 = C01942._name_removed__res_0x7f1f0406;
        if (enumC39738Iu72 == enumC39738Iu7) {
        }
        C2IM c2imA0522 = C2IK.A05(c41681s6, i322);
        c2imA0522.A36(false);
        c2imA0522.A34(charSequence);
        c2imA0522.A2W();
        c2imA0522.A31(EnumC49722Gy.A03);
        c2imA0522.A37(true);
        c2imA0522.A39(false);
        c2imA0522.A2R();
        c2imA0522.A0Z(0.0f);
        c2imA0522.A0Y(0.0f);
        c2imA0522.A2q(0);
        c2imA0522.A1A(C01882._name_removed__res_0x7f19001a);
        c2imA0522.A1B(4);
        anonymousClass273A0022.A2O(c2imA0522);
        anonymousClass273A0022.A2O(z ? null : AbstractC40403JCu.A00(j0h, enumC39738Iu72, c41681s6, i, i2));
        anonymousClass273A0022.A2L(charSequence);
        AbstractC165607oQ.A1M(anonymousClass273A0022);
        C1GB c1gbA2N22 = anonymousClass273A0022.A2N();
        C24750yX.A0C(c1gbA2N22);
        return c1gbA2N22;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, Integer.valueOf(this.A00), null, this.A02, C18N.A0g(), Boolean.valueOf(this.A06), Boolean.valueOf(this.A07), this.A05, AbstractC93734aB.A10(), Integer.valueOf(this.A01), this.A04};
    }
}
