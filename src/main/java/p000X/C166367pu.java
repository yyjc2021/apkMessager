package p000X;

import com.facebook.msys.mci.ExecutionLogger;
import com.facebook.xapp.messaging.threadpre.tltv.logger.ThreadPRETltvLogger;

/* renamed from: X.7pu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C166367pu implements InterfaceC22185AhE {
    @Override // p000X.InterfaceC22185AhE
    public void Bog(ThreadPRETltvLogger threadPRETltvLogger) {
        if (threadPRETltvLogger.threadLoggerType == EnumC141786kC.A04) {
            ExecutionLogger.activeFlowMarkerEnd(threadPRETltvLogger.getQplIdentifier());
        }
    }

    @Override // p000X.InterfaceC22185AhE
    public void Boh(ThreadPRETltvLogger threadPRETltvLogger) {
        if (threadPRETltvLogger.threadLoggerType == EnumC141786kC.A04) {
            ExecutionLogger.activeFlowMarkerStart(threadPRETltvLogger.getQplIdentifier());
        }
    }

    @Override // p000X.InterfaceC22185AhE
    public /* synthetic */ void BrW(ThreadPRETltvLogger threadPRETltvLogger) {
    }
}
