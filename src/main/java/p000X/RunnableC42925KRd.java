package p000X;

import com.facebook.messaging.media.ephemeralmedia.viewer.gesture.EphemeralMediaViewerGestureContainer;

/* renamed from: X.KRd */
/* loaded from: classes8.dex */
public final class RunnableC42925KRd implements Runnable {
    public static final String __redex_internal_original_name = "EphemeralMediaViewerGestureContainer$longPressRunnable$1";
    public final /* synthetic */ EphemeralMediaViewerGestureContainer A00;

    public RunnableC42925KRd(EphemeralMediaViewerGestureContainer ephemeralMediaViewerGestureContainer) {
        this.A00 = ephemeralMediaViewerGestureContainer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C40628JLw c40628JLw = this.A00.A02;
        if (c40628JLw != null) {
            C41958JsT c41958JsT = c40628JLw.A00;
            c41958JsT.A01.setVisibility(8);
            C41958JsT.A01(c41958JsT);
        }
    }
}
