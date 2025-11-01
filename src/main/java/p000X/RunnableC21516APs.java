package p000X;

import android.view.View;
import com.facebook.messaging.rtc.incall.impl.active.drawer.p064ui.sheet.DrawerBehavior;
import java.lang.ref.WeakReference;

/* renamed from: X.APs */
/* loaded from: classes5.dex */
public final class RunnableC21516APs implements Runnable {
    public static final String __redex_internal_original_name = "DrawerBehavior$updatedNestedScrollingChild$1";
    public final /* synthetic */ DrawerBehavior A00;

    public RunnableC21516APs(DrawerBehavior drawerBehavior) {
        this.A00 = drawerBehavior;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view;
        DrawerBehavior drawerBehavior = this.A00;
        WeakReference weakReference = drawerBehavior.A08;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        drawerBehavior.A09 = AbstractC93734aB.A1C(DrawerBehavior.A00(view, drawerBehavior));
    }
}
