package p000X;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.internal.zaar;
import java.util.concurrent.locks.Lock;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class O2D implements C4H9, InterfaceC881648u {
    public final /* synthetic */ C49882O2j A00;

    public /* synthetic */ O2D(C49882O2j c49882O2j) {
        this.A00 = c49882O2j;
    }

    @Override // p000X.C44r
    public final void BxP(Bundle bundle) {
        C49882O2j c49882O2j = this.A00;
        C1ZW.A02(c49882O2j.A06);
        InterfaceC50850OfM interfaceC50850OfM = c49882O2j.A08;
        C1ZW.A02(interfaceC50850OfM);
        zaar zaarVar = new zaar();
        int iA03 = C0DX.A03(-1157827430);
        zaarVar.A00 = AbstractC93734aB.A1C(c49882O2j);
        C0DX.A09(1919574501, iA03);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        interfaceC50850OfM.DMw(zaarVar);
    }

    @Override // p000X.C4F5
    public final void Bxa(ConnectionResult connectionResult) {
        C49882O2j c49882O2j = this.A00;
        Lock lock = c49882O2j.A0C;
        lock.lock();
        try {
            if (!c49882O2j.A0D || connectionResult.A01()) {
                C49882O2j.A02(connectionResult, c49882O2j);
            } else {
                C49882O2j.A03(c49882O2j);
                C49882O2j.A04(c49882O2j);
            }
        } finally {
            lock.unlock();
        }
    }

    @Override // p000X.C44r
    public final void Bxf(int i) {
    }
}
