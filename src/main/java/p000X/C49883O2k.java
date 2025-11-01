package p000X;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import java.util.concurrent.locks.Lock;

/* renamed from: X.O2k, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49883O2k implements InterfaceC50544OXu {
    public final /* synthetic */ C49885O2m A00;

    public /* synthetic */ C49883O2k(C49885O2m c49885O2m) {
        this.A00 = c49885O2m;
    }

    @Override // p000X.InterfaceC50544OXu
    public final void DMo(ConnectionResult connectionResult) {
        C49885O2m c49885O2m = this.A00;
        Lock lock = c49885O2m.A0C;
        lock.lock();
        try {
            c49885O2m.A04 = connectionResult;
            C49885O2m.A02(c49885O2m);
        } finally {
            lock.unlock();
        }
    }

    @Override // p000X.InterfaceC50544OXu
    public final void DMs(Bundle bundle) {
        C49885O2m c49885O2m = this.A00;
        Lock lock = c49885O2m.A0C;
        lock.lock();
        try {
            Bundle bundle2 = c49885O2m.A02;
            if (bundle2 == null) {
                c49885O2m.A02 = bundle;
            } else if (bundle != null) {
                bundle2.putAll(bundle);
            }
            c49885O2m.A04 = ConnectionResult.A04;
            C49885O2m.A02(c49885O2m);
        } finally {
            lock.unlock();
        }
    }

    @Override // p000X.InterfaceC50544OXu
    public final void DMu(int i) {
        ConnectionResult connectionResult;
        C49885O2m c49885O2m = this.A00;
        Lock lock = c49885O2m.A0C;
        lock.lock();
        try {
            if (c49885O2m.A0D || (connectionResult = c49885O2m.A05) == null || connectionResult.A01 != 0) {
                c49885O2m.A0D = false;
                c49885O2m.A07.DMu(i);
                c49885O2m.A05 = null;
                c49885O2m.A04 = null;
            } else {
                c49885O2m.A0D = true;
                c49885O2m.A09.Bxf(i);
            }
        } finally {
            lock.unlock();
        }
    }
}
