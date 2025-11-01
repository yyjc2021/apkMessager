package p000X;

import android.os.Handler;

/* loaded from: classes10.dex */
public final class R2A implements InterfaceC22086AfT {

    /* renamed from: $t */
    public final int f3160$t;
    public final Object A00;

    public R2A(Object obj, int i) {
        this.f3160$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC22086AfT
    public void onError(Throwable th) throws InterruptedException {
        InterfaceC22086AfT interfaceC22086AfT;
        C53876Qhn c53876Qhn;
        switch (this.f3160$t) {
            case 2:
                R5X r5x = (R5X) this.A00;
                interfaceC22086AfT = (InterfaceC22086AfT) r5x.A01;
                c53876Qhn = (C53876Qhn) r5x.A00;
                break;
            case 3:
                if (!(th instanceof C9TU)) {
                    R72.A06((R72) this.A00, new C9TU("Failed to stop av recorder", th));
                    return;
                }
                C9TU c9tu = (C9TU) th;
                int i = c9tu.mErrorCode;
                R72 r72 = (R72) this.A00;
                if (i != 21001) {
                    R72.A06(r72, c9tu);
                    return;
                }
                R72.A07(r72, c9tu, "boomerang_failed_video_empty", "low", "stop");
                R72.A01(r72);
                InterfaceC22228Ai6 interfaceC22228Ai6 = r72.A06;
                if (interfaceC22228Ai6 != null) {
                    interfaceC22228Ai6.BtX(c9tu);
                    r72.A06 = null;
                    return;
                }
                return;
            default:
                R5X r5x2 = (R5X) this.A00;
                c53876Qhn = (C53876Qhn) r5x2.A00;
                QNZ qnz = c53876Qhn.A0C;
                if (qnz != null) {
                    qnz.A00();
                }
                interfaceC22086AfT = (InterfaceC22086AfT) r5x2.A01;
                break;
        }
        QSe.A01(c53876Qhn.A01, interfaceC22086AfT, th);
    }

    @Override // p000X.InterfaceC22086AfT
    public void onSuccess() {
        switch (this.f3160$t) {
            case 0:
                R5X r5x = (R5X) this.A00;
                C53876Qhn c53876Qhn = (C53876Qhn) r5x.A00;
                C53876Qhn.A00(c53876Qhn.A01, (InterfaceC22086AfT) r5x.A01, c53876Qhn);
                break;
            case 1:
                R5X r5x2 = (R5X) this.A00;
                C53876Qhn c53876Qhn2 = (C53876Qhn) r5x2.A00;
                InterfaceC22086AfT interfaceC22086AfT = (InterfaceC22086AfT) r5x2.A01;
                Handler handler = c53876Qhn2.A01;
                c53876Qhn2.A0G = C0RG.A0Y;
                QSe.A00(handler, interfaceC22086AfT);
                break;
            case 2:
                R5X r5x3 = (R5X) this.A00;
                C53876Qhn c53876Qhn3 = (C53876Qhn) r5x3.A00;
                C53876Qhn.A01(c53876Qhn3.A01, (InterfaceC22086AfT) r5x3.A01, c53876Qhn3);
                break;
            default:
                R72 r72 = (R72) this.A00;
                R72.A03(r72);
                r72.A04 = null;
                r72.A08 = C0RG.A0u;
                C8E9.A01(r72.A01, true, false);
                r72.A01 = null;
                C8E9.A01(r72.A00, true, false);
                r72.A00 = null;
                InterfaceC22228Ai6 interfaceC22228Ai6 = r72.A06;
                if (interfaceC22228Ai6 != null) {
                    interfaceC22228Ai6.Bta();
                    r72.A06 = null;
                }
                C174378Ce c174378Ce = r72.A02;
                if (c174378Ce != null) {
                    AnonymousClass001.A0w().put("capture_size", c174378Ce.toString());
                }
                R72.A02(r72);
                break;
        }
    }
}
