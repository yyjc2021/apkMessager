package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.locationsharing.core.models.Location;
import com.facebook.messaging.livelocation.bindings.LiveLocationForegroundService;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes8.dex */
public final class KJE implements InterfaceC878647k {
    public final /* synthetic */ int A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ InterfaceC44515Kxx A03;
    public final /* synthetic */ InterfaceC44552KyY A04;
    public final /* synthetic */ InterfaceC44516Kxy A05;
    public final /* synthetic */ C38823Iad A06;
    public final /* synthetic */ J3T A07;

    public KJE(Context context, FbUserSession fbUserSession, InterfaceC44515Kxx interfaceC44515Kxx, InterfaceC44552KyY interfaceC44552KyY, InterfaceC44516Kxy interfaceC44516Kxy, C38823Iad c38823Iad, J3T j3t, int i) {
        this.A06 = c38823Iad;
        this.A07 = j3t;
        this.A01 = context;
        this.A02 = fbUserSession;
        this.A03 = interfaceC44515Kxx;
        this.A05 = interfaceC44516Kxy;
        this.A04 = interfaceC44552KyY;
        this.A00 = i;
    }

    @Override // p000X.InterfaceC878647k
    public /* bridge */ /* synthetic */ ListenableFuture A8o(Object obj) {
        Location locationA00;
        if (AnonymousClass001.A1U(obj)) {
            C18960nH.A0O("ShareLocationRequestHandler", "Live location session already exists for thread: %s", this.A07.A00.A0z());
            return C1E6.A09(GSH.error(FN3.A0C));
        }
        C38823Iad c38823Iad = this.A06;
        Context context = this.A01;
        FbUserSession fbUserSession = this.A02;
        SettableFuture settableFutureA0f = C18N.A0f();
        if (LiveLocationForegroundService.A00(context).booleanValue()) {
            locationA00 = c38823Iad.A03.A00("ShareLocationRequestHandler");
            if (locationA00 == null) {
                try {
                    C4UV c4uv = (C4UV) C272118f.A01(115531);
                    Intent intentA0E = C18N.A0E(FbInjector.A00(), LiveLocationForegroundService.class);
                    intentA0E.putExtra("ACTION_EXTRA_KEY", "ACTION_WARM_UP_INITIAL_LOCATION");
                    c4uv.A00(FbInjector.A00(), intentA0E, fbUserSession);
                } catch (Exception e) {
                    C18960nH.A0Q("ShareLocationRequestHandler", e, "\u1f527 [warmUpInitialLocation] Error starting location updates service");
                }
                ((ScheduledExecutorService) c38823Iad.A02.get()).schedule(new RunnableC43060KWi(c38823Iad, settableFutureA0f, c38823Iad.A00.now()), 1000L, TimeUnit.MILLISECONDS);
            }
            return C2AA.A00(new KJB(this), settableFutureA0f, C18N.A14(c38823Iad.A01));
        }
        C18960nH.A0F("ShareLocationRequestHandler", "\u1f527 [getCurrentLocation] Location permission denied ");
        locationA00 = null;
        settableFutureA0f.set(locationA00);
        return C2AA.A00(new KJB(this), settableFutureA0f, C18N.A14(c38823Iad.A01));
    }
}
