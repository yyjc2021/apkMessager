package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.http.protocol.ApiErrorResult;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.reliability.UserFlowConfig;
import com.facebook.quicklog.reliability.UserFlowLogger;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* loaded from: classes9.dex */
public final class NMC {
    public static final long A05 = TimeUnit.MINUTES.toMillis(10);
    public long A00;
    public final int A01;
    public final C273418w A02;
    public final C273418w A03;
    public final UserFlowLogger A04;

    public NMC() {
        UserFlowLogger userFlowLogger = (UserFlowLogger) C272118f.A01(65687);
        C24750yX.A0G(userFlowLogger, 1);
        this.A04 = userFlowLogger;
        this.A02 = C273518x.A00(65725);
        this.A03 = C273518x.A00(67821);
        this.A01 = AbstractC08010Dg.A01.A03();
    }

    private final void A00(Map map) {
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            this.A04.flowAnnotate(this.A00, AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
        }
    }

    public final void A01(FbUserSession fbUserSession, ServiceException serviceException, String str, String str2, Map map) {
        ApiErrorResult apiErrorResultA0A;
        C24750yX.A0G(fbUserSession, 0);
        map.put(TraceFieldType.ErrorCode, serviceException.errorCode.toString());
        if (serviceException.errorCode == EnumC37701k2.API_ERROR && (apiErrorResultA0A = AbstractC44811L6q.A0A(serviceException)) != null) {
            map.put("api_error_code", String.valueOf(apiErrorResultA0A.A00()));
        }
        A05(str, str2, null);
        A00(map);
    }

    public final void A02(String str) {
        C24750yX.A0G(str, 0);
        this.A04.flowMarkPoint(this.A00, AbstractC10760Rg.A0Z(str, "_end"));
    }

    @NeverInline
    public final void A03(String str) {
        C24750yX.A0G(str, 0);
        UserFlowLogger userFlowLogger = this.A04;
        userFlowLogger.flowMarkPoint(this.A00, AbstractC10760Rg.A0Z(str, "_start"));
        userFlowLogger.flowAnnotateWithCrucialData(this.A00, "last_point", str);
    }

    public final void A04(String str, String str2) {
        A05(str, str2, null);
    }

    public final void A05(String str, String str2, Map map) {
        if (map == null) {
            map = AnonymousClass001.A0w();
        }
        map.put("step", str);
        this.A04.flowMarkPoint(this.A00, str2);
        C1BN.A09();
        A00(map);
    }

    public final boolean A06(Boolean bool) {
        UserFlowLogger userFlowLogger = this.A04;
        long jGenerateFlowId = userFlowLogger.generateFlowId(823206774, this.A01);
        this.A00 = jGenerateFlowId;
        long j = A05;
        UserFlowConfig userFlowConfig = new UserFlowConfig("nux_funnel", false);
        userFlowConfig.mTtlMs = j;
        boolean zFlowStartIfNotOngoing = userFlowLogger.flowStartIfNotOngoing(jGenerateFlowId, userFlowConfig);
        if (zFlowStartIfNotOngoing) {
            Map mapA0y = AbstractC93754aD.A0y("is_account_switch", String.valueOf(bool), C18N.A17(AbstractC93724aA.A00(87), String.valueOf(C18O.A1W(((C1R1) C273418w.A0D(this.A03)).A00, C0RG.A01))));
            C273418w.A0G(this.A02);
            userFlowLogger.flowAnnotateWithCrucialData(this.A00, "is_fresh_install", String.valueOf(C1GO.A04()));
            C1BN.A09();
            A00(mapA0y);
        }
        return zFlowStartIfNotOngoing;
    }
}
