package p000X;

import android.view.View;
import android.view.ViewTreeObserver;
import com.facebook.messaging.montage.composer.canvas.CanvasEditorView;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.HcX */
/* loaded from: classes8.dex */
public final class ViewOnAttachStateChangeListenerC36743HcX implements View.OnAttachStateChangeListener {

    /* renamed from: $t */
    public final int f2170$t;
    public final Object A00;
    public final Object A01;

    @NeverInline
    public ViewOnAttachStateChangeListenerC36743HcX(Object obj, Object obj2, int i) {
        this.f2170$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        if (this.f2170$t != 0) {
            C24750yX.A0G(view, 0);
            view.removeOnAttachStateChangeListener(this);
            C0A1 c0a1A00 = AbstractC09630Lu.A00(view);
            if (c0a1A00 != null) {
                C6YR.A01(c0a1A00, (C6YR) this.A01);
            }
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        if (this.f2170$t == 0) {
            KD9 kd9 = (KD9) this.A01;
            Integer num = KD9.A0c;
            CanvasEditorView canvasEditorView = kd9.A0L;
            canvasEditorView.removeOnAttachStateChangeListener(this);
            canvasEditorView.getViewTreeObserver().removeGlobalOnLayoutListener((ViewTreeObserver.OnGlobalLayoutListener) this.A00);
        }
    }
}
