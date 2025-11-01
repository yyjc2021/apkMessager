package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.rtc.incall.impl.active.drawer.p064ui.sheet.DrawerBehavior;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.ATl */
/* loaded from: classes5.dex */
public final class RunnableC21613ATl implements Runnable {
    public static final String __redex_internal_original_name = "DrawerBehavior$settleToTargetStatePendingLayout$1";
    public final /* synthetic */ View A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ DrawerBehavior A02;

    @NeverInline
    public RunnableC21613ATl(View view, FbUserSession fbUserSession, DrawerBehavior drawerBehavior) {
        this.A02 = drawerBehavior;
        this.A01 = fbUserSession;
        this.A00 = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DrawerBehavior.A01(this.A00, this.A02);
    }
}
