package p000X;

import java.util.concurrent.Callable;

/* loaded from: classes10.dex */
public final class RY1 implements Callable {
    public final /* synthetic */ PfR A00;
    public final /* synthetic */ C54094Qom A01;
    public final /* synthetic */ InterfaceC56028RuZ A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ boolean A04;

    public RY1(PfR pfR, C54094Qom c54094Qom, InterfaceC56028RuZ interfaceC56028RuZ, String str, boolean z) {
        this.A04 = z;
        this.A02 = interfaceC56028RuZ;
        this.A01 = c54094Qom;
        this.A00 = pfR;
        this.A03 = str;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        InterfaceC56028RuZ interfaceC56028RuZ;
        long j = 0;
        if (this.A04) {
            interfaceC56028RuZ = this.A02;
        } else {
            C54094Qom c54094Qom = this.A01;
            long j2 = C54094Qom.A0r;
            C54044Qmv c54044Qmv = c54094Qom.A0I.A0C;
            if (c54044Qmv == null) {
                throw AnonymousClass001.A0O();
            }
            int iA05 = c54044Qmv.A05(this.A00, this.A03);
            interfaceC56028RuZ = this.A02;
            interfaceC56028RuZ.AHT(iA05);
            interfaceC56028RuZ.start();
            j = -1;
        }
        interfaceC56028RuZ.DLR(j);
        return interfaceC56028RuZ;
    }
}
