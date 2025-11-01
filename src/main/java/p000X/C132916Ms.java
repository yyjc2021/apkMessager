package p000X;

import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.io.IOException;

/* renamed from: X.6Ms, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C132916Ms {
    public final /* synthetic */ C132016Je A00;
    public final /* synthetic */ C118845ii A01;

    public C132916Ms(C132016Je c132016Je, C118845ii c118845ii) {
        this.A01 = c118845ii;
        this.A00 = c132016Je;
    }

    public void A00(Exception exc) {
        C118845ii c118845ii = this.A01;
        C118845ii.A0N(c118845ii, "prepareMediaSource onError: %s", exc.getMessage());
        C0T6.A01("HeroServicePlayer.buildRenderersFailed", -916589872);
        try {
            c118845ii.Cqd(exc instanceof Ot0 ? (Ot0) exc : exc instanceof IOException ? Ot0.A01((IOException) exc, 2000) : exc instanceof RuntimeException ? Ot0.A02((RuntimeException) exc, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE) : null, EnumC51121OkR.A0Y);
            C0T6.A00(-1825628561);
        } catch (Throwable th) {
            C0T6.A00(2023398020);
            throw th;
        }
    }
}
