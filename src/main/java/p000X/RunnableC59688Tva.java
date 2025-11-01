package p000X;

import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tva */
/* loaded from: classes11.dex */
public final class RunnableC59688Tva implements Runnable {
    public static final String __redex_internal_original_name = "LiveLocationSessionRepositoryProxy$4";
    public final /* synthetic */ InterfaceC36416HRw A00;
    public final /* synthetic */ C119495kE A01;
    public final /* synthetic */ String A02;

    public RunnableC59688Tva(InterfaceC36416HRw interfaceC36416HRw, C119495kE c119495kE, String str) {
        this.A01 = c119495kE;
        this.A02 = str;
        this.A00 = interfaceC36416HRw;
    }

    @Override // java.lang.Runnable
    public void run() {
        C119495kE c119495kE = this.A01;
        InterfaceC44552KyY interfaceC44552KyY = c119495kE.A00;
        String str = this.A02;
        Executor executor = c119495kE.A01;
        InterfaceC36416HRw interfaceC36416HRw = this.A00;
        C58785Tcd c58785Tcd = new C58785Tcd();
        c58785Tcd.A01 = executor;
        c58785Tcd.A00 = interfaceC36416HRw;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        interfaceC44552KyY.ANf(c58785Tcd, str);
    }
}
