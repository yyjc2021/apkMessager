package p000X;

import java.util.List;

/* renamed from: X.6Ez, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C131146Ez extends AbstractC29761Kr {
    public int A00 = 0;
    public C4AG A01 = null;
    public C4AG A02 = null;
    public final /* synthetic */ C131136Ey A03;

    public C131146Ez(C131136Ey c131136Ey) {
        this.A03 = c131136Ey;
        if (A03()) {
            return;
        }
        A07(AnonymousClass001.A0T("No data source supplier or supplier returned null."));
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r1v0 X.6Ez) */
    public static synchronized C4AG A01(C131146Ez c131146Ez) {
        C4AG c4ag;
        synchronized (c131146Ez) {
            c4ag = c131146Ez.A02;
        }
        return c4ag;
    }

    public static void A02(C4AG c4ag, C131146Ez c131146Ez) {
        synchronized (c131146Ez) {
            if (c131146Ez.isClosed() || c4ag != c131146Ez.A01) {
                return;
            }
            c131146Ez.A01 = null;
            if (c4ag != A01(c131146Ez) && c4ag != null) {
                c4ag.AGF();
            }
            if (c131146Ez.A03()) {
                return;
            }
            c131146Ez.A09(c4ag.Anr(), ((AbstractC29761Kr) c4ag).A04);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0021 A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A03() {
        InterfaceC90384Js interfaceC90384Js;
        synchronized (this) {
            if (!isClosed()) {
                int i = this.A00;
                List list = this.A03.A00;
                if (i < list.size()) {
                    int i2 = this.A00;
                    this.A00 = i2 + 1;
                    interfaceC90384Js = (InterfaceC90384Js) list.get(i2);
                } else {
                    interfaceC90384Js = null;
                }
            }
        }
        C4AG c4ag = interfaceC90384Js != null ? (C4AG) interfaceC90384Js.get() : null;
        synchronized (this) {
            if (isClosed()) {
                if (c4ag == null) {
                    return false;
                }
                c4ag.AGF();
                return false;
            }
            this.A01 = c4ag;
            if (c4ag == null) {
                return false;
            }
            c4ag.DDv(new AnonymousClass495() { // from class: X.6F0
                @Override // p000X.AnonymousClass495
                public void BtJ(C4AG c4ag2) {
                }

                @Override // p000X.AnonymousClass495
                public void C4U(C4AG c4ag2) {
                    C131146Ez.A02(c4ag2, this.A00);
                }

                @Override // p000X.AnonymousClass495
                public void CHJ(C4AG c4ag2) {
                    C4AG c4ag3;
                    if (!c4ag2.BRo()) {
                        if (c4ag2.BXc()) {
                            C131146Ez.A02(c4ag2, this.A00);
                            return;
                        }
                        return;
                    }
                    C131146Ez c131146Ez = this.A00;
                    boolean zBXc = c4ag2.BXc();
                    synchronized (c131146Ez) {
                        if (c4ag2 == c131146Ez.A01 && c4ag2 != (c4ag3 = c131146Ez.A02)) {
                            if (c4ag3 == null || zBXc) {
                                c131146Ez.A02 = c4ag2;
                            } else {
                                c4ag3 = null;
                            }
                            if (c4ag3 != null) {
                                c4ag3.AGF();
                            }
                        }
                    }
                    if (c4ag2 == C131146Ez.A01(c131146Ez)) {
                        c131146Ez.A08(null, ((AbstractC29761Kr) c4ag2).A04, c4ag2.BXc());
                    }
                }

                @Override // p000X.AnonymousClass495
                public void CN0(C4AG c4ag2) {
                    C131146Ez c131146Ez = this.A00;
                    c131146Ez.A05(Math.max(c131146Ez.B7m(), c4ag2.B7m()));
                }
            }, C85753z1.A00);
            return true;
        }
    }

    @Override // p000X.AbstractC29761Kr, p000X.C4AG
    public boolean AGF() {
        synchronized (this) {
            if (!super.AGF()) {
                return false;
            }
            C4AG c4ag = this.A01;
            this.A01 = null;
            C4AG c4ag2 = this.A02;
            this.A02 = null;
            if (c4ag2 != null) {
                c4ag2.AGF();
            }
            if (c4ag == null) {
                return true;
            }
            c4ag.AGF();
            return true;
        }
    }

    @Override // p000X.AbstractC29761Kr, p000X.C4AG
    public synchronized Object BAr() {
        C4AG c4agA01;
        c4agA01 = A01(this);
        return c4agA01 != null ? c4agA01.BAr() : null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000e  */
    @Override // p000X.AbstractC29761Kr, p000X.C4AG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized boolean BRo() {
        boolean z;
        C4AG c4agA01 = A01(this);
        if (c4agA01 != null) {
            z = c4agA01.BRo();
        }
        return z;
    }
}
