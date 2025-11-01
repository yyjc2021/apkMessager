package p000X;

import android.content.Context;

/* renamed from: X.HDi, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36066HDi implements Runnable {
    public static final String __redex_internal_original_name = "LinkHandlingHelper$showOpenLinkFailureToast$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C140926iV A01;
    public final /* synthetic */ String A02;

    public RunnableC36066HDi(Context context, C140926iV c140926iV, String str) {
        this.A00 = context;
        this.A01 = c140926iV;
        this.A02 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC165617oR.A1T((C133746Pz) AbstractC165627oS.A12(this.A00, 49494), 2132024603);
        C140926iV c140926iV = this.A01;
        C273418w c273418w = C140926iV.A0Q;
        C273418w.A06(c140926iV.A07).DBI("ActivityNotFoundForLink", this.A02);
    }
}
