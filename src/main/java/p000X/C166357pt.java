package p000X;

import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.messenger.platform_logger.MPLTracker;
import com.facebook.xapp.messaging.threadpre.tltv.logger.ThreadPRETltvLogger;

/* renamed from: X.7pt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C166357pt implements InterfaceC22185AhE {
    @Override // p000X.InterfaceC22185AhE
    public void Bog(ThreadPRETltvLogger threadPRETltvLogger) {
    }

    @Override // p000X.InterfaceC22185AhE
    public void Boh(ThreadPRETltvLogger threadPRETltvLogger) {
        MPLTracker.trackInteraction(threadPRETltvLogger.getQplIdentifier(), threadPRETltvLogger.instanceKey, AwakeTimeSinceBootClock.INSTANCE.now(), null, false, false);
    }

    @Override // p000X.InterfaceC22185AhE
    public /* synthetic */ void BrW(ThreadPRETltvLogger threadPRETltvLogger) {
    }
}
