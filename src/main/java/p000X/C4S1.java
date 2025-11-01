package p000X;

/* renamed from: X.4S1 */
/* loaded from: classes3.dex */
public final class C4S1 extends C4H6 implements Runnable {
    public static final String __redex_internal_original_name = "MoreExecutors$ScheduledListeningDecorator$NeverSuccessfulListenableFutureTask";
    public Runnable A00;

    @Override // p000X.AbstractC62992t9
    public String pendingToString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("task=[");
        sbA0k.append(this.A00);
        return AnonymousClass001.A0e("]", sbA0k);
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.A00.run();
        } catch (Throwable th) {
            setException(th);
            throw th;
        }
    }
}
