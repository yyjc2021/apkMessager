package p000X;

import android.app.Activity;
import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.surfaces.p112fb.PrewarmingJobsQueue;
import java.util.Deque;
import redex.C$StoreFenceHelper;

/* renamed from: X.4xf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C105634xf {
    public final C273418w A00;
    public final Object A01;
    public final FbUserSession A02;

    public C105634xf(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A02 = fbUserSession;
        this.A00 = C273518x.A00(49550);
        this.A01 = new Object();
    }

    public static final void A00(C157377Zt c157377Zt, C105634xf c105634xf, AbstractC152327Ap abstractC152327Ap) {
        Context baseContext;
        C0M4 c0m4 = c105634xf.A00.A00;
        Activity activityA0B = AbstractC93754aD.A0B(((PrewarmingJobsQueue) c0m4.get()).A02);
        Activity activityA0B2 = AbstractC93754aD.A0B(((PrewarmingJobsQueue) c0m4.get()).A02);
        if (activityA0B2 == null || activityA0B2.isFinishing() || (baseContext = activityA0B2.getBaseContext()) == null || baseContext.getApplicationContext() == null) {
            baseContext = null;
        }
        if (activityA0B == null || baseContext == null) {
            return;
        }
        C120195lY c120195lYA00 = abstractC152327Ap.A00(activityA0B, c105634xf.A02);
        long jLongValue = 300000;
        Object objA02 = c120195lYA00.A02("PRENAV_DATA_TTL_MIILLI");
        if (objA02 != null || (objA02 = c120195lYA00.A02("DATA_TTL_MIILLI")) != null) {
            jLongValue = ((Number) objA02).longValue();
            if (jLongValue >= 0 && jLongValue < 300000) {
                throw AnonymousClass001.A0L("Prefetch TTL is shorter than Prerender TTL");
            }
        }
        C157237Za c157237Za = new C157237Za();
        c157237Za.A01 = jLongValue;
        c157237Za.A02 = 300000L;
        c157237Za.A00 = 1;
        c157237Za.A03 = InterfaceC161347gy.class;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C47963MrE c47963MrE = new C47963MrE(c157377Zt, c105634xf);
        PrewarmingJobsQueue prewarmingJobsQueue = (PrewarmingJobsQueue) c0m4.get();
        AnonymousClass519 anonymousClass519 = new AnonymousClass519();
        anonymousClass519.A01 = c120195lYA00;
        anonymousClass519.A02 = c157237Za;
        anonymousClass519.A00 = c47963MrE;
        anonymousClass519.A04 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        synchronized (prewarmingJobsQueue.A05) {
            if (!prewarmingJobsQueue.A01.containsKey(c120195lYA00)) {
                Deque deque = prewarmingJobsQueue.A06;
                deque.addLast(anonymousClass519);
                if (deque.size() <= 1) {
                    PrewarmingJobsQueue.A02(prewarmingJobsQueue);
                }
            }
        }
    }
}
