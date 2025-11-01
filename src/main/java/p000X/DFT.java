package p000X;

import android.view.MotionEvent;
import android.view.View;
import com.facebook.messaging.memories.viewer.MemoryPresendViewerFragment;
import com.facebook.messaging.montage.viewer.progressindicator.MontageProgressIndicatorView;

/* loaded from: classes6.dex */
public final class DFT implements View.OnTouchListener {
    public final /* synthetic */ View A00;
    public final /* synthetic */ MemoryPresendViewerFragment A01;
    public final /* synthetic */ C0BN A02;
    public final /* synthetic */ C0BN A03;
    public final /* synthetic */ C10700Qz A04;

    public DFT(View view, MemoryPresendViewerFragment memoryPresendViewerFragment, C0BN c0bn, C0BN c0bn2, C10700Qz c10700Qz) {
        this.A02 = c0bn;
        this.A01 = memoryPresendViewerFragment;
        this.A04 = c10700Qz;
        this.A03 = c0bn2;
        this.A00 = view;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0031  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        C0BN c0bn = this.A02;
        if (c0bn.element) {
            MemoryPresendViewerFragment memoryPresendViewerFragment = this.A01;
            if (C273418w.A01(memoryPresendViewerFragment.A0J) - this.A04.element > 500) {
                C0BN c0bn2 = this.A03;
                if (!c0bn2.element) {
                    MontageProgressIndicatorView montageProgressIndicatorView = memoryPresendViewerFragment.A07;
                    if (montageProgressIndicatorView != null) {
                        montageProgressIndicatorView.setVisibility(4);
                    }
                    this.A00.setVisibility(4);
                    c0bn2.element = true;
                } else {
                    if (motionEvent.getAction() == 0) {
                        MemoryPresendViewerFragment memoryPresendViewerFragment2 = this.A01;
                        MontageProgressIndicatorView montageProgressIndicatorView2 = memoryPresendViewerFragment2.A07;
                        if (montageProgressIndicatorView2 != null) {
                            montageProgressIndicatorView2.A01();
                        }
                        c0bn.element = true;
                        this.A04.element = C273418w.A01(memoryPresendViewerFragment2.A0J);
                        return true;
                    }
                    if (motionEvent.getAction() == 1) {
                        C0BN c0bn3 = this.A03;
                        if (c0bn3.element) {
                            MontageProgressIndicatorView montageProgressIndicatorView3 = this.A01.A07;
                            if (montageProgressIndicatorView3 != null) {
                                montageProgressIndicatorView3.setVisibility(0);
                            }
                            this.A00.setVisibility(0);
                            c0bn3.element = false;
                        }
                        MontageProgressIndicatorView montageProgressIndicatorView4 = this.A01.A07;
                        if (montageProgressIndicatorView4 != null) {
                            montageProgressIndicatorView4.A03();
                        }
                        c0bn.element = false;
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
