package p000X;

import com.facebook.profilo.ipc.TraceContext;
import java.io.File;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.01k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C055201k implements C01a {
    public final CopyOnWriteArrayList A00 = new CopyOnWriteArrayList();

    @Override // p000X.C01a
    public boolean ADp(TraceContext traceContext, File file) {
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            if (!((C01a) it.next()).ADp(traceContext, file)) {
                return false;
            }
        }
        return true;
    }

    @Override // p000X.C01a
    public void Bx6() {
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            ((C01a) it.next()).Bx6();
        }
    }

    @Override // p000X.C01a
    public void CHC() {
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            ((C01a) it.next()).CHC();
        }
    }

    @Override // p000X.C01a
    public void CN5(TraceContext traceContext) {
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            ((C01a) it.next()).CN5(traceContext);
        }
    }

    @Override // p000X.C01a
    public void CN6(TraceContext traceContext, int i) {
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            ((C01a) it.next()).CN6(traceContext, i);
        }
    }

    @Override // p000X.C01a
    public void Can(int i, int i2, int i3, int i4) {
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            ((C01a) it.next()).Can(i, i2, i3, i4);
        }
    }

    @Override // p000X.C01a
    public void Cao(TraceContext traceContext) {
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            ((C01a) it.next()).Cao(traceContext);
        }
    }

    @Override // p000X.C0NV
    public void Cat(TraceContext traceContext, int i) {
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            ((C0NV) it.next()).Cat(traceContext, i);
        }
    }

    @Override // p000X.C0NV
    public void Cau(TraceContext traceContext) {
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            ((C0NV) it.next()).Cau(traceContext);
        }
    }

    @Override // p000X.C0NV
    public void Cav(TraceContext traceContext, Throwable th) {
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            ((C0NV) it.next()).Cav(traceContext, th);
        }
    }

    @Override // p000X.C0NV
    public void Caw(TraceContext traceContext) {
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            ((C0NV) it.next()).Caw(traceContext);
        }
    }

    @Override // p000X.C0Kt
    public void Ccd(File file, int i) {
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            ((C0Kt) it.next()).Ccd(file, i);
        }
    }

    @Override // p000X.C0Kt
    public void Cck(File file) {
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            ((C0Kt) it.next()).Cck(file);
        }
    }

    @Override // p000X.C01a
    public void onTraceAbort(TraceContext traceContext) {
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            ((C01a) it.next()).onTraceAbort(traceContext);
        }
    }

    @Override // p000X.C01a
    public void onTraceStart(TraceContext traceContext) {
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            ((C01a) it.next()).onTraceStart(traceContext);
        }
    }

    @Override // p000X.C01a
    public void onTraceStop(TraceContext traceContext) {
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            ((C01a) it.next()).onTraceStop(traceContext);
        }
    }
}
