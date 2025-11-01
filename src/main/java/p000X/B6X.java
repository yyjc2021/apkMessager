package p000X;

import android.graphics.drawable.Drawable;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes6.dex */
public final class B6X extends AbstractC36459HTy {
    public final /* synthetic */ C27380Ctw A00;
    public final /* synthetic */ E93 A01;
    public final /* synthetic */ Map.Entry A02;
    public final /* synthetic */ AtomicBoolean A03;
    public final /* synthetic */ AtomicInteger A04;

    public B6X(C27380Ctw c27380Ctw, E93 e93, Map.Entry entry, AtomicBoolean atomicBoolean, AtomicInteger atomicInteger) {
        this.A00 = c27380Ctw;
        this.A02 = entry;
        this.A01 = e93;
        this.A04 = atomicInteger;
        this.A03 = atomicBoolean;
    }

    @Override // p000X.AbstractC36459HTy, p000X.InterfaceC60151UAv
    public void C5g(Drawable drawable, C4LF c4lf, int i, long j) {
        InterfaceC164437mA b6u;
        C27380Ctw c27380Ctw = this.A00;
        C6F9 c6f9 = drawable instanceof C6F9 ? (C6F9) drawable : null;
        CLE cle = (CLE) this.A02.getKey();
        C24750yX.A0G(cle, 1);
        if (!c27380Ctw.A0A.get()) {
            synchronized (c27380Ctw.A08) {
                CSM csm = (CSM) c27380Ctw.A09.get(cle);
                if (csm != null) {
                    csm.A01 = c6f9;
                }
            }
            if (c6f9 != null) {
                b6u = new B6U(c27380Ctw.A05, cle);
                c6f9.A0D = b6u;
            }
        } else if (c6f9 != null) {
            b6u = new B6T();
            c6f9.A0D = b6u;
        }
        E93 e93 = this.A01;
        if (e93 == null || this.A04.decrementAndGet() > 2 || !this.A03.compareAndSet(false, true)) {
            return;
        }
        e93.Bqi();
    }
}
