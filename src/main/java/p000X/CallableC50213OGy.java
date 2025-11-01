package p000X;

import android.os.Bundle;
import android.os.DeadObjectException;
import com.android.billingclient.api.zzbk;
import com.google.android.gms.internal.play_billing.zzs;
import java.util.concurrent.Callable;

/* renamed from: X.OGy, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final /* synthetic */ class CallableC50213OGy implements Callable {
    public /* synthetic */ Bundle A00;
    public /* synthetic */ C48736NPk A01;
    public /* synthetic */ N0H A02;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        NEj nEj;
        C48736NPk c48736NPk = this.A01;
        Bundle bundle = this.A00;
        N0H n0h = this.A02;
        try {
            zzs zzsVar = c48736NPk.A0M;
            C48736NPk.A03(c48736NPk);
            zzsVar.DOn(bundle, new zzbk(c48736NPk.A04, n0h, c48736NPk.A00));
            return null;
        } catch (DeadObjectException e) {
            NQ8.A0B("BillingClient", "getBillingConfig got a dead object exception (try to reconnect).", e);
            nEj = AbstractC47632Mlb.A0E;
            C48736NPk.A06(c48736NPk, nEj, 62, 13);
            n0h.A00(nEj);
            return null;
        } catch (Exception e2) {
            NQ8.A0B("BillingClient", "getBillingConfig got an exception.", e2);
            nEj = AbstractC47632Mlb.A0C;
            C48736NPk.A06(c48736NPk, nEj, 62, 13);
            n0h.A00(nEj);
            return null;
        }
    }
}
