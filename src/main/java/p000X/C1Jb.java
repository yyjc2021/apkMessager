package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.reliability.UserFlowConfig;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.quicklog.reliability.UserFlowLoggerImpl;

/* renamed from: X.1Jb */
/* loaded from: classes2.dex */
public final class C1Jb extends C4I6 {
    public static final UserFlowConfig.UserFlowConfigBuilder A01;
    public UserFlowLogger A00;

    static {
        UserFlowConfig.UserFlowConfigBuilder userFlowConfigBuilder = new UserFlowConfig.UserFlowConfigBuilder("arfx", false);
        userFlowConfigBuilder.mTtlMs = 3600000L;
        A01 = userFlowConfigBuilder;
    }

    @Override // p000X.InterfaceC09520Lc
    public AnonymousClass055 getListenerMarkers() {
        return this.A00 == null ? AnonymousClass055.A03 : new AnonymousClass055(new int[]{16321564}, null);
    }

    @Override // p000X.InterfaceC09520Lc
    public String getName() {
        return "ar_sys_resource";
    }

    @Override // p000X.C4I6, p000X.InterfaceC09520Lc
    public void onMarkerAnnotate(InterfaceC09780Mr interfaceC09780Mr) {
        C24750yX.A0G(interfaceC09780Mr, 0);
        UserFlowLogger userFlowLogger = this.A00;
        if (userFlowLogger != null) {
            boolean zEquals = interfaceC09780Mr.AvM().equals("cp_low_on_memory");
            long jGenerateFlowId = userFlowLogger.generateFlowId(16323880, interfaceC09780Mr.Atq());
            String strAvM = interfaceC09780Mr.AvM();
            String strAvN = interfaceC09780Mr.AvN();
            if (zEquals) {
                if (strAvN == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                userFlowLogger.flowAnnotateWithCrucialData(jGenerateFlowId, strAvM, strAvN);
            } else {
                if (strAvN == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                userFlowLogger.flowAnnotate(jGenerateFlowId, strAvM, strAvN);
            }
        }
    }

    @Override // p000X.C4I6, p000X.InterfaceC09520Lc
    public void onMarkerDrop(InterfaceC09780Mr interfaceC09780Mr) {
        C24750yX.A0G(interfaceC09780Mr, 0);
        onMarkerStop(interfaceC09780Mr);
    }

    @Override // p000X.C4I6, p000X.InterfaceC09520Lc
    public void onMarkerStart(InterfaceC09780Mr interfaceC09780Mr) {
        C24750yX.A0G(interfaceC09780Mr, 0);
        UserFlowLogger userFlowLogger = this.A00;
        if (userFlowLogger != null) {
            userFlowLogger.flowStart(userFlowLogger.generateFlowId(16323880, interfaceC09780Mr.Atq()), A01.build());
            userFlowLogger.flowAnnotateWithCrucialData(userFlowLogger.generateFlowId(16323880, interfaceC09780Mr.Atq()), "ann_zero", "true");
        }
    }

    @Override // p000X.InterfaceC09520Lc
    public void onMarkerStop(InterfaceC09780Mr interfaceC09780Mr) {
        C24750yX.A0G(interfaceC09780Mr, 0);
        UserFlowLogger userFlowLogger = this.A00;
        if (userFlowLogger != null) {
            long jGenerateFlowId = userFlowLogger.generateFlowId(16323880, interfaceC09780Mr.Atq());
            short sAvJ = interfaceC09780Mr.AvJ();
            if (sAvJ == 2 || sAvJ == 10294) {
                userFlowLogger.flowEndSuccess(jGenerateFlowId);
                return;
            }
            if (sAvJ == 3) {
                String strAZB = interfaceC09780Mr.AZB(AbstractC93724aA.A00(9));
                if (strAZB == null) {
                    strAZB = "AR_SESSION Failed";
                }
                userFlowLogger.flowEndFail(jGenerateFlowId, strAZB, null);
                return;
            }
            if (sAvJ == 4 || sAvJ == 4340 || sAvJ == 630) {
                String strAZB2 = interfaceC09780Mr.AZB("cancel_reason");
                if (strAZB2 == null) {
                    strAZB2 = "AR_SESSION Cancelled";
                }
                userFlowLogger.flowEndCancel(jGenerateFlowId, strAZB2);
            }
        }
    }

    @Override // p000X.C4I6, p000X.InterfaceC09520Lc
    public void setQuickPerformanceLogger(QuickPerformanceLogger quickPerformanceLogger) {
        C24750yX.A0G(quickPerformanceLogger, 0);
        this.A00 = new UserFlowLoggerImpl(quickPerformanceLogger, true);
    }
}
