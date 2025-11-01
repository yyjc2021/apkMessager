package p000X;

import android.text.Layout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class Ez8 extends AbstractC874845h {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C52082Sn A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C33793Fvo A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C34400GPo A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public F4D A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A06;

    public Ez8() {
        super("MSGRSupportInboxDetailSection");
    }

    @Override // p000X.AbstractC90174Ip
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        C31051EgG c31051EgG;
        if (c89744Gn.A01 != 1935729872) {
            return null;
        }
        JTJ jtj = (JTJ) obj;
        C1GF c1gf = c89744Gn.A00;
        C4AQ c4aq = c1gf.A01;
        C44101wk c44101wk = (C44101wk) c1gf.A00;
        EnumC46569MFw enumC46569MFw = jtj.A01;
        HT4 ht4 = (HT4) jtj.A03;
        Throwable th = jtj.A04;
        Ez8 ez8 = (Ez8) c4aq;
        FbUserSession fbUserSession = ez8.A00;
        MigColorScheme migColorScheme = ez8.A05;
        C52082Sn c52082Sn = ez8.A01;
        F4D f4d = ez8.A04;
        C34400GPo c34400GPo = ez8.A03;
        String str = ez8.A06;
        C33793Fvo c33793Fvo = ez8.A02;
        C27570Cxo c27570Cxo = (C27570Cxo) AbstractC272018e.A05(82758);
        GE3 ge3 = (GE3) C272118f.A01(99686);
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        int iOrdinal = enumC46569MFw.ordinal();
        if (iOrdinal == 2) {
            ge3.A03("report_detail_load_succeeded");
            if (ht4.A0L(-1096633922, C31039Eg4.class, 2016145377) == null || (c31051EgG = (C31051EgG) AbstractC165607oQ.A0H(C18N.A0J(ht4, C31039Eg4.class, -1096633922, 2016145377), C31051EgG.class, 265604876, -706210285)) == null) {
                C51502Pv c51502PvA00 = C2Pu.A00(c44101wk);
                BZ3 bz3A05 = C25470Bx8.A05(c44101wk);
                bz3A05.A2P(2132023194);
                HA0 ha0 = new HA0(c52082Sn);
                C25470Bx8 c25470Bx8 = bz3A05.A01;
                c25470Bx8.A03 = ha0;
                c25470Bx8.A04 = true;
                int iB7S = migColorScheme.B7S();
                C25470Bx8 c25470Bx82 = bz3A05.A01;
                c25470Bx82.A00 = iB7S;
                c25470Bx82.A01 = Layout.Alignment.ALIGN_NORMAL;
                c51502PvA00.A05(bz3A05.A2N());
                AbstractC22354AkF.A1P(c45131yYA0W, c51502PvA00);
                c27570Cxo.A00(str, "Item detail is null", 0L);
            } else {
                C51502Pv c51502PvA002 = C2Pu.A00(c44101wk);
                C31987Ewr c31987Ewr = new C31987Ewr();
                C31808Etj c31808Etj = new C31808Etj(c31987Ewr, c44101wk, 0, 0);
                c31808Etj.A03 = new String[]{"colorScheme", "fbUserSession", "model"};
                BitSet bitSetA1D = AbstractC93734aB.A1D(3);
                c31808Etj.A02 = bitSetA1D;
                c31808Etj.A01 = c31987Ewr;
                c31808Etj.A00 = c44101wk;
                bitSetA1D.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c31987Ewr.A00 = fbUserSession;
                bitSetA1D.set(1);
                c31987Ewr.A02 = migColorScheme;
                bitSetA1D.set(0);
                c31987Ewr.A01 = c31051EgG;
                bitSetA1D.set(2);
                c51502PvA002.A04(c31808Etj);
                AbstractC22354AkF.A1P(c45131yYA0W, c51502PvA002);
                C51502Pv c51502PvA003 = C2Pu.A00(c44101wk);
                C31992Eww c31992Eww = new C31992Eww();
                C31807Eti c31807Eti = new C31807Eti(c31992Eww, c44101wk, 0, 0);
                c31807Eti.A03 = new String[]{"colorScheme", "fbUserSession", "model", "presenter"};
                BitSet bitSetA1D2 = AbstractC93734aB.A1D(4);
                c31807Eti.A02 = bitSetA1D2;
                c31807Eti.A01 = c31992Eww;
                c31807Eti.A00 = c44101wk;
                bitSetA1D2.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c31992Eww.A00 = fbUserSession;
                bitSetA1D2.set(1);
                c31992Eww.A03 = migColorScheme;
                bitSetA1D2.set(0);
                c31992Eww.A01 = c31051EgG;
                bitSetA1D2.set(2);
                c31992Eww.A02 = c34400GPo;
                bitSetA1D2.set(3);
                c51502PvA003.A04(c31807Eti);
                AbstractC22354AkF.A1P(c45131yYA0W, c51502PvA003);
                C51502Pv c51502PvA004 = C2Pu.A00(c44101wk);
                Ex5 ex5 = new Ex5();
                C31806Eth c31806Eth = new C31806Eth(ex5, c44101wk, 0, 0);
                c31806Eth.A03 = new String[]{"actionClickListener", "colorScheme", "fbUserSession", "gatingUtil", "model", "presenter"};
                BitSet bitSetA1D3 = AbstractC93734aB.A1D(6);
                c31806Eth.A02 = bitSetA1D3;
                c31806Eth.A01 = ex5;
                c31806Eth.A00 = c44101wk;
                bitSetA1D3.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                ex5.A00 = fbUserSession;
                bitSetA1D3.set(2);
                ex5.A05 = migColorScheme;
                bitSetA1D3.set(1);
                ex5.A04 = f4d;
                bitSetA1D3.set(0);
                ex5.A03 = c34400GPo;
                bitSetA1D3.set(5);
                ex5.A01 = c33793Fvo;
                bitSetA1D3.set(3);
                ex5.A02 = c31051EgG;
                bitSetA1D3.set(4);
                c51502PvA004.A04(c31806Eth);
                AbstractC22354AkF.A1P(c45131yYA0W, c51502PvA004);
                c34400GPo.A00 = c31051EgG;
                C24750yX.A0G(str, 1);
                C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c27570Cxo.A00), C18M.A00(1878));
                if (c62112rgA0A.isSampled()) {
                    c62112rgA0A.A7f("item_id", str);
                    c62112rgA0A.Beo();
                }
            }
        } else if (iOrdinal == 0 || iOrdinal == 1) {
            C51502Pv c51502PvA005 = C2Pu.A00(c44101wk);
            BZP bzpA05 = C25452Bwq.A05(c44101wk);
            bzpA05.A2Q(fbUserSession);
            bzpA05.A01.A04 = EnumC49622Gn.CENTER;
            bzpA05.A0G();
            bzpA05.A2R(migColorScheme);
            c51502PvA005.A05(bzpA05.A2N());
            AbstractC22354AkF.A1P(c45131yYA0W, c51502PvA005);
        } else if (iOrdinal == 3) {
            C24750yX.A0I(fbUserSession, str);
            c27570Cxo.A00(str, th != null ? th.getMessage() : null, 1L);
            ge3.A04("report_detail_load_failed", th != null ? th.getMessage() : null);
        }
        return c45131yYA0W.A00;
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        FbUserSession fbUserSession = this.A00;
        String str = this.A06;
        C45141yZ c45141yZ = new C45141yZ();
        C38742IXf c38742IXf = new C38742IXf();
        c38742IXf.A03 = fbUserSession;
        c38742IXf.A05 = new C34957GiA(str, 1);
        c38742IXf.A01 = 10L;
        c38742IXf.A00 = 10L;
        c38742IXf.A04 = AbstractC90174Ip.A06(c44101wk, Ez8.class, "MSGRSupportInboxDetailSection");
        c45141yZ.A00.add(c38742IXf);
        return c45141yZ;
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x001c, code lost:
    
        if (r1.equals(r0) == false) goto L70;
     */
    @Override // p000X.AbstractC874845h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                Ez8 ez8 = (Ez8) abstractC874845h;
                F4D f4d = this.A04;
                F4D f4d2 = ez8.A04;
                if (f4d == null) {
                    if (f4d2 != null) {
                        return false;
                    }
                }
                MigColorScheme migColorScheme = this.A05;
                MigColorScheme migColorScheme2 = ez8.A05;
                if (migColorScheme != null) {
                    if (!migColorScheme.equals(migColorScheme2)) {
                        return false;
                    }
                } else if (migColorScheme2 != null) {
                    return false;
                }
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = ez8.A00;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                C33793Fvo c33793Fvo = this.A02;
                C33793Fvo c33793Fvo2 = ez8.A02;
                if (c33793Fvo != null) {
                    if (!c33793Fvo.equals(c33793Fvo2)) {
                        return false;
                    }
                } else if (c33793Fvo2 != null) {
                    return false;
                }
                String str = this.A06;
                String str2 = ez8.A06;
                if (str != null) {
                    if (!str.equals(str2)) {
                        return false;
                    }
                } else if (str2 != null) {
                    return false;
                }
                C34400GPo c34400GPo = this.A03;
                C34400GPo c34400GPo2 = ez8.A03;
                if (c34400GPo != null) {
                    if (!c34400GPo.equals(c34400GPo2)) {
                        return false;
                    }
                } else if (c34400GPo2 != null) {
                    return false;
                }
                C52082Sn c52082Sn = this.A01;
                C52082Sn c52082Sn2 = ez8.A01;
                if (c52082Sn != null) {
                    if (!c52082Sn.equals(c52082Sn2)) {
                        return false;
                    }
                } else if (c52082Sn2 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }
}
