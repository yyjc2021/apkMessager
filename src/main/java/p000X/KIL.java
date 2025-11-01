package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes8.dex */
public abstract class KIL implements InterfaceC44580Kz0 {
    public JY7 A00;
    public final String A01;
    public final boolean A02;
    public final boolean A03;

    public KIL(String str, boolean z, boolean z2) {
        this.A01 = str;
        this.A02 = z;
        this.A03 = z2;
    }

    public int A00() {
        if (this instanceof C39292IlQ) {
            return 238951310;
        }
        if (this instanceof C39293IlR) {
            return 668073985;
        }
        return this instanceof C39294IlS ? ((C39294IlS) this).A00 : this instanceof C39295IlT ? 238953950 : 238957173;
    }

    public void A01() {
        if (A04()) {
            int iA00 = A00();
            C40845JUx c40845JUx = JY7.A05;
            String str = this.A01;
            if (str == null || str.length() <= 0) {
                str = null;
            }
            this.A00 = c40845JUx.A00("", str, iA00, this.A02, this.A03);
        }
    }

    public final void A02(C36881iW c36881iW, String str) {
        C24750yX.A0G(c36881iW, 0);
        if (A04()) {
            String strA09 = c36881iW.A09(C36881iW.A02());
            String strA0G = c36881iW.A0G(C36881iW.A02(), "");
            C24750yX.A0C(strA0G);
            String strA07 = c36881iW.A07();
            if (strA07 == null) {
                strA07 = "";
            }
            String strA03 = AbstractC41861sQ.A03(strA07);
            String strA08 = c36881iW.A08();
            if (A04()) {
                JY7 jy7 = this.A00;
                if (jy7 != null) {
                    jy7.A01(strA09, strA0G, strA03, strA08);
                }
                JY7 jy72 = this.A00;
                if (jy72 != null) {
                    if (str == null) {
                        str = "";
                    }
                    jy72.A00(C18M.A00(115), str);
                }
            }
        }
    }

    public void A03(String str, boolean z) {
        JY7 jy7;
        C24750yX.A0G(str, 0);
        if (!A04() || (jy7 = this.A00) == null) {
            return;
        }
        jy7.A03.markerAnnotate(jy7.A01, jy7.A00, str, z);
    }

    public boolean A04() {
        if (this instanceof C39293IlR) {
            C39293IlR c39293IlR = (C39293IlR) this;
            if (!AbstractC12100Xa.A15(c39293IlR.A01, c39293IlR.A00)) {
                return false;
            }
            boolean zA05 = ((C40691qE) C272118f.A01(16674)).A05("freemium_models");
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC93754aD.A0l(65552);
            if (interfaceC90234Iy == null) {
                return false;
            }
            FbUserSession fbUserSession = C19p.A07;
            C1BN.A06(interfaceC90234Iy);
            boolean zA1X = C18N.A1X(C1CO.A08(), 36310632786756621L);
            if (!zA05 || !zA1X) {
                return false;
            }
        } else if (this instanceof C39294IlS) {
            InterfaceC90234Iy interfaceC90234Iy2 = C39294IlS.A01;
            if (interfaceC90234Iy2 == null) {
                interfaceC90234Iy2 = (InterfaceC90234Iy) AbstractC93754aD.A0l(65552);
                C39294IlS.A01 = interfaceC90234Iy2;
            }
            if (interfaceC90234Iy2 == null) {
                return false;
            }
            FbUserSession fbUserSession2 = C19p.A07;
            C1BN.A06(interfaceC90234Iy2);
            if (!C18N.A1X(C1CO.A08(), 36310632786691084L)) {
                return false;
            }
            C40691qE c40691qE = C39294IlS.A02;
            if (c40691qE == null) {
                c40691qE = (C40691qE) C272118f.A01(16674);
                C39294IlS.A02 = c40691qE;
            }
            if (c40691qE != null) {
                return c40691qE.A05("freemium_models");
            }
            return false;
        }
        return true;
    }

    @Override // p000X.InterfaceC44580Kz0
    public void A5J(String str, String str2) {
        JY7 jy7;
        if (!A04() || (jy7 = this.A00) == null) {
            return;
        }
        jy7.A00(str, str2);
    }

    @Override // p000X.InterfaceC44580Kz0
    public void ARE(String str) {
        JY7 jy7;
        if (!A04() || (jy7 = this.A00) == null) {
            return;
        }
        if (str != null) {
            AbstractC36437HSs.A1S(jy7, str);
        }
        jy7.A03.markerEnd(jy7.A01, jy7.A00, (short) 2);
    }

    @Override // p000X.InterfaceC44580Kz0
    public void ATB(String str, String str2) {
        JY7 jy7;
        if (!A04() || (jy7 = this.A00) == null) {
            return;
        }
        if (str != null) {
            AbstractC36437HSs.A1S(jy7, str);
        }
        if (str2 != null) {
            jy7.A03.markerAnnotate(jy7.A01, jy7.A00, AbstractC76793hO.A00(32), str2);
        }
        jy7.A03.markerEnd(jy7.A01, jy7.A00, (short) 3);
    }

    @Override // p000X.InterfaceC44580Kz0
    public String Aup() {
        String str;
        JY7 jy7 = this.A00;
        return (jy7 == null || (str = jy7.A04) == null) ? "" : str;
    }

    @Override // p000X.InterfaceC44580Kz0
    public void BiQ(String str) {
        JY7 jy7;
        C24750yX.A0G(str, 0);
        if (!A04() || (jy7 = this.A00) == null) {
            return;
        }
        AbstractC36437HSs.A1S(jy7, str);
    }
}
