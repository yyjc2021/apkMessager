package p000X;

import org.json.JSONException;

/* renamed from: X.RUy, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54968RUy implements Runnable {
    public static final String __redex_internal_original_name = "VideoPrefetchFb4aMarkerStateHelper$enqueueMarkerEnd$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ C139446fu A02;
    public final /* synthetic */ short A03;

    public RunnableC54968RUy(C139446fu c139446fu, int i, long j, short s) {
        this.A02 = c139446fu;
        this.A00 = i;
        this.A03 = s;
        this.A01 = j;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        C139446fu.A00(this.A02, this.A00, this.A01, this.A03);
    }
}
