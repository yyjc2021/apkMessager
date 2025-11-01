package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.executor.GraphQLResult;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.796 */
/* loaded from: classes4.dex */
public abstract class AnonymousClass796 {
    public volatile C1281661u A00;

    public void A08() {
        if (this instanceof C139956go) {
            C139956go c139956go = (C139956go) this;
            c139956go.A07 = true;
            if (c139956go.A0O) {
                return;
            }
            C152567Br c152567Br = c139956go.A0L;
            if (c152567Br.A02()) {
                return;
            }
            C1279360w c1279360w = c139956go.A0B;
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(c1279360w.A00, 65552);
            FbUserSession fbUserSession = C19p.A07;
            C1BN.A06(interfaceC90234Iy);
            c139956go.A0O = true;
            C84783ws c84783ws = c152567Br.A0C;
            String str = c84783ws != null ? c84783ws.A08 : null;
            List list = c139956go.A0F;
            if (list.isEmpty()) {
                ((C139996gs) c139956go.A0A.get()).A03(c1279360w.A01, c152567Br, str);
            } else if (((C152577Bs) list.get(0)).A00 == 3) {
                ((C139996gs) c139956go.A0A.get()).A03(c1279360w.A01, c152567Br, str);
            }
        }
    }

    public void A09() {
        if (this instanceof C139956go) {
            C139956go c139956go = (C139956go) this;
            c139956go.A07 = false;
            c139956go.A0O = false;
            c139956go.A0F.clear();
        }
    }

    public final void A0A(Object obj) {
        C1281661u c1281661u = this.A00;
        C1279160u.A00();
        try {
            C4CM c4cm = c1281661u.A02;
            if (c4cm.BZf()) {
                C1281661u.A02(c1281661u, obj);
            } else {
                c4cm.Chr(new HDO(c1281661u, obj), "Emitter_emitResult");
            }
        } finally {
            C1279160u.A00();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x00dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int A0B() {
        int i;
        ENZ enz;
        if (!(this instanceof C139956go)) {
            return 1;
        }
        C139956go c139956go = (C139956go) this;
        C1279360w c1279360w = c139956go.A0B;
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(c1279360w.A00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        if (((C112265Nr) c139956go.A0M).A02 == 0) {
            i = 3;
        } else {
            i = 2;
            if (!C18N.A1X(((C30438ENb) c139956go.A03.get()).A00, 36323685180527159L) || !C139956go.A07(c139956go) || c139956go.A0P) {
                if (C139956go.A07(c139956go)) {
                    C152577Bs c152577Bs = c139956go.A0N;
                    if (c139956go.A0L.A02() || c152577Bs == null || c152577Bs.A02 || !c152577Bs.A01 || c139956go.A0P) {
                        C152577Bs c152577Bs2 = c139956go.A0N;
                        if ((c139956go.A0L.A02() || c152577Bs2 == null || c152577Bs2.A02) && (enz = c139956go.A0M) != null) {
                            int i2 = ((C112265Nr) enz).A02;
                            if (i2 != 2 || !enz.A01()) {
                                Integer num = C1C7.A00;
                                C152567Br c152567Br = c139956go.A0L;
                                C139956go.A06(c152567Br, c139956go);
                                if (c152567Br.A02()) {
                                    i = 1;
                                } else if (i2 != 2 || enz.A02 != null) {
                                    c139956go.A00.get();
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    long j = c152567Br.A01;
                                    boolean z = false;
                                    if (i2 == 2) {
                                        boolean z2 = ((AbstractC1519679d) enz.A02).A03 != null;
                                        if (z2 && ((AbstractC1519679d) enz.A02).A00 + (j * 1000) <= jCurrentTimeMillis) {
                                            z = true;
                                        }
                                        if (enz == c139956go.A0M && z) {
                                            i = 3;
                                            C139956go.A05(c139956go);
                                            c139956go.A0M = ENZ.A00();
                                        } else {
                                            long j2 = c152567Br.A00;
                                            if (!z2 || ((AbstractC1519679d) enz.A02).A00 + (j2 * 1000) > jCurrentTimeMillis) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        C139996gs c139996gs = (C139996gs) c139956go.A0A.get();
        C4N1 c4n1 = c1279360w.A01;
        String strA0Z = AbstractC10760Rg.A0Z("data_validity_", c139956go.A0L.A00());
        String strValueOf = String.valueOf(i);
        InterfaceC140006gt interfaceC140006gtA02 = c139996gs.A02(c4n1);
        if (interfaceC140006gtA02 != null) {
            interfaceC140006gtA02.Bia(strA0Z, strValueOf);
        }
        return i;
    }

    public void A0C() {
        if (this instanceof C1281461s) {
            C1281461s c1281461s = (C1281461s) this;
            c1281461s.A00.Cp8(c1281461s);
        } else {
            if (this instanceof C139966gp) {
                return;
            }
            ((C95214d3) ((C139956go) this).A01.get()).A0C();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:84:0x0059, code lost:
    
        if (r12 != 4) goto L85;
     */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0D(int i) {
        C152567Br c152567Br;
        ENZ enz;
        C112315Ny c112315Ny;
        if (this instanceof C1281461s) {
            C1281461s c1281461s = (C1281461s) this;
            int i2 = 3;
            if (i == 0) {
                c112315Ny = c1281461s.A00;
            } else if (i != 1) {
                if (i != 3) {
                    C18960nH.A0O("DataSourceEmitter", "onFetch(%d) is a no-op", AnonymousClass001.A1Z(i));
                    return;
                }
                c112315Ny = c1281461s.A00;
            } else {
                c112315Ny = c1281461s.A00;
                i2 = 2;
            }
            c112315Ny.CrH(i2);
            return;
        }
        if (this instanceof C139966gp) {
            C139966gp c139966gp = (C139966gp) this;
            if (i == 1) {
                c139966gp.A0A(c139966gp.A00.get());
                return;
            }
            return;
        }
        C139956go c139956go = (C139956go) this;
        FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC272018e.A07(c139956go.A0B.A00, 65552));
        Integer num = C1C7.A00;
        if (i != 0) {
            int i3 = 1;
            if (i != 1) {
                i3 = 3;
                if (i != 3) {
                }
                c152567Br = c139956go.A0L;
                C139956go.A06(c152567Br, c139956go);
                C139956go.A03(fbUserSessionA08, c152567Br, c139956go, i3);
            } else if (((C112265Nr) c139956go.A0M).A02 == 0) {
                c152567Br = c139956go.A0L;
                C139956go.A06(c152567Br, c139956go);
                C139956go.A03(fbUserSessionA08, c152567Br, c139956go, 0);
            } else {
                c152567Br = c139956go.A0L;
                C139956go.A06(c152567Br, c139956go);
                C139956go.A03(fbUserSessionA08, c152567Br, c139956go, i3);
            }
            if (c152567Br != null) {
                boolean zA02 = c152567Br.A02();
                ENZ enz2 = c139956go.A0M;
                if (zA02) {
                    if (enz2.A02 != null || enz2.A05 != null || ((C112265Nr) enz2).A02 != 2) {
                        enz = new ENZ(enz2.A00, EnumC94414bQ.A07, null, null, enz2, null, null, 2, ((C112265Nr) enz2).A00);
                        c139956go.A0M = enz;
                    }
                } else if (((C112265Nr) enz2).A02 == 2 || ((C112265Nr) enz2).A00 != i || enz2.A03 != c139956go.A0K) {
                    C36791HdL c36791HdL = c139956go.A0K;
                    GraphQLResult graphQLResult = enz2.A02;
                    Throwable th = enz2.A05;
                    enz = new ENZ(enz2.A00, enz2.A01, graphQLResult, c36791HdL, enz2, null, th, 1, i);
                    c139956go.A0M = enz;
                }
                C139956go.A04(c139956go.A0M, c139956go);
                return;
            }
        }
        throw C18O.A0V("Config is null for fetchType: ", i);
    }

    public void A0E(Object obj) {
        C44972LEx c44972LEx;
        if (!(this instanceof C139956go)) {
            if (this instanceof C139966gp) {
                C139966gp c139966gp = (C139966gp) this;
                c139966gp.A00.set(obj);
                c139966gp.A0A(obj);
                return;
            }
            return;
        }
        C139956go c139956go = (C139956go) this;
        C152567Br c152567Br = (C152567Br) obj;
        Integer num = c139956go.A06;
        Integer num2 = C0RG.A01;
        C4N1 c4n1 = c139956go.A0C;
        if (num == num2) {
            InterfaceC163807l5 interfaceC163807l5 = (InterfaceC163807l5) c139956go.A02.get();
            C154927Lg c154927Lg = new C154927Lg(c4n1);
            c154927Lg.A00 = interfaceC163807l5;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c44972LEx = c154927Lg;
        } else {
            c44972LEx = new C44972LEx(c4n1);
        }
        c139956go.A04 = c44972LEx;
        C1279360w c1279360w = c139956go.A0B;
        AbstractC93744aC.A17(c1279360w.A00);
        if (C139956go.A06(c152567Br, c139956go)) {
            C139956go.A04(c139956go.A0M, c139956go);
            return;
        }
        c139956go.A0L = c152567Br;
        c139956go.A0A.get();
        c1279360w.A01.A02("DYNAMIC_TTRC");
        c139956go.A0D(0);
    }
}
