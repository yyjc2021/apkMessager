package p000X;

import android.graphics.drawable.Drawable;
import redex.C$StoreFenceHelper;

/* renamed from: X.K7f */
/* loaded from: classes8.dex */
public final class C42429K7f implements InterfaceC60151UAv {
    public final /* synthetic */ C2JG A00;
    public final /* synthetic */ C40327J9w A01;
    public final /* synthetic */ IQK A02;

    public C42429K7f(C2JG c2jg, C40327J9w c40327J9w, IQK iqk) {
        this.A02 = iqk;
        this.A01 = c40327J9w;
        this.A00 = c2jg;
    }

    @Override // p000X.InterfaceC60151UAv
    public void C4k(Drawable drawable, Throwable th, long j) {
        KPT kpt;
        InterfaceC44195Ksd interfaceC44195Ksd = this.A02.A03;
        String str = (!(interfaceC44195Ksd instanceof KPT) || (kpt = (KPT) interfaceC44195Ksd) == null) ? null : kpt.A00;
        C40327J9w c40327J9w = this.A01;
        if (c40327J9w.A02) {
            return;
        }
        InterfaceC162197iL interfaceC162197iLA02 = (str == null || str.length() == 0) ? C5LL.A02 : C5LL.A02(str, null);
        C2JG c2jg = this.A00;
        Drawable drawable2 = c40327J9w.A00;
        AbstractC93754aD.A1N(interfaceC162197iLA02, drawable2, 1);
        C40327J9w c40327J9w2 = new C40327J9w();
        c40327J9w2.A01 = interfaceC162197iLA02;
        c40327J9w2.A00 = drawable2;
        c40327J9w2.A02 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2jg.A03(c40327J9w2);
    }

    @Override // p000X.InterfaceC60151UAv
    public void C5g(Drawable drawable, C4LF c4lf, int i, long j) {
    }

    @Override // p000X.InterfaceC60151UAv
    public void C9r(long j, Throwable th) {
    }

    @Override // p000X.InterfaceC60151UAv
    public void C9w(C4LF c4lf, long j) {
    }

    @Override // p000X.InterfaceC60151UAv
    public void CKE(Drawable drawable, long j) {
    }

    @Override // p000X.InterfaceC60151UAv
    public void COj(long j) {
    }

    @Override // p000X.InterfaceC60151UAv
    public void CXS(long j, Object obj) {
    }
}
