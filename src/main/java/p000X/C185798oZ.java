package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Timer;

/* renamed from: X.8oZ */
/* loaded from: classes5.dex */
public final class C185798oZ implements C4EN, InterfaceC75583dI {
    public C56982gs A00;
    public C8oa A01;
    public Timer A02;
    public boolean A03;
    public final C273418w A04 = C273518x.A00(67307);
    public final C273418w A05 = C273518x.A00(65822);

    @NeverInline
    public C185798oZ() {
    }

    @Override // p000X.C4EN
    public void Btt(C77453ij c77453ij) {
        C8oa c8oa = this.A01;
        if (c8oa != null) {
            c8oa.A00 = c77453ij;
        }
    }

    @Override // p000X.C4EN
    public void Btv(C57032gx c57032gx) {
        C8oa c8oa = this.A01;
        if (c8oa != null) {
            c8oa.A01 = c57032gx;
            c8oa.A0S.addSample(1);
        }
    }

    @Override // p000X.InterfaceC75583dI
    public void Bxg(String str) {
        C24750yX.A0G(str, 0);
        C8oa c8oa = this.A01;
        if (c8oa != null) {
            c8oa.A02 = str;
        }
    }
}
