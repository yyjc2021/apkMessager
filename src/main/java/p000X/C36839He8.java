package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.WeakReference;

/* renamed from: X.He8, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36839He8 {
    public WeakReference A00 = null;
    public boolean A01 = false;
    public final Runnable A02 = new RunnableC36840He9(this);
    public final C118825ig A03;
    public final HTZ A04;

    @NeverInline
    public C36839He8(C118825ig c118825ig, HTZ htz) {
        this.A03 = c118825ig;
        this.A04 = htz;
    }

    @NeverInline
    public void A00() {
        HTZ htz = this.A04;
        InterfaceC44543KyP interfaceC44543KyPAnO = htz.AnO(40);
        if (!this.A01 || interfaceC44543KyPAnO == null) {
            return;
        }
        C36443HSz c36443HSz = new C36443HSz();
        C118825ig c118825ig = this.A03;
        c36443HSz.A02(c118825ig);
        AbstractC36766Hcw.A03(htz, c118825ig, c36443HSz, interfaceC44543KyPAnO);
    }
}
