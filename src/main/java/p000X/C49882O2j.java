package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.IAccountAccessor;
import com.google.android.gms.internal.base.zaa;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Future;
import java.util.concurrent.locks.Lock;
import redex.C$StoreFenceHelper;

/* renamed from: X.O2j */
/* loaded from: classes9.dex */
public final class C49882O2j implements InterfaceC50559OYo {
    public int A00;
    public Context A01;
    public Bundle A02;
    public L7F A03;
    public L7I A04;
    public C49886O2n A05;
    public C34951f2 A06;
    public IAccountAccessor A07;
    public InterfaceC50850OfM A08;
    public ArrayList A09;
    public Map A0A;
    public Set A0B;
    public Lock A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public int A0I;
    public int A0J;
    public ConnectionResult A0K;

    private final void A00() {
        C49886O2n c49886O2n = this.A05;
        Lock lock = c49886O2n.A0D;
        lock.lock();
        try {
            c49886O2n.A05.A0E();
            C49880O2h c49880O2h = new C49880O2h();
            c49880O2h.A00 = c49886O2n;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c49886O2n.A0E = c49880O2h;
            c49886O2n.A0E.DMv();
            c49886O2n.A0C.signalAll();
            lock.unlock();
            AbstractC47528Mjq.A00.execute(new O9H(this));
            InterfaceC50850OfM interfaceC50850OfM = this.A08;
            if (interfaceC50850OfM != null) {
                if (this.A0G) {
                    IAccountAccessor iAccountAccessor = this.A07;
                    C1ZW.A02(iAccountAccessor);
                    boolean z = this.A0H;
                    C46502M8u c46502M8u = (C46502M8u) interfaceC50850OfM;
                    try {
                        zaa zaaVar = (zaa) c46502M8u.A04();
                        Integer num = c46502M8u.A02;
                        C1ZW.A02(num);
                        int iIntValue = num.intValue();
                        int iA03 = C0DX.A03(-1016209369);
                        Parcel parcelA00 = zaaVar.A00();
                        parcelA00.writeStrongBinder(iAccountAccessor == null ? null : iAccountAccessor.asBinder());
                        parcelA00.writeInt(iIntValue);
                        parcelA00.writeInt(z ? 1 : 0);
                        zaaVar.A02(parcelA00, 9);
                        C0DX.A09(-1790750157, iA03);
                    } catch (RemoteException unused) {
                        Log.w("SignInClientImpl", "Remote service probably died when saveDefaultAccount is called");
                    }
                }
                A05(false);
            }
            Iterator itA0v = C18O.A0v(c49886O2n.A0A);
            while (itA0v.hasNext()) {
                Object obj = c49886O2n.A09.get(itA0v.next());
                C1ZW.A02(obj);
                ((InterfaceC880048b) obj).disconnect();
            }
            Bundle bundle = this.A02;
            if (bundle.isEmpty()) {
                bundle = null;
            }
            c49886O2n.A07.DMs(bundle);
        } catch (Throwable th) {
            lock.unlock();
            throw th;
        }
    }

    public static final void A01(ConnectionResult connectionResult, C33511cA c33511cA, C49882O2j c49882O2j, boolean z) {
        if ((!z || connectionResult.A01() || c49882O2j.A03.A06(null, null, connectionResult.A01) != null) && c49882O2j.A0K == null) {
            c49882O2j.A0K = connectionResult;
            c49882O2j.A0I = Integer.MAX_VALUE;
        }
        C49886O2n c49886O2n = c49882O2j.A05;
        c49886O2n.A0A.put(c33511cA.A01, connectionResult);
    }

    public static final void A02(ConnectionResult connectionResult, C49882O2j c49882O2j) {
        ArrayList arrayList = c49882O2j.A09;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((Future) arrayList.get(i)).cancel(true);
        }
        arrayList.clear();
        c49882O2j.A05(!connectionResult.A01());
        C49886O2n c49886O2n = c49882O2j.A05;
        c49886O2n.A00(connectionResult);
        c49886O2n.A07.DMo(connectionResult);
    }

    public static final void A03(C49882O2j c49882O2j) {
        c49882O2j.A0E = false;
        C49886O2n c49886O2n = c49882O2j.A05;
        c49886O2n.A05.A0J = Collections.emptySet();
        for (Object obj : c49882O2j.A0B) {
            Map map = c49886O2n.A0A;
            if (!map.containsKey(obj)) {
                map.put(obj, new ConnectionResult(17, null));
            }
        }
    }

    public static final void A04(C49882O2j c49882O2j) {
        if (c49882O2j.A0J == 0) {
            if (!c49882O2j.A0E || c49882O2j.A0F) {
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                c49882O2j.A00 = 1;
                C49886O2n c49886O2n = c49882O2j.A05;
                Map map = c49886O2n.A09;
                c49882O2j.A0J = map.size();
                Iterator itA0v = C18O.A0v(map);
                while (itA0v.hasNext()) {
                    Object next = itA0v.next();
                    if (!c49886O2n.A0A.containsKey(next)) {
                        arrayListA0t.add(map.get(next));
                    } else if (A06(c49882O2j)) {
                        c49882O2j.A00();
                    }
                }
                if (arrayListA0t.isEmpty()) {
                    return;
                }
                c49882O2j.A09.add(AbstractC47528Mjq.A00.submit(new M8W(c49882O2j, arrayListA0t)));
            }
        }
    }

    private final void A05(boolean z) {
        InterfaceC50850OfM interfaceC50850OfM = this.A08;
        if (interfaceC50850OfM != null) {
            if (interfaceC50850OfM.isConnected() && z) {
                C46502M8u c46502M8u = (C46502M8u) interfaceC50850OfM;
                try {
                    zaa zaaVar = (zaa) c46502M8u.A04();
                    Integer num = c46502M8u.A02;
                    C1ZW.A02(num);
                    int iIntValue = num.intValue();
                    int iA03 = C0DX.A03(-886822658);
                    Parcel parcelA00 = zaaVar.A00();
                    parcelA00.writeInt(iIntValue);
                    zaaVar.A02(parcelA00, 7);
                    C0DX.A09(1596129880, iA03);
                } catch (RemoteException unused) {
                    Log.w("SignInClientImpl", "Remote service probably died when clearAccountFromSessionStore is called");
                }
            }
            interfaceC50850OfM.disconnect();
            C1ZW.A02(this.A06);
            this.A07 = null;
        }
    }

    public static final boolean A06(C49882O2j c49882O2j) {
        ConnectionResult connectionResult;
        int i = c49882O2j.A0J - 1;
        c49882O2j.A0J = i;
        if (i <= 0) {
            if (i < 0) {
                M8F m8f = c49882O2j.A05.A05;
                StringWriter stringWriter = new StringWriter();
                m8f.A0C("", null, new PrintWriter(stringWriter), null);
                Log.w("GACConnecting", stringWriter.toString());
                Log.wtf("GACConnecting", "GoogleApiClient received too many callbacks for the given step. Clients may be in an unexpected state; GoogleApiClient will now disconnect.", new Exception());
                connectionResult = new ConnectionResult(8, null);
            } else {
                connectionResult = c49882O2j.A0K;
                if (connectionResult == null) {
                    return true;
                }
                c49882O2j.A05.A00 = c49882O2j.A0I;
            }
            A02(connectionResult, c49882O2j);
        }
        return false;
    }

    public static final boolean A07(C49882O2j c49882O2j, int i) {
        if (c49882O2j.A00 == i) {
            return true;
        }
        M8F m8f = c49882O2j.A05.A05;
        StringWriter stringWriter = new StringWriter();
        m8f.A0C("", null, new PrintWriter(stringWriter), null);
        Log.w("GACConnecting", stringWriter.toString());
        Log.w("GACConnecting", "Unexpected callback in ".concat(c49882O2j.toString()));
        Log.w("GACConnecting", AbstractC10760Rg.A0V("mRemainingConnections=", c49882O2j.A0J));
        Log.e("GACConnecting", AbstractC10760Rg.A0x("GoogleApiClient connecting is in step ", c49882O2j.A00 != 0 ? "STEP_GETTING_REMOTE_SERVICE" : "STEP_SERVICE_BINDINGS_AND_SIGN_IN", " but received callback for step ", i != 0 ? "STEP_GETTING_REMOTE_SERVICE" : "STEP_SERVICE_BINDINGS_AND_SIGN_IN"), new Exception());
        A02(new ConnectionResult(8, null), c49882O2j);
        return false;
    }

    @Override // p000X.InterfaceC50559OYo
    public final void DMq(M8Q m8q) {
        this.A05.A05.A0I.add(m8q);
    }

    @Override // p000X.InterfaceC50559OYo
    public final M8Q DMr(M8Q m8q) {
        throw AnonymousClass001.A0P("GoogleApiClient is not connected yet.");
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.48b, X.OfM] */
    @Override // p000X.InterfaceC50559OYo
    public final void DMv() {
        C49886O2n c49886O2n = this.A05;
        c49886O2n.A0A.clear();
        this.A0E = false;
        this.A0K = null;
        this.A00 = 0;
        this.A0D = true;
        this.A0F = false;
        this.A0G = false;
        HashMap mapA0w = AnonymousClass001.A0w();
        Map map = this.A0A;
        Iterator itA0v = C18O.A0v(map);
        while (itA0v.hasNext()) {
            C33511cA c33511cA = (C33511cA) itA0v.next();
            C1c2 c1c2 = c33511cA.A01;
            Object obj = c49886O2n.A09.get(c1c2);
            C1ZW.A02(obj);
            InterfaceC880048b interfaceC880048b = (InterfaceC880048b) obj;
            boolean zA1U = AnonymousClass001.A1U(map.get(c33511cA));
            if (interfaceC880048b.Crm()) {
                this.A0E = true;
                if (zA1U) {
                    this.A0B.add(c1c2);
                } else {
                    this.A0D = false;
                }
            }
            C49888O2p c49888O2p = new C49888O2p();
            c49888O2p.A01 = AbstractC93734aB.A1C(this);
            c49888O2p.A00 = c33511cA;
            c49888O2p.A02 = zA1U;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            mapA0w.put(interfaceC880048b, c49888O2p);
        }
        if (this.A0E) {
            C34951f2 c34951f2 = this.A06;
            C1ZW.A02(c34951f2);
            L7I l7i = this.A04;
            C1ZW.A02(l7i);
            M8F m8f = c49886O2n.A05;
            c34951f2.A00 = Integer.valueOf(System.identityHashCode(m8f));
            O2D o2d = new O2D(this);
            this.A08 = l7i.A01(this.A01, m8f.A03, o2d, o2d, c34951f2, c34951f2.A01);
        }
        this.A0J = c49886O2n.A09.size();
        this.A09.add(AbstractC47528Mjq.A00.submit(new M8V(this, mapA0w)));
    }

    @Override // p000X.InterfaceC50559OYo
    public final void DMx() {
    }

    @Override // p000X.InterfaceC50559OYo
    public final void DN1(Bundle bundle) {
        if (A07(this, 1)) {
            if (bundle != null) {
                this.A02.putAll(bundle);
            }
            if (A06(this)) {
                A00();
            }
        }
    }

    @Override // p000X.InterfaceC50559OYo
    public final void DN2(ConnectionResult connectionResult, C33511cA c33511cA, boolean z) {
        if (A07(this, 1)) {
            A01(connectionResult, c33511cA, this, z);
            if (A06(this)) {
                A00();
            }
        }
    }

    @Override // p000X.InterfaceC50559OYo
    public final void DN3(int i) {
        A02(new ConnectionResult(8, null), this);
    }

    @Override // p000X.InterfaceC50559OYo
    public final void DN4() {
        ArrayList arrayList = this.A09;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((Future) arrayList.get(i)).cancel(true);
        }
        arrayList.clear();
        A05(true);
        this.A05.A00(null);
    }
}
