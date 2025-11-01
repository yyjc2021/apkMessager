package p000X;

import android.os.PowerManager;
import com.facebook.inject.FbInjector;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;

@Deprecated
/* renamed from: X.MtS */
/* loaded from: classes9.dex */
public final class C48090MtS {
    public final PowerManager A00;
    public final C0Js A01;
    public final Map A02 = AnonymousClass001.A0w();
    public final ScheduledExecutorService A03;

    public C48090MtS() {
        PowerManager powerManager = (PowerManager) C28231Dh.A01(FbInjector.A00(), 131204);
        C0Js c0Js = (C0Js) C272118f.A01(65750);
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) C272118f.A01(16426);
        this.A00 = powerManager;
        this.A01 = c0Js;
        this.A03 = scheduledExecutorService;
    }
}
