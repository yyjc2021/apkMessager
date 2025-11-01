package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.inbox.fragment.plugins.core.criticalpathcontroller.CriticalPathControllerPluginImplementation;
import com.facebook.messaging.inbox.fragment.plugins.core.performancemanager.PerformanceScrollListenerPluginImplementation;
import com.facebook.messaging.inbox.fragment.plugins.core.scrolllogger.InboxFragmentScrollingLoggerPluginImplementation;
import com.facebook.messaging.inbox.fragment.plugins.core.tailfetch.InboxTailFetchScrollListenerImplementation;

/* renamed from: X.1xp */
/* loaded from: classes2.dex */
public final class C44721xp {
    public CriticalPathControllerPluginImplementation A00;
    public PerformanceScrollListenerPluginImplementation A01;
    public InboxFragmentScrollingLoggerPluginImplementation A02;
    public InboxTailFetchScrollListenerImplementation A03;
    public Object A04;
    public Object A05;
    public Object A06;
    public Object A07;
    public final Context A08;
    public final FbUserSession A09;
    public final C4H2 A0A = C1Y9.A02;
    public final C1YE A0B = C1YE.A01;
    public final AbstractC90674Kz A0C;

    public C44721xp(Context context, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz) {
        this.A08 = context;
        this.A0C = abstractC90674Kz;
        this.A09 = fbUserSession;
    }
}
