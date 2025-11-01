package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* renamed from: X.GdS */
/* loaded from: classes7.dex */
public final class C34674GdS implements CallerContextable {
    public static final CallerContext A0C = CallerContext.A06(C34674GdS.class);
    public static final String __redex_internal_original_name = "MessageRefreshExponentialBackoffManager";
    public int A00;
    public long A01;
    public Context A02;
    public Bundle A03;
    public FbUserSession A04;
    public C47g A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public C33944Fyb A09;
    public Future A0A;
    public boolean A0B;

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r7v0 X.GdS) */
    public static synchronized void A00(C34674GdS c34674GdS) {
        synchronized (c34674GdS) {
            long j = c34674GdS.A01;
            c34674GdS.A01 = j == 0 ? 1000L : Math.min(60000L, 2 * j);
            c34674GdS.A0A = ((ScheduledExecutorService) c34674GdS.A08.get()).schedule(new HBE(c34674GdS), j, TimeUnit.MILLISECONDS);
        }
    }
}
