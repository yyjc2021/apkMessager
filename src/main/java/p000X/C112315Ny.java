package p000X;

import java.util.concurrent.Executor;

/* renamed from: X.5Ny */
/* loaded from: classes4.dex */
public final class C112315Ny extends C7M2 {
    public Object A00;
    public final HOV A01;
    public final InterfaceC163097jt A02;
    public final HOW A03;
    public final InterfaceC163977lN A04;
    public final Executor A05;

    public C112315Ny(HOV hov, InterfaceC163097jt interfaceC163097jt, InterfaceC163977lN interfaceC163977lN, Executor executor) {
        C24750yX.A0G(interfaceC163977lN, 1);
        C24750yX.A0G(hov, 2);
        this.A04 = interfaceC163977lN;
        this.A01 = hov;
        this.A02 = interfaceC163097jt;
        this.A05 = executor;
        this.A03 = new HOW() { // from class: X.5Nz
            @Override // p000X.HOW
            public final void CHP(final Object obj) {
                final C112315Ny c112315Ny = this.A00;
                c112315Ny.A05.execute(new Runnable() { // from class: X.5O8
                    public static final String __redex_internal_original_name = "CombinedAdaptedObservableDataSource$observer$1$1";

                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        int i;
                        C112315Ny c112315Ny2 = c112315Ny;
                        Object obj2 = obj;
                        C02M.A05("DataSource.adapt", 344853169);
                        try {
                            Object objA4k = c112315Ny2.A01.A4k(obj2, null);
                            C02M.A00(-151106438);
                            C02M.A05("DataSource.combine", -915646898);
                            try {
                                Object objAGt = c112315Ny2.A02.AGt(c112315Ny2.A00, objA4k);
                                C02M.A00(1777104426);
                                if (C24750yX.areEqual(objAGt, c112315Ny2.A00)) {
                                    return;
                                }
                                c112315Ny2.A09(objAGt);
                                c112315Ny2.A00 = objAGt;
                            } catch (Throwable th) {
                                th = th;
                                i = 356573880;
                                C02M.A00(i);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            i = 44361431;
                        }
                    }
                });
            }
        };
    }

    @Override // p000X.InterfaceC163107ju
    public void CrH(int i) {
        InterfaceC163977lN interfaceC163977lN = this.A04;
        if (interfaceC163977lN instanceof InterfaceC163107ju) {
            ((InterfaceC163107ju) interfaceC163977lN).CrH(i);
            if (i == 2) {
                this.A00 = null;
            }
        }
    }
}
