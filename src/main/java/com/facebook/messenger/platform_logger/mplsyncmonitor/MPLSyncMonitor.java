package com.facebook.messenger.platform_logger.mplsyncmonitor;

import com.facebook.mplwaisyncmonitor.mca.MailboxMPLWaiSyncMonitorJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.ArrayList;
import java.util.List;
import p000X.AbstractC62092re;
import p000X.AnonymousClass652;
import p000X.C18N;
import p000X.C18O;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C2SA;
import p000X.C3IS;
import p000X.C52972Xx;
import p000X.InterfaceExecutorC879147r;
import redex.C$StoreFenceHelper;

/* loaded from: classes2.dex */
public final class MPLSyncMonitor {
    public static final MPLSyncMonitor INSTANCE = new MPLSyncMonitor();
    public static final List delayedSyncMonitorRequests;
    public static boolean isFirstSyncInitiated;
    public static Mailbox mailbox;

    static {
        synchronized (C52972Xx.class) {
            if (!C52972Xx.A00) {
                C20050pB.loadLibrary("messengerplatformloggermplsyncmonitorjni");
                C52972Xx.A00 = true;
            }
        }
        delayedSyncMonitorRequests = new ArrayList();
    }

    private final native void syncMonitorAppendTrackQueryNative(int i, int i2, int i3, Mailbox mailbox2, String str, String str2);

    private final native void syncMonitorExpectAllQueriesEndNative(int i, int i2);

    private final native void syncMonitorForegroundTTRCAppendTrackQueryNative(int i, int i2, Mailbox mailbox2, String str, String str2);

    public static final synchronized void syncMonitorStartForegroundTTRC(int i, int i2, String str, String str2, boolean z) {
        C24750yX.A0G(str, 2);
        C24750yX.A0G(str2, 3);
        Mailbox mailbox2 = mailbox;
        if (mailbox2 == null || (z && !isFirstSyncInitiated)) {
            delayedSyncMonitorRequests.add(new C3IS(str, str2, i, i2));
        } else {
            INSTANCE.syncMonitorStartForegroundTTRCNative(i, i2, mailbox2, str, str2);
        }
    }

    private final native void syncMonitorStartForegroundTTRCNative(int i, int i2, Mailbox mailbox2, String str, String str2);

    public static final synchronized void syncMonitorStartSingleQueryTTRC(int i, int i2, int i3, String str, String str2, boolean z) {
        C18O.A1M(str, 3, str2);
        Mailbox mailbox2 = mailbox;
        if (mailbox2 != null) {
            INSTANCE.syncMonitorStartSingleQueryTTRCNative(i, i2, i3, mailbox2, str, str2);
        } else {
            List list = delayedSyncMonitorRequests;
            Integer numValueOf = Integer.valueOf(i3);
            C3IS c3is = new C3IS();
            c3is.A01 = i;
            c3is.A00 = i2;
            c3is.A02 = numValueOf;
            c3is.A04 = str;
            c3is.A03 = str2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            list.add(c3is);
        }
    }

    private final native void syncMonitorStartSingleQueryTTRCNative(int i, int i2, int i3, Mailbox mailbox2, String str, String str2);

    public static final void waiSyncMonitorStartForegroundTTRC(final int i, final int i2, final String str) {
        Mailbox mailbox2 = mailbox;
        if (mailbox2 != null) {
            MailboxFeature mailboxFeature = MailboxFeature.$redex_init_class;
            final AnonymousClass652 anonymousClass652 = new AnonymousClass652(new C2SA(mailbox2));
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(anonymousClass652, 0);
            final MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
            if (interfaceExecutorC879147rA0P.CtE(new MailboxCallback() { // from class: X.653
                @Override // com.facebook.msys.mca.MailboxCallback
                public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
                    MailboxMPLWaiSyncMonitorJNI.dispatchVIIOOZ(0, i, i2, obj, str, false);
                    mailboxFutureImplA04.setResult(null);
                }
            })) {
                return;
            }
            mailboxFutureImplA04.cancel(false);
        }
    }
}
