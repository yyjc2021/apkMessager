package p000X;

import android.content.Context;
import com.facebook.realtime.common.appstate.AppStateSyncer;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: X.1a8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C32501a8 {
    public final Context A00;
    public final AppStateSyncer A01;
    public final ScheduledExecutorService A02;
    public final C32481a6 A03;

    public C32501a8(Context context, C32481a6 c32481a6, AppStateSyncer appStateSyncer, ScheduledExecutorService scheduledExecutorService) {
        C24750yX.A0G(c32481a6, 4);
        this.A02 = scheduledExecutorService;
        this.A01 = appStateSyncer;
        this.A03 = c32481a6;
        Context applicationContext = context.getApplicationContext();
        C24750yX.A0C(applicationContext);
        this.A00 = applicationContext;
    }
}
