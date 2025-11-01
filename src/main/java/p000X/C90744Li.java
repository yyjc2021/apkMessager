package p000X;

import android.os.SystemClock;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messenger.platform_logger.MPLTracker;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.xapp.messaging.threadpre.tltv.logger.ThreadPRETltvLogger;
import com.messagingclient.componentslogger.components_loggerMCFBridgejniDispatcher;
import java.util.Map;

/* renamed from: X.4Li */
/* loaded from: classes3.dex */
public final class C90744Li extends ThreadPRETltvLogger {
    public static final C90754Lj A00 = new C90754Lj();

    public static void A00(ThreadPRETltvLogger threadPRETltvLogger, C0K4 c0k4, boolean z) {
        threadPRETltvLogger.attachComponent((AbstractC187568s0) c0k4.getValue(), z);
    }

    @Override // com.facebook.xapp.messaging.threadpre.tltv.logger.ThreadPRETltvLogger
    public boolean getIsMessageListContentFresh(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        EnumC141786kC enumC141786kC = this.threadLoggerType;
        boolean zA1X = C18N.A1X(C1CO.A08(), 36319579190803926L);
        C24750yX.A0G(enumC141786kC, 0);
        int iOrdinal = enumC141786kC.ordinal();
        int i = 1;
        if (iOrdinal == 1) {
            i = HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS;
        } else if (iOrdinal == 2) {
            i = EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1;
        }
        Map currentSyncGroupState = MPLTracker.getCurrentSyncGroupState(i);
        long jCurrentTimeMillis = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        Number number = (Number) currentSyncGroupState.get(AbstractC165597oP.A00(225));
        Object obj = currentSyncGroupState.get("last_sync_timestamp");
        if (obj == null) {
            obj = 0L;
        }
        long jA07 = AnonymousClass001.A07(obj);
        if (number != null && number.longValue() == 0 && jA07 == 0) {
            return true;
        }
        Boolean boolValueOf = Boolean.valueOf((zA1X || (number != null && number.longValue() == 2)) && jA07 >= jCurrentTimeMillis);
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        return true;
    }

    @Override // p000X.AbstractC187558rz
    public int getQplIdentifier() {
        EnumC141786kC enumC141786kC = this.threadLoggerType;
        C24750yX.A0G(enumC141786kC, 0);
        switch (enumC141786kC.ordinal()) {
            case 0:
                return 937177503;
            case 1:
                return 5510864;
            case 2:
                return 231287871;
            case 3:
                return 5510723;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            default:
                return 937177067;
            case 10:
                return 947007092;
            case 11:
                return 937170214;
            case 12:
                return 937167256;
            case 13:
                return 937180488;
        }
    }

    @Override // p000X.AbstractC187558rz
    public void onAfterLoggingFinished() {
        A00.A00.remove(Integer.valueOf(this.instanceKey));
    }

    @Override // p000X.AbstractC187558rz
    public void onAfterLoggingStarted(long j) {
        int size = A00.A00.size();
        if (size > 1) {
            addMarkerAnnotate("num_concurrent_instances", Integer.valueOf(size));
        }
    }

    @Override // p000X.AbstractC187558rz
    public void onBeforeLoggingStarted(final FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        InterfaceC22294AjH interfaceC22294AjH = this.preErrorReporter;
        C24750yX.A0G(interfaceC22294AjH, 1);
        C166227pg c166227pg = new C166227pg(this, interfaceC22294AjH);
        A00(this, c166227pg.A01, false);
        A00(this, c166227pg.A00, false);
        A00(this, c166227pg.A02, false);
        this.threadViewLifecycle = c166227pg;
        InterfaceC22294AjH interfaceC22294AjH2 = this.preErrorReporter;
        C24750yX.A0G(interfaceC22294AjH2, 1);
        C166267pk c166267pk = new C166267pk(this, interfaceC22294AjH2);
        A00(this, c166267pk.A06, false);
        A00(this, c166267pk.A07, true);
        A00(this, c166267pk.A05, false);
        A00(this, c166267pk.A08, false);
        A00(this, c166267pk.A01, false);
        A00(this, c166267pk.A00, false);
        A00(this, c166267pk.A04, false);
        A00(this, c166267pk.A0D, false);
        A00(this, c166267pk.A0C, false);
        A00(this, c166267pk.A09, false);
        A00(this, c166267pk.A0A, false);
        A00(this, c166267pk.A0B, false);
        A00(this, c166267pk.A0E, false);
        A00(this, c166267pk.A03, false);
        A00(this, c166267pk.A02, false);
        this.threadView = c166267pk;
        C166327pq c166327pq = new C166327pq(this, this.preErrorReporter);
        A00(this, c166327pq.A00, false);
        this.titleBarUI = c166327pq;
        InterfaceC22294AjH interfaceC22294AjH3 = this.preErrorReporter;
        C24750yX.A0G(interfaceC22294AjH3, 2);
        C142396lN c142396lN = new C142396lN(this, interfaceC22294AjH3);
        AbstractC187568s0 c142356lH = c142396lN.A00;
        if (c142356lH == null) {
            c142356lH = new C142356lH(((C4NB) c142396lN).A00, c142396lN.A01, AbstractC93724aA.A00(1067));
            c142396lN.A00 = c142356lH;
        }
        attachComponent(c142356lH, false);
        this.composer = c142396lN;
        C166347ps c166347ps = new C166347ps(fbUserSession, this, this.preErrorReporter);
        A00(this, c166347ps.A01, false);
        A00(this, c166347ps.A00, false);
        this.threadViewLifecycleListener = c166347ps;
        registerListener(new C166357pt());
        registerListener(new C166367pu());
        if (C18N.A1X(C1CO.A08(), 36319579190934999L)) {
            final int qplIdentifier = getQplIdentifier();
            final int i = this.instanceKey;
            registerListener(new InterfaceC22185AhE(fbUserSession, qplIdentifier, i) { // from class: X.4NW
                public final int A00;
                public final int A01;
                public final FbUserSession A02;

                {
                    this.A02 = fbUserSession;
                    this.A01 = qplIdentifier;
                    this.A00 = i;
                }

                @Override // p000X.InterfaceC22185AhE
                public void Bog(ThreadPRETltvLogger threadPRETltvLogger) {
                }

                @Override // p000X.InterfaceC22185AhE
                public void Boh(ThreadPRETltvLogger threadPRETltvLogger) {
                    components_loggerMCFBridgejniDispatcher.MCIComponentAttributionLoggerStartNative(this.A01, this.A00, 32832, "MCIQPLTTR");
                }

                @Override // p000X.InterfaceC22185AhE
                public void BrW(ThreadPRETltvLogger threadPRETltvLogger) {
                    components_loggerMCFBridgejniDispatcher.MCIComponentAttributionLoggerEndWithActionIdNative(this.A01, this.A00, threadPRETltvLogger.loggerEndAction);
                }
            });
        }
    }
}
