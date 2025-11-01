package p000X;

import android.os.Handler;
import android.view.View;
import android.view.ViewTreeObserver;
import com.bloks.stdlib.components.bkcomponentscollection.StickyHeadersLinearLayoutManager;

/* renamed from: X.8yp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC190928yp implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: $t */
    public final int f592$t;
    public final Object A00;
    public final Object A01;

    public ViewTreeObserverOnGlobalLayoutListenerC190928yp(Object obj, Object obj2, int i) {
        this.f592$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        switch (this.f592$t) {
            case 0:
                ((ViewTreeObserver) this.A00).removeOnGlobalLayoutListener(this);
                StickyHeadersLinearLayoutManager stickyHeadersLinearLayoutManager = (StickyHeadersLinearLayoutManager) this.A01;
                int i = stickyHeadersLinearLayoutManager.A01;
                if (i != -1) {
                    stickyHeadersLinearLayoutManager.CuE(i, stickyHeadersLinearLayoutManager.A00);
                    stickyHeadersLinearLayoutManager.A01 = -1;
                    stickyHeadersLinearLayoutManager.A00 = Integer.MIN_VALUE;
                    break;
                }
                break;
            case 1:
                C110105Eb c110105Eb = (C110105Eb) this.A01;
                Handler handlerA0I = AbstractC93754aD.A0I(c110105Eb.A01);
                ((View) this.A00).getViewTreeObserver().removeOnGlobalLayoutListener(this);
                handlerA0I.postAtFrontOfQueue(c110105Eb.A03);
                break;
            default:
                C8HP c8hp = (C8HP) ((C176048Jr) this.A01).A0J.getValue();
                C0M4 c0m4 = c8hp.A00;
                if (((C40531pn) ((C49W) c0m4.get())).A0A != null) {
                    C8oM.A00(c8hp.A09).BKZ(((C40531pn) ((C49W) c0m4.get())).A0A).AHB("call_ui_shown");
                }
                ((View) this.A00).getViewTreeObserver().removeOnGlobalLayoutListener(this);
                break;
        }
    }
}
