package p000X;

import android.app.Application;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.le.BluetoothLeScanner;
import android.content.Context;
import android.os.SystemClock;
import android.util.SparseArray;
import com.google.common.base.Preconditions;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.ListIterator;

/* renamed from: X.QOg, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53564QOg {
    public int A00;
    public int A01;
    public BluetoothAdapter A02;
    public BluetoothLeScanner A03;
    public C52435PnG A04;
    public Oqr A05;
    public QWt A06;
    public InterfaceC17960lN A07;
    public C0Js A08;
    public List A09;
    public List A0A;
    public boolean A0B;

    public static synchronized void A00() throws C52305PkK {
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        if (defaultAdapter == null) {
            throw new C52305PkK(EnumC52186Per.BLUETOOTH_NOT_SUPPORTED);
        }
        if (!defaultAdapter.isEnabled()) {
            throw new C52305PkK(EnumC52186Per.USER_DISABLED);
        }
    }

    public synchronized void A01() {
        if (this.A05 != null) {
            try {
                try {
                    this.A0B = false;
                    BluetoothLeScanner bluetoothLeScanner = this.A03;
                    Preconditions.checkNotNull(bluetoothLeScanner);
                    bluetoothLeScanner.flushPendingScanResults(this.A05);
                    BluetoothLeScanner bluetoothLeScanner2 = this.A03;
                    Oqr oqr = this.A05;
                    C24750yX.A0G(oqr, 0);
                    C09060Ih c09060Ih = AbstractC09050Ig.A00;
                    int iHashCode = oqr.hashCode();
                    synchronized (c09060Ih) {
                        try {
                            SparseArray sparseArray = c09060Ih.A00;
                            Boolean bool = (Boolean) sparseArray.get(iHashCode);
                            if (bool != null) {
                                sparseArray.remove(iHashCode);
                                C09070Ii c09070Ii = bool.booleanValue() ? c09060Ih.A02 : c09060Ih.A01;
                                int i = c09070Ii.A01 - 1;
                                c09070Ii.A01 = i;
                                if (i == 0) {
                                    c09070Ii.A02 += SystemClock.uptimeMillis() - c09070Ii.A03;
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    bluetoothLeScanner2.stopScan(oqr);
                    Object objA0S = AnonymousClass001.A0S();
                    try {
                        synchronized (objA0S) {
                            AnonymousClass001.A09().post(new RLV(objA0S));
                            objA0S.wait(200L);
                        }
                    } catch (Exception unused) {
                    }
                    if (C18960nH.A01.BYv(3)) {
                        List list = this.A0A;
                        synchronized (list) {
                            try {
                                this.A08.now();
                                list.size();
                            } finally {
                            }
                        }
                    }
                    QWt qWt = this.A06;
                    if (qWt != null) {
                        synchronized (qWt) {
                            try {
                                List list2 = qWt.A01;
                                ListIterator listIterator = list2.listIterator();
                                while (listIterator.hasNext()) {
                                    if (((WeakReference) listIterator.next()).get() == this) {
                                        listIterator.remove();
                                    }
                                }
                                if (list2.size() == 0) {
                                    Context applicationContext = qWt.A02.getApplicationContext();
                                    C24750yX.A0K(applicationContext, AnonymousClass000.A00(2));
                                    ((Application) applicationContext).unregisterActivityLifecycleCallbacks(qWt.A00);
                                }
                            } finally {
                            }
                        }
                    }
                } catch (Exception e) {
                    C18960nH.A05(C53564QOg.class, "Couldn't stop scanning", e);
                }
                this.A05 = null;
            } catch (Throwable th2) {
                this.A05 = null;
                throw th2;
            }
        }
    }
}
