package p000X;

import android.content.Context;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Hf8, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36898Hf8 implements InterfaceC44504Kxm {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C118825ig A01;
    public final /* synthetic */ HTZ A02;
    public final /* synthetic */ HTZ A03;

    @NeverInline
    public C36898Hf8(Context context, C118825ig c118825ig, HTZ htz, HTZ htz2) {
        this.A03 = htz;
        this.A00 = context;
        this.A02 = htz2;
        this.A01 = c118825ig;
    }

    @Override // p000X.InterfaceC44504Kxm
    public void CV8() {
        HTZ htz = this.A03;
        InterfaceC44543KyP interfaceC44543KyPAnO = htz.AnO(42);
        if (interfaceC44543KyPAnO != null) {
            HTZ htz2 = this.A02;
            C36443HSz c36443HSzA0k = AbstractC22355AkG.A0k(htz2);
            C118825ig c118825ig = this.A01;
            c36443HSzA0k.A03(c118825ig);
            AbstractC36766Hcw.A03(htz2, c118825ig, c36443HSzA0k, interfaceC44543KyPAnO);
            return;
        }
        InterfaceC44543KyP interfaceC44543KyPA0B = htz.A0B();
        if (interfaceC44543KyPA0B != null) {
            AbstractC36766Hcw.A01(this.A02, this.A01, C36443HSz.A00(new C36443HSz()), interfaceC44543KyPA0B);
        }
    }

    @Override // p000X.InterfaceC44504Kxm
    public void CV9(int i) {
        InterfaceC44543KyP interfaceC44543KyPA0C = this.A03.A0C();
        if (interfaceC44543KyPA0C != null) {
            int iA01 = (int) AbstractC41124JcZ.A01(this.A00, i);
            HTZ htz = this.A02;
            C36443HSz c36443HSzA0k = AbstractC22355AkG.A0k(htz);
            C118825ig c118825ig = this.A01;
            c36443HSzA0k.A03(c118825ig);
            c36443HSzA0k.A04(Integer.valueOf(iA01), 2);
            AbstractC36766Hcw.A03(htz, c118825ig, c36443HSzA0k, interfaceC44543KyPA0C);
        }
    }

    @Override // p000X.InterfaceC44504Kxm
    public void CVA(int i) {
        HTZ htz = this.A03;
        InterfaceC44543KyP interfaceC44543KyPAnO = htz.AnO(43);
        if (interfaceC44543KyPAnO == null) {
            InterfaceC44543KyP interfaceC44543KyPA0A = htz.A0A();
            if (interfaceC44543KyPA0A != null) {
                AbstractC36766Hcw.A01(this.A02, this.A01, C36443HSz.A00(new C36443HSz()), interfaceC44543KyPA0A);
                return;
            }
            return;
        }
        int iA01 = (int) AbstractC41124JcZ.A01(this.A00, i);
        HTZ htz2 = this.A02;
        C36443HSz c36443HSzA0k = AbstractC22355AkG.A0k(htz2);
        C118825ig c118825ig = this.A01;
        c36443HSzA0k.A03(c118825ig);
        c36443HSzA0k.A04(Integer.valueOf(iA01), 2);
        AbstractC36766Hcw.A03(htz2, c118825ig, c36443HSzA0k, interfaceC44543KyPAnO);
    }
}
