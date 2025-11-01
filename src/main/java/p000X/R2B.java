package p000X;

import android.os.Handler;

/* loaded from: classes10.dex */
public final class R2B implements InterfaceC22086AfT {
    public final /* synthetic */ InterfaceC22086AfT A00;
    public final /* synthetic */ R72 A01;
    public final /* synthetic */ boolean A02;

    public R2B(InterfaceC22086AfT interfaceC22086AfT, R72 r72, boolean z) {
        this.A01 = r72;
        this.A00 = interfaceC22086AfT;
        this.A02 = z;
    }

    @Override // p000X.InterfaceC22086AfT
    public void onError(Throwable th) throws InterruptedException {
        R72 r72 = this.A01;
        InterfaceC22086AfT interfaceC22086AfT = this.A00;
        Handler handler = r72.A0C;
        r72.A08 = C0RG.A0u;
        QSe.A01(handler, interfaceC22086AfT, th);
        R72.A01(r72);
    }

    @Override // p000X.InterfaceC22086AfT
    public void onSuccess() {
        R72 r72 = this.A01;
        InterfaceC22086AfT interfaceC22086AfT = this.A00;
        Handler handler = r72.A0C;
        boolean z = this.A02;
        r72.A08 = C0RG.A01;
        QSe.A00(handler, interfaceC22086AfT);
        if (z) {
            R72.A02(r72);
        }
    }
}
