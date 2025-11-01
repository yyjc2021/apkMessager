package p000X;

/* renamed from: X.L9a */
/* loaded from: classes9.dex */
public final class RunnableC44862L9a implements Runnable {
    public static final String __redex_internal_original_name = "KeyedExecutor$runNextTask$1";
    public final /* synthetic */ L9Z A00;
    public final /* synthetic */ C1521479w A01;
    public final /* synthetic */ C134806Uc A02;

    public RunnableC44862L9a(L9Z l9z, C1521479w c1521479w, C134806Uc c134806Uc) {
        this.A02 = c134806Uc;
        this.A00 = l9z;
        this.A01 = c1521479w;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C134806Uc c134806Uc = this.A02;
        L9Z l9z = this.A00;
        C1521479w c1521479w = this.A01;
        synchronized (c134806Uc) {
            c1521479w.A00 = null;
            c134806Uc.A03.remove(l9z.A01, l9z);
            C134806Uc.A00(c1521479w, c134806Uc);
        }
    }
}
