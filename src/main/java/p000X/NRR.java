package p000X;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.GoogleApiAvailability;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NRR implements Handler.Callback {
    public Handler A00;
    public InterfaceC90314Ji A01;
    public Object A02;
    public ArrayList A03;
    public ArrayList A04;
    public ArrayList A05;
    public AtomicInteger A06;
    public boolean A07;
    public volatile boolean A08;

    public static M8F A00(Context context, Looper looper, GoogleApiAvailability googleApiAvailability) {
        ReentrantLock reentrantLock = new ReentrantLock();
        M8F m8f = new M8F();
        m8f.A09 = null;
        m8f.A0I = new LinkedList();
        m8f.A01 = 120000L;
        m8f.A0J = new HashSet();
        m8f.A06 = new C47863MpY();
        m8f.A0E = null;
        C49891O2s c49891O2s = new C49891O2s(m8f);
        m8f.A0C = c49891O2s;
        m8f.A02 = context;
        m8f.A0K = reentrantLock;
        NRR nrr = new NRR();
        nrr.A04 = new ArrayList();
        nrr.A03 = new ArrayList();
        nrr.A05 = new ArrayList();
        nrr.A08 = false;
        nrr.A06 = new AtomicInteger(0);
        nrr.A07 = false;
        nrr.A02 = new Object();
        nrr.A01 = c49891O2s;
        nrr.A00 = new HandlerC33701cV(looper, nrr);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        m8f.A0D = nrr;
        m8f.A03 = looper;
        m8f.A07 = new MBX(looper, m8f);
        m8f.A04 = googleApiAvailability;
        return m8f;
    }

    public final void A01(C4H9 c4h9) {
        C1ZW.A02(c4h9);
        synchronized (this.A02) {
            ArrayList arrayList = this.A04;
            if (arrayList.contains(c4h9)) {
                AbstractC44811L6q.A1P("registerConnectionCallbacks(): listener ", String.valueOf(c4h9), " is already registered", "GmsClientEvents");
            } else {
                arrayList.add(c4h9);
            }
        }
        if (this.A01.isConnected()) {
            C18N.A1C(this.A00, c4h9, 1);
        }
    }

    public final void A02(InterfaceC881648u interfaceC881648u) {
        C1ZW.A02(interfaceC881648u);
        synchronized (this.A02) {
            ArrayList arrayList = this.A05;
            if (arrayList.contains(interfaceC881648u)) {
                AbstractC44811L6q.A1P("registerConnectionFailedListener(): listener ", String.valueOf(interfaceC881648u), " is already registered", "GmsClientEvents");
            } else {
                arrayList.add(interfaceC881648u);
            }
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i != 1) {
            Log.wtf("GmsClientEvents", AbstractC10760Rg.A0V("Don't know how to handle message: ", i), new Exception());
            return false;
        }
        C44r c44r = (C44r) message.obj;
        synchronized (this.A02) {
            if (this.A08 && this.A01.isConnected() && this.A04.contains(c44r)) {
                c44r.BxP(null);
            }
        }
        return true;
    }
}
