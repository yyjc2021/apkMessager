package p000X;

import com.facebook.messaging.analytics.ttrc.surface.inbox.event.MsysThreadListObserverQueryEnd;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.MsysThreadListObserverQueryStart;
import com.facebook.messenger.platform_logger.MPLTracker;
import com.facebook.xapp.messaging.pre.event.PRELoggingEvent;

/* renamed from: X.2DD */
/* loaded from: classes2.dex */
public final class C2DD implements InterfaceC30531Og {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [com.facebook.xapp.messaging.pre.event.PRELoggingEvent, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6, types: [com.facebook.xapp.messaging.pre.event.PRELoggingEvent, java.lang.Object] */
    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        String str2;
        String str3;
        MsysThreadListObserverQueryEnd msysThreadListObserverQueryEnd;
        MsysThreadListObserverQueryStart msysThreadListObserverQueryStart;
        C24750yX.A0G(interfaceC872644c, 0);
        C24750yX.A0G(str, 1);
        switch (str.hashCode()) {
            case -1425425890:
                if (str.equals("com.facebook.messaging.analytics.ttrc.surface.inbox.event.MsysThreadListObserverQueryEnd")) {
                    MsysThreadListObserverQueryEnd msysThreadListObserverQueryEnd2 = (MsysThreadListObserverQueryEnd) interfaceC872644c;
                    C24750yX.A0G(msysThreadListObserverQueryEnd2, 0);
                    if (C24750yX.areEqual(msysThreadListObserverQueryEnd2.A01, EnumC28011By.A0M.dbName)) {
                        str3 = "thread_list_inbox";
                        msysThreadListObserverQueryEnd = msysThreadListObserverQueryEnd2;
                        MPLTracker.queryCompleted(str3, ((PRELoggingEvent) msysThreadListObserverQueryEnd).A00);
                        return;
                    }
                    return;
                }
                throw C18P.A0c(str);
            case -793703398:
                if (str.equals("com.facebook.messaging.analytics.ttrc.surface.threadview.event.MsysThreadViewObserverQueryEnd")) {
                    ?? r4 = (PRELoggingEvent) interfaceC872644c;
                    C24750yX.A0G(r4, 0);
                    str3 = "thread";
                    msysThreadListObserverQueryEnd = r4;
                    MPLTracker.queryCompleted(str3, ((PRELoggingEvent) msysThreadListObserverQueryEnd).A00);
                    return;
                }
                throw C18P.A0c(str);
            case 273395941:
                if (str.equals("com.facebook.messaging.analytics.ttrc.surface.inbox.event.MsysThreadListObserverQueryStart")) {
                    MsysThreadListObserverQueryStart msysThreadListObserverQueryStart2 = (MsysThreadListObserverQueryStart) interfaceC872644c;
                    C24750yX.A0G(msysThreadListObserverQueryStart2, 0);
                    if (C24750yX.areEqual(msysThreadListObserverQueryStart2.A01, EnumC28011By.A0M.dbName)) {
                        str2 = "thread_list_inbox";
                        msysThreadListObserverQueryStart = msysThreadListObserverQueryStart2;
                        MPLTracker.queryStarted(str2, ((PRELoggingEvent) msysThreadListObserverQueryStart).A00);
                        return;
                    }
                    return;
                }
                throw C18P.A0c(str);
            case 1768322017:
                if (str.equals("com.facebook.messaging.analytics.ttrc.surface.threadview.event.MsysThreadViewObserverQueryStart")) {
                    ?? r42 = (PRELoggingEvent) interfaceC872644c;
                    C24750yX.A0G(r42, 0);
                    str2 = "thread";
                    msysThreadListObserverQueryStart = r42;
                    MPLTracker.queryStarted(str2, ((PRELoggingEvent) msysThreadListObserverQueryStart).A00);
                    return;
                }
                throw C18P.A0c(str);
            default:
                throw C18P.A0c(str);
        }
    }
}
