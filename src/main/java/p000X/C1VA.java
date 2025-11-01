package p000X;

import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import java.io.File;
import java.util.concurrent.TimeUnit;

/* renamed from: X.1VA */
/* loaded from: classes2.dex */
public final class C1VA extends C1V8 {
    @Override // p000X.C1V8
    public void A01() {
        C1V8.A00.markerEnd(53084161, (short) 2);
        C19510oB.A06(AbstractC19630oQ.A7y, "succeeded");
    }

    @Override // p000X.C1V8
    public void A02() {
        C1V8.A00.markerPoint(53084161, "CONFIGURE_PROXIES");
    }

    @Override // p000X.C1V8
    public void A03() {
        C1V8.A00.markerPoint(53084161, "CONFIGURE_SYNC_PARAMS");
    }

    @Override // p000X.C1V8
    public void A04() {
        C1V8.A00.markerPoint(53084161, "CONNECT_MQTT");
    }

    @Override // p000X.C1V8
    public void A05() {
        C1V8.A00.markerPoint(53084161, "CREATE_DATABASE");
    }

    @Override // p000X.C1V8
    public void A06() {
        C1V8.A00.markerPoint(53084161, "CREATE_MAILBOX");
        C1V8.A00.markerPoint(936448891, "BOOTSTRAP_END");
    }

    @Override // p000X.C1V8
    public void A07() {
        C1V8.A00.markerPoint(53084161, "EXECUTION_JOB_START");
    }

    @Override // p000X.C1V8
    public void A08() {
        C1V8.A00.markerPoint(53084161, "MAILBOX_OBJECT_CREATE");
    }

    @Override // p000X.C1V8
    public void A09() {
        C1V8.A00.markerPoint(53084161, "PROC_MAPPING_COMPLETE");
    }

    @Override // p000X.C1V8
    public void A0A() {
        C1V8.A00.markerPoint(53084161, "PROC_MAPPING_START");
    }

    @Override // p000X.C1V8
    public void A0B() {
        C1V8.A00.markerPoint(53084161, "CREATE_NETWORK_SESSION");
    }

    @Override // p000X.C1V8
    public void A0C() {
        C1V8.A00.markerPoint(53084161, "CREATE_NOTIFICATION_CENTER");
    }

    @Override // p000X.C1V8
    public void A0D() {
        C1V8.A00.markerPoint(53084161, "CREATE_SLIM_MAILBOX_END");
    }

    @Override // p000X.C1V8
    public void A0E() {
        C1V8.A00.markerPoint(53084161, "CREATE_SLIM_MAILBOX_START");
    }

    @Override // p000X.C1V8
    public void A0F() {
        C1V8.A00.markerPoint(53084161, "EXECUTION_INIT_COMPLETE");
    }

    @Override // p000X.C1V8
    public void A0G() {
        C1V8.A00.markerPoint(53084161, "IN_MEMORY_SCHEMA_UPGRADE_START");
        C19510oB.A06(AbstractC19630oQ.A82, "started");
    }

    @Override // p000X.C1V8
    public void A0H() {
        C1V8.A00.markerPoint(53084161, "PERSISTENT_SCHEMA_UPGRADE_START");
        C19510oB.A06(AbstractC19630oQ.A83, "started");
    }

    @Override // p000X.C1V8
    public void A0I() {
        C1V8.A00.markerPoint(53084161, "DEPLOY_EARLY_DB_CONNECTION_END");
    }

    @Override // p000X.C1V8
    public void A0J() {
        C1V8.A00.markerPoint(53084161, "DEPLOY_EARLY_DB_CONNECTION_START");
    }

    @Override // p000X.C1V8
    public void A0K(int i) {
        C1V8.A00.markerPoint(53084161, "IN_MEMORY_SCHEMA_UPGRADE_COMPLETE");
        C1V8.A00.markerAnnotate(53084161, "PARAM_IN_MEMORY_SCHEMA_UPGRADE_RESULT", i);
        C19510oB.A06(AbstractC19630oQ.A82, i == 0 ? "succeeded" : "failed");
    }

    @Override // p000X.C1V8
    public void A0L(int i) {
        C1V8.A00.markerPoint(53084161, "PERSISTENT_SCHEMA_UPGRADE_COMPLETE");
        C1V8.A00.markerAnnotate(53084161, "PARAM_PERSISTENT_SCHEMA_UPGRADE_RESULT", i);
        C19510oB.A06(AbstractC19630oQ.A83, i == 0 ? "succeeded" : "failed");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    @Override // p000X.C1V8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0M(Long l, String str) {
        boolean z;
        C02M.A05("MsysBootstrapperPerformanceLoggerImpl.markerCreateMailboxStart", -1785101235);
        try {
            C02M.A05("markerStart", 965901212);
            C1V8.A00.markerStartWithCancelPolicy(53084161, false, 0, -1L, TimeUnit.NANOSECONDS);
            C02M.A00(1073611576);
            C1V8.A00.markerAnnotate(53084161, "PARAM_HAS_MAILBOX_BEEN_INIT", false);
            C1V8.A00.markerAnnotate(53084161, "PARAM_BOOTSTRAPPER_VERSION", 3);
            C1V8.A00.markerAnnotate(53084161, "PARAM_IS_FOREGROUND", C19510oB.A09());
            Boolean bool = C14310dO.A04.A01;
            LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = C1V8.A00;
            if (bool != null) {
                z = bool.booleanValue();
            }
            lightweightQuickPerformanceLogger.markerAnnotate(53084161, "STARTUP_IN_BACKGROUND", z);
            C1V8.A00.markerAnnotate(53084161, "PARAM_SEQUENCE_ID", C1V8.A04.incrementAndGet());
            C1V8.A00.markerAnnotate(53084161, "PARAM_ACTIVE_MAILBOX_COUNT", C1V8.A03.incrementAndGet());
            C1V8.A00.markerAnnotate(53084161, "PARAM_DATABASEFILE_EXIST", new File(str).exists());
            C1V8.A00.markerPoint(936448891, "BOOTSTRAP_START");
            if (l != null) {
                C1V8.A00.markerAnnotate(53084161, "TIME_SINCE_STARTUP_MS", l.longValue());
            }
            C19510oB.A06(AbstractC19630oQ.A7y, "started");
            C19510oB.A06(AbstractC19630oQ.A7x, String.valueOf(3));
            C02M.A00(1416033058);
        } catch (Throwable th) {
            C02M.A00(154555218);
            throw th;
        }
    }

    @Override // p000X.C1V8
    public void A0O(boolean z) {
        C1V8.A00.markerPoint(53084161, "OPEN_DATABASE");
        C1V8.A00.markerAnnotate(53084161, "PARAM_DID_CREATE_DATABASE", z);
        C19510oB.A06(AbstractC19630oQ.A81, String.valueOf(z));
    }
}
