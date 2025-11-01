package p000X;

import java.util.List;

/* renamed from: X.5Qq */
/* loaded from: classes4.dex */
public final class C112835Qq extends RunnableC112825Qp {
    public static final String __redex_internal_original_name = "MonitorSupervisor";
    public InterfaceC164107lb A00;
    public List A01;

    @Override // p000X.RunnableC112825Qp
    public boolean A01() {
        return this.A01.isEmpty() && super.A01();
    }

    @Override // p000X.RunnableC112825Qp, java.lang.Runnable
    public void run() {
        for (InterfaceC164107lb interfaceC164107lb : this.A01) {
            this.A00 = interfaceC164107lb;
            interfaceC164107lb.BkW();
        }
        super.run();
    }
}
