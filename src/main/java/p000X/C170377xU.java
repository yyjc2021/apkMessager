package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$dimen.C01882;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;

/* renamed from: X.7xU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C170377xU extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC164647mX A02;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A03;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A04;

    public C170377xU() {
        super("SeenHeadDecoratorComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        c45111yWA00.A03(C53582a8.class, new C53582a8(195771409088126L));
        return c45111yWA00;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A00;
        final C1GB c1gb = this.A01;
        InterfaceC164647mX interfaceC164647mX = this.A02;
        final boolean z = this.A03;
        final boolean z2 = this.A04;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(c1gb, 2);
        C24750yX.A0G(interfaceC164647mX, 3);
        AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX;
        if (abstractC187088rA.A04 == C2ZY.A06) {
            List list = abstractC187088rA.A0C;
            if (!list.isEmpty()) {
                if (list.size() == 1) {
                    final C5W0 c5w0 = (C5W0) AbstractC12100Xa.A0U(list);
                    return new C1H4(c1gb, c5w0, z, z2) { // from class: X.7xq
                        public final C1GB A00;
                        public final C5W0 A01;
                        public final boolean A02;
                        public final boolean A03;

                        {
                            C24750yX.A0G(c5w0, 2);
                            this.A00 = c1gb;
                            this.A01 = c5w0;
                            this.A03 = z;
                            this.A02 = z2;
                        }

                        @Override // p000X.C1H4
                        public C1GB render(C479229a c479229a) {
                            C1GB c1gbA0g;
                            C24750yX.A0G(c479229a, 0);
                            boolean z3 = this.A03;
                            final C29Y c29y = C29X.A02;
                            Integer num = C0RG.A01;
                            if (z3) {
                                C29X c29x = new C29X(null, new C61672qw(num, 1.0f, 1));
                                C41681s6 c41681s62 = c479229a.A06;
                                C2H4 c2h4 = new C2H4(c41681s62, new ArrayList());
                                c2h4.A00(this.A00);
                                boolean z4 = this.A02;
                                int i = C01882._name_removed__res_0x7f190008;
                                if (z4) {
                                    i = C01882._name_removed__res_0x7f19000e;
                                }
                                long jA05 = AbstractC480029j.A05(c2h4, i);
                                C29X c29x2 = new C29X(new C29X(new C29X(new C29X(null, new C61682qx(C0RG.A1O, 0, AbstractC480029j.A05(c2h4, C01882._name_removed__res_0x7f190008))), new C61682qx(C0RG.A05, 0, jA05)), new C61672qw(num, 1.0f, 1)), new C61692qy(C0RG.A00, C28u.FLEX_END, 1));
                                C41681s6 c41681s63 = c2h4.A00;
                                C2H4 c2h42 = new C2H4(c41681s63, new ArrayList());
                                final C5W0 c5w02 = this.A01;
                                c2h42.A00(new C1H4(c29y, c5w02) { // from class: X.7xr
                                    public static final CallerContext A02 = CallerContext.A0B("SeenHeadImageComponentSpec");
                                    public final C29X A00;
                                    public final C5W0 A01;

                                    {
                                        C24750yX.A0G(c5w02, 1);
                                        this.A01 = c5w02;
                                        this.A00 = c29y;
                                    }

                                    /* JADX WARN: Removed duplicated region for block: B:6:0x0018  */
                                    @Override // p000X.C1H4
                                    /*
                                        Code decompiled incorrectly, please refer to instructions dump.
                                    */
                                    public C1GB render(C479229a c479229a2) {
                                        Uri uriA04;
                                        C24750yX.A0G(c479229a2, 0);
                                        AbstractC272018e.A05(68696);
                                        C5W0 c5w03 = this.A01;
                                        String str = c5w03.A09;
                                        String str2 = c5w03.A06;
                                        if (str != null) {
                                            try {
                                                uriA04 = C0C4.A04(str);
                                            } catch (SecurityException | UnsupportedOperationException unused) {
                                            }
                                            if (uriA04 == null) {
                                                uriA04 = Uri.EMPTY;
                                            }
                                        }
                                        C53G c53gA00 = C53T.A00(C53F.A0P);
                                        C41681s6 c41681s64 = c479229a2.A06;
                                        ((HTF) c53gA00).A05 = C53U.A00(c41681s64.A0C.getResources().getDimensionPixelSize(2132344837));
                                        C53F c53f = new C53F(c53gA00);
                                        if (str2 == null) {
                                            str2 = "";
                                        }
                                        String strA0Z = AbstractC10760Rg.A0Z("SeenHeadImageComponentSpec", str2);
                                        C03R[] c03rArr = {new C03R(C2Y9.A00(C53582a8.class), new C53582a8(195771409088126L))};
                                        C53E c53eA06 = C53C.A06(c41681s64);
                                        c53eA06.A2P(uriA04);
                                        c53eA06.A1K(C01882._name_removed__res_0x7f19000e);
                                        c53eA06.A1A(C01882._name_removed__res_0x7f19000e);
                                        c53eA06.A1z(AnonymousClass277.RIGHT, 2132344832);
                                        c53eA06.A1z(AnonymousClass277.LEFT, C01882._name_removed__res_0x7f190004);
                                        c53eA06.A1o(C28u.FLEX_END);
                                        c53eA06.A2T(A02);
                                        c53eA06.A2R(c53f);
                                        c53eA06.A29(strA0Z);
                                        c53eA06.A0Z(0.0f);
                                        c53eA06.A28("android.widget.ImageView");
                                        String str3 = c5w03.A07;
                                        C24750yX.A0C(str3);
                                        c53eA06.A2L(AbstractC480029j.A09(c479229a2, str3, 2132032758));
                                        c53eA06.A2H(true);
                                        AbstractC49322Fi.A00(c53eA06, this.A00);
                                        c53eA06.A0D();
                                        C53C c53c = c53eA06.A00;
                                        C24750yX.A0C(c53c);
                                        return new C2YA(c53c, null, c03rArr);
                                    }
                                });
                                c2h4.A00(C2H5.A0g(c41681s63, c2h42, c29x2, null, null, null, null, null, false));
                                c1gbA0g = C2H5.A0H(c41681s62, c2h4, c29x, null, null, null, null, null, false);
                            } else {
                                C29X c29x3 = new C29X(null, new C61672qw(num, 1.0f, 1));
                                C41681s6 c41681s64 = c479229a.A06;
                                C2H4 c2h43 = new C2H4(c41681s64, new ArrayList());
                                c2h43.A00(this.A00);
                                final C5W0 c5w03 = this.A01;
                                final C29X c29x4 = new C29X(new C29X(new C29X(null, new C61692qy(C0RG.A00, C28u.FLEX_END, 1)), new C61692qy(C0RG.A0Y, C2GD.ABSOLUTE, 1)), new C61682qx(C0RG.A15, 1, AbstractC480029j.A05(c2h43, C01882._name_removed__res_0x7f190008)));
                                c2h43.A00(new C1H4(c29x4, c5w03) { // from class: X.7xr
                                    public static final CallerContext A02 = CallerContext.A0B("SeenHeadImageComponentSpec");
                                    public final C29X A00;
                                    public final C5W0 A01;

                                    {
                                        C24750yX.A0G(c5w03, 1);
                                        this.A01 = c5w03;
                                        this.A00 = c29x4;
                                    }

                                    /* JADX WARN: Removed duplicated region for block: B:6:0x0018  */
                                    @Override // p000X.C1H4
                                    /*
                                        Code decompiled incorrectly, please refer to instructions dump.
                                    */
                                    public C1GB render(C479229a c479229a2) {
                                        Uri uriA04;
                                        C24750yX.A0G(c479229a2, 0);
                                        AbstractC272018e.A05(68696);
                                        C5W0 c5w032 = this.A01;
                                        String str = c5w032.A09;
                                        String str2 = c5w032.A06;
                                        if (str != null) {
                                            try {
                                                uriA04 = C0C4.A04(str);
                                            } catch (SecurityException | UnsupportedOperationException unused) {
                                            }
                                            if (uriA04 == null) {
                                                uriA04 = Uri.EMPTY;
                                            }
                                        }
                                        C53G c53gA00 = C53T.A00(C53F.A0P);
                                        C41681s6 c41681s642 = c479229a2.A06;
                                        ((HTF) c53gA00).A05 = C53U.A00(c41681s642.A0C.getResources().getDimensionPixelSize(2132344837));
                                        C53F c53f = new C53F(c53gA00);
                                        if (str2 == null) {
                                            str2 = "";
                                        }
                                        String strA0Z = AbstractC10760Rg.A0Z("SeenHeadImageComponentSpec", str2);
                                        C03R[] c03rArr = {new C03R(C2Y9.A00(C53582a8.class), new C53582a8(195771409088126L))};
                                        C53E c53eA06 = C53C.A06(c41681s642);
                                        c53eA06.A2P(uriA04);
                                        c53eA06.A1K(C01882._name_removed__res_0x7f19000e);
                                        c53eA06.A1A(C01882._name_removed__res_0x7f19000e);
                                        c53eA06.A1z(AnonymousClass277.RIGHT, 2132344832);
                                        c53eA06.A1z(AnonymousClass277.LEFT, C01882._name_removed__res_0x7f190004);
                                        c53eA06.A1o(C28u.FLEX_END);
                                        c53eA06.A2T(A02);
                                        c53eA06.A2R(c53f);
                                        c53eA06.A29(strA0Z);
                                        c53eA06.A0Z(0.0f);
                                        c53eA06.A28("android.widget.ImageView");
                                        String str3 = c5w032.A07;
                                        C24750yX.A0C(str3);
                                        c53eA06.A2L(AbstractC480029j.A09(c479229a2, str3, 2132032758));
                                        c53eA06.A2H(true);
                                        AbstractC49322Fi.A00(c53eA06, this.A00);
                                        c53eA06.A0D();
                                        C53C c53c = c53eA06.A00;
                                        C24750yX.A0C(c53c);
                                        return new C2YA(c53c, null, c03rArr);
                                    }
                                });
                                c1gbA0g = C2H5.A0g(c41681s64, c2h43, c29x3, null, null, null, null, null, false);
                            }
                            AbstractC138016dJ.A01(c1gbA0g, "SINGLE_SEEN_HEAD_COMPONENT");
                            return c1gbA0g;
                        }
                    };
                }
                C186098pR c186098pRA05 = C186088pQ.A05(c41681s6);
                C186088pQ c186088pQ = c186098pRA05.A01;
                c186088pQ.A00 = fbUserSession;
                c186098pRA05.A02.set(0);
                c186088pQ.A01 = c1gb.makeShallowCopy();
                BitSet bitSet = c186098pRA05.A02;
                bitSet.set(3);
                c186098pRA05.A01.A03 = list;
                bitSet.set(2);
                AnonymousClass277 anonymousClass277 = ((C53532a3) C272118f.A01(65555)).A01() ? AnonymousClass277.LEFT : AnonymousClass277.RIGHT;
                C186088pQ c186088pQ2 = c186098pRA05.A01;
                c186088pQ2.A02 = anonymousClass277;
                BitSet bitSet2 = c186098pRA05.A02;
                bitSet2.set(1);
                c186088pQ2.A04 = z2;
                AbstractC88894Cm.A02(bitSet2, c186098pRA05.A03);
                c186098pRA05.A0D();
                C186088pQ c186088pQ3 = c186098pRA05.A01;
                C24750yX.A0C(c186088pQ3);
                return c186088pQ3;
            }
        }
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A0Y(1.0f);
        anonymousClass273A01.A2P(c1gb);
        anonymousClass273A01.A29("SEEN_HEAD_DECORATOR_COMPONENT");
        anonymousClass273A01.A2S(abstractC187088rA.A0F ? EnumC49622Gn.FLEX_END : EnumC49622Gn.FLEX_START);
        return anonymousClass273A01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, Boolean.valueOf(this.A03), this.A02, this.A01, Boolean.valueOf(this.A04)};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C170377xU c170377xU = (C170377xU) super.makeShallowCopy();
        c170377xU.A01 = AbstractC93754aD.A0R(c170377xU.A01);
        return c170377xU;
    }
}
