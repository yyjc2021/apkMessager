package p000X;

import java.util.List;
import java.util.Map;

/* renamed from: X.DgX, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28772DgX implements Runnable {
    public static final String __redex_internal_original_name = "PsiConfirmationSpeechRecognizer$processResults$2";
    public final /* synthetic */ D3W A00;
    public final /* synthetic */ List A01;

    public RunnableC28772DgX(D3W d3w, List list) {
        this.A00 = d3w;
        this.A01 = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C27578Cxw c27578Cxw = this.A00.A04;
        if (c27578Cxw != null) {
            c27578Cxw.A01(false, AnonymousClass001.A0j((Map.Entry) this.A01.get(0)));
        }
    }
}
