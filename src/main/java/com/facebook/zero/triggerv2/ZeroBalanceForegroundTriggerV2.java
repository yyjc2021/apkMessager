package com.facebook.zero.triggerv2;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.zero.triggerv2.ZeroBalanceForegroundTriggerV2;
import com.facebook.zero.zerobalance.ZeroBalanceResultForPreFetchRecommendationsController;
import com.facebook.zero.zerobalance.ping.ZeroBalancePingController;
import p000X.AbstractC93754aD;
import p000X.C0M4;
import p000X.C18N;
import p000X.C18O;
import p000X.C19p;
import p000X.C1BN;
import p000X.C1CO;
import p000X.C1DO;
import p000X.C271918d;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C4EA;
import p000X.C55R;
import p000X.C55S;
import p000X.C55T;
import p000X.C55W;
import p000X.C55X;
import p000X.InterfaceC90234Iy;

/* loaded from: classes4.dex */
public final class ZeroBalanceForegroundTriggerV2 {
    public Boolean A00;
    public final C273418w A02 = C273518x.A00(16825);
    public final C273418w A03 = C273518x.A00(115159);
    public final C273418w A04 = C273518x.A00(115165);
    public final C273418w A06 = C273518x.A00(115167);
    public final C273418w A05 = C273518x.A00(115166);
    public final C273418w A07 = C273518x.A00(115168);
    public final C273418w A01 = C273518x.A00(115163);

    public ZeroBalanceForegroundTriggerV2() {
        C271918d c271918dA00 = C271918d.A00(65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06((InterfaceC90234Iy) c271918dA00.get());
        C1CO.A08().A5Y(new C4EA() { // from class: X.4et
            @Override // p000X.C4EA
            public int Afn() {
                return 5638;
            }

            @Override // p000X.C4EA
            public void Bx0() {
                ZeroBalanceForegroundTriggerV2.A00(this.A00, "app_mc_update");
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(ZeroBalanceForegroundTriggerV2 zeroBalanceForegroundTriggerV2, String str) {
        boolean z;
        C1BN.A0A();
        if (C18N.A1X(C1CO.A08(), 36311259841563604L)) {
            boolean zA1V = C18N.A1V(C1DO.A07, C1CO.A08(), 36311259840121811L);
            if (str.equals("app_mc_update") && C18O.A1Y(zeroBalanceForegroundTriggerV2.A00, zA1V)) {
                return;
            }
            zeroBalanceForegroundTriggerV2.A00 = Boolean.valueOf(zA1V);
            if (zA1V) {
                if (!str.equals("app_foreground")) {
                    z = C18N.A1X(C1CO.A08(), 36311259841629141L);
                }
                C0M4 c0m4 = zeroBalanceForegroundTriggerV2.A02.A00;
                AbstractC93754aD.A0g(c0m4, (ZeroBalanceResultForPreFetchRecommendationsController) C273418w.A0D(zeroBalanceForegroundTriggerV2.A07), AbstractC93754aD.A0g(c0m4, (C55W) C273418w.A0D(zeroBalanceForegroundTriggerV2.A05), AbstractC93754aD.A0g(c0m4, (C55T) C273418w.A0D(zeroBalanceForegroundTriggerV2.A03), AbstractC93754aD.A0g(c0m4, (C55S) C273418w.A0D(zeroBalanceForegroundTriggerV2.A06), AbstractC93754aD.A0g(c0m4, (C55R) C273418w.A0D(zeroBalanceForegroundTriggerV2.A04), (ZeroBalancePingController) c0m4.get()))))).A06((C55X) C273418w.A0D(zeroBalanceForegroundTriggerV2.A01));
                if (z) {
                    ((ZeroBalancePingController) c0m4.get()).A07(str);
                }
            }
        }
    }
}
