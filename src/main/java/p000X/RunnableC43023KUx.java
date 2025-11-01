package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.Queue;

/* renamed from: X.KUx */
/* loaded from: classes8.dex */
public final class RunnableC43023KUx implements Runnable {
    public static final String __redex_internal_original_name = "TabbedPagerAdapter$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C37628Hu1 A01;

    public RunnableC43023KUx(FbUserSession fbUserSession, C37628Hu1 c37628Hu1) {
        this.A01 = c37628Hu1;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public void run() {
        C37628Hu1 c37628Hu1 = this.A01;
        FbUserSession fbUserSession = this.A00;
        Queue queue = c37628Hu1.A03;
        if (queue.isEmpty()) {
            return;
        }
        J4P j4p = (J4P) queue.poll();
        C37628Hu1.A00(j4p.A01, c37628Hu1, c37628Hu1.A01.get(j4p.A00));
        C37628Hu1.A01(fbUserSession, c37628Hu1);
    }
}
