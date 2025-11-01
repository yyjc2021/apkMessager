package p000X;

import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.61t */
/* loaded from: classes4.dex */
public final class C1281561t extends C4N2 {
    public final C1281761v A00;
    public final C1281661u A01;
    public final AtomicBoolean A02;
    public final String A03;

    public C1281561t(C1279360w c1279360w, C1281761v c1281761v, C1281661u c1281661u, String str) {
        super(c1279360w, c1281761v, AbstractC29461Jl.A02());
        this.A02 = new AtomicBoolean(false);
        this.A01 = c1281661u;
        this.A03 = str;
        this.A00 = c1281761v;
    }

    public static C1281561t A01(C1279360w c1279360w, AnonymousClass796 anonymousClass796) {
        C1281661u c1281661u = new C1281661u(anonymousClass796, AbstractC29461Jl.A02());
        anonymousClass796.A00 = c1281661u;
        C1281561t c1281561t = new C1281561t(c1279360w, new C1281761v(), c1281661u, null);
        C4CM c4cm = c1281661u.A02;
        if (c4cm.BZf()) {
            C1281661u.A00(c1281561t, c1281661u);
            return c1281561t;
        }
        c4cm.Chr(new RunnableC1281861w(c1281561t, c1281661u), "Emitter_subscribe");
        return c1281561t;
    }

    public static C1281561t A02(C1279360w c1279360w, AnonymousClass796 anonymousClass796, String str) {
        C1281661u c1281661u = new C1281661u(anonymousClass796, AbstractC29461Jl.A02());
        anonymousClass796.A00 = c1281661u;
        C1281561t c1281561t = new C1281561t(c1279360w, new C1281761v(), c1281661u, str);
        C4CM c4cm = c1281661u.A02;
        if (c4cm.BZf()) {
            C1281661u.A00(c1281561t, c1281661u);
            return c1281561t;
        }
        c4cm.Chr(new RunnableC1281861w(c1281561t, c1281661u), "Emitter_subscribe");
        return c1281561t;
    }

    private void A03() {
        if (this.A02.compareAndSet(false, true)) {
            final C1281661u c1281661u = this.A01;
            C4CM c4cm = c1281661u.A02;
            if (c4cm.BZf()) {
                c1281661u.A01.A08();
            } else {
                c4cm.Chr(new Runnable() { // from class: X.6gq
                    public static final String __redex_internal_original_name = "Emitter$6";

                    @Override // java.lang.Runnable
                    public void run() {
                        c1281661u.A01.A08();
                    }
                }, "Emitter_onAttach");
            }
        }
    }

    @Override // p000X.C4N2
    public void A05() {
        if (this.A02.compareAndSet(true, false)) {
            C1281661u c1281661u = this.A01;
            C4CM c4cm = c1281661u.A02;
            if (c4cm.BZf()) {
                c1281661u.A01.A09();
            } else {
                c4cm.Chr(new HBW(c1281661u), "Emitter_onDetach");
            }
        }
        C1281661u c1281661u2 = this.A01;
        C4CM c4cm2 = c1281661u2.A02;
        if (c4cm2.BZf()) {
            C1281661u.A01(this, c1281661u2);
        } else {
            c4cm2.Chr(new HDP(this, c1281661u2), "Emitter_unsubscribe");
        }
        this.A00.A03();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0031  */
    @Override // p000X.InterfaceC164817mo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean ATL(int i) {
        boolean z;
        if (i == 0) {
            A03();
        } else if (i != 1) {
            if (i == 2) {
                C1281761v c1281761v = this.A00;
                Object objA02 = c1281761v.A02();
                C1281661u c1281661u = this.A01;
                int iA0B = c1281661u.A01.A0B();
                boolean z2 = false;
                if (iA0B != 2) {
                    z = iA0B == 3;
                }
                if (iA0B == 3) {
                    z2 = true;
                    c1281761v.A09(objA02);
                }
                A03();
                if (z) {
                    c1281661u.A03(0);
                }
                return z2;
            }
            if (i != 3) {
                if (i != 4) {
                    throw AbstractC10760Rg.A05("FetchType ", AnonymousClass000.A00(22), i);
                }
                A03();
            }
        }
        this.A01.A03(i);
        return false;
    }

    @Override // p000X.InterfaceC164817mo
    public void CoH() {
        this.A00.A04();
    }

    @Override // p000X.InterfaceC164817mo
    public void Cp7(InterfaceC163837l8 interfaceC163837l8) {
        this.A00.A06(interfaceC163837l8);
    }

    @Override // p000X.InterfaceC164817mo
    public void D1s(InterfaceC163837l8 interfaceC163837l8) {
        this.A00.A07(interfaceC163837l8);
    }

    @Override // p000X.InterfaceC164817mo
    public boolean DHm(String str, Object obj) {
        String str2 = this.A03;
        if (str2 == null || !str2.equals(str)) {
            return false;
        }
        C1281661u c1281661u = this.A01;
        C1279160u.A00();
        try {
            C4CM c4cm = c1281661u.A02;
            if (c4cm.BZf()) {
                c1281661u.A01.A0E(obj);
            } else {
                c4cm.Chr(new HDQ(c1281661u, obj), "Emitter_updateConfiguration");
            }
            C1279160u.A00();
            return true;
        } catch (Throwable th) {
            C1279160u.A00();
            throw th;
        }
    }
}
