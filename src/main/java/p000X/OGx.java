package p000X;

import android.os.Bundle;
import com.google.android.gms.internal.play_billing.zzs;
import java.util.concurrent.Callable;

/* loaded from: classes9.dex */
public final /* synthetic */ class OGx implements Callable {
    public /* synthetic */ C47640Mlj A00;
    public /* synthetic */ InterfaceC50431OSk A01;
    public /* synthetic */ C48736NPk A02;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        C48736NPk c48736NPk = this.A02;
        C47640Mlj c47640Mlj = this.A00;
        InterfaceC50431OSk interfaceC50431OSk = this.A01;
        try {
            zzs zzsVar = c48736NPk.A0M;
            C48736NPk.A03(c48736NPk);
            String str = c47640Mlj.A00;
            String str2 = c48736NPk.A05;
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putString("playBillingLibraryVersion", str2);
            Bundle bundleDO6 = zzsVar.DO6(bundleA0G, str);
            int iA02 = NQ8.A02(bundleDO6, "BillingClient");
            String strA07 = NQ8.A07(bundleDO6, "BillingClient");
            NEj nEj = AbstractC47632Mlb.A00;
            interfaceC50431OSk.BnP(NEj.A00(strA07, iA02));
            return null;
        } catch (Exception e) {
            NQ8.A0B("BillingClient", "Error acknowledge purchase!", e);
            NEj nEj2 = AbstractC47632Mlb.A0E;
            C48736NPk.A06(c48736NPk, nEj2, 28, 3);
            interfaceC50431OSk.BnP(nEj2);
            return null;
        }
    }
}
