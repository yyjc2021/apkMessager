package p000X;

import android.view.View;
import java.util.Map;

/* renamed from: X.JzA, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class ViewOnAttachStateChangeListenerC42191JzA implements View.OnAttachStateChangeListener {
    public final /* synthetic */ C41696Jly A00;

    public ViewOnAttachStateChangeListenerC42191JzA(C41696Jly c41696Jly) {
        this.A00 = c41696Jly;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        C41696Jly c41696Jly = this.A00;
        Map map = C41696Jly.A07;
        C41860Jqg c41860Jqg = c41696Jly.A05;
        if (c41860Jqg != null) {
            C42566KCm c42566KCm = c41696Jly.A04;
            C24750yX.A0G(c42566KCm, 0);
            c41860Jqg.A04.remove(c42566KCm);
        }
        c41696Jly.A05 = null;
    }
}
