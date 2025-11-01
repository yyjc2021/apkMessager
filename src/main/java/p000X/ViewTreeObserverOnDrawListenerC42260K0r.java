package p000X;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import kotlin.jvm.functions.Function0;

/* renamed from: X.K0r, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class ViewTreeObserverOnDrawListenerC42260K0r implements ViewTreeObserver.OnDrawListener {
    public final View A00;
    public final Function0 A01;
    public final /* synthetic */ C42644KFn A02;

    public ViewTreeObserverOnDrawListenerC42260K0r(View view, C42644KFn c42644KFn, Function0 function0) {
        this.A02 = c42644KFn;
        this.A00 = view;
        this.A01 = function0;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public void onDraw() {
        C42644KFn c42644KFn = this.A02;
        if (c42644KFn.A00) {
            this.A00.post(new KRF(this));
            return;
        }
        c42644KFn.A00 = true;
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            throw AnonymousClass001.A0O();
        }
        new Handler(looperMyLooper).postAtFrontOfQueue(new KRE(this));
    }
}
