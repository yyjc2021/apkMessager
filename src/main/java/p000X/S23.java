package p000X;

import android.content.Context;
import android.view.Choreographer;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class S23 implements InterfaceC164137le {
    public static final long A08 = TimeUnit.MINUTES.toNanos(1);
    public double A00;
    public double A01;
    public double A02;
    public long A03;
    public InterfaceC19040nP A04;
    public boolean A05;
    public final double A06;
    public final InterfaceC164147lf A07;

    public S23(Context context, InterfaceC164147lf interfaceC164147lf) {
        this.A07 = interfaceC164147lf;
        S24 s24 = new S24(this);
        Choreographer choreographer = Choreographer.getInstance();
        C24750yX.A0C(choreographer);
        this.A04 = new S25(choreographer, s24);
        C19090nU c19090nU = C19090nU.A01;
        if (c19090nU == null) {
            c19090nU = new C19090nU();
            C19090nU.A01 = c19090nU;
        }
        this.A06 = c19090nU.A00(context);
        this.A02 = 0.0d;
        this.A01 = 0.0d;
        this.A00 = 0.0d;
        this.A03 = 0L;
    }

    @Override // p000X.InterfaceC164137le
    public /* synthetic */ void CS6(int i, int i2) {
    }

    @Override // p000X.InterfaceC164137le
    public void disable() {
        if (this.A05) {
            this.A05 = false;
            InterfaceC19040nP interfaceC19040nP = this.A04;
            if (interfaceC19040nP == null) {
                C24750yX.A0O("frameTimingSource");
                throw C0RU.createAndThrow();
            }
            interfaceC19040nP.disable();
            InterfaceC164147lf interfaceC164147lf = this.A07;
            interfaceC164147lf.CPQ(new HVX("frame_based", null, Math.min(this.A02, 3600.0d), Math.min(this.A01, 1000.0d), Math.min(this.A00, 1000.0d), TimeUnit.NANOSECONDS.toMillis((long) Math.min(this.A03, A08))));
            interfaceC164147lf.C0j();
            this.A02 = 0.0d;
            this.A01 = 0.0d;
            this.A00 = 0.0d;
            this.A03 = 0L;
        }
    }

    @Override // p000X.InterfaceC164137le
    public void enable() {
        if (this.A05) {
            return;
        }
        this.A05 = true;
        InterfaceC19040nP interfaceC19040nP = this.A04;
        if (interfaceC19040nP == null) {
            C24750yX.A0O("frameTimingSource");
            throw C0RU.createAndThrow();
        }
        interfaceC19040nP.enable();
        InterfaceC164147lf interfaceC164147lf = this.A07;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        interfaceC164147lf.C2n();
    }
}
