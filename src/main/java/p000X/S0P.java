package p000X;

import android.content.Context;
import android.os.Handler;

/* loaded from: classes11.dex */
public final class S0P implements InterfaceC56087Rvc {
    public long A00;
    public Runnable A01;
    public final Handler A02;

    public S0P(Handler handler) {
        this.A02 = handler;
    }

    @Override // p000X.InterfaceC56087Rvc
    public void AAl() {
        UAC uac = TKd.A00;
        if (uac != C58885TeP.A00) {
            boolean z = AbstractC17240jy.A00;
            if ((z ? TKd.A02[7] : TKd.A03[7]) != null && !TKd.A01.getAndSet(true)) {
                U6R u6r = z ? TKd.A02[7] : TKd.A03[7];
                if (u6r != null) {
                    u6r.toString();
                    uac.badTimeToDoGc(u6r);
                }
            }
        }
        Handler handler = this.A02;
        Runnable runnable = this.A01;
        if (runnable == null) {
            C24750yX.A0O("smartGcTimeoutRunnable");
            throw C0RU.createAndThrow();
        }
        handler.postDelayed(runnable, this.A00);
    }

    @Override // p000X.InterfaceC56087Rvc
    public void AHb(Context context, int i) {
        TKd.A00.setUpHook(context, null);
        C71163Pb[] c71163PbArr = TKd.A02;
        C71163Pb c71163Pb = c71163PbArr[7];
        if (c71163Pb == null) {
            c71163Pb = new C71163Pb();
            c71163PbArr[7] = c71163Pb;
        }
        c71163Pb.A00 = true;
        c71163Pb.A01 = true;
        c71163Pb.A02 = true;
        this.A01 = new RunnableC59582Tsp();
        this.A00 = i;
    }

    @Override // p000X.InterfaceC56087Rvc
    public void notAsBadTimeToDoGc() {
        Handler handler = this.A02;
        Runnable runnable = this.A01;
        if (runnable == null) {
            C24750yX.A0O("smartGcTimeoutRunnable");
            throw C0RU.createAndThrow();
        }
        handler.removeCallbacks(runnable);
        TKd.A00(7);
    }
}
