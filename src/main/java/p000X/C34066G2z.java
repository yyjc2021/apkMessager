package p000X;

import android.content.Context;
import com.facebook.abtest.p003qe.cache.QuickExperimentMemoryCacheObserverManager;
import com.facebook.inject.FbInjector;

/* renamed from: X.G2z */
/* loaded from: classes7.dex */
public final class C34066G2z {
    public Context A00;
    public final QuickExperimentMemoryCacheObserverManager A01;
    public final FYQ A02;
    public final C49Y A03;

    public C34066G2z() {
        boolean z = AbstractC62992t9.GENERATE_CANCELLATION_CAUSES;
        this.A02 = (FYQ) AbstractC272018e.A05(98846);
        Context contextA00 = FbInjector.A00();
        this.A00 = contextA00;
        this.A03 = (C49Y) C28231Dh.A01(contextA00, 65622);
        this.A01 = (QuickExperimentMemoryCacheObserverManager) C272118f.A01(49396);
    }
}
