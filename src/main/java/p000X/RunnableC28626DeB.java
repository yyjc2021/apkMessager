package p000X;

import com.facebook.messaging.quicksnap.consumption.viewer.MsgrQuicksnapViewerFragment;

/* renamed from: X.DeB, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28626DeB implements Runnable {
    public static final String __redex_internal_original_name = "MsgrQuicksnapViewerFragment$registerFragmentLifeCycleCallback$1$onFragmentDetached$1";
    public final /* synthetic */ MsgrQuicksnapViewerFragment A00;

    public RunnableC28626DeB(MsgrQuicksnapViewerFragment msgrQuicksnapViewerFragment) {
        this.A00 = msgrQuicksnapViewerFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MsgrQuicksnapViewerFragment.A0D(this.A00, false);
    }
}
