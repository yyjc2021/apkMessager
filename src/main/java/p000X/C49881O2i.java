package p000X;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import redex.C$StoreFenceHelper;

/* renamed from: X.O2i, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49881O2i implements InterfaceC50559OYo {
    public C49886O2n A00;

    @Override // p000X.InterfaceC50559OYo
    public final void DMq(M8Q m8q) {
        this.A00.A05.A0I.add(m8q);
    }

    @Override // p000X.InterfaceC50559OYo
    public final M8Q DMr(M8Q m8q) {
        throw AnonymousClass001.A0P("GoogleApiClient is not connected yet.");
    }

    @Override // p000X.InterfaceC50559OYo
    public final void DMv() {
        C49886O2n c49886O2n = this.A00;
        Iterator itA0u = C18O.A0u(c49886O2n.A09);
        while (itA0u.hasNext()) {
            ((InterfaceC880048b) itA0u.next()).disconnect();
        }
        c49886O2n.A05.A0J = Collections.emptySet();
    }

    @Override // p000X.InterfaceC50559OYo
    public final void DMx() {
        C49886O2n c49886O2n = this.A00;
        Lock lock = c49886O2n.A0D;
        lock.lock();
        try {
            C34951f2 c34951f2 = c49886O2n.A08;
            Map map = c49886O2n.A0B;
            L7F l7f = c49886O2n.A03;
            L7I l7i = c49886O2n.A04;
            Context context = c49886O2n.A02;
            C49882O2j c49882O2j = new C49882O2j();
            c49882O2j.A00 = 0;
            c49882O2j.A02 = C18N.A0G();
            c49882O2j.A0B = AnonymousClass001.A0x();
            c49882O2j.A09 = AnonymousClass001.A0t();
            c49882O2j.A05 = c49886O2n;
            c49882O2j.A06 = c34951f2;
            c49882O2j.A0A = map;
            c49882O2j.A03 = l7f;
            c49882O2j.A04 = l7i;
            c49882O2j.A0C = lock;
            c49882O2j.A01 = context;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c49886O2n.A0E = c49882O2j;
            c49886O2n.A0E.DMv();
            c49886O2n.A0C.signalAll();
        } finally {
            lock.unlock();
        }
    }

    @Override // p000X.InterfaceC50559OYo
    public final void DN1(Bundle bundle) {
    }

    @Override // p000X.InterfaceC50559OYo
    public final void DN2(ConnectionResult connectionResult, C33511cA c33511cA, boolean z) {
    }

    @Override // p000X.InterfaceC50559OYo
    public final void DN3(int i) {
    }

    @Override // p000X.InterfaceC50559OYo
    public final void DN4() {
    }
}
