package p000X;

import android.os.Looper;
import com.google.common.base.Preconditions;
import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.Fgi, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32985Fgi {
    public long A00;
    public long A01;
    public long A02;
    public InterfaceC36361HPm A03;
    public Random A04;
    public AtomicBoolean A05;
    public AtomicBoolean A06;

    public Object A00() {
        Object obj;
        GPX gpxA00 = GPX.A00();
        synchronized (gpxA00) {
            gpxA00.A00.add(this);
        }
        synchronized (this) {
            obj = null;
            long jMin = 0;
            for (int i = 0; i < this.A02; i++) {
                AtomicBoolean atomicBoolean = this.A05;
                if (atomicBoolean.get()) {
                    break;
                }
                if (jMin > 0) {
                    AtomicBoolean atomicBoolean2 = this.A06;
                    atomicBoolean2.set(true);
                    wait((int) ((this.A04.nextFloat() + 0.5d) * jMin));
                    atomicBoolean2.set(false);
                }
                if (atomicBoolean.get()) {
                    break;
                }
                InterfaceC36361HPm interfaceC36361HPm = this.A03;
                C34038G1g c34038G1gASe = interfaceC36361HPm.ASe();
                obj = c34038G1gASe.A00;
                if (!c34038G1gASe.A01) {
                    break;
                }
                jMin = jMin == 0 ? this.A00 : Math.min(jMin * 2, this.A01);
                interfaceC36361HPm.C4N(jMin);
            }
        }
        GPX gpxA002 = GPX.A00();
        synchronized (gpxA002) {
            gpxA002.A00.remove(this);
        }
        return obj;
    }

    public void A01() {
        Preconditions.checkState(AbstractC93744aC.A1X(Looper.getMainLooper().getThread(), Thread.currentThread()));
        synchronized (this) {
            notify();
        }
    }
}
