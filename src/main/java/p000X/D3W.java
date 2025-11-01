package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.speech.SpeechRecognizer;
import com.facebook.proxygen.LigerSamplePolicy;
import dalvik.annotation.optimization.NeverInline;
import java.util.Locale;
import java.util.Set;

/* loaded from: classes6.dex */
public final class D3W {
    public int A00;
    public SpeechRecognizer A01;
    public boolean A02;
    public final C27578Cxw A04;
    public final Set A05;
    public final Context A06;
    public final Handler A03 = AnonymousClass001.A09();
    public final DEP A07 = new DEP(this);

    @NeverInline
    public D3W(Context context, C27578Cxw c27578Cxw, Set set) {
        this.A06 = context;
        this.A05 = set;
        this.A04 = c27578Cxw;
    }

    public static final void A00(D3W d3w) {
        if (d3w.A02 || d3w.A00 == 12) {
            return;
        }
        Context context = d3w.A06;
        if (AbstractC08530Ft.A00(context, "android.permission.RECORD_AUDIO") != 0) {
            d3w.A03.post(new RunnableC28660Dej(d3w));
            return;
        }
        if (!SpeechRecognizer.isRecognitionAvailable(context)) {
            d3w.A03.post(new RunnableC28661Dek(d3w));
        }
        try {
            if (d3w.A01 == null) {
                SpeechRecognizer speechRecognizerCreateSpeechRecognizer = SpeechRecognizer.createSpeechRecognizer(context);
                d3w.A01 = speechRecognizerCreateSpeechRecognizer;
                if (speechRecognizerCreateSpeechRecognizer != null) {
                    speechRecognizerCreateSpeechRecognizer.setRecognitionListener(d3w.A07);
                }
            }
            Intent intentA08 = AnonymousClass001.A08("android.speech.action.RECOGNIZE_SPEECH");
            intentA08.putExtra(AbstractC36434HSp.A00(267), "free_form");
            intentA08.putExtra("android.speech.extra.LANGUAGE", new Locale("en-US"));
            intentA08.putExtra("android.speech.extra.MAX_RESULTS", 5);
            intentA08.putExtra("android.speech.extras.SPEECH_INPUT_MINIMUM_LENGTH_MILLIS", LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
            SpeechRecognizer speechRecognizer = d3w.A01;
            if (speechRecognizer != null) {
                speechRecognizer.startListening(intentA08);
            }
            d3w.A02 = true;
        } catch (Exception e) {
            d3w.A03.post(new RunnableC28773DgY(d3w, e));
        }
    }
}
