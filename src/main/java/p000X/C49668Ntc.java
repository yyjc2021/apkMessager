package p000X;

import android.content.Context;
import android.os.Bundle;
import java.util.Arrays;
import java.util.HashSet;

/* renamed from: X.Ntc, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49668Ntc implements InterfaceC75903e2 {
    public final /* synthetic */ C60312oR A00;

    public C49668Ntc(C60312oR c60312oR) {
        this.A00 = c60312oR;
    }

    @Override // p000X.InterfaceC75903e2
    public void CTg(long j) {
        MHB mhb;
        try {
            C60312oR c60312oR = this.A00;
            C59992nu c59992nu = c60312oR.A00;
            if (c59992nu == null) {
                C18960nH.A0F("FacebookVoltronDownloader", "modules api is null when on session changed callback is hit");
                return;
            }
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putLong("session_id", j);
            Bundle bundleA00 = C59992nu.A00(bundleA0G, c59992nu, "get_module_session_state");
            C59992nu.A01(bundleA00, c59992nu);
            Bundle bundle = bundleA00.getBundle("state");
            if (bundle == null) {
                throw AnonymousClass001.A0P("No state returned");
            }
            AbstractC47266MfF.A00(bundle, Integer.class, "protocol_version");
            AbstractC47266MfF.A00(bundle, Long.class, "session_id");
            AbstractC47266MfF.A00(bundle, String.class, "package_name");
            int iIntValue = ((Integer) AbstractC47266MfF.A00(bundle, Integer.class, "flow")).intValue();
            String[] strArr = (String[]) AbstractC47266MfF.A00(bundle, String[].class, "modules");
            Bundle bundle2 = (Bundle) AbstractC47266MfF.A00(bundle, Bundle.class, "state");
            if (strArr.length == 0) {
                throw AnonymousClass001.A0P("Module names not found.");
            }
            new HashSet(Arrays.asList(strArr));
            MHB[] mhbArrValues = MHB.values();
            int length = mhbArrValues.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    C18960nH.A0B(MHB.class, "Invalid Flow: %d", AnonymousClass001.A1Z(iIntValue));
                    mhb = MHB.UNKNOWN;
                    break;
                } else {
                    mhb = mhbArrValues[i];
                    if (mhb.mFlowId == iIntValue) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
            if (mhb == MHB.INSTALL && NGZ.A00(bundle2).A05 == EnumC46600MHi.INSTALLED) {
                AbstractC19810oj abstractC19810oj = c60312oR.A05;
                Context context = c60312oR.A02;
                Context contextCreatePackageContext = context.createPackageContext(context.getPackageName(), 0);
                C24750yX.A0C(contextCreatePackageContext);
                abstractC19810oj.A00(contextCreatePackageContext);
            }
        } catch (Throwable th) {
            C18960nH.A0H("FacebookVoltronDownloader", C18M.A00(818), th);
        }
    }
}
