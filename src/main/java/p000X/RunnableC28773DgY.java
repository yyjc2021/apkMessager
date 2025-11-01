package p000X;

/* renamed from: X.DgY */
/* loaded from: classes6.dex */
public final class RunnableC28773DgY implements Runnable {
    public static final String __redex_internal_original_name = "PsiConfirmationSpeechRecognizer$startListeningInternal$3";
    public final /* synthetic */ D3W A00;
    public final /* synthetic */ Exception A01;

    public RunnableC28773DgY(D3W d3w, Exception exc) {
        this.A00 = d3w;
        this.A01 = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C27578Cxw c27578Cxw = this.A00.A04;
        if (c27578Cxw != null) {
            this.A01.getMessage();
            c27578Cxw.A00();
        }
    }
}
