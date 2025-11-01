package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.IInterface;
import android.os.Looper;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.IGmsServiceBroker;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import redex.C$StoreFenceHelper;

/* renamed from: X.O2n */
/* loaded from: classes9.dex */
public final class C49886O2n implements InterfaceC50560OYp, C4IC {
    public int A00;
    public final Context A02;
    public final L7F A03;
    public final L7I A04;
    public final M8F A05;
    public final MBY A06;
    public final InterfaceC50544OXu A07;
    public final C34951f2 A08;
    public final Map A09;
    public final Map A0B;
    public final Condition A0C;
    public final Lock A0D;
    public volatile InterfaceC50559OYo A0E;
    public final Map A0A = AnonymousClass001.A0w();
    public ConnectionResult A01 = null;

    public C49886O2n(Context context, Looper looper, L7F l7f, L7I l7i, M8F m8f, InterfaceC50544OXu interfaceC50544OXu, C34951f2 c34951f2, ArrayList arrayList, Map map, Map map2, Lock lock) {
        this.A02 = context;
        this.A0D = lock;
        this.A03 = l7f;
        this.A09 = map;
        this.A08 = c34951f2;
        this.A0B = map2;
        this.A04 = l7i;
        this.A05 = m8f;
        this.A07 = interfaceC50544OXu;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((O2C) arrayList.get(i)).A01 = this;
        }
        this.A06 = new MBY(looper, this);
        this.A0C = lock.newCondition();
        C49881O2i c49881O2i = new C49881O2i();
        c49881O2i.A00 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0E = c49881O2i;
    }

    public final void A00(ConnectionResult connectionResult) {
        Lock lock = this.A0D;
        lock.lock();
        try {
            this.A01 = connectionResult;
            C49881O2i c49881O2i = new C49881O2i();
            c49881O2i.A00 = this;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A0E = c49881O2i;
            this.A0E.DMv();
            this.A0C.signalAll();
        } finally {
            lock.unlock();
        }
    }

    @Override // p000X.C44r
    public final void BxP(Bundle bundle) {
        Lock lock = this.A0D;
        lock.lock();
        try {
            this.A0E.DN1(bundle);
        } finally {
            lock.unlock();
        }
    }

    @Override // p000X.C44r
    public final void Bxf(int i) {
        Lock lock = this.A0D;
        lock.lock();
        try {
            this.A0E.DN3(i);
        } finally {
            lock.unlock();
        }
    }

    @Override // p000X.C4IC
    public final void DMp(ConnectionResult connectionResult, C33511cA c33511cA, boolean z) {
        Lock lock = this.A0D;
        lock.lock();
        try {
            this.A0E.DN2(connectionResult, c33511cA, z);
        } finally {
            lock.unlock();
        }
    }

    @Override // p000X.InterfaceC50560OYp
    public final void DMz(M8Q m8q) {
        m8q.A08();
        this.A0E.DMq(m8q);
    }

    @Override // p000X.InterfaceC50560OYp
    public final M8Q DN0(M8Q m8q) {
        m8q.A08();
        return this.A0E.DMr(m8q);
    }

    @Override // p000X.InterfaceC50560OYp
    public final void DN5() {
        this.A0E.DMx();
    }

    @Override // p000X.InterfaceC50560OYp
    public final void DN6() {
        this.A0E.DN4();
        this.A0A.clear();
    }

    @Override // p000X.InterfaceC50560OYp
    public final void DN7(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int i;
        IInterface iInterface;
        IGmsServiceBroker iGmsServiceBroker;
        printWriter.append((CharSequence) str).append("mState=").println(this.A0E);
        Iterator itA0v = C18O.A0v(this.A0B);
        while (itA0v.hasNext()) {
            String strValueOf = String.valueOf(str);
            C33511cA c33511cA = (C33511cA) itA0v.next();
            printWriter.append((CharSequence) str).append((CharSequence) c33511cA.A02).println(":");
            Object obj = this.A09.get(c33511cA.A01);
            C1ZW.A02(obj);
            String strConcat = strValueOf.concat("  ");
            C4LL c4ll = (C4LL) ((InterfaceC880048b) obj);
            synchronized (c4ll.A0J) {
                i = c4ll.A02;
                iInterface = c4ll.A06;
            }
            synchronized (c4ll.A0K) {
                iGmsServiceBroker = c4ll.A09;
            }
            printWriter.append((CharSequence) strConcat).append("mConnectState=");
            printWriter.print(i != 1 ? i != 2 ? i != 3 ? i != 4 ? "DISCONNECTING" : "CONNECTED" : "LOCAL_CONNECTING" : "REMOTE_CONNECTING" : "DISCONNECTED");
            printWriter.append(" mService=");
            if (iInterface == null) {
                printWriter.append(StrictModeDI.empty);
            } else {
                printWriter.append((CharSequence) c4ll.A07()).append("@").append((CharSequence) Integer.toHexString(System.identityHashCode(iInterface.asBinder())));
            }
            printWriter.append(" mServiceBroker=");
            if (iGmsServiceBroker == null) {
                printWriter.println(StrictModeDI.empty);
            } else {
                printWriter.append("IGmsServiceBroker@").println(Integer.toHexString(System.identityHashCode(iGmsServiceBroker.asBinder())));
            }
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(C18M.A00(257), Locale.US);
            if (c4ll.A04 > 0) {
                PrintWriter printWriterAppend = printWriter.append((CharSequence) strConcat).append("lastConnectedTime=");
                long j = c4ll.A04;
                String strA12 = AbstractC22357AkI.A12(simpleDateFormat, j);
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append(j);
                printWriterAppend.println(C18P.A0n(" ", strA12, sbA0k));
            }
            if (c4ll.A03 > 0) {
                printWriter.append((CharSequence) strConcat).append("lastSuspendedCause=");
                int i2 = c4ll.A00;
                printWriter.append((CharSequence) (i2 != 1 ? i2 != 2 ? i2 != 3 ? String.valueOf(i2) : "CAUSE_DEAD_OBJECT_EXCEPTION" : "CAUSE_NETWORK_LOST" : "CAUSE_SERVICE_DISCONNECTED"));
                PrintWriter printWriterAppend2 = printWriter.append(" lastSuspendedTime=");
                long j2 = c4ll.A03;
                String strA122 = AbstractC22357AkI.A12(simpleDateFormat, j2);
                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                sbA0k2.append(j2);
                printWriterAppend2.println(C18P.A0n(" ", strA122, sbA0k2));
            }
            if (c4ll.A05 > 0) {
                printWriter.append((CharSequence) strConcat).append("lastFailedStatus=").append((CharSequence) AbstractC69133El.A00(c4ll.A01));
                PrintWriter printWriterAppend3 = printWriter.append(" lastFailedTime=");
                long j3 = c4ll.A05;
                String strA123 = AbstractC22357AkI.A12(simpleDateFormat, j3);
                StringBuilder sbA0k3 = AnonymousClass001.A0k();
                sbA0k3.append(j3);
                printWriterAppend3.println(C18P.A0n(" ", strA123, sbA0k3));
            }
        }
    }

    @Override // p000X.InterfaceC50560OYp
    public final void DN8() {
    }

    @Override // p000X.InterfaceC50560OYp
    public final boolean DN9() {
        return this.A0E instanceof C49880O2h;
    }

    @Override // p000X.InterfaceC50560OYp
    public final boolean DNA(OSK osk) {
        return false;
    }
}
