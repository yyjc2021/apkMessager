package p000X;

/* renamed from: X.KTq */
/* loaded from: classes8.dex */
public final class RunnableC42990KTq implements Runnable {
    public static final String __redex_internal_original_name = "ThreadPreviewView$startAudioIntro$2";
    public final /* synthetic */ C37307Hn3 A00;

    public RunnableC42990KTq(C37307Hn3 c37307Hn3) {
        this.A00 = c37307Hn3;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalStateException {
        C41897JrI c41897JrI = this.A00.A04;
        if (c41897JrI != null) {
            if (!c41897JrI.A09) {
                C41897JrI.A02(c41897JrI, C43757Kkf.A01(c41897JrI, 45));
                return;
            }
            c41897JrI.A08 = true;
            C41897JrI.A00(c41897JrI).start();
            c41897JrI.A05.invoke(c41897JrI.A01);
        }
    }
}
