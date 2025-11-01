package p000X;

import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.facebook.messaging.rtc.incall.impl.active.drawer.p064ui.ActiveDrawerContainer;
import com.facebook.messaging.rtc.incall.impl.active.drawer.p064ui.sheet.DrawerBehavior;

/* loaded from: classes5.dex */
public final class AS2 implements Runnable {
    public static final String __redex_internal_original_name = "ActiveDrawerContainer$addSheet$1";
    public final /* synthetic */ ActiveDrawerContainer A00;
    public final /* synthetic */ DrawerBehavior A01;

    public AS2(ActiveDrawerContainer activeDrawerContainer, DrawerBehavior drawerBehavior) {
        this.A00 = activeDrawerContainer;
        this.A01 = drawerBehavior;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ActiveDrawerContainer activeDrawerContainer = this.A00;
        Class[] clsArr = CoordinatorLayout.A0M;
        if (((C40531pn) ((C49W) AbstractC29061Hl.A06(activeDrawerContainer.A0B, 65713))).A00 != 0) {
            this.A01.A05(4);
        }
    }
}
