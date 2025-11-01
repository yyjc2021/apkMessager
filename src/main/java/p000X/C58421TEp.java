package p000X;

import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.zero.common.zerobalance.ZeroBalanceUrlConfig;
import java.io.IOException;

/* renamed from: X.TEp */
/* loaded from: classes11.dex */
public final class C58421TEp {
    public final C0M4 A00 = AbstractC93744aC.A0F();
    public final C0M4 A01 = AbstractC93744aC.A0G();

    public ZeroBalanceUrlConfig A00() {
        ZeroBalanceUrlConfig zeroBalanceUrlConfig = new ZeroBalanceUrlConfig();
        AbstractC93744aC.A17(FbInjector.A00());
        ZeroBalanceUrlConfig zeroBalanceUrlConfig2 = new ZeroBalanceUrlConfig();
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        String strBGD = mobileConfigUnsafeContext.BGD(36874226974982466L);
        if (strBGD != null) {
            zeroBalanceUrlConfig2.mRedirectedFreeUrl = strBGD;
        }
        String strBGD2 = mobileConfigUnsafeContext.BGD(36874226975506757L);
        if (strBGD2 != null) {
            zeroBalanceUrlConfig2.mTimeoutFreeUrl = strBGD2;
        }
        String strBGD3 = mobileConfigUnsafeContext.BGD(36874226975048003L);
        if (strBGD3 != null) {
            zeroBalanceUrlConfig2.mRedirectedPaidUrl = strBGD3;
        }
        String strBGD4 = mobileConfigUnsafeContext.BGD(36874226975572294L);
        if (strBGD4 != null) {
            zeroBalanceUrlConfig2.mTimeoutPaidUrl = strBGD4;
        }
        String strBGD5 = mobileConfigUnsafeContext.BGD(36874226975441220L);
        if (strBGD5 != null) {
            zeroBalanceUrlConfig2.mTimeoutExternalUrl = strBGD5;
        }
        String strBGD6 = mobileConfigUnsafeContext.BGD(36874226975441220L);
        if (strBGD6 != null) {
            zeroBalanceUrlConfig2.mRedirectedExternalUrl = strBGD6;
        }
        zeroBalanceUrlConfig2.mPingTimeoutSeconds = 30;
        zeroBalanceUrlConfig2.mTimeoutTotalFreePingsRetries = 1;
        zeroBalanceUrlConfig2.mTimeoutTotalPaidPingsRetries = 3;
        zeroBalanceUrlConfig2.mTimeoutTotalExternalPingsRetries = 3;
        zeroBalanceUrlConfig2.mRedirectTotalPingRetries = 1;
        zeroBalanceUrlConfig2.mZbDisableInterval = 180;
        String strBGI = C18N.A0Q(this.A00).BGI((C28051Cd) C18O.A0N().A0e.getValue(), "");
        if (strBGI.equals("")) {
            return zeroBalanceUrlConfig2;
        }
        try {
            ZeroBalanceUrlConfig zeroBalanceUrlConfig3 = (ZeroBalanceUrlConfig) C37991kY.A00().A0S(strBGI, ZeroBalanceUrlConfig.class);
            if (zeroBalanceUrlConfig3 != null && !zeroBalanceUrlConfig3.equals(zeroBalanceUrlConfig)) {
                return zeroBalanceUrlConfig3;
            }
            ((C0NH) this.A01.get()).DBI("ZeroBalanceUrlConfigsRetriever", "Zero Balance Url Configs result is null");
            return zeroBalanceUrlConfig2;
        } catch (IOException e) {
            C18960nH.A0Q("ZeroBalanceUrlConfigsRetriever", e, "Error while reading Json");
            ((C0NH) this.A01.get()).DBI("ZeroBalanceUrlConfigsRetriever", "Error while reading Json");
            return zeroBalanceUrlConfig2;
        }
    }
}
