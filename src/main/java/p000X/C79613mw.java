package p000X;

import android.content.Context;
import com.facebook.realtime.common.appstate.AppStateSyncer;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: X.3mw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C79613mw {
    public final int A00;
    public final Context A01;
    public final AppStateSyncer A02;
    public final ScheduledExecutorService A03;
    public final C79603mv A04;

    public C79613mw(Context context, C79603mv c79603mv, AppStateSyncer appStateSyncer, ScheduledExecutorService scheduledExecutorService, int i) {
        C24750yX.A0G(c79603mv, 4);
        this.A03 = scheduledExecutorService;
        this.A02 = appStateSyncer;
        this.A04 = c79603mv;
        this.A00 = i;
        Context applicationContext = context.getApplicationContext();
        C24750yX.A0C(applicationContext);
        this.A01 = applicationContext;
    }
}
