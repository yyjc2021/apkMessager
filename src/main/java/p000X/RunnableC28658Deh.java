package p000X;

import android.speech.SpeechRecognizer;

/* renamed from: X.Deh, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28658Deh implements Runnable {
    public static final String __redex_internal_original_name = "PsiConfirmationSpeechRecognizer$cancel$1";
    public final /* synthetic */ D3W A00;

    public RunnableC28658Deh(D3W d3w) {
        this.A00 = d3w;
    }

    @Override // java.lang.Runnable
    public final void run() {
        D3W d3w = this.A00;
        d3w.A02 = false;
        SpeechRecognizer speechRecognizer = d3w.A01;
        if (speechRecognizer != null) {
            speechRecognizer.cancel();
        }
    }
}
