package p000X;

import android.os.Bundle;
import android.os.Handler;
import android.speech.RecognitionListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* loaded from: classes6.dex */
public final class DEP implements RecognitionListener {
    public final /* synthetic */ D3W A00;

    public DEP(D3W d3w) {
        this.A00 = d3w;
    }

    @Override // android.speech.RecognitionListener
    public void onBeginningOfSpeech() {
    }

    @Override // android.speech.RecognitionListener
    public void onBufferReceived(byte[] bArr) {
    }

    @Override // android.speech.RecognitionListener
    public void onEndOfSpeech() {
    }

    @Override // android.speech.RecognitionListener
    public void onError(int i) {
        if (i != 7 && i != 6) {
            if (i != 5) {
                D3W d3w = this.A00;
                d3w.A02 = false;
                C27578Cxw c27578Cxw = d3w.A04;
                if (c27578Cxw != null) {
                    c27578Cxw.A00();
                    return;
                }
                return;
            }
            return;
        }
        D3W d3w2 = this.A00;
        C27578Cxw c27578Cxw2 = d3w2.A04;
        if (c27578Cxw2 != null) {
            boolean z = d3w2.A00 + 1 == 12;
            D9q d9q = c27578Cxw2.A00;
            D3W d3w3 = (D3W) d9q.A0C.getValue();
            if (z) {
                d3w3.A03.post(new RunnableC28658Deh(d3w3));
                D9q.A02(d9q, "");
            } else if (d9q.A0E) {
                d3w3.A03.post(new RunnableC28659Dei(d3w3));
            }
        }
    }

    @Override // android.speech.RecognitionListener
    public void onEvent(int i, Bundle bundle) {
    }

    @Override // android.speech.RecognitionListener
    public void onPartialResults(Bundle bundle) {
    }

    @Override // android.speech.RecognitionListener
    public void onReadyForSpeech(Bundle bundle) {
    }

    @Override // android.speech.RecognitionListener
    public void onResults(Bundle bundle) {
        int length;
        Handler handler;
        Runnable runnableC28772DgX;
        D3W d3w = this.A00;
        d3w.A02 = false;
        if (bundle != null) {
            ArrayList<String> stringArrayList = bundle.getStringArrayList("results_recognition");
            float[] floatArray = bundle.getFloatArray("confidence_scores");
            if (stringArrayList != null && floatArray != null && !stringArrayList.isEmpty() && (length = floatArray.length) != 0) {
                LinkedHashMap linkedHashMapA10 = C18N.A10();
                int size = stringArrayList.size();
                for (int i = 0; i < size; i++) {
                    if (i < length) {
                        String str = stringArrayList.get(i);
                        C24750yX.A0C(str);
                        linkedHashMapA10.put(C24750yX.A04(str), Float.valueOf(floatArray[i]));
                    }
                }
                List listA00 = C22559Ane.A00(linkedHashMapA10.entrySet(), 20);
                Iterator it = listA00.iterator();
                loop1: while (it.hasNext()) {
                    String strA0j = AnonymousClass001.A0j(AnonymousClass001.A13(it));
                    if (C18N.A00(r0.getValue()) <= 0.7d) {
                        break;
                    }
                    Set set = d3w.A05;
                    if (!set.contains(strA0j)) {
                        List listA0w = C18O.A0w(strA0j, " ", 0);
                        if (!listA0w.isEmpty()) {
                            Iterator it2 = listA0w.iterator();
                            while (it2.hasNext()) {
                                if (!set.contains(C24750yX.A04(AnonymousClass001.A0h(it2)))) {
                                    break;
                                }
                            }
                        }
                    }
                    handler = d3w.A03;
                    runnableC28772DgX = new RunnableC28771DgW(d3w, strA0j);
                    break;
                }
                handler = d3w.A03;
                runnableC28772DgX = new RunnableC28772DgX(d3w, listA00);
                handler.post(runnableC28772DgX);
                return;
            }
        }
        C27578Cxw c27578Cxw = d3w.A04;
        if (c27578Cxw != null) {
            c27578Cxw.A00();
        }
    }

    @Override // android.speech.RecognitionListener
    public void onRmsChanged(float f) {
    }
}
