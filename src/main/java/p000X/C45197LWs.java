package p000X;

import com.google.common.base.Preconditions;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.LWs */
/* loaded from: classes9.dex */
public final class C45197LWs extends REG {
    public InterfaceC17960lN A00;
    public OWR A01;
    public C48173MvG A02;
    public C99214kJ A03;
    public C48673NGf A04;
    public NNS A05;
    public NPn A06;
    public ScheduledExecutorService A07;
    public ScheduledFuture A08;
    public boolean A09;

    @Override // p000X.REG
    public synchronized void A02() {
        CancellationException cancellationException = new CancellationException();
        NPn.A02(this);
        A04(cancellationException);
    }

    public synchronized void A05(C48173MvG c48173MvG, String str, MJh mJh) {
        Preconditions.checkState(!this.A09, AbstractC50862Ofx.A00(185));
        Preconditions.checkState(!isDone(), AbstractC50862Ofx.A00(184));
        Preconditions.checkNotNull(c48173MvG);
        this.A02 = c48173MvG;
        if (C99214kJ.A00(this.A03, C0RG.A0C, null, null, true) != C0RG.A0N) {
            A04(new MM9(MGF.LOCATION_UNAVAILABLE));
        } else {
            NNS nns = this.A05;
            C48173MvG c48173MvG2 = this.A02;
            C48673NGf c48673NGfA00 = NNS.A00(nns, str, mJh, c48173MvG2.A00, c48173MvG2.A01, false);
            if (c48673NGfA00 != null) {
                this.A04 = c48673NGfA00;
                A03(c48673NGfA00);
            } else {
                this.A09 = true;
                NPn nPn = this.A06;
                nPn.A0F(this.A07);
                this.A08 = this.A07.schedule(new RunnableC50001O7v(this), this.A02.A02, TimeUnit.MILLISECONDS);
                C48173MvG c48173MvG3 = this.A02;
                Integer num = c48173MvG3.A03;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                nPn.A0C(this.A01, new C48202Mvr(null, num, c48173MvG3.A04, Long.valueOf(c48173MvG3.A02), 0.0f, 0.6666667f, 0, 500L, false, false, c48173MvG3.A05, c48173MvG3.A06, false), str, mJh);
            }
        }
    }
}
