package p000X;

/* renamed from: X.Dei, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28659Dei implements Runnable {
    public static final String __redex_internal_original_name = "PsiConfirmationSpeechRecognizer$restart$1";
    public final /* synthetic */ D3W A00;

    public RunnableC28659Dei(D3W d3w) {
        this.A00 = d3w;
    }

    @Override // java.lang.Runnable
    public final void run() {
        D3W d3w = this.A00;
        d3w.A03.post(new RunnableC28658Deh(d3w));
        d3w.A00++;
        D3W.A00(d3w);
    }
}
