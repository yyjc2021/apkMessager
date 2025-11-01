package p000X;

import android.os.Looper;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.fury.context.ReqContext;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;

/* renamed from: X.25F, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C25F implements Callable {
    public final C469424q A00;
    public final /* synthetic */ C467423v A01;

    public C25F(C467423v c467423v, C469424q c469424q) {
        this.A01 = c467423v;
        this.A00 = c469424q;
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        Object obj;
        C469424q c469424q = this.A00;
        C467423v c467423v = this.A01;
        Looper.myLooper();
        Looper.getMainLooper();
        C0M4 c0m4 = c467423v.A06;
        AnonymousClass256 anonymousClass256 = (AnonymousClass256) c0m4.get();
        Map map = anonymousClass256.A02;
        Integer numValueOf = Integer.valueOf(c469424q.A00);
        AnonymousClass257 anonymousClass257 = (AnonymousClass257) map.get(numValueOf);
        if (anonymousClass257 != null) {
            anonymousClass257.A02 = ((C0Js) anonymousClass256.A00.get()).now();
        }
        ReqContext reqContext = c469424q.A02;
        if (reqContext == null) {
            Runnable runnable = c469424q.A03;
            if (runnable != null) {
                runnable.run();
            }
            obj = null;
        } else {
            ReqContext reqContextA01 = C03H.A01(reqContext, reqContext.getTag(), reqContext.getType());
            try {
                Runnable runnable2 = c469424q.A03;
                if (runnable2 != null) {
                    runnable2.run();
                }
                obj = null;
            } finally {
            }
        }
        AnonymousClass256 anonymousClass2562 = (AnonymousClass256) c0m4.get();
        AnonymousClass257 anonymousClass2572 = (AnonymousClass257) anonymousClass2562.A02.get(numValueOf);
        if (anonymousClass2572 != null) {
            anonymousClass2572.A00 = ((C0Js) anonymousClass2562.A00.get()).now();
        }
        AnonymousClass256 anonymousClass2563 = (AnonymousClass256) c0m4.get();
        AnonymousClass257 anonymousClass2573 = (AnonymousClass257) anonymousClass2563.A02.get(numValueOf);
        if (anonymousClass2573 != null) {
            C62112rg c62112rgA00 = C1NF.A00((C1NF) ((InterfaceC12540aG) anonymousClass2563.A01.get()), C1OD.A02, "android_job_orchestrator");
            if (c62112rgA00.isSampled()) {
                HashMap mapA0w = AnonymousClass001.A0w();
                mapA0w.put("description", c469424q.A04);
                mapA0w.put("hints", String.valueOf(c469424q.A06));
                mapA0w.put("scheduled_time", String.valueOf(anonymousClass2573.A01));
                mapA0w.put("started_time", String.valueOf(anonymousClass2573.A02));
                mapA0w.put(AbstractC44809L6o.A00(AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DELAY_MS), String.valueOf(anonymousClass2573.A00));
                c62112rgA00.A6Z("job_info", mapA0w);
                c62112rgA00.Beo();
            }
        }
        return obj;
    }
}
