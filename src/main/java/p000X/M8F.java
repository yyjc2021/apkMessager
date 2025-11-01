package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.facebook.proxygen.LigerSamplePolicy;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Lock;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class M8F extends L7H implements InterfaceC50544OXu {
    public int A00;
    public long A01;
    public Context A02;
    public Looper A03;
    public GoogleApiAvailability A04;
    public L7I A05;
    public C47863MpY A06;
    public MBX A07;
    public C65852yY A08;
    public InterfaceC50560OYp A09;
    public NDC A0A;
    public C34951f2 A0B;
    public InterfaceC90314Ji A0C;
    public NRR A0D;
    public Integer A0E;
    public ArrayList A0F;
    public Map A0G;
    public Map A0H;
    public Queue A0I;
    public Set A0J;
    public Lock A0K;
    public volatile boolean A0L;

    public static final void A00(M8F m8f) {
        m8f.A0D.A08 = true;
        InterfaceC50560OYp interfaceC50560OYp = m8f.A09;
        C1ZW.A02(interfaceC50560OYp);
        interfaceC50560OYp.DN5();
    }

    public static /* bridge */ /* synthetic */ void A01(M8F m8f) {
        Lock lock = m8f.A0K;
        lock.lock();
        try {
            if (m8f.A0L) {
                A00(m8f);
            }
        } finally {
            lock.unlock();
        }
    }

    public final boolean A0E() {
        boolean z = false;
        if (this.A0L) {
            this.A0L = false;
            MBX mbx = this.A07;
            mbx.removeMessages(2);
            z = true;
            mbx.removeMessages(1);
            C65852yY c65852yY = this.A08;
            if (c65852yY != null) {
                c65852yY.A00();
                this.A08 = null;
            }
        }
        return z;
    }

    @Override // p000X.InterfaceC50544OXu
    public final void DMo(ConnectionResult connectionResult) {
        if (!GooglePlayServicesUtil.A04(this.A02, connectionResult.A01)) {
            A0E();
        }
        if (this.A0L) {
            return;
        }
        NRR nrr = this.A0D;
        Handler handler = nrr.A00;
        if (Looper.myLooper() != handler.getLooper()) {
            throw AnonymousClass001.A0P("onConnectionFailure must only be called on the Handler thread");
        }
        handler.removeMessages(1);
        synchronized (nrr.A02) {
            ArrayList arrayList = nrr.A05;
            ArrayList arrayListA0v = AnonymousClass001.A0v(arrayList);
            AtomicInteger atomicInteger = nrr.A06;
            int i = atomicInteger.get();
            Iterator it = arrayListA0v.iterator();
            while (it.hasNext()) {
                InterfaceC881648u interfaceC881648u = (InterfaceC881648u) it.next();
                if (!nrr.A08 || atomicInteger.get() != i) {
                    break;
                } else if (arrayList.contains(interfaceC881648u)) {
                    interfaceC881648u.Bxa(connectionResult);
                }
            }
        }
        nrr.A08 = false;
        nrr.A06.incrementAndGet();
    }

    @Override // p000X.InterfaceC50544OXu
    public final void DMs(Bundle bundle) {
        while (true) {
            Queue queue = this.A0I;
            if (queue.isEmpty()) {
                break;
            } else {
                A06((M8Q) queue.remove());
            }
        }
        NRR nrr = this.A0D;
        Handler handler = nrr.A00;
        if (Looper.myLooper() != handler.getLooper()) {
            throw AnonymousClass001.A0P("onConnectionSuccess must only be called on the Handler thread");
        }
        synchronized (nrr.A02) {
            if (!(!nrr.A07)) {
                throw new IllegalStateException();
            }
            handler.removeMessages(1);
            nrr.A07 = true;
            ArrayList arrayList = nrr.A03;
            if (!arrayList.isEmpty()) {
                throw new IllegalStateException();
            }
            ArrayList arrayListA0v = AnonymousClass001.A0v(nrr.A04);
            AtomicInteger atomicInteger = nrr.A06;
            int i = atomicInteger.get();
            Iterator it = arrayListA0v.iterator();
            while (it.hasNext()) {
                C4H9 c4h9 = (C4H9) it.next();
                if (!nrr.A08 || !nrr.A01.isConnected() || atomicInteger.get() != i) {
                    break;
                } else if (!arrayList.contains(c4h9)) {
                    c4h9.BxP(bundle);
                }
            }
            arrayList.clear();
            nrr.A07 = false;
        }
    }

    @Override // p000X.InterfaceC50544OXu
    public final void DMu(int i) {
        if (i == 1) {
            if (!this.A0L) {
                this.A0L = true;
                if (this.A08 == null) {
                    try {
                        GoogleApiAvailability googleApiAvailability = this.A04;
                        Context applicationContext = this.A02.getApplicationContext();
                        C46487M8b c46487M8b = new C46487M8b();
                        c46487M8b.A00 = AbstractC93734aB.A1C(this);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A08 = googleApiAvailability.A07(applicationContext, c46487M8b);
                    } catch (SecurityException unused) {
                    }
                }
                MBX mbx = this.A07;
                mbx.sendMessageDelayed(mbx.obtainMessage(1), this.A01);
                mbx.sendMessageDelayed(mbx.obtainMessage(2), LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
            }
            i = 1;
        }
        for (BasePendingResult basePendingResult : (BasePendingResult[]) this.A0A.A01.toArray(new BasePendingResult[0])) {
            basePendingResult.A0A(NDC.A02);
        }
        NRR nrr = this.A0D;
        Handler handler = nrr.A00;
        if (Looper.myLooper() != handler.getLooper()) {
            throw AnonymousClass001.A0P("onUnintentionalDisconnection must only be called on the Handler thread");
        }
        handler.removeMessages(1);
        synchronized (nrr.A02) {
            nrr.A07 = true;
            ArrayList arrayList = nrr.A04;
            ArrayList arrayListA0v = AnonymousClass001.A0v(arrayList);
            AtomicInteger atomicInteger = nrr.A06;
            int i2 = atomicInteger.get();
            Iterator it = arrayListA0v.iterator();
            while (it.hasNext()) {
                C4H9 c4h9 = (C4H9) it.next();
                if (!nrr.A08 || atomicInteger.get() != i2) {
                    break;
                } else if (arrayList.contains(c4h9)) {
                    c4h9.Bxf(i);
                }
            }
            nrr.A03.clear();
            nrr.A07 = false;
        }
        nrr.A08 = false;
        nrr.A06.incrementAndGet();
        if (i == 2) {
            A00(this);
        }
    }
}
