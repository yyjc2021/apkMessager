package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$color.C01872;
import com.facebook.zero.common.zerobalance.ZeroBalanceConfigs;
import com.facebook.zero.zerobalance.ping.ZeroBalancePingController;

/* renamed from: X.Hy5, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37823Hy5 extends L7A {
    public final C0M4 A00;

    public C37823Hy5() {
        super(C271818c.A00(9), C271818c.A00(115159));
        this.A00 = C271818c.A00(16825);
    }

    @Override // p000X.L7A
    public /* bridge */ /* synthetic */ void A01(Context context, Intent intent, Object obj) {
        Bundle extras;
        String strA04;
        int i;
        C55T c55t = (C55T) obj;
        if (intent == null || !"com.facebook.zero.ZERO_BALANCE_UPGRADE".equals(intent.getAction())) {
            return;
        }
        FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(context);
        if (!((ZeroBalancePingController) this.A00.get()).A08(fbUserSessionA0N) || (extras = intent.getExtras()) == null) {
            return;
        }
        String string = extras.getString("zero_balance_upgrade_result");
        ZeroBalanceConfigs zeroBalanceConfigsA00 = ((C57462ho) c55t.A07.get()).A00();
        if (zeroBalanceConfigsA00 != null) {
            if ("full_balance".equals(string) && AbstractC93734aB.A0t(c55t.A03).A05("zero_balance_auto_switch")) {
                strA04 = AbstractC36435HSq.A12(c55t.A0A).A04(fbUserSessionA0N, "zboff_auto_paid_snackbar", context.getString(2132018930));
                i = C01872._name_removed__res_0x7f18000c;
            } else {
                if (!"zero_balance".equals(string)) {
                    return;
                }
                strA04 = AbstractC93734aB.A0t(c55t.A03).A05("zero_balance_auto_switch") ? AbstractC36435HSq.A12(c55t.A0A).A04(fbUserSessionA0N, "zboff_upgrade_failed", context.getString(2132018931)) : zeroBalanceConfigsA00.mFailureMessage;
                C0M4 c0m4 = c55t.A02;
                if (AbstractC93754aD.A0C(c0m4) == null) {
                    AbstractC90794Lp abstractC90794LpA0S = AbstractC93734aB.A0S(c0m4);
                    K5H k5h = new K5H(fbUserSessionA0N, c55t, strA04);
                    C41801sJ c41801sJ = (C41801sJ) abstractC90794LpA0S;
                    if (c41801sJ.A00.isPresent()) {
                        ((C461520y) c41801sJ.A00.get()).A03.add(k5h);
                        return;
                    }
                    return;
                }
                i = C01872._name_removed__res_0x7f18020b;
            }
            C55T.A00(c55t, strA04, i);
        }
    }
}
