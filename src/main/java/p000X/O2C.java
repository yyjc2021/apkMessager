package p000X;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;

/* loaded from: classes9.dex */
public final class O2C implements C4H9, InterfaceC881648u {
    public C33511cA A00;
    public C4IC A01;
    public boolean A02;

    @Override // p000X.C44r
    public final void BxP(Bundle bundle) {
        C1ZW.A03(this.A01, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.A01.BxP(bundle);
    }

    @Override // p000X.C4F5
    public final void Bxa(ConnectionResult connectionResult) {
        C33511cA c33511cA = this.A00;
        boolean z = this.A02;
        C1ZW.A03(this.A01, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.A01.DMp(connectionResult, c33511cA, z);
    }

    @Override // p000X.C44r
    public final void Bxf(int i) {
        C1ZW.A03(this.A01, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.A01.Bxf(i);
    }
}
