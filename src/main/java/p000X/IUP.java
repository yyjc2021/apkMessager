package p000X;

import android.R;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$drawable.C01903;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IUP extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC44086Kqr A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Integer A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Integer A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A06;

    public IUP() {
        super("TopNavigationButtonComponent");
    }

    public static C38377IJa A05(C41681s6 c41681s6) {
        IUP iup = new IUP();
        C38377IJa c38377IJa = new C38377IJa(iup, c41681s6, 0, 0);
        c38377IJa.A03 = new String[]{"fbUserSession", "type"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c38377IJa.A02 = bitSetA1D;
        c38377IJa.A00 = iup;
        c38377IJa.A01 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c38377IJa;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        AbstractC36437HSs.A1R(c45111yWA00, 361656628182006L);
        return c45111yWA00;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        String str;
        int i = c89744Gn.A01;
        if (i == -1351902487) {
            InterfaceC44086Kqr interfaceC44086Kqr = ((IUP) c89744Gn.A00.A01).A03;
            if (interfaceC44086Kqr != null) {
                K5V k5v = (K5V) interfaceC44086Kqr;
                switch (k5v.f2366$t) {
                    case 0:
                        C37765Hx5 c37765Hx5 = ((C40585JKb) k5v.A00).A00;
                        C42028Ju8 c42028Ju8 = (C42028Ju8) C273418w.A0D(c37765Hx5.A08);
                        if (c37765Hx5.A00 != null) {
                            C42028Ju8.A05(c42028Ju8, "avatar_home", AbstractC22351AkC.A00(57));
                            C47914MqP c47914MqP = ((C48393N2k) C273418w.A0D(c37765Hx5.A09)).A00;
                            if (c47914MqP != null) {
                                C48674NGj.A00(c47914MqP.A01).A01();
                                return null;
                            }
                            str = "delegate";
                            C24750yX.A0O(str);
                            throw C0RU.createAndThrow();
                        }
                        str = "fbUserSession";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    case 1:
                        C37765Hx5 c37765Hx52 = ((C40585JKb) k5v.A00).A00;
                        C42028Ju8 c42028Ju82 = (C42028Ju8) C273418w.A0D(c37765Hx52.A08);
                        AbstractC93754aD.A14(c42028Ju82.A00);
                        C42028Ju8.A05(c42028Ju82, "avatar_home", AbstractC76793hO.A00(38));
                        JUK juk = c37765Hx52.A01;
                        str = "optionsBottomSheet";
                        if (juk != null) {
                            juk.A02 = c37765Hx52.A05;
                            juk.A03.A02();
                            return null;
                        }
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    case 2:
                        C37765Hx5 c37765Hx53 = ((C40585JKb) k5v.A00).A00;
                        C0M4 c0m4 = c37765Hx53.A08.A00;
                        C42028Ju8 c42028Ju83 = (C42028Ju8) c0m4.get();
                        if (c37765Hx53.A00 != null) {
                            String strA00 = AbstractC76793hO.A00(29);
                            C42028Ju8.A05(c42028Ju83, "avatar_home", strA00);
                            C42028Ju8 c42028Ju84 = (C42028Ju8) c0m4.get();
                            AbstractC93754aD.A14(c42028Ju84.A00);
                            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c42028Ju84.A05), C18M.A00(978));
                            if (c62112rgA0A.isSampled()) {
                                c62112rgA0A.A0D("has_previous_avatar");
                                C41600JkG c41600JkG = c42028Ju84.A02;
                                String str2 = c41600JkG.A00;
                                if (str2 == null) {
                                    str2 = c41600JkG.A01;
                                }
                                c62112rgA0A.A7f("avatar_session_id", str2);
                                c62112rgA0A.A7f("mechanism", strA00);
                                c62112rgA0A.A7f("referrer_mechanism", c42028Ju84.A01.A02);
                                c62112rgA0A.A7f("referrer_surface", c42028Ju84.A01.A03);
                                c62112rgA0A.A7f("surface", "avatar_home");
                                c62112rgA0A.A7f("editor_type", "native");
                                c62112rgA0A.Beo();
                            }
                            C0M4 c0m42 = c37765Hx53.A09.A00;
                            if (((C48393N2k) c0m42.get()).A00 != null) {
                                ((C48393N2k) c0m42.get()).A01();
                                return null;
                            }
                            str = "delegate";
                            C24750yX.A0O(str);
                            throw C0RU.createAndThrow();
                        }
                        str = "fbUserSession";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    case 3:
                        C37765Hx5 c37765Hx54 = ((C40585JKb) k5v.A00).A00;
                        C42028Ju8 c42028Ju85 = (C42028Ju8) C273418w.A0D(c37765Hx54.A08);
                        if (c37765Hx54.A00 != null) {
                            C42028Ju8.A05(c42028Ju85, "avatar_home", "stickers_button");
                            ((C48393N2k) C273418w.A0D(c37765Hx54.A09)).A02(C18N.A0c());
                            return null;
                        }
                        str = "fbUserSession";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    default:
                        ((C48393N2k) C273418w.A0D(((C40589JKf) k5v.A00).A00.A0C)).A00();
                        return null;
                }
            }
        } else if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00da  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        int i;
        SY2 sy2;
        EnumC40081Izv enumC40081Izv;
        FbUserSession fbUserSession = this.A02;
        int i2 = this.A01;
        Object objValueOf = this.A05;
        Object objValueOf2 = this.A04;
        int i3 = this.A00;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, fbUserSession);
        K4Z k4zA0b = AbstractC36438HSt.A0b();
        C53532a3 c53532a3 = (C53532a3) C272118f.A01(65555);
        AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
        C6G4 c6g4A0O = AbstractC22355AkG.A0O(c41681s6, zA0Q);
        C6G3 c6g3 = c6g4A0O.A01;
        C41731sB c41731sB = ((AbstractC88894Cm) c6g4A0O).A02;
        c6g3.A04 = c41731sB.A03(R.color.transparent);
        c6g4A0O.A2S(20.0f);
        c6g4A0O.A2U(4.0f);
        c6g3.A03 = c41731sB.A08(com.facebook.orca.R.attr._name_removed__res_0x7f040534, 0);
        C2GG c2ggA05 = C2GF.A05(c41681s6);
        c2ggA05.A0p(40.0f);
        c2ggA05.A0a(40.0f);
        c2ggA05.A0z(10.0f);
        if (i2 == 0 || i2 == zA0Q || i2 == 6 || i2 == 7) {
            i = com.facebook.orca.R.attr._name_removed__res_0x7f0404f8;
        } else {
            i = -1;
            if (i2 == 8) {
            }
        }
        c2ggA05.A2Q(i);
        EnumC40079Izt enumC40079Izt = EnumC40079Izt.SIZE_20;
        Drawable drawableA05 = null;
        if (i2 == 0) {
            sy2 = c53532a3.A01() ? SY2.A2V : SY2.A2S;
        } else {
            if (i2 != zA0Q) {
                if (i2 == 6) {
                    sy2 = SY2.AEn;
                } else {
                    if (i2 != 7) {
                        if (i2 == 8) {
                            sy2 = SY2.AIb;
                        }
                        c2ggA05.A2T(drawableA05);
                        c2ggA05.A16(C01903.editor_top_navigation_button_background);
                        AbstractC165607oQ.A1M(c2ggA05);
                        c2ggA05.A2H(zA0Q);
                        c2ggA05.A1B(zA0Q ? 1 : 0);
                        if (i3 == 0) {
                            if (i2 == 0) {
                                i3 = 2132022553;
                            } else if (i2 == zA0Q) {
                                i3 = 2132022555;
                            } else if (i2 == 6) {
                                i3 = 2132022554;
                            } else if (i2 != 7) {
                                i3 = 2132022557;
                                if (i2 != 8) {
                                    i3 = 0;
                                }
                            } else {
                                i3 = 2132022556;
                            }
                        }
                        c2ggA05.A17(i3);
                        AbstractC165607oQ.A1N(c2ggA05, c41681s6, IUP.class, "TopNavigationButtonComponent");
                        C2GF c2gfA0E = AbstractC22352AkD.A0E(c2ggA05);
                        C24750yX.A0F(c2gfA0E);
                        c6g4A0O.A2d(c2gfA0E);
                        c6g4A0O.A0w(12.0f);
                        c6g4A0O.A0t(12.0f);
                        if (objValueOf == null) {
                            objValueOf = Float.valueOf(14.0f);
                        }
                        c6g4A0O.A0s(C18N.A00(objValueOf));
                        if (objValueOf2 == null) {
                            objValueOf2 = Float.valueOf(10.0f);
                        }
                        c6g4A0O.A0r(C18N.A00(objValueOf2));
                        return AbstractC22352AkD.A0S(c6g4A0O.A2N(), anonymousClass273A00);
                    }
                    sy2 = SY2.AHR;
                }
                enumC40081Izv = EnumC40081Izv.FILLED;
                drawableA05 = k4zA0b.A05(C41681s6.A00(c41681s6), sy2, enumC40079Izt, enumC40081Izv);
                c2ggA05.A2T(drawableA05);
                c2ggA05.A16(C01903.editor_top_navigation_button_background);
                AbstractC165607oQ.A1M(c2ggA05);
                c2ggA05.A2H(zA0Q);
                c2ggA05.A1B(zA0Q ? 1 : 0);
                if (i3 == 0) {
                }
                c2ggA05.A17(i3);
                AbstractC165607oQ.A1N(c2ggA05, c41681s6, IUP.class, "TopNavigationButtonComponent");
                C2GF c2gfA0E2 = AbstractC22352AkD.A0E(c2ggA05);
                C24750yX.A0F(c2gfA0E2);
                c6g4A0O.A2d(c2gfA0E2);
                c6g4A0O.A0w(12.0f);
                c6g4A0O.A0t(12.0f);
                if (objValueOf == null) {
                }
                c6g4A0O.A0s(C18N.A00(objValueOf));
                if (objValueOf2 == null) {
                }
                c6g4A0O.A0r(C18N.A00(objValueOf2));
                return AbstractC22352AkD.A0S(c6g4A0O.A2N(), anonymousClass273A00);
            }
            sy2 = SY2.A6a;
        }
        enumC40081Izv = EnumC40081Izv.OUTLINE;
        drawableA05 = k4zA0b.A05(C41681s6.A00(c41681s6), sy2, enumC40079Izt, enumC40081Izv);
        c2ggA05.A2T(drawableA05);
        c2ggA05.A16(C01903.editor_top_navigation_button_background);
        AbstractC165607oQ.A1M(c2ggA05);
        c2ggA05.A2H(zA0Q);
        c2ggA05.A1B(zA0Q ? 1 : 0);
        if (i3 == 0) {
        }
        c2ggA05.A17(i3);
        AbstractC165607oQ.A1N(c2ggA05, c41681s6, IUP.class, "TopNavigationButtonComponent");
        C2GF c2gfA0E22 = AbstractC22352AkD.A0E(c2ggA05);
        C24750yX.A0F(c2gfA0E22);
        c6g4A0O.A2d(c2gfA0E22);
        c6g4A0O.A0w(12.0f);
        c6g4A0O.A0t(12.0f);
        if (objValueOf == null) {
        }
        c6g4A0O.A0s(C18N.A00(objValueOf));
        if (objValueOf2 == null) {
        }
        c6g4A0O.A0r(C18N.A00(objValueOf2));
        return AbstractC22352AkD.A0S(c6g4A0O.A2N(), anonymousClass273A00);
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A06, null, this.A03, Integer.valueOf(this.A00), this.A02, AnonymousClass001.A0K(), this.A04, null, null, this.A05, false, 0, null, Integer.valueOf(this.A01)};
    }
}
