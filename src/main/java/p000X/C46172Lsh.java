package p000X;

import android.app.PendingIntent;
import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.location.LocationRequest;
import com.google.common.base.Preconditions;

/* renamed from: X.Lsh */
/* loaded from: classes9.dex */
public final class C46172Lsh extends O2B {
    public final /* synthetic */ PendingIntent A00;
    public final /* synthetic */ C49543NqK A01;
    public final /* synthetic */ LocationRequest A02;

    public C46172Lsh(PendingIntent pendingIntent, C49543NqK c49543NqK, LocationRequest locationRequest) {
        this.A01 = c49543NqK;
        this.A00 = pendingIntent;
        this.A02 = locationRequest;
    }

    @Override // p000X.C44r
    public void BxP(Bundle bundle) {
        L7H l7h = super.A00;
        PendingIntent pendingIntent = this.A00;
        C49543NqK.A00(pendingIntent, this, l7h);
        L7H l7h2 = super.A00;
        LocationRequest locationRequest = this.A02;
        Preconditions.checkNotNull(l7h2);
        try {
            l7h2.A06(new MCX(pendingIntent, l7h2, locationRequest));
        } catch (SecurityException e) {
            AbstractC19000nL.A04("GooglePlayFbLocationContinuousListener", "Security exception while requesting location updates", e);
        } catch (RuntimeException e2) {
            AbstractC47174Mde.A00(e2);
        }
        L7H l7h3 = super.A00;
        Preconditions.checkNotNull(l7h3);
        try {
            l7h3.A08();
        } catch (RuntimeException e3) {
            AbstractC47174Mde.A00(e3);
        }
    }

    @Override // p000X.C4F5
    public void Bxa(ConnectionResult connectionResult) {
    }

    @Override // p000X.C44r
    public void Bxf(int i) {
    }
}
