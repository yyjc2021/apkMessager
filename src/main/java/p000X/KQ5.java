package p000X;

import com.facebook.messaging.internalprefs.fxpf.FXPFServiceCacheDebugFragment;

/* loaded from: classes8.dex */
public final class KQ5 implements OXM {
    public final /* synthetic */ FXPFServiceCacheDebugFragment A00;

    public KQ5(FXPFServiceCacheDebugFragment fXPFServiceCacheDebugFragment) {
        this.A00 = fXPFServiceCacheDebugFragment;
    }

    @Override // p000X.OXM
    public void C4y() {
        FXPFServiceCacheDebugFragment fXPFServiceCacheDebugFragment = this.A00;
        fXPFServiceCacheDebugFragment.A04.runOnUiThread(new KRT(fXPFServiceCacheDebugFragment));
    }

    @Override // p000X.OXM
    public void onSuccess() {
        FXPFServiceCacheDebugFragment fXPFServiceCacheDebugFragment = this.A00;
        fXPFServiceCacheDebugFragment.A04.runOnUiThread(new KRU(fXPFServiceCacheDebugFragment));
        fXPFServiceCacheDebugFragment.runOnUiThread(new KRS(fXPFServiceCacheDebugFragment));
    }
}
