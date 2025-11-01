package p000X;

import android.view.View;
import java.util.Map;

/* renamed from: X.JzB, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class ViewOnAttachStateChangeListenerC42192JzB implements View.OnAttachStateChangeListener {
    public final /* synthetic */ C41633Jko A00;

    public ViewOnAttachStateChangeListenerC42192JzB(C41633Jko c41633Jko) {
        this.A00 = c41633Jko;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        C41633Jko c41633Jko = this.A00;
        Map map = C41633Jko.A09;
        C40809JTk c40809JTk = c41633Jko.A06;
        if (c40809JTk != null) {
            C42569KCp c42569KCp = c41633Jko.A05;
            C24750yX.A0G(c42569KCp, 0);
            c40809JTk.A03.remove(c42569KCp);
            c41633Jko.A06 = null;
        }
    }
}
