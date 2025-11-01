package p000X;

import android.app.PendingIntent;
import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import com.google.common.base.Preconditions;

/* renamed from: X.Lsg */
/* loaded from: classes9.dex */
public final class C46171Lsg extends O2B {
    public final /* synthetic */ PendingIntent A00;
    public final /* synthetic */ C49543NqK A01;

    public C46171Lsg(PendingIntent pendingIntent, C49543NqK c49543NqK) {
        this.A01 = c49543NqK;
        this.A00 = pendingIntent;
    }

    @Override // p000X.C44r
    public void BxP(Bundle bundle) {
        C49543NqK.A00(this.A00, this, super.A00);
        L7H l7h = super.A00;
        Preconditions.checkNotNull(l7h);
        try {
            l7h.A08();
        } catch (RuntimeException e) {
            AbstractC47174Mde.A00(e);
        }
    }

    @Override // p000X.C4F5
    public void Bxa(ConnectionResult connectionResult) {
    }

    @Override // p000X.C44r
    public void Bxf(int i) {
    }
}
