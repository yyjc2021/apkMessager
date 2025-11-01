package p000X;

import java.util.concurrent.Callable;

/* renamed from: X.O6f */
/* loaded from: classes9.dex */
public final /* synthetic */ class RunnableC49968O6f implements Runnable {
    public static final String __redex_internal_original_name = "zzf";
    public /* synthetic */ AnonymousClass415 A00;
    public /* synthetic */ Callable A01;

    @Override // java.lang.Runnable
    public final void run() {
        MMJ e;
        Callable callable = this.A01;
        AnonymousClass415 anonymousClass415 = this.A00;
        try {
            anonymousClass415.A02(callable.call());
        } catch (MMJ e2) {
            e = e2;
            anonymousClass415.A01(e);
        } catch (Exception e3) {
            e = new MMJ("Internal error has occurred when executing ML Kit tasks", e3);
            anonymousClass415.A01(e);
        }
    }
}
