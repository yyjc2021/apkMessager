package p000X;

/* renamed from: X.Tts */
/* loaded from: classes11.dex */
public final class RunnableC59613Tts implements Runnable {
    public static final String __redex_internal_original_name = "DelegateData$1";
    public final /* synthetic */ SLj A00;

    public RunnableC59613Tts(SLj sLj) {
        this.A00 = sLj;
    }

    @Override // java.lang.Runnable
    public void run() {
        Object obj;
        SLj sLj = this.A00;
        sLj.A05.set(false);
        synchronized (sLj) {
            obj = sLj.A00;
        }
        sLj.A02.A08(obj);
    }
}
