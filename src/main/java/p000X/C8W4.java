package p000X;

import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.forker.Process;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;

/* renamed from: X.8W4 */
/* loaded from: classes5.dex */
public final class C8W4 extends AbstractC63432tz {
    public static final CallerContext A04 = CallerContext.A0B("PlatformAttributionComponentSpec");

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC21944Ad3 A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C9cU A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ThreadViewColorScheme A03;

    public C8W4() {
        super("PlatformAttributionComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i != -1351902487) {
            if (i == -1048037474) {
                C1GB.A04(c89744Gn, obj);
            }
            return null;
        }
        C1GF c1gf = c89744Gn.A00;
        C4AQ c4aq = c1gf.A01;
        C41681s6 c41681s6 = c1gf.A00;
        C9QP c9qp = (C9QP) c41681s6.A0J(AbstractC165617oR.A0K(c41681s6));
        InterfaceC21944Ad3 interfaceC21944Ad3 = ((C8W4) c4aq).A01;
        C9cU c9cU = c9qp.A01;
        C24750yX.A0G(interfaceC21944Ad3, 1);
        C9z2.A01(c9cU, interfaceC21944Ad3);
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C53C c53c;
        C2GF c2gf;
        C9QP c9qp = (C9QP) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A00;
        C9cU c9cU = this.A02;
        ThreadViewColorScheme threadViewColorSchemeA01 = this.A03;
        Uri uri = c9qp.A00;
        C9cU c9cU2 = c9qp.A01;
        C24750yX.A0G(fbUserSession, 1);
        if (!C24750yX.areEqual(c9cU != null ? c9cU.A00.getIdentifier() : null, c9cU2 != null ? c9cU2.A00.getIdentifier() : null)) {
            C187058r7 c187058r7A00 = C187058r7.A00(c9cU2);
            C187058r7 c187058r7A002 = C187058r7.A00(uri);
            C9z2.A00(c187058r7A002, c187058r7A00, c9cU, null);
            Object obj = c187058r7A002.A00;
            if (c41681s6.A02 != null) {
                AbstractC165617oR.A1M(c41681s6, new Object[]{obj}, Integer.MIN_VALUE);
            }
            Object obj2 = c187058r7A00.A00;
            if (c41681s6.A02 != null) {
                AbstractC165617oR.A1M(c41681s6, new Object[]{obj2}, Process.WAIT_RESULT_STOPPED);
            }
        }
        if (c9cU2 == null) {
            return null;
        }
        if (threadViewColorSchemeA01 == null) {
            threadViewColorSchemeA01 = ((C84443wC) C272118f.A01(68315)).A01();
        }
        RippleDrawable rippleDrawableA03 = AbstractC50172Iv.A03(0.0f, threadViewColorSchemeA01.A02, threadViewColorSchemeA01.A03);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A0K();
        anonymousClass273A01.A1o(C28u.STRETCH);
        anonymousClass273A01.A2U();
        anonymousClass273A01.A1O(C01882._name_removed__res_0x7f19000d);
        anonymousClass273A01.A1Q(rippleDrawableA03);
        AbstractC165607oQ.A1N(anonymousClass273A01, c41681s6, C8W4.class, "PlatformAttributionComponent");
        if (uri == null) {
            c53c = null;
        } else {
            C53E c53eA06 = C53C.A06(c41681s6);
            C53G c53gA0P = AbstractC165627oS.A0P();
            ((HTF) c53gA0P).A05 = C53V.A05;
            AbstractC165617oR.A18(c53eA06, c53gA0P);
            c53eA06.A2T(A04);
            c53eA06.A2P(uri);
            c53eA06.A1K(C01882._name_removed__res_0x7f190009);
            c53eA06.A1A(C01882._name_removed__res_0x7f190009);
            c53eA06.A1z(AnonymousClass277.LEFT, C01882._name_removed__res_0x7f19001b);
            c53eA06.A1z(AnonymousClass277.START, C01882._name_removed__res_0x7f19001b);
            c53eA06.A1z(AnonymousClass277.RIGHT, 2132344837);
            c53eA06.A1z(AnonymousClass277.END, 2132344837);
            c53eA06.A0D();
            c53c = c53eA06.A00;
        }
        anonymousClass273A01.A2P(c53c);
        boolean z = uri != null;
        AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A012.A0K();
        anonymousClass273A012.A2S(EnumC49622Gn.FLEX_START);
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        c2heA05.A2p(threadViewColorSchemeA01.A0E);
        InterfaceC22234AiC interfaceC22234AiC = c9cU2.A00;
        c2heA05.A2q(interfaceC22234AiC.getName());
        c2heA05.A2g(1);
        c2heA05.A2V();
        c2heA05.A2Z();
        AnonymousClass277 anonymousClass277 = AnonymousClass277.LEFT;
        c2heA05.A21(anonymousClass277, z ? 0 : C01882._name_removed__res_0x7f19001b);
        c2heA05.A2m(EnumC49722Gy.A03);
        anonymousClass273A012.A2O(c2heA05);
        anonymousClass273A01.A2P(anonymousClass273A012.A00);
        int iIntValue = interfaceC22234AiC.AdL().intValue();
        if (iIntValue == 0 || iIntValue == 1) {
            int i = threadViewColorSchemeA01.A06;
            C2GG c2ggA05 = C2GF.A05(c41681s6);
            c2ggA05.A2S(C01892.msgr_ic_chevron_right);
            c2ggA05.A2P(i);
            c2ggA05.A0Z(0.0f);
            c2ggA05.A1K(C01882._name_removed__res_0x7f190009);
            c2ggA05.A1A(C01882._name_removed__res_0x7f190009);
            c2ggA05.A1z(AnonymousClass277.RIGHT, 2132344837);
            c2ggA05.A1z(AnonymousClass277.END, 2132344837);
            c2ggA05.A1z(anonymousClass277, C01882._name_removed__res_0x7f19001b);
            c2ggA05.A1z(AnonymousClass277.START, C01882._name_removed__res_0x7f19001b);
            c2ggA05.A0D();
            c2gf = c2ggA05.A00;
        } else {
            if (iIntValue != 4) {
                throw AnonymousClass001.A0L("AttributionActionType not valid for platform attributions");
            }
            c2gf = null;
        }
        anonymousClass273A01.A2P(c2gf);
        return anonymousClass273A01.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C9QP();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C9QP c9qp = (C9QP) abstractC64162vT;
        C1287464t c1287464t = new C1287464t();
        C1287464t c1287464t2 = new C1287464t();
        C9z2.A00(c1287464t, c1287464t2, this.A02, null);
        c9qp.A00 = (Uri) c1287464t.A00;
        c9qp.A01 = (C9cU) c1287464t2.A00;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, this.A00, this.A01, this.A02};
    }
}
