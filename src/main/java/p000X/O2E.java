package p000X;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;

/* loaded from: classes9.dex */
public final class O2E implements C4H9, InterfaceC881648u, OSQ {
    public final /* synthetic */ C46175Lsk A00;

    public O2E(C46175Lsk c46175Lsk) {
        this.A00 = c46175Lsk;
    }

    @Override // p000X.C44r
    public void BxP(Bundle bundle) {
        this.A00.A05.execute(new RunnableC50005O7z(this));
    }

    @Override // p000X.C4F5
    public void Bxa(ConnectionResult connectionResult) {
        this.A00.A05.execute(new OBD(this, connectionResult));
    }

    @Override // p000X.C44r
    public void Bxf(int i) {
        this.A00.A05.execute(new O80(this));
    }
}
