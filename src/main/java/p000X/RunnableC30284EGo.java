package p000X;

import com.facebook.messaging.montage.viewer.replystatus.MontageViewerReplyStatusView;

/* renamed from: X.EGo */
/* loaded from: classes7.dex */
public final class RunnableC30284EGo implements Runnable {
    public static final String __redex_internal_original_name = "MontageViewerReplyStatusView$hideRunnable$1";
    public final /* synthetic */ MontageViewerReplyStatusView A00;

    public RunnableC30284EGo(MontageViewerReplyStatusView montageViewerReplyStatusView) {
        this.A00 = montageViewerReplyStatusView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MontageViewerReplyStatusView montageViewerReplyStatusView = this.A00;
        C30288EGs c30288EGs = montageViewerReplyStatusView.A00;
        if (c30288EGs.A0B == C0RG.A0C) {
            c30288EGs.A03();
        }
        montageViewerReplyStatusView.A09.A07(0.0d);
    }
}
