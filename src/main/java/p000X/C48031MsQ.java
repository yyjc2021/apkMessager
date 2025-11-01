package p000X;

import android.content.Context;
import android.os.PowerManager;
import com.facebook.inject.FbInjector;

/* renamed from: X.MsQ, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48031MsQ {
    public final PowerManager.WakeLock A00;
    public final Context A01;
    public final PowerManager A02;

    public C48031MsQ() {
        Context contextA00 = FbInjector.A00();
        this.A01 = contextA00;
        PowerManager powerManager = (PowerManager) C28231Dh.A01(contextA00, 131204);
        this.A02 = powerManager;
        PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, "messenger_live_location");
        C0HQ.A02(wakeLockNewWakeLock, "messenger_live_location");
        this.A00 = wakeLockNewWakeLock;
        C0HT.A02(wakeLockNewWakeLock);
    }
}
