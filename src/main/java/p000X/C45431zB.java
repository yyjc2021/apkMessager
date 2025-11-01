package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.1zB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C45431zB extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C0X0 A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C42271tO A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C42271tO A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC34711eb A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C4C3 A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A07;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC78183kB A08;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A09;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0A;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0B;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0C;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0D;
    public static final int A0E = EnumC45451zD.A03.A00();
    public static final EnumC45481zG A0G = EnumC45481zG.A07;
    public static final C42271tO A0F = C42271tO.A02;

    public C45431zB() {
        super("TabToolbar");
        this.A04 = A0F;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C26T A05(C41681s6 c41681s6, @Prop FbUserSession fbUserSession, @Prop ImmutableList immutableList, @Prop MigColorScheme migColorScheme, @Prop boolean z, @Prop(optional = true) EnumC34711eb enumC34711eb, @Prop(optional = true) C42271tO c42271tO, @Prop(optional = true) C42271tO c42271tO2, @Prop(optional = true) InterfaceC78183kB interfaceC78183kB, @Prop(optional = true) C1GB c1gb, @Prop(optional = true) String str, @Prop(optional = true) boolean z2, @Prop(optional = true) boolean z3) {
        C1GB c1gbA2N;
        C26u c26uA01;
        Drawable drawableA00;
        int i;
        C1GB c1gbA2N2 = c1gb;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(immutableList, 2);
        C24750yX.A0G(migColorScheme, 3);
        C24750yX.A0G(c42271tO, 6);
        AbstractC272018e.A05(65909);
        C45761zk c45761zk = (C45761zk) C272118f.A01(16710);
        C41121qz c41121qz = (C41121qz) C272118f.A01(83029);
        C272118f.A01(68049);
        C45621zW c45621zW = (C45621zW) C272118f.A01(67738);
        if (c1gb == null) {
            if (str != null) {
                AnonymousClass207 anonymousClass207A05 = AnonymousClass206.A05(c41681s6);
                anonymousClass207A05.A2P(fbUserSession);
                anonymousClass207A05.A2R(migColorScheme);
                anonymousClass207A05.A2S(str);
                anonymousClass207A05.A01.A01 = enumC34711eb;
                anonymousClass207A05.A2Q(new C63552uG(fbUserSession, 2));
                c1gbA2N2 = anonymousClass207A05.A2N();
            } else {
                c1gbA2N2 = null;
            }
        }
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.START;
        float f = A0E;
        anonymousClass273A01.A1t(anonymousClass277, f);
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.END;
        anonymousClass273A01.A1t(anonymousClass2772, f);
        C28u c28u = C28u.CENTER;
        anonymousClass273A01.A2R(c28u);
        anonymousClass273A01.A0a(60.0f);
        if (C34831en.A00()) {
            if (!z2) {
                c1gbA2N = null;
                anonymousClass273A01.A2P(c1gbA2N);
                anonymousClass273A01.A2P(c1gbA2N2);
                int i2 = C479128z.A04;
                C29Y c29y = C29X.A02;
                C29X c29xA00 = AbstractC120875mq.A00(new C29X(new C29X(null, new C61672qw(C0RG.A01, 0.0f, 1)), new C61672qw(C0RG.A0C, 0.0f, 1)), z3 ? 0.34f : 1.0f);
                C479128z c479128z = new C479128z();
                c479128z.A00 = fbUserSession;
                c479128z.A03 = immutableList;
                c479128z.A02 = migColorScheme;
                c479128z.A01 = c29xA00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                anonymousClass273A01.A2P(c479128z);
                c26uA012.A2P(anonymousClass273A01.A00);
                c26uA012.A2F(false);
                if (z) {
                    AbstractC57732iG.A01(c26uA012, 2);
                }
                return c26uA012.A00;
            }
            Drawable drawableA0B = c45761zk.A0B(EnumC34131dQ.A2J, EnumC45771zl.SIZE_32, migColorScheme.B7P());
            C26u c26uA013 = C26D.A01(c41681s6, null, 0);
            C2GB c2gb = new C2GB(c41681s6, new C2G9());
            c2gb.A2R(fbUserSession);
            c2gb.A2S(1289053017);
            c2gb.A0p(32.0f);
            c2gb.A0a(32.0f);
            c2gb.A2P(0);
            c2gb.A2Q(migColorScheme.BCk());
            c2gb.A01.A00 = migColorScheme.B7P();
            c2gb.A25(C2GD.ABSOLUTE);
            c2gb.A1B(2);
            c26uA013.A2P(c2gb.A2N());
            C2GG c2ggA05 = C2GF.A05(c41681s6);
            c2ggA05.A2T(drawableA0B);
            c2ggA05.A2P(migColorScheme.B7P());
            c2ggA05.A2U(ImageView.ScaleType.CENTER_INSIDE);
            c2ggA05.A0p(32.0f);
            c2ggA05.A0a(32.0f);
            EnumC45451zD enumC45451zD = EnumC45451zD.A03;
            c2ggA05.A1s(anonymousClass2772, enumC45451zD.A00());
            c2ggA05.A1x(AnonymousClass277.ALL, enumC45451zD.A00());
            c26uA013.A2O(c2ggA05);
            C26T c26t = c26uA013.A00;
            c26uA01 = C26D.A01(c41681s6, null, 0);
            c26uA01.A2P(c26t);
            c26uA01.A1a(c41681s6.A06(C1GE.A03, C45431zB.class, "TabToolbar", null, -2130534783));
            c26uA01.A1g(null);
            c26uA01.A17(2132022423);
            c26uA01.A0a(60.0f);
            c26uA01.A2R(c28u);
            c26uA01.A2S(EnumC49622Gn.CENTER);
        } else if (z2) {
            Drawable drawableA0B2 = c45761zk.A0B(EnumC34131dQ.A2J, EnumC45771zl.SIZE_32, migColorScheme.B7P());
            C26u c26uA0132 = C26D.A01(c41681s6, null, 0);
            C2GB c2gb2 = new C2GB(c41681s6, new C2G9());
            c2gb2.A2R(fbUserSession);
            c2gb2.A2S(1289053017);
            c2gb2.A0p(32.0f);
            c2gb2.A0a(32.0f);
            c2gb2.A2P(0);
            c2gb2.A2Q(migColorScheme.BCk());
            c2gb2.A01.A00 = migColorScheme.B7P();
            c2gb2.A25(C2GD.ABSOLUTE);
            c2gb2.A1B(2);
            c26uA0132.A2P(c2gb2.A2N());
            C2GG c2ggA052 = C2GF.A05(c41681s6);
            c2ggA052.A2T(drawableA0B2);
            c2ggA052.A2P(migColorScheme.B7P());
            c2ggA052.A2U(ImageView.ScaleType.CENTER_INSIDE);
            c2ggA052.A0p(32.0f);
            c2ggA052.A0a(32.0f);
            EnumC45451zD enumC45451zD2 = EnumC45451zD.A03;
            c2ggA052.A1s(anonymousClass2772, enumC45451zD2.A00());
            c2ggA052.A1x(AnonymousClass277.ALL, enumC45451zD2.A00());
            c26uA0132.A2O(c2ggA052);
            C26T c26t2 = c26uA0132.A00;
            c26uA01 = C26D.A01(c41681s6, null, 0);
            c26uA01.A2P(c26t2);
            c26uA01.A1a(c41681s6.A06(C1GE.A03, C45431zB.class, "TabToolbar", null, -2130534783));
            c26uA01.A1g(null);
            c26uA01.A17(2132022423);
            c26uA01.A0a(60.0f);
            c26uA01.A2R(c28u);
            c26uA01.A2S(EnumC49622Gn.CENTER);
        } else {
            if (!c41121qz.A00()) {
                if (interfaceC78183kB == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                C22736Aqj c22736AqjA06 = C22735Aqi.A06(c41681s6);
                c22736AqjA06.A2R(fbUserSession);
                ((C2GA) c45621zW.A00.A00.get()).A01(C45621zW.A00(enumC34711eb), C2GH.INBOX_PROFILE_IMAGE, c42271tO);
                C53332Zj c53332ZjA05 = C53322Zi.A05(c41681s6);
                c53332ZjA05.A2P(fbUserSession);
                c53332ZjA05.A2Q(AbstractC53282Ze.A06);
                c53332ZjA05.A2R(migColorScheme);
                c53332ZjA05.A2S(interfaceC78183kB);
                c53332ZjA05.A0Z(0.0f);
                c53332ZjA05.A17(2132032964);
                c53332ZjA05.A28("android.widget.Button");
                C1GE c1ge = C1GE.A03;
                c53332ZjA05.A1a(c41681s6.A06(c1ge, C45431zB.class, "TabToolbar", null, 1154961974));
                c53332ZjA05.A01.A0B = "ProfileImage";
                c53332ZjA05.A1g(c41681s6.A06(c1ge, C45431zB.class, "TabToolbar", null, -411486533));
                c53332ZjA05.A2A("tabs-toolbar-profile-image");
                c22736AqjA06.A2S(c53332ZjA05.A2N());
                c22736AqjA06.A2T(c42271tO);
                c22736AqjA06.A2U(migColorScheme);
                c22736AqjA06.A01.A02 = ((AbstractC88894Cm) c22736AqjA06).A02.A05(A0G.resId);
                c22736AqjA06.A02.set(4);
                c22736AqjA06.A1s(anonymousClass2772, EnumC45451zD.A03.A00());
                c1gbA2N = c22736AqjA06.A2N();
                anonymousClass273A01.A2P(c1gbA2N);
                anonymousClass273A01.A2P(c1gbA2N2);
                int i22 = C479128z.A04;
                C29Y c29y2 = C29X.A02;
                C29X c29xA002 = AbstractC120875mq.A00(new C29X(new C29X(null, new C61672qw(C0RG.A01, 0.0f, 1)), new C61672qw(C0RG.A0C, 0.0f, 1)), z3 ? 0.34f : 1.0f);
                C479128z c479128z2 = new C479128z();
                c479128z2.A00 = fbUserSession;
                c479128z2.A03 = immutableList;
                c479128z2.A02 = migColorScheme;
                c479128z2.A01 = c29xA002;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                anonymousClass273A01.A2P(c479128z2);
                c26uA012.A2P(anonymousClass273A01.A00);
                c26uA012.A2F(false);
                if (z) {
                }
                return c26uA012.A00;
            }
            if (c42271tO2 != null) {
                ((C2GA) c45621zW.A00.A00.get()).A01(C45621zW.A00(enumC34711eb), C2GH.DRAWER, c42271tO2);
            }
            c26uA01 = C26D.A01(c41681s6, null, 0);
            Drawable drawableA0B3 = c45761zk.A0B(EnumC34131dQ.A5D, EnumC45771zl.SIZE_32, migColorScheme.B7P());
            if (c42271tO2 != null) {
                Context context = c41681s6.A0C;
                C24750yX.A0C(context);
                C24750yX.A0F(drawableA0B3);
                drawableA00 = C2G7.A00(context, AbstractC45891zx.A00(drawableA0B3, 20, -2, 22, 2), c42271tO2, migColorScheme);
            } else {
                drawableA00 = null;
            }
            C26u c26uA014 = C26D.A01(c41681s6, null, 0);
            C2GB c2gb3 = new C2GB(c41681s6, new C2G9());
            c2gb3.A2R(fbUserSession);
            c2gb3.A2S(1289053017);
            c2gb3.A0p(32.0f);
            c2gb3.A0a(32.0f);
            c2gb3.A2P(0);
            c2gb3.A2Q(migColorScheme.BCk());
            c2gb3.A01.A00 = migColorScheme.B7P();
            c2gb3.A25(C2GD.ABSOLUTE);
            c2gb3.A1B(2);
            c26uA014.A2P(c2gb3.A2N());
            C2GG c2ggA053 = C2GF.A05(c41681s6);
            if (drawableA00 != null) {
                drawableA0B3 = drawableA00;
            }
            c2ggA053.A2T(drawableA0B3);
            c2ggA053.A2P(migColorScheme.B7P());
            c2ggA053.A2U(ImageView.ScaleType.CENTER_INSIDE);
            c2ggA053.A0p(32.0f);
            c2ggA053.A0a(32.0f);
            EnumC45451zD enumC45451zD3 = EnumC45451zD.A03;
            c2ggA053.A1s(anonymousClass2772, enumC45451zD3.A00());
            c2ggA053.A1x(AnonymousClass277.ALL, enumC45451zD3.A00());
            c26uA014.A2O(c2ggA053);
            c26uA01.A2P(c26uA014.A00);
            C1GE c1ge2 = C1GE.A03;
            c26uA01.A1a(c41681s6.A06(c1ge2, C45431zB.class, "TabToolbar", null, -308674430));
            c26uA01.A1g(c41121qz.A00() ? c41681s6.A06(c1ge2, C45431zB.class, "TabToolbar", null, 68042634) : null);
            Context context2 = c41681s6.A0C;
            C24750yX.A0C(context2);
            String quantityString = (c42271tO2 == null || (i = c42271tO2.A00) <= 0) ? "" : context2.getResources().getQuantityString(R.plurals._name_removed__res_0x7f120010, i, Integer.valueOf(i));
            C24750yX.A0F(quantityString);
            StringBuilder sb = new StringBuilder();
            AbstractC49542Gf.A08(context2.getString(2132018552), sb, true);
            AbstractC49542Gf.A08(quantityString, sb, true);
            String string = sb.toString();
            C24750yX.A0C(string);
            c26uA01.A2L(string);
            c26uA01.A0a(60.0f);
            c26uA01.A2R(c28u);
            c26uA01.A2S(EnumC49622Gn.CENTER);
            c26uA01.A2A("all_chats_drawer_button");
        }
        c1gbA2N = c26uA01.A00;
        anonymousClass273A01.A2P(c1gbA2N);
        anonymousClass273A01.A2P(c1gbA2N2);
        int i222 = C479128z.A04;
        C29Y c29y22 = C29X.A02;
        C29X c29xA0022 = AbstractC120875mq.A00(new C29X(new C29X(null, new C61672qw(C0RG.A01, 0.0f, 1)), new C61672qw(C0RG.A0C, 0.0f, 1)), z3 ? 0.34f : 1.0f);
        C479128z c479128z22 = new C479128z();
        c479128z22.A00 = fbUserSession;
        c479128z22.A03 = immutableList;
        c479128z22.A02 = migColorScheme;
        c479128z22.A01 = c29xA0022;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        anonymousClass273A01.A2P(c479128z22);
        c26uA012.A2P(anonymousClass273A01.A00);
        c26uA012.A2F(false);
        if (z) {
        }
        return c26uA012.A00;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        return A05(c41681s6, this.A01, this.A09, this.A07, this.A0C, this.A05, this.A04, this.A03, this.A08, this.A02, this.A0A, this.A0D, this.A0B);
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A09, this.A06, this.A07, this.A03, Boolean.valueOf(this.A0B), this.A01, this.A00, this.A04, Boolean.valueOf(this.A0C), Boolean.valueOf(this.A0D), this.A05, this.A08, this.A0A, this.A02};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C45431zB c45431zB = (C45431zB) super.makeShallowCopy();
        C1GB c1gb = c45431zB.A02;
        c45431zB.A02 = c1gb != null ? c1gb.makeShallowCopy() : null;
        return c45431zB;
    }
}
