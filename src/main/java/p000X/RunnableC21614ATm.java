package p000X;

import com.facebook.messaging.montage.model.art.EffectItem;

/* renamed from: X.ATm, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21614ATm implements Runnable {
    public static final String __redex_internal_original_name = "AvatarInRtcSharedStateImpl$initEffectListener$1$onEffectLoadingFailed$1";
    public final /* synthetic */ C8I7 A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ Throwable A02;

    public RunnableC21614ATm(C8I7 c8i7, String str, Throwable th) {
        this.A00 = c8i7;
        this.A01 = str;
        this.A02 = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C8I7 c8i7 = this.A00;
        EffectItem effectItem = c8i7.A02;
        if (C24750yX.areEqual(effectItem != null ? AbstractC165617oR.A0k(effectItem).toString() : null, this.A01) && c8i7.A03 == C8I9.A04) {
            C201669ha c201669ha = (C201669ha) C273418w.A0D(c8i7.A0E);
            Throwable th = this.A02;
            c201669ha.A02("effect_loading_in_engine_failure", th != null ? th.getMessage() : null);
            c8i7.A0D(th);
        }
    }
}
