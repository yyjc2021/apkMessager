package p000X;

import java.io.File;
import java.util.concurrent.Callable;

/* loaded from: classes10.dex */
public final class RY5 implements Callable {
    public final /* synthetic */ double A00 = 1.0d;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ long A03;
    public final /* synthetic */ N0D A04;
    public final /* synthetic */ C52542PpB A05;
    public final /* synthetic */ QLB A06;
    public final /* synthetic */ QOR A07;
    public final /* synthetic */ InterfaceC56013RuJ A08;
    public final /* synthetic */ File A09;
    public final /* synthetic */ boolean A0A;

    public RY5(N0D n0d, C52542PpB c52542PpB, QLB qlb, QOR qor, InterfaceC56013RuJ interfaceC56013RuJ, File file, int i, int i2, long j, boolean z) {
        this.A02 = i;
        this.A08 = interfaceC56013RuJ;
        this.A01 = i2;
        this.A06 = qlb;
        this.A09 = file;
        this.A04 = n0d;
        this.A07 = qor;
        this.A05 = c52542PpB;
        this.A0A = z;
        this.A03 = j;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00fc A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x000c A[SYNTHETIC] */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object call() {
        boolean z;
        AbstractC13400bm.A00(this.A02 - 1, -1313852231);
        while (!Thread.currentThread().isInterrupted()) {
            InterfaceC56013RuJ interfaceC56013RuJ = this.A08;
            C54538R9z c54538R9zANn = interfaceC56013RuJ.ANn(this.A01);
            if (c54538R9zANn != null) {
                QLB qlb = this.A06;
                N0D n0d = this.A04;
                QOR qor = this.A07;
                C52542PpB c52542PpB = this.A05;
                boolean z2 = this.A0A;
                long j = this.A03;
                double d = this.A00;
                C28051Cd c28051Cd = QLB.A0I;
                if (C18O.A1S(c54538R9zANn.A02)) {
                    if ((c54538R9zANn.AcZ().flags & 4) != 0) {
                        z = true;
                        interfaceC56013RuJ.Cmv(c54538R9zANn);
                        if (!z) {
                            return null;
                        }
                    } else {
                        if (!qlb.A0E && z2) {
                            qlb.A0B.D6N(interfaceC56013RuJ.B3l());
                            if (c52542PpB != null) {
                                qlb.A0B.CwS(c52542PpB.A01);
                            }
                            qlb.A0B.D2I(interfaceC56013RuJ.B3s());
                            qlb.A0B.start();
                            qlb.A0E = true;
                        }
                        if (c54538R9zANn.AcZ().presentationTimeUs <= qor.A01 && !qor.A06) {
                            qor.A06 = true;
                            c54538R9zANn.AcZ();
                        }
                        c54538R9zANn.AcZ();
                        try {
                            qlb.A0B.DMg(c54538R9zANn);
                        } catch (Exception unused) {
                            qor.A04++;
                        }
                        qor.A01 = c54538R9zANn.AcZ().presentationTimeUs;
                        qor.A05++;
                        long jNow = qlb.A05.now();
                        if (n0d != null && jNow - qlb.A0G >= 1000) {
                            qlb.A0G = jNow;
                            double d2 = c54538R9zANn.AcZ().presentationTimeUs / j;
                            double d3 = d2 - qlb.A0F;
                            if (d3 >= 0.0d) {
                                qlb.A0F = d2;
                                n0d.A00(d * d3);
                            }
                        }
                    }
                } else if (c54538R9zANn.A00) {
                    qlb.A0B.D6N(interfaceC56013RuJ.B3l());
                    if (c52542PpB != null) {
                        qlb.A0B.CwS(c52542PpB.A01);
                    }
                    qlb.A0B.D2I(interfaceC56013RuJ.B3s());
                    qlb.A0B.start();
                    qlb.A0E = true;
                }
                z = false;
                interfaceC56013RuJ.Cmv(c54538R9zANn);
                if (!z) {
                }
            }
        }
        return null;
    }
}
