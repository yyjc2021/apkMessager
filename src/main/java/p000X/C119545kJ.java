package p000X;

import java.util.concurrent.Executor;

/* renamed from: X.5kJ */
/* loaded from: classes4.dex */
public final class C119545kJ implements InterfaceC36417HRx {
    public final InterfaceC36417HRx A00;
    public final Executor A01;

    public C119545kJ(InterfaceC36417HRx interfaceC36417HRx, Executor executor) {
        this.A01 = executor;
        this.A00 = interfaceC36417HRx;
    }

    @Override // p000X.HRT
    public void onError(Throwable th) {
        this.A01.execute(new RunnableC21553ARd(this, th));
    }

    @Override // p000X.InterfaceC36417HRx
    public void onSuccess(final Object obj) {
        this.A01.execute(new Runnable() { // from class: X.5kN
            public static final String __redex_internal_original_name = "PostTransactionListener$1";

            @Override // java.lang.Runnable
            public void run() {
                this.A00.A00.onSuccess(obj);
            }
        });
    }
}
