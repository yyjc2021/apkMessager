package p000X;

import com.facebook.rsys.call.gen.CallModel;

/* renamed from: X.APl, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21509APl implements Runnable {
    public static final String __redex_internal_original_name = "MsgrCallControlsPresenter$mediaStreamSharedStateListener$2$1$onStreamDisabled$1$1";
    public final /* synthetic */ C176178Kg A00;

    public RunnableC21509APl(C176178Kg c176178Kg) {
        this.A00 = c176178Kg;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C176178Kg c176178Kg = this.A00;
        CallModel callModelA00 = AbstractC186988qx.A00(c176178Kg.A05.A00);
        if (callModelA00 == null || C8R2.A0H(callModelA00)) {
            c176178Kg.A0e(false);
        }
    }
}
