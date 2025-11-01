package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.2s5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C62352s5 implements InterfaceC09490Kz {

    /* renamed from: $t */
    public final int f155$t;
    public final Object A00;

    public C62352s5(Object obj, int i) {
        this.f155$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC09490Kz
    public void CG9(String str) {
        switch (this.f155$t) {
            case 0:
                C24750yX.A0G(str, 0);
                FbUserSession fbUserSession = C19p.A07;
                C1T1 c1t1 = (C1T1) this.A00;
                C1T1.A04(c1t1, new C82573sK(C273418w.A04(c1t1.A0C), c1t1.A00, c1t1, null, null, "connect_failed", str, null, 2, -1), 2);
                break;
            case 1:
                break;
            case 2:
                C1SL c1sl = (C1SL) this.A00;
                int i = c1sl.A02;
                if (i <= 5) {
                    C1SL.A00(c1sl, "mqtt_disconnected_", i);
                }
                c1sl.A02++;
                break;
            default:
                C31551Vi c31551Vi = (C31551Vi) this.A00;
                c31551Vi.A02 = false;
                int i2 = c31551Vi.A00;
                if (i2 <= 5) {
                    c31551Vi.A0I(AbstractC10760Rg.A0V("mqtt_disconnected_", i2));
                    c31551Vi.A00++;
                    break;
                }
                break;
        }
    }

    @Override // p000X.InterfaceC09490Kz
    public void CGA(String str) {
        switch (this.f155$t) {
            case 0:
                C24750yX.A0G(str, 0);
                C1T1 c1t1 = (C1T1) this.A00;
                C1T1.A04(c1t1, new C62052rZ(c1t1, c1t1.A00, null, null, str, 2, 1), 2);
                break;
            case 1:
                C31441St.A00((C31441St) this.A00);
                break;
            case 2:
                C1SL c1sl = (C1SL) this.A00;
                int i = c1sl.A02;
                if (i <= 5) {
                    C1SL.A00(c1sl, "mqtt_connecting_", i);
                    break;
                }
                break;
            default:
                C31551Vi c31551Vi = (C31551Vi) this.A00;
                int i2 = c31551Vi.A00;
                if (i2 <= 5) {
                    c31551Vi.A0I(AbstractC10760Rg.A0V("mqtt_connecting_", i2));
                    break;
                }
                break;
        }
    }

    @Override // p000X.InterfaceC09490Kz
    public void CGB() {
        switch (this.f155$t) {
            case 0:
                C1BN.A09();
                C1T1 c1t1 = (C1T1) this.A00;
                C1T1.A04(c1t1, new C62042rY(c1t1, c1t1.A00, null, null, 2, -1, -1, -1, 1), 2);
                break;
            case 1:
                break;
            case 2:
                C1SL c1sl = (C1SL) this.A00;
                int i = c1sl.A02;
                if (i <= 5) {
                    C1SL.A00(c1sl, "mqtt_connected_", i);
                    break;
                }
                break;
            default:
                C31551Vi c31551Vi = (C31551Vi) this.A00;
                c31551Vi.A02 = true;
                int i2 = c31551Vi.A00;
                if (i2 <= 5) {
                    c31551Vi.A0I(AbstractC10760Rg.A0V("mqtt_connected_", i2));
                    break;
                }
                break;
        }
    }

    @Override // p000X.InterfaceC09490Kz
    public void CGC(String str) {
        switch (this.f155$t) {
            case 0:
                C24750yX.A0G(str, 0);
                FbUserSession fbUserSession = C19p.A07;
                C1T1 c1t1 = (C1T1) this.A00;
                C1T1.A04(c1t1, new C82573sK(C273418w.A04(c1t1.A0C), c1t1.A00, c1t1, null, null, str, null, null, 2, -1), 2);
                break;
            case 1:
                break;
            case 2:
                C1SL c1sl = (C1SL) this.A00;
                int i = c1sl.A02;
                if (i <= 5) {
                    C1SL.A00(c1sl, "mqtt_disconnected_", i);
                }
                c1sl.A02++;
                break;
            default:
                C31551Vi c31551Vi = (C31551Vi) this.A00;
                c31551Vi.A02 = false;
                int i2 = c31551Vi.A00;
                if (i2 <= 5) {
                    c31551Vi.A0I(AbstractC10760Rg.A0V("mqtt_disconnected_", i2));
                    c31551Vi.A00++;
                    break;
                }
                break;
        }
    }

    @Override // p000X.InterfaceC09490Kz
    public void D1V(String str) {
        if (this.f155$t == 0) {
            C24750yX.A0G(str, 0);
            C1T1 c1t1 = (C1T1) this.A00;
            C1T1.A04(c1t1, new C22410AlA(str, c1t1.A00, 12), 2);
        }
    }

    @Override // p000X.InterfaceC09490Kz
    public void D1W(int i, String str) {
    }
}
