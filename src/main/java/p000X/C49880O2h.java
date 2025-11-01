package p000X;

import android.os.Bundle;
import android.os.DeadObjectException;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Status;

/* renamed from: X.O2h */
/* loaded from: classes9.dex */
public final class C49880O2h implements InterfaceC50559OYo {
    public C49886O2n A00;

    @Override // p000X.InterfaceC50559OYo
    public final void DMq(M8Q m8q) {
        DMr(m8q);
    }

    @Override // p000X.InterfaceC50559OYo
    public final M8Q DMr(M8Q m8q) {
        try {
            C49886O2n c49886O2n = this.A00;
            M8F m8f = c49886O2n.A05;
            NDC ndc = m8f.A0A;
            ndc.A01.add(m8q);
            m8q.A0B.set(ndc.A00);
            C1c2 c1c2 = m8q.A00;
            InterfaceC880048b interfaceC880048b = (InterfaceC880048b) m8f.A0G.get(c1c2);
            C1ZW.A03(interfaceC880048b, "Appropriate Api was not requested.");
            if (interfaceC880048b.isConnected() || !c49886O2n.A0A.containsKey(c1c2)) {
                m8q.A0C(interfaceC880048b);
                return m8q;
            }
            m8q.Cyy(new Status(17, null));
            return m8q;
        } catch (DeadObjectException unused) {
            C49886O2n c49886O2n2 = this.A00;
            C18N.A1C(c49886O2n2.A06, new M8X(this, this), 1);
            return m8q;
        }
    }

    @Override // p000X.InterfaceC50559OYo
    public final void DMv() {
    }

    @Override // p000X.InterfaceC50559OYo
    public final void DMx() {
    }

    @Override // p000X.InterfaceC50559OYo
    public final void DN1(Bundle bundle) {
    }

    @Override // p000X.InterfaceC50559OYo
    public final void DN2(ConnectionResult connectionResult, C33511cA c33511cA, boolean z) {
    }

    @Override // p000X.InterfaceC50559OYo
    public final void DN3(int i) {
        C49886O2n c49886O2n = this.A00;
        c49886O2n.A00(null);
        c49886O2n.A07.DMu(i);
    }

    @Override // p000X.InterfaceC50559OYo
    public final void DN4() {
        this.A00.A00(null);
    }
}
