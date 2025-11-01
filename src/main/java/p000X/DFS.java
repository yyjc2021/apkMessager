package p000X;

import android.view.MotionEvent;
import android.view.View;
import com.facebook.messaging.montage.viewer.progressindicator.MontageProgressIndicatorView;

/* loaded from: classes6.dex */
public final class DFS implements View.OnTouchListener {
    public final /* synthetic */ B4X A00;
    public final /* synthetic */ C0BN A01;
    public final /* synthetic */ C0BN A02;
    public final /* synthetic */ C10700Qz A03;

    public DFS(B4X b4x, C0BN c0bn, C0BN c0bn2, C10700Qz c10700Qz) {
        this.A01 = c0bn;
        this.A00 = b4x;
        this.A03 = c10700Qz;
        this.A02 = c0bn2;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x002c  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        C0BN c0bn = this.A01;
        if (c0bn.element) {
            B4X b4x = this.A00;
            if (C273418w.A01(b4x.A0B) - this.A03.element > 500) {
                C0BN c0bn2 = this.A02;
                if (!c0bn2.element) {
                    MontageProgressIndicatorView montageProgressIndicatorView = b4x.A02;
                    if (montageProgressIndicatorView != null) {
                        montageProgressIndicatorView.setVisibility(4);
                    }
                    c0bn2.element = true;
                } else {
                    if (motionEvent.getAction() == 0) {
                        B4X b4x2 = this.A00;
                        MontageProgressIndicatorView montageProgressIndicatorView2 = b4x2.A02;
                        if (montageProgressIndicatorView2 != null) {
                            montageProgressIndicatorView2.A01();
                        }
                        c0bn.element = true;
                        this.A03.element = C273418w.A01(b4x2.A0B);
                        return true;
                    }
                    if (motionEvent.getAction() == 1) {
                        C0BN c0bn3 = this.A02;
                        if (c0bn3.element) {
                            MontageProgressIndicatorView montageProgressIndicatorView3 = this.A00.A02;
                            if (montageProgressIndicatorView3 != null) {
                                montageProgressIndicatorView3.setVisibility(0);
                            }
                            c0bn3.element = false;
                        }
                        MontageProgressIndicatorView montageProgressIndicatorView4 = this.A00.A02;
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
