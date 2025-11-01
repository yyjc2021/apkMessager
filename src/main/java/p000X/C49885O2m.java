package p000X;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Status;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.Lock;

/* renamed from: X.O2m, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49885O2m implements InterfaceC50560OYp {
    public int A00;
    public Context A01;
    public Bundle A02;
    public Looper A03;
    public ConnectionResult A04;
    public ConnectionResult A05;
    public InterfaceC880048b A06;
    public M8F A07;
    public C49886O2n A08;
    public C49886O2n A09;
    public Map A0A;
    public Set A0B;
    public Lock A0C;
    public boolean A0D;

    private final void A00() {
        Set set = this.A0B;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((LLu) ((OSK) it.next())).A01.release();
        }
        set.clear();
    }

    private final void A01(ConnectionResult connectionResult) {
        int i = this.A00;
        if (i == 1) {
            A00();
        } else if (i != 2) {
            Log.wtf("CompositeGAC", "Attempted to call failure callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new Exception());
        } else {
            this.A07.DMo(connectionResult);
            A00();
        }
        this.A00 = 0;
    }

    public static /* bridge */ /* synthetic */ void A02(C49885O2m c49885O2m) {
        ConnectionResult connectionResult = c49885O2m.A04;
        if (connectionResult != null) {
            int i = connectionResult.A01;
            ConnectionResult connectionResult2 = c49885O2m.A05;
            if (i != 0) {
                if (connectionResult2 != null) {
                    if (connectionResult2.A01 == 0) {
                        c49885O2m.A09.DN6();
                        connectionResult = c49885O2m.A04;
                        C1ZW.A02(connectionResult);
                    } else {
                        if (c49885O2m.A09.A00 < c49885O2m.A08.A00) {
                            connectionResult = connectionResult2;
                        }
                    }
                    c49885O2m.A01(connectionResult);
                    return;
                }
                return;
            }
            if (connectionResult2 != null) {
                int i2 = connectionResult2.A01;
                if (!AnonymousClass001.A1O(i2) && i2 != 4) {
                    if (c49885O2m.A00 == 1) {
                        c49885O2m.A00();
                        return;
                    } else {
                        c49885O2m.A01(connectionResult2);
                        c49885O2m.A08.DN6();
                        return;
                    }
                }
                int i3 = c49885O2m.A00;
                if (i3 == 1) {
                    c49885O2m.A00();
                } else if (i3 != 2) {
                    Log.wtf("CompositeGAC", "Attempted to call success callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new AssertionError());
                } else {
                    M8F m8f = c49885O2m.A07;
                    C1ZW.A02(m8f);
                    m8f.DMs(c49885O2m.A02);
                    c49885O2m.A00();
                }
                c49885O2m.A00 = 0;
            }
        }
    }

    @Override // p000X.InterfaceC50560OYp
    public final void DMz(M8Q m8q) {
        C49886O2n c49886O2n;
        Object obj = this.A0A.get(m8q.A00);
        C1ZW.A03(obj, "GoogleApiClient is not configured to use the API required for this call.");
        if (obj.equals(this.A09)) {
            ConnectionResult connectionResult = this.A05;
            if (connectionResult != null && connectionResult.A01 == 4) {
                InterfaceC880048b interfaceC880048b = this.A06;
                m8q.Cyy(new Status(interfaceC880048b == null ? null : PendingIntent.getActivity(this.A01, System.identityHashCode(this.A07), interfaceC880048b.BEB(), AbstractC47534Mjx.A00 | 134217728), null, null, 4));
                return;
            }
            c49886O2n = this.A09;
        } else {
            c49886O2n = this.A08;
        }
        c49886O2n.DMz(m8q);
    }

    @Override // p000X.InterfaceC50560OYp
    public final M8Q DN0(M8Q m8q) {
        C49886O2n c49886O2n;
        Object obj = this.A0A.get(m8q.A00);
        C1ZW.A03(obj, "GoogleApiClient is not configured to use the API required for this call.");
        if (obj.equals(this.A09)) {
            ConnectionResult connectionResult = this.A05;
            if (connectionResult != null && connectionResult.A01 == 4) {
                InterfaceC880048b interfaceC880048b = this.A06;
                m8q.Cyy(new Status(interfaceC880048b == null ? null : PendingIntent.getActivity(this.A01, System.identityHashCode(this.A07), interfaceC880048b.BEB(), AbstractC47534Mjx.A00 | 134217728), null, null, 4));
                return m8q;
            }
            c49886O2n = this.A09;
        } else {
            c49886O2n = this.A08;
        }
        return c49886O2n.DN0(m8q);
    }

    @Override // p000X.InterfaceC50560OYp
    public final void DN5() {
        this.A00 = 2;
        this.A0D = false;
        this.A05 = null;
        this.A04 = null;
        this.A08.DN5();
        this.A09.DN5();
    }

    @Override // p000X.InterfaceC50560OYp
    public final void DN6() {
        this.A05 = null;
        this.A04 = null;
        this.A00 = 0;
        this.A08.DN6();
        this.A09.DN6();
        A00();
    }

    @Override // p000X.InterfaceC50560OYp
    public final void DN7(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("authClient").println(":");
        this.A09.DN7(String.valueOf(str).concat("  "), fileDescriptor, printWriter, strArr);
        printWriter.append((CharSequence) str).append("anonClient").println(":");
        this.A08.DN7(String.valueOf(str).concat("  "), fileDescriptor, printWriter, strArr);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003f, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0043, code lost:
    
        throw r0;
     */
    @Override // p000X.InterfaceC50560OYp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void DN8() {
        this.A0C.lock();
        try {
            Lock lock = this.A0C;
            lock.lock();
            boolean zA1P = AnonymousClass001.A1P(this.A00, 2);
            lock.unlock();
            this.A09.DN6();
            this.A05 = new ConnectionResult(4);
            if (zA1P) {
                new HandlerC33701cV(this.A03).post(new O9J(this));
            } else {
                A00();
            }
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0025  */
    @Override // p000X.InterfaceC50560OYp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean DN9() {
        ConnectionResult connectionResult;
        Lock lock = this.A0C;
        lock.lock();
        try {
            boolean z = false;
            if (this.A08.A0E instanceof C49880O2h) {
                if ((this.A09.A0E instanceof C49880O2h) || ((connectionResult = this.A05) != null && connectionResult.A01 == 4)) {
                    z = true;
                } else if (this.A00 == 1) {
                }
            }
            return z;
        } finally {
            lock.unlock();
        }
    }

    @Override // p000X.InterfaceC50560OYp
    public final boolean DNA(OSK osk) {
        Lock lock = this.A0C;
        lock.lock();
        try {
            lock = this.A0C;
            lock.lock();
            boolean zA1P = AnonymousClass001.A1P(this.A00, 2);
            lock.unlock();
            boolean z = false;
            if (zA1P || DN9()) {
                C49886O2n c49886O2n = this.A09;
                if (!(c49886O2n.A0E instanceof C49880O2h)) {
                    this.A0B.add(osk);
                    z = true;
                    if (this.A00 == 0) {
                        this.A00 = 1;
                    }
                    this.A05 = null;
                    c49886O2n.DN5();
                }
            }
            return z;
        } catch (Throwable th) {
            throw th;
        } finally {
            lock.unlock();
        }
    }
}
