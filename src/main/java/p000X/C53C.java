package p000X;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.net.Uri;
import android.view.View;
import android.view.Window;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.Arrays;

/* renamed from: X.53C */
/* loaded from: classes4.dex */
public final class C53C extends AbstractC63432tz {
    public static final C53D A0A = C53D.A02;

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.FLOAT)
    public float A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Uri A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC60151UAv A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C53D A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C53F A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC162197iL A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC90054Ia A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Boolean A07;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Object A08;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A09;

    public C53C() {
        super("FrescoVitoImage2");
        this.A00 = 1.0f;
        this.A03 = A0A;
    }

    private C1075753k A05(C41681s6 c41681s6) {
        final String strA0O = c41681s6.A0O();
        final Object obj = this.A08;
        final String str = this.A09;
        final Uri uri = this.A01;
        final InterfaceC162197iL interfaceC162197iL = this.A05;
        final C53F c53f = this.A04;
        final Boolean bool = this.A07;
        Object obj2 = new Object(uri, c53f, interfaceC162197iL, bool, obj, strA0O, str) { // from class: X.53j
            public final Uri A00;
            public final C53F A01;
            public final InterfaceC162197iL A02;
            public final Boolean A03;
            public final Object A04;
            public final String A05;
            public final String A06;

            {
                this.A05 = strA0O;
                this.A04 = obj;
                this.A06 = str;
                this.A00 = uri;
                this.A02 = interfaceC162197iL;
                this.A01 = c53f;
                this.A03 = bool;
            }

            /* JADX WARN: Code restructure failed: missing block: B:13:0x0020, code lost:
            
                if (r1.equals(r0) == false) goto L14;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public boolean equals(Object obj3) {
                if (this != obj3) {
                    if (obj3 != null && (obj3 instanceof C1075653j)) {
                        C1075653j c1075653j = (C1075653j) obj3;
                        if (C24750yX.areEqual(this.A05, c1075653j.A05)) {
                            Object obj4 = this.A04;
                            Object obj5 = c1075653j.A04;
                            if (obj4 == null) {
                                if (obj5 != null) {
                                    return false;
                                }
                            }
                            String str2 = this.A06;
                            String str3 = c1075653j.A06;
                            if (str2 != null) {
                                if (!str2.equals(str3)) {
                                    return false;
                                }
                            } else if (str3 != null) {
                                return false;
                            }
                            Uri uri2 = this.A00;
                            Uri uri3 = c1075653j.A00;
                            if (uri2 != null) {
                                if (!uri2.equals(uri3)) {
                                    return false;
                                }
                            } else if (uri3 != null) {
                                return false;
                            }
                            InterfaceC162197iL interfaceC162197iL2 = this.A02;
                            InterfaceC162197iL interfaceC162197iL3 = c1075653j.A02;
                            if (interfaceC162197iL2 != null) {
                                if (!interfaceC162197iL2.equals(interfaceC162197iL3)) {
                                    return false;
                                }
                            } else if (interfaceC162197iL3 != null) {
                                return false;
                            }
                            C53F c53f2 = this.A01;
                            C53F c53f3 = c1075653j.A01;
                            if (c53f2 != null) {
                                if (!c53f2.equals(c53f3)) {
                                    return false;
                                }
                            } else if (c53f3 != null) {
                                return false;
                            }
                            Boolean bool2 = this.A03;
                            Boolean bool3 = c1075653j.A03;
                            if (bool2 != null) {
                                if (!bool2.equals(bool3)) {
                                    return false;
                                }
                            } else if (bool3 != null) {
                                return false;
                            }
                        }
                    }
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return Arrays.hashCode(new Object[]{this.A05, this.A04, this.A06, this.A00, this.A02, this.A01, this.A03, getClass()});
            }
        };
        C1075753k c1075753kA00 = (C1075753k) c41681s6.A0N(obj2, strA0O, 0);
        if (c1075753kA00 == null) {
            Object obj3 = this.A08;
            String str2 = this.A09;
            Uri uri2 = this.A01;
            InterfaceC162197iL interfaceC162197iL2 = this.A05;
            C53F c53f2 = this.A04;
            Boolean bool2 = this.A07;
            if (!C1075053c.A00().A0E() || C1075053c.A00().A0F()) {
                if (c53f2 == null && C1075053c.A00().A0K()) {
                    c53f2 = C53F.A0P;
                }
                c1075753kA00 = C1075853l.A00(null, uri2, null, c53f2, interfaceC162197iL2, c41681s6, bool2, obj3, str2);
            } else {
                c1075753kA00 = null;
            }
            c41681s6.A0U(obj2, c1075753kA00, strA0O, 0);
        }
        return c1075753kA00;
    }

    public static C53E A06(C41681s6 c41681s6) {
        C53C c53c = new C53C();
        C53E c53e = new C53E(c53c, c41681s6, 0, 0);
        c53e.A00 = c53c;
        c53e.A01 = c41681s6;
        return c53e;
    }

    public static final void A07(InterfaceC164557mN interfaceC164557mN, C7n7 c7n7, Integer num) {
        C24750yX.A0G(interfaceC164557mN, 0);
        C24750yX.A0G(num, 2);
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            interfaceC164557mN.Cmq(c7n7);
        } else if (iIntValue != 1) {
            interfaceC164557mN.Cmt(c7n7);
        } else {
            interfaceC164557mN.Cmo(c7n7);
        }
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ InterfaceC49842Hl A0N() {
        return new C5LQ();
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ InterfaceC44101Kr7 A0O() {
        return new C1074853a();
    }

    @Override // p000X.AbstractC63432tz
    public void A0R(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        C24750yX.A0G(accessibilityNodeInfoCompat, 2);
        accessibilityNodeInfoCompat.A0C(C18M.A00(69));
    }

    @Override // p000X.AbstractC63432tz
    public void A0U(C41681s6 c41681s6) {
        C4AG c4ag;
        C4AG c4ag2;
        AnonymousClass260 anonymousClass260A0I = c41681s6.A05;
        if (anonymousClass260A0I == null) {
            anonymousClass260A0I = c41681s6.A0I();
        }
        C1075453g c1075453g = ((C1074953b) anonymousClass260A0I.A00()).A00;
        if (c1075453g != null) {
            if (C1075053c.A00().A0P()) {
                AbstractC42311tU.A00();
                C111695Lm c111695Lm = (C111695Lm) c1075453g.A00;
                if (c111695Lm != null) {
                    C7n7 c7n7 = c111695Lm.A02;
                    c7n7.AsU().C0F(c7n7);
                    A07(C1075053c.A01(), c7n7, C1075053c.A00().A05());
                }
            }
            if (C1075053c.A00().A04().AGY()) {
                AbstractC42311tU.A00();
                C111695Lm c111695Lm2 = (C111695Lm) c1075453g.A00;
                if (c111695Lm2 != null && (c4ag2 = c111695Lm2.A00) != null) {
                    c4ag2.AGF();
                }
                AbstractC42311tU.A00();
                C111695Lm c111695Lm3 = (C111695Lm) c1075453g.A00;
                if (c111695Lm3 != null && (c4ag = c111695Lm3.A01) != null) {
                    c4ag.AGF();
                }
            }
            c1075453g.A01(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0090  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0V(C41681s6 c41681s6) {
        C4AG c4agCiF = null;
        Object obj = this.A08;
        ContextChain contextChain = (ContextChain) c41681s6.A0L(ContextChain.class);
        C1075553i c1075553i = (C1075553i) c41681s6.A0L(C1075553i.class);
        String str = this.A09;
        Uri uri = this.A01;
        InterfaceC162197iL interfaceC162197iL = this.A05;
        C53F c53f = this.A04;
        Boolean bool = this.A07;
        C53D c53d = this.A03;
        InterfaceC90054Ia interfaceC90054Ia = this.A06;
        C1075753k c1075753kA05 = A05(c41681s6);
        InterfaceC161407h4 interfaceC161407h4A02 = C1075053c.A03().A02(contextChain, c1075753kA05, obj);
        if (!(interfaceC161407h4A02 instanceof EnumC1076753u)) {
            if (interfaceC161407h4A02 instanceof EnumC1076653t) {
                if (c1075553i != null) {
                    c1075753kA05 = C1075853l.A00(new Rect(0, 0, c1075553i.A01, c1075553i.A00), uri, interfaceC161407h4A02, c53f, interfaceC162197iL, c41681s6, bool, obj, str);
                }
            } else if (!C24750yX.areEqual(interfaceC161407h4A02, C1076853v.A00)) {
                throw C18N.A16();
            }
            AnonymousClass260 anonymousClass260 = c41681s6.A05;
            ((C1074853a) (anonymousClass260 == null ? anonymousClass260.A06 : AbstractC63432tz.A0C(c41681s6))).A00 = c4agCiF;
            AnonymousClass260 anonymousClass2602 = c41681s6.A05;
            ((C1074853a) (anonymousClass2602 == null ? anonymousClass2602.A06 : AbstractC63432tz.A0C(c41681s6))).A01 = interfaceC161407h4A02;
        }
        if (c1075753kA05 == null) {
            throw AnonymousClass001.A0O();
        }
        C1075053c.A00();
        if (c53d == null) {
            c53d = C53D.A02;
        }
        int iOrdinal = c53d.ordinal();
        if (iOrdinal == 1) {
            c4agCiF = C1075053c.A02().CiF(contextChain, c1075753kA05, interfaceC90054Ia, C0RG.A00, obj, "FrescoVitoImage2Spec_OnPrepare");
        } else if (iOrdinal != 2) {
            C1075053c.A00();
            c4agCiF = C1075053c.A02().CiF(contextChain, c1075753kA05, interfaceC90054Ia, C0RG.A00, obj, "FrescoVitoImage2Spec_OnPrepare");
        }
        AnonymousClass260 anonymousClass2603 = c41681s6.A05;
        ((C1074853a) (anonymousClass2603 == null ? anonymousClass2603.A06 : AbstractC63432tz.A0C(c41681s6))).A00 = c4agCiF;
        AnonymousClass260 anonymousClass26022 = c41681s6.A05;
        ((C1074853a) (anonymousClass26022 == null ? anonymousClass26022.A06 : AbstractC63432tz.A0C(c41681s6))).A01 = interfaceC161407h4A02;
    }

    @Override // p000X.AbstractC63432tz
    public void A0W(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C49852Hm c49852Hm) {
        int iA02;
        int iA04;
        C1075753k c1075753kA00 = null;
        C4AG c4agCiF = null;
        ContextChain contextChain = (ContextChain) c41681s6.A0L(ContextChain.class);
        Object objA0L = c41681s6.A0L(C1075553i.class);
        C53D c53d = this.A03;
        String str = this.A09;
        Uri uri = this.A01;
        InterfaceC162197iL interfaceC162197iL = this.A05;
        C53F c53f = this.A04;
        Object obj = this.A08;
        Boolean bool = this.A07;
        InterfaceC90054Ia interfaceC90054Ia = this.A06;
        AnonymousClass260 anonymousClass260 = c41681s6.A05;
        InterfaceC161407h4 interfaceC161407h4 = ((C1074853a) (anonymousClass260 != null ? anonymousClass260.A06 : AbstractC63432tz.A0C(c41681s6))).A01;
        C24750yX.A0G(c49852Hm, 1);
        C24750yX.A0G(interfaceC161407h4, 15);
        if (c53f == null && C1075053c.A00().A0K()) {
            c53f = C53F.A0P;
        }
        int iA05 = c49852Hm.A05();
        int iA00 = c49852Hm.A00();
        if (c49852Hm.A01) {
            iA02 = c49852Hm.A02() + c49852Hm.A03();
            iA04 = c49852Hm.A04() + c49852Hm.A01();
        } else {
            iA02 = 0;
            iA04 = 0;
        }
        Rect rect = new Rect(0, 0, iA05 - iA02, iA00 - iA04);
        if (interfaceC161407h4 instanceof EnumC1076653t) {
            c1075753kA00 = C1075853l.A00(rect, uri, interfaceC161407h4, c53f, interfaceC162197iL, c41681s6, bool, obj, str);
            InterfaceC164707md interfaceC164707mdA04 = C1075053c.A00().A04();
            if (c53d == null) {
                c53d = C53D.A02;
            }
            int iOrdinal = c53d.ordinal();
            if ((iOrdinal == 1 || iOrdinal != 2) && C1075053c.A00().A04().CiH() && objA0L == null) {
                c4agCiF = C1075053c.A02().CiF(contextChain, c1075753kA00, interfaceC90054Ia, interfaceC164707mdA04.CiI(), obj, "FrescoVitoImage2Spec_OnBoundsDefined");
            }
        } else if (!(interfaceC161407h4 instanceof EnumC1076753u) && !(interfaceC161407h4 instanceof C1076853v)) {
            throw C18N.A16();
        }
        C5LQ c5lq = (C5LQ) interfaceC49842Hl;
        c5lq.A00 = rect;
        c5lq.A02 = c1075753kA00;
        c5lq.A01 = c4agCiF;
    }

    @Override // p000X.AbstractC63432tz
    public void A0Y(InterfaceC49842Hl interfaceC49842Hl, InterfaceC49842Hl interfaceC49842Hl2) {
        C5LQ c5lq = (C5LQ) interfaceC49842Hl;
        C5LQ c5lq2 = (C5LQ) interfaceC49842Hl2;
        c5lq.A01 = c5lq2.A01;
        c5lq.A02 = c5lq2.A02;
        c5lq.A00 = c5lq2.A00;
    }

    @Override // p000X.AbstractC63432tz
    public void A0Z(InterfaceC44101Kr7 interfaceC44101Kr7, InterfaceC44101Kr7 interfaceC44101Kr72) {
        C1074853a c1074853a = (C1074853a) interfaceC44101Kr7;
        C1074853a c1074853a2 = (C1074853a) interfaceC44101Kr72;
        c1074853a.A01 = c1074853a2.A01;
        c1074853a.A00 = c1074853a2.A00;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0a() {
        return true;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0d() {
        return true;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0f() {
        return true;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C1074953b();
    }

    @Override // p000X.AbstractC63432tz
    public void A0r(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C44301x5 c44301x5, C49852Hm c49852Hm, int i, int i2) {
        float f = this.A00;
        C24750yX.A0G(c44301x5, 4);
        if (f <= 0.0f) {
            f = 1.0f;
        }
        AbstractC53732aN.A03(c44301x5, f, i, i2);
    }

    @Override // p000X.AbstractC63432tz
    public void A0s(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C7n7 c7n7 = (C7n7) obj;
        InterfaceC60151UAv interfaceC60151UAv = this.A02;
        Object obj2 = this.A08;
        ContextChain contextChain = (ContextChain) c41681s6.A0L(ContextChain.class);
        C1075753k c1075753kA05 = A05(c41681s6);
        C5LQ c5lq = (C5LQ) interfaceC49842Hl;
        C1075753k c1075753k = c5lq.A02;
        AnonymousClass260 anonymousClass260 = c41681s6.A05;
        C4AG c4ag = ((C1074853a) (anonymousClass260 != null ? anonymousClass260.A06 : AbstractC63432tz.A0C(c41681s6))).A00;
        C4AG c4ag2 = c5lq.A01;
        Rect rect = c5lq.A00;
        AnonymousClass260 anonymousClass2602 = c41681s6.A05;
        InterfaceC161407h4 interfaceC161407h4 = ((C1074853a) (anonymousClass2602 != null ? anonymousClass2602.A06 : AbstractC63432tz.A0C(c41681s6))).A01;
        C24750yX.A0G(c7n7, 1);
        C24750yX.A0G(rect, 12);
        C24750yX.A0G(interfaceC161407h4, 13);
        if (C1075053c.A00().A0O()) {
            if (c1075753k == null) {
                c1075753k = c1075753kA05;
                if (c1075753kA05 == null) {
                    throw AnonymousClass001.A0O();
                }
            }
            c1075753k.Ck4("smart_fetch_strategy", interfaceC161407h4);
            C1075053c.A01().ATM(rect, contextChain, null, c7n7, c1075753k, null, interfaceC60151UAv, obj2);
            c7n7.AsU().C8l(c7n7);
        }
        if (C1075053c.A00().A04().AGX()) {
            if (c4ag != null) {
                c4ag.AGF();
            }
            if (c4ag2 != null) {
                c4ag2.AGF();
            }
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        Activity activityA00;
        Window window;
        AnonymousClass260 anonymousClass260A0I = c41681s6.A05;
        if (anonymousClass260A0I == null) {
            anonymousClass260A0I = c41681s6.A0I();
        }
        C1074953b c1074953b = (C1074953b) anonymousClass260A0I.A00();
        C7n7 c7n7 = (C7n7) obj;
        InterfaceC60151UAv interfaceC60151UAv = this.A02;
        Object obj2 = this.A08;
        C1075753k c1075753kA05 = A05(c41681s6);
        C5LQ c5lq = (C5LQ) interfaceC49842Hl;
        C1075753k c1075753k = c5lq.A02;
        AnonymousClass260 anonymousClass260 = c41681s6.A05;
        C4AG c4ag = ((C1074853a) (anonymousClass260 != null ? anonymousClass260.A06 : AbstractC63432tz.A0C(c41681s6))).A00;
        C4AG c4ag2 = c5lq.A01;
        Rect rect = c5lq.A00;
        ContextChain contextChain = (ContextChain) c41681s6.A0L(ContextChain.class);
        AnonymousClass260 anonymousClass2602 = c41681s6.A05;
        InterfaceC161407h4 interfaceC161407h4 = ((C1074853a) (anonymousClass2602 != null ? anonymousClass2602.A06 : AbstractC63432tz.A0C(c41681s6))).A01;
        C1075453g c1075453g = c1074953b.A00;
        C24750yX.A0G(c7n7, 1);
        C24750yX.A0G(rect, 12);
        C24750yX.A0G(interfaceC161407h4, 14);
        if (c1075453g != null && (C1075053c.A00().A0P() || C1075053c.A00().A04().AGY())) {
            c1075453g.A01(new C111695Lm(c4ag, c4ag2, c7n7));
        }
        if (C1075053c.A00().A0Q()) {
            if (c1075753k == null) {
                if (c1075753kA05 == null) {
                    throw AnonymousClass001.A0P("requestWithLayout and requestBeforeLayout are null");
                }
                c1075753k = new C1075753k(c1075753kA05.A00, c1075753kA05.A01, null, c1075753kA05.A03, c1075753kA05.A04, c1075753kA05.A05, c1075753kA05.A06, c1075753kA05.A07);
                c1075753k.Ck4("smart_fetch_strategy", interfaceC161407h4);
            }
            c7n7.D1a();
            C1075053c.A00();
            if (C1075053c.A00().A08() && (activityA00 = AbstractC460220k.A00(c41681s6.A0C)) != null && (window = activityA00.getWindow()) != null && window.getColorMode() != 1) {
                window.setColorMode(1);
            }
            C1075053c.A01().ATM(rect, contextChain, null, c7n7, c1075753k, null, interfaceC60151UAv, obj2);
            c7n7.AsU().C8u(c7n7);
        }
        if (C1075053c.A00().A04().AGX()) {
            if (c4ag != null) {
                c4ag.AGF();
            }
            if (c4ag2 != null) {
                c4ag2.AGF();
            }
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0u(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C7n7 c7n7 = (C7n7) obj;
        AnonymousClass260 anonymousClass260 = c41681s6.A05;
        C4AG c4ag = ((C1074853a) (anonymousClass260 != null ? anonymousClass260.A06 : AbstractC63432tz.A0C(c41681s6))).A00;
        C4AG c4ag2 = ((C5LQ) interfaceC49842Hl).A01;
        C24750yX.A0G(c7n7, 1);
        if (C1075053c.A00().A0T()) {
            c7n7.AsU().C8y(c7n7);
            C1075053c.A00();
            A07(C1075053c.A01(), c7n7, C1075053c.A00().A06());
        }
        if (C1075053c.A00().A04().AGZ()) {
            if (c4ag != null) {
                c4ag.AGF();
            }
            if (c4ag2 != null) {
                c4ag2.AGF();
            }
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0v(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C7n7 c7n7 = (C7n7) obj;
        AnonymousClass260 anonymousClass260 = c41681s6.A05;
        C4AG c4ag = ((C1074853a) (anonymousClass260 != null ? anonymousClass260.A06 : AbstractC63432tz.A0C(c41681s6))).A00;
        C4AG c4ag2 = ((C5LQ) interfaceC49842Hl).A01;
        C24750yX.A0G(c7n7, 1);
        if (C1075053c.A00().A0U()) {
            c7n7.AsU().C8z(c7n7);
            C1075053c.A00();
            A07(C1075053c.A01(), c7n7, C1075053c.A00().A07());
        }
        if (C1075053c.A00().A04().AGa()) {
            if (c4ag != null) {
                c4ag.AGF();
            }
            if (c4ag2 != null) {
                c4ag2.AGF();
            }
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C1074953b c1074953b = (C1074953b) abstractC64162vT;
        C1075453g c1075453g = null;
        if (C1075053c.A00().A0P() || C1075053c.A00().A04().AGY()) {
            C1075453g c1075453g2 = new C1075453g();
            c1075453g2.A00 = null;
            c1075453g = c1075453g2;
        }
        c1074953b.A00 = c1075453g;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                C53C c53c = (C53C) c1gb;
                Object obj = this.A08;
                Object obj2 = c53c.A08;
                if (obj != null) {
                    if (obj.equals(obj2)) {
                    }
                } else if (obj2 != null) {
                    return false;
                }
                if (Float.compare(this.A00, c53c.A00) == 0) {
                    InterfaceC60151UAv interfaceC60151UAv = this.A02;
                    InterfaceC60151UAv interfaceC60151UAv2 = c53c.A02;
                    if (interfaceC60151UAv != null) {
                        if (!interfaceC60151UAv.equals(interfaceC60151UAv2)) {
                            return false;
                        }
                    } else if (interfaceC60151UAv2 != null) {
                        return false;
                    }
                    C53F c53f = this.A04;
                    C53F c53f2 = c53c.A04;
                    if (c53f != null) {
                        if (!c53f.equals(c53f2)) {
                            return false;
                        }
                    } else if (c53f2 != null) {
                        return false;
                    }
                    InterfaceC162197iL interfaceC162197iL = this.A05;
                    InterfaceC162197iL interfaceC162197iL2 = c53c.A05;
                    if (interfaceC162197iL != null) {
                        if (!interfaceC162197iL.equals(interfaceC162197iL2)) {
                            return false;
                        }
                    } else if (interfaceC162197iL2 != null) {
                        return false;
                    }
                    Boolean bool = this.A07;
                    Boolean bool2 = c53c.A07;
                    if (bool != null) {
                        if (!bool.equals(bool2)) {
                            return false;
                        }
                    } else if (bool2 != null) {
                        return false;
                    }
                    C53D c53d = this.A03;
                    C53D c53d2 = c53c.A03;
                    if (c53d != null) {
                        if (!c53d.equals(c53d2)) {
                            return false;
                        }
                    } else if (c53d2 != null) {
                        return false;
                    }
                    InterfaceC90054Ia interfaceC90054Ia = this.A06;
                    InterfaceC90054Ia interfaceC90054Ia2 = c53c.A06;
                    if (interfaceC90054Ia != null) {
                        if (!interfaceC90054Ia.equals(interfaceC90054Ia2)) {
                            return false;
                        }
                    } else if (interfaceC90054Ia2 != null) {
                        return false;
                    }
                    Uri uri = this.A01;
                    Uri uri2 = c53c.A01;
                    if (uri != null) {
                        if (!uri.equals(uri2)) {
                            return false;
                        }
                    } else if (uri2 != null) {
                        return false;
                    }
                    String str = this.A09;
                    String str2 = c53c.A09;
                    if (str != null) {
                        if (!str.equals(str2)) {
                            return false;
                        }
                    } else if (str2 != null) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.AbstractC63432tz, p000X.C4E5
    public boolean ADZ() {
        return true;
    }

    @Override // p000X.AbstractC63432tz, p000X.C4E5
    public C2K3 Byd(int i) {
        return new C2K5(C1075853l.class, (int) C1075053c.A00().A02());
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public EnumC472725y getMountType() {
        return EnumC472725y.DRAWABLE;
    }

    @Override // p000X.C1GB
    public boolean implementsShouldUpdate() {
        return true;
    }

    @Override // p000X.C1GB
    public boolean isEqualivalentTreePropContainer(C41681s6 c41681s6, C41681s6 c41681s62) {
        if (c41681s6.A0L(ContextChain.class) != null) {
            if (!c41681s6.A0L(ContextChain.class).equals(c41681s62.A0L(ContextChain.class))) {
                return false;
            }
        } else if (c41681s62.A0L(ContextChain.class) != null) {
            return false;
        }
        return c41681s6.A0L(C1075553i.class) != null ? c41681s6.A0L(C1075553i.class).equals(c41681s62.A0L(C1075553i.class)) : c41681s62.A0L(C1075553i.class) == null;
    }

    @Override // p000X.C1GB
    public boolean isPureRender() {
        return true;
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        return C1075053c.A01().AK9("litho");
    }

    @Override // p000X.C1GB
    public boolean shouldUpdate(C1GB c1gb, AbstractC64162vT abstractC64162vT, C1GB c1gb2, AbstractC64162vT abstractC64162vT2) {
        C53C c53c = (C53C) c1gb;
        C53C c53c2 = (C53C) c1gb2;
        return (C0FU.A00(c53c == null ? null : c53c.A01, c53c2 == null ? null : c53c2.A01) && C0FU.A00(c53c == null ? null : c53c.A05, c53c2 == null ? null : c53c2.A05) && C0FU.A00(c53c == null ? null : c53c.A04, c53c2 == null ? null : c53c2.A04) && C0FU.A00(c53c == null ? null : Float.valueOf(c53c.A00), c53c2 == null ? null : Float.valueOf(c53c2.A00)) && C0FU.A00(c53c == null ? null : c53c.A02, c53c2 != null ? c53c2.A02 : null)) ? false : true;
    }
}
