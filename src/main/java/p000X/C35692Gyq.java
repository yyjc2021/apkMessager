package p000X;

import android.content.Context;
import com.facebook.messaging.msys.pushnotifications.presence.NotificationPresenceAppJob;
import com.facebook.perf.background.BackgroundStartupDetector;

/* renamed from: X.Gyq, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35692Gyq implements InterfaceC19400o0 {
    public final /* synthetic */ NotificationPresenceAppJob A00;

    public C35692Gyq(NotificationPresenceAppJob notificationPresenceAppJob) {
        this.A00 = notificationPresenceAppJob;
    }

    @Override // p000X.InterfaceC19400o0
    public void Bw9(int i, boolean z) {
    }

    @Override // p000X.InterfaceC19400o0
    public void CA9(Boolean bool) {
        if (!AbstractC22359AkK.A1Y(bool) || BackgroundStartupDetector.backgroundedCount <= 0) {
            return;
        }
        NotificationPresenceAppJob notificationPresenceAppJob = this.A00;
        C48c c48cA0A = C273418w.A0A(notificationPresenceAppJob.A01);
        Context context = ((C34315GHv) C273418w.A0D(notificationPresenceAppJob.A02)).A00;
        C24750yX.A0B(context);
        C18P.A13(notificationPresenceAppJob.A00.A00, c48cA0A, C28061Ce.A01.A03(C34315GHv.A01, (String) AbstractC272018e.A07(context, 66274)));
    }
}
