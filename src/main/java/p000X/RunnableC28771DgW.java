package p000X;

/* renamed from: X.DgW, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28771DgW implements Runnable {
    public static final String __redex_internal_original_name = "PsiConfirmationSpeechRecognizer$processResults$1";
    public final /* synthetic */ D3W A00;
    public final /* synthetic */ String A01;

    public RunnableC28771DgW(D3W d3w, String str) {
        this.A00 = d3w;
        this.A01 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C27578Cxw c27578Cxw = this.A00.A04;
        if (c27578Cxw != null) {
            c27578Cxw.A01(true, this.A01);
        }
    }
}
