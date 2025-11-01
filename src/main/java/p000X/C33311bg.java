package p000X;

import com.facebook.distribgw.client.DGWClient;
import com.facebook.distribgw.client.msys.DgwNetworkSessionPluginImpl;
import com.facebook.jni.HybridData;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: X.1bg */
/* loaded from: classes2.dex */
public final class C33311bg {
    private final HybridData initHybrid(DGWClient dGWClient, ScheduledExecutorService scheduledExecutorService) {
        return DgwNetworkSessionPluginImpl.initHybrid(dGWClient, scheduledExecutorService);
    }
}
