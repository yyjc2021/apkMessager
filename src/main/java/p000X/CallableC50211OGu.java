package p000X;

import android.os.Bundle;
import com.google.android.gms.internal.play_billing.zzs;
import java.util.concurrent.Callable;

/* renamed from: X.OGu, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final /* synthetic */ class CallableC50211OGu implements Callable {
    public /* synthetic */ C48736NPk A00;
    public /* synthetic */ C47641Mlk A01;
    public /* synthetic */ InterfaceC50432OSl A02;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int iDNe;
        String strA07;
        C48736NPk c48736NPk = this.A00;
        C47641Mlk c47641Mlk = this.A01;
        InterfaceC50432OSl interfaceC50432OSl = this.A02;
        String str = c47641Mlk.A00;
        try {
            NQ8.A09("BillingClient", AbstractC10760Rg.A0Z("Consuming purchase with token: ", str));
            if (c48736NPk.A09) {
                zzs zzsVar = c48736NPk.A0M;
                C48736NPk.A03(c48736NPk);
                boolean z = c48736NPk.A09;
                String str2 = c48736NPk.A05;
                Bundle bundleA0G = C18N.A0G();
                if (z) {
                    bundleA0G.putString("playBillingLibraryVersion", str2);
                }
                Bundle bundleDOE = zzsVar.DOE(bundleA0G, str);
                iDNe = bundleDOE.getInt("RESPONSE_CODE");
                strA07 = NQ8.A07(bundleDOE, "BillingClient");
            } else {
                zzs zzsVar2 = c48736NPk.A0M;
                C48736NPk.A03(c48736NPk);
                iDNe = zzsVar2.DNe(str);
                strA07 = "";
            }
            NEj nEj = AbstractC47632Mlb.A00;
            NEj nEjA00 = NEj.A00(strA07, iDNe);
            if (iDNe == 0) {
                NQ8.A09("BillingClient", "Successfully consumed purchase.");
            } else {
                NQ8.A0A("BillingClient", AbstractC10760Rg.A0V("Error consuming purchase with token. Response code: ", iDNe));
                C48736NPk.A06(c48736NPk, nEjA00, 23, 4);
            }
            interfaceC50432OSl.Bxn(nEjA00, str);
            return null;
        } catch (Exception e) {
            NQ8.A0B("BillingClient", "Error consuming purchase!", e);
            NEj nEj2 = AbstractC47632Mlb.A0E;
            C48736NPk.A06(c48736NPk, nEj2, 29, 4);
            interfaceC50432OSl.Bxn(nEj2, str);
            return null;
        }
    }
}
