package p000X;

import java.util.concurrent.Callable;

/* renamed from: X.Kat */
/* loaded from: classes8.dex */
public final class CallableC43211Kat implements Callable {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C2D2 A01;
    public final /* synthetic */ C41747Jms A02;
    public final /* synthetic */ boolean A03;

    public CallableC43211Kat(C2D2 c2d2, C41747Jms c41747Jms, int i, boolean z) {
        this.A02 = c41747Jms;
        this.A01 = c2d2;
        this.A03 = z;
        this.A00 = i;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        try {
            C41747Jms c41747Jms = this.A02;
            C2D2 c2d2 = this.A01;
            JSW jswA02 = c41747Jms.A02(AbstractC22357AkI.A0C(c2d2), this.A00, this.A03);
            c2d2.close();
            return jswA02;
        } catch (Throwable th) {
            C2D2.A04(this.A01);
            throw th;
        }
    }
}
