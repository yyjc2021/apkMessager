package p000X;

import com.facebook.zero.common.zerobalance.ZeroBalanceConfigs;
import java.io.IOException;

/* renamed from: X.2ho */
/* loaded from: classes2.dex */
public final class C57462ho {
    public ZeroBalanceConfigs A00;
    public final C273418w A02 = C273518x.A00(65663);
    public final C273418w A01 = C273518x.A00(65727);

    public final ZeroBalanceConfigs A00() {
        String strBGH = C273418w.A0B(this.A02).BGH(C18N.A0T(((C28991He) AbstractC272018e.A05(69206)).A0a));
        if (strBGH == null) {
            C18960nH.A0F("ZeroBalanceConfigsRetriever", "no ZBD configs found in prefs!");
            return null;
        }
        try {
            ZeroBalanceConfigs zeroBalanceConfigs = (ZeroBalanceConfigs) C37991kY.A00().A0S(strBGH, ZeroBalanceConfigs.class);
            this.A00 = zeroBalanceConfigs;
            return zeroBalanceConfigs;
        } catch (IOException e) {
            C273418w.A06(this.A01).softReport("ZeroBalanceConfigsRetriever", "Error while de-serializing zero balance configs", e);
            return null;
        }
    }
}
