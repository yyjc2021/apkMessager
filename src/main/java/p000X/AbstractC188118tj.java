package p000X;

import android.graphics.drawable.GradientDrawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.8tj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC188118tj implements C4EP {
    @Override // p000X.C4EP
    public final C1GB ANH(C1GB c1gb, C41681s6 c41681s6, Object obj, Object obj2) {
        C1GB c196179Mm;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(c1gb, 1);
        if (!(obj2 instanceof InterfaceC164647mX)) {
            throw AnonymousClass002.A05(obj2, "Expected Message auxiliary data, got: ", AnonymousClass001.A0k());
        }
        InterfaceC164647mX interfaceC164647mX = (InterfaceC164647mX) obj2;
        if (this instanceof C1725684d) {
            C1725684d c1725684d = (C1725684d) this;
            C24750yX.A0G(interfaceC164647mX, 2);
            C186428py c186428py = (C186428py) interfaceC164647mX.B09(C68Z.A00);
            if (c186428py != null) {
                final String str = c186428py.A01;
                final String str2 = c186428py.A00;
                if ((str != null && str.length() != 0) || (str2 != null && str2.length() != 0)) {
                    final FbUserSession fbUserSessionA09 = AbstractC93764aE.A09(c41681s6);
                    C26u c26uA0V = AbstractC165607oQ.A0V(c1gb, c41681s6);
                    final MigColorScheme migColorScheme = c1725684d.A00;
                    return AbstractC165607oQ.A0X(c26uA0V, new C1H4(fbUserSessionA09, migColorScheme, str, str2) { // from class: X.9O8
                        public static final long A04 = Double.doubleToRawLongBits(58.0d);
                        public final MigColorScheme A00;
                        public final String A01;
                        public final String A02;
                        public final FbUserSession A03;

                        {
                            C18P.A1I(fbUserSessionA09, migColorScheme);
                            this.A03 = fbUserSessionA09;
                            this.A00 = migColorScheme;
                            this.A02 = str;
                            this.A01 = str2;
                        }

                        @Override // p000X.C1H4
                        public C1GB render(C479229a c479229a) {
                            String str3;
                            C24750yX.A0G(c479229a, 0);
                            FbUserSession fbUserSession = this.A03;
                            String str4 = this.A02;
                            if ((str4 == null || str4.length() == 0) && ((str3 = this.A01) == null || str3.length() == 0)) {
                                return new C479929i();
                            }
                            C28u c28u = C28u.FLEX_END;
                            EnumC49622Gn enumC49622Gn = EnumC49622Gn.FLEX_START;
                            C29Y c29y = C29X.A02;
                            Integer num = C0RG.A00;
                            C29X c29xA0S = AbstractC93754aD.A0S(num, 100.0f, 0);
                            long j = A04;
                            Integer num2 = C0RG.A0C;
                            C29X c29xA01 = C61692qy.A01(C61682qx.A00(c29xA0S, num2, 0, j), C0RG.A0Y, C2GD.ABSOLUTE, 1);
                            long jA04 = AbstractC165617oR.A04();
                            C29X c29xA00 = C61682qx.A00(c29xA01, num2, 1, jA04);
                            Integer num3 = C0RG.A0j;
                            C29X c29xA002 = C61682qx.A00(c29xA00, num3, 1, jA04);
                            int iA05 = AbstractC165647oU.A05(this.A00, C09670Ly.A01(204.0f));
                            GradientDrawable gradientDrawable = new GradientDrawable();
                            gradientDrawable.setColors(new int[]{iA05, 0});
                            gradientDrawable.setOrientation(GradientDrawable.Orientation.BOTTOM_TOP);
                            C29X c29xA0R = AbstractC165637oT.A0R(C61692qy.A01(c29xA002, num, gradientDrawable, 2), num3, 2, true);
                            C41681s6 c41681s62 = c479229a.A06;
                            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s62);
                            String str5 = this.A01;
                            long j2 = C33S.A04;
                            C24750yX.A0G(fbUserSession, 1);
                            C33S c33s = new C33S();
                            c33s.A00 = fbUserSession;
                            c33s.A02 = str4;
                            c33s.A01 = str5;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c2h4A0V.A00(c33s);
                            return C2H5.A0m(c41681s62, c2h4A0V, c29xA0R, c28u, enumC49622Gn);
                        }
                    });
                }
            }
        } else if (this instanceof C1725384a) {
            C24750yX.A0G(interfaceC164647mX, 2);
            C1725884f c1725884f = (C1725884f) interfaceC164647mX.B09(C68Q.A00);
            if (c1725884f != null) {
                C26u c26uA00 = C26D.A00(c41681s6);
                c26uA00.A2P(c1gb);
                return AbstractC165607oQ.A0X(c26uA00, new C196569Nz(c1725884f.A00));
            }
        } else if (this instanceof C1725584c) {
            C24750yX.A0G(interfaceC164647mX, 2);
            C1725984g c1725984g = (C1725984g) interfaceC164647mX.B09(C6AF.A00);
            if (c1725984g != null) {
                C26u c26uA002 = C26D.A00(c41681s6);
                c26uA002.A2P(c1gb);
                final String str3 = c1725984g.A02;
                final String str4 = c1725984g.A01;
                final EnumC78663l7 enumC78663l7 = c1725984g.A00;
                return AbstractC165607oQ.A0X(c26uA002, new C1H4(enumC78663l7, str3, str4) { // from class: X.9O4
                    public static final long A03 = AbstractC165627oS.A0D();
                    public static final long A04 = AbstractC165627oS.A0E();
                    public final EnumC78663l7 A00;
                    public final String A01;
                    public final String A02;

                    {
                        C24750yX.A0G(str3, 1);
                        this.A02 = str3;
                        this.A01 = str4;
                        this.A00 = enumC78663l7;
                    }

                    @Override // p000X.C1H4
                    public C1GB render(C479229a c479229a) {
                        boolean zA1b = AbstractC93734aB.A1b(c479229a);
                        C29X c29xA01 = C61692qy.A01(AbstractC165637oT.A0L(C61682qx.A00(AbstractC165637oT.A0P(AbstractC165607oQ.A0d(null, AbstractC165617oR.A0S(C0RG.A00, AbstractC165607oQ.A0f(zA1b ? 1 : 0))), C0RG.A0N, zA1b ? 1 : 0), C0RG.A01, 1, AbstractC165617oR.A04()), AbstractC165607oQ.A0r(zA1b ? 1 : 0, A03), zA1b ? 1 : 0, A04), C0RG.A0Y, C2GD.ABSOLUTE, 1);
                        C41681s6 c41681s62 = c479229a.A06;
                        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s62);
                        EnumC78663l7 enumC78663l72 = this.A00;
                        if (enumC78663l72 == null) {
                            enumC78663l72 = EnumC78663l7.A0T;
                        }
                        c2h4A0V.A00(new C78673l8(null, enumC78663l72, C0RG.A0C, C0RG.A0T));
                        String str5 = this.A02;
                        C29W c29w = C29W.A02;
                        Integer num = C0RG.A0j;
                        Integer num2 = C0RG.A0h;
                        c2h4A0V.A00(new C9NZ(null, c29w, str5, num, num2, 2, true));
                        String str6 = this.A01;
                        return AbstractC165607oQ.A0a(str6 == null ? null : new C9NZ(null, c29w, str6, C0RG.A1G, num2, 2, true), c41681s62, c2h4A0V, c29xA01);
                    }
                });
            }
        } else if (this instanceof C1725484b) {
            C24750yX.A0G(interfaceC164647mX, 2);
            C186408pw c186408pw = (C186408pw) interfaceC164647mX.B09(C6AD.A00);
            if (c186408pw != null) {
                C26u c26uA003 = C26D.A00(c41681s6);
                c26uA003.A2P(c1gb);
                return AbstractC165607oQ.A0X(c26uA003, new C9O1((EnumC78663l7) c186408pw.A00, c186408pw.A01));
            }
        } else {
            C1725784e c1725784e = (C1725784e) this;
            C24750yX.A0G(interfaceC164647mX, 2);
            C186248pg c186248pg = (C186248pg) interfaceC164647mX.B09(C142596li.A00);
            if (c186248pg != null) {
                FbUserSession fbUserSessionA092 = AbstractC93764aE.A09(c41681s6);
                C26u c26uA0W = AbstractC165607oQ.A0W(c1gb, c41681s6);
                C186248pg c186248pg2 = (C186248pg) interfaceC164647mX.B09(C6E3.A00);
                if (c186248pg2 == null || c186248pg2.A00) {
                    AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
                    anonymousClass273A01.A2S(EnumC49622Gn.FLEX_END);
                    anonymousClass273A01.A0R();
                    anonymousClass273A01.A0T();
                    MigColorScheme migColorScheme2 = c1725784e.A00;
                    boolean z = c186248pg.A00;
                    C29Y c29y = C29X.A02;
                    long jA06 = AbstractC165617oR.A06();
                    anonymousClass273A01.A2P(new C196279Mw(AbstractC165637oT.A0M(null, AbstractC165607oQ.A0s(C0RG.A0A, 0, jA06), 0, jA06), migColorScheme2, z));
                    c196179Mm = anonymousClass273A01.A00;
                } else {
                    c196179Mm = new C196179Mm(fbUserSessionA092, c1725784e.A00);
                }
                return AbstractC165607oQ.A0X(c26uA0W, c196179Mm);
            }
        }
        return c1gb;
    }
}
