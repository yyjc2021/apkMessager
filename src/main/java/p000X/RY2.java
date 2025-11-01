package p000X;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes10.dex */
public final class RY2 implements Callable {
    public final /* synthetic */ long A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ C54094Qom A02;
    public final /* synthetic */ InterfaceC56028RuZ A03;
    public final /* synthetic */ AtomicLong A04;

    public RY2(C54094Qom c54094Qom, InterfaceC56028RuZ interfaceC56028RuZ, AtomicLong atomicLong, long j, long j2) {
        this.A02 = c54094Qom;
        this.A03 = interfaceC56028RuZ;
        this.A01 = j;
        this.A04 = atomicLong;
        this.A00 = j2;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        C54094Qom.A0C(this.A02, this.A03, this.A04, this.A01, this.A00);
        return C0Es.A00;
    }
}
