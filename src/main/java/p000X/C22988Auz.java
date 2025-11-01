package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.common.time.RealtimeSinceBootClock;

/* renamed from: X.Auz */
/* loaded from: classes6.dex */
public final class C22988Auz extends AbstractC36459HTy {

    /* renamed from: $t */
    public final int f1031$t = 1;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public C22988Auz(C118825ig c118825ig, HTZ htz, InterfaceC44543KyP interfaceC44543KyP) {
        this.A02 = htz;
        this.A00 = c118825ig;
        this.A01 = interfaceC44543KyP;
        RealtimeSinceBootClock realtimeSinceBootClock = RealtimeSinceBootClock.A00;
        C24750yX.A0C(realtimeSinceBootClock);
        this.A03 = realtimeSinceBootClock;
    }

    @Override // p000X.AbstractC36459HTy, p000X.InterfaceC60151UAv
    public void C4k(Drawable drawable, Throwable th, long j) {
        if (this.f1031$t == 0) {
            HTZ htz = (HTZ) this.A02;
            C118825ig c118825ig = (C118825ig) this.A00;
            InterfaceC44543KyP interfaceC44543KyP = (InterfaceC44543KyP) this.A01;
            long jNow = ((C0Js) this.A03).now();
            C36443HSz c36443HSzA0k = AbstractC22355AkG.A0k("ImageFailed");
            c36443HSzA0k.A03(Long.valueOf(jNow));
            c36443HSzA0k.A04(c118825ig, 2);
            AbstractC22353AkE.A1S(htz, c118825ig, c36443HSzA0k, interfaceC44543KyP);
        }
    }

    @Override // p000X.AbstractC36459HTy, p000X.InterfaceC60151UAv
    public void C5g(Drawable drawable, C4LF c4lf, int i, long j) {
        C6F9 c6f9;
        if (this.f1031$t == 0) {
            HTZ htz = (HTZ) this.A02;
            C118825ig c118825ig = (C118825ig) this.A00;
            InterfaceC44543KyP interfaceC44543KyP = (InterfaceC44543KyP) this.A01;
            long jNow = ((C0Js) this.A03).now();
            C36443HSz c36443HSzA0k = AbstractC22355AkG.A0k("ImageFinalRendered");
            c36443HSzA0k.A03(Long.valueOf(jNow));
            c36443HSzA0k.A04(c118825ig, 2);
            AbstractC22353AkE.A1S(htz, c118825ig, c36443HSzA0k, interfaceC44543KyP);
            return;
        }
        if (!(drawable instanceof C6F9) || (c6f9 = (C6F9) drawable) == null) {
            return;
        }
        C1075453g c1075453g = (C1075453g) this.A00;
        C6F9 c6f92 = (C6F9) ((BTC) AbstractC22352AkD.A0m(c1075453g)).A02;
        if (c6f92 != null) {
            c6f92.A0D = C6F9.A0F;
        }
        c6f9.A0D = (C22544AnO) this.A01;
        c1075453g.A01(new BTC(c6f9, ((BTC) AbstractC22352AkD.A0m(c1075453g)).A00));
        InterfaceC56121RwM interfaceC56121RwM = c6f9.A02;
        if (interfaceC56121RwM != null) {
            interfaceC56121RwM.CiO();
        }
        C187348rc.A05((C273418w) this.A02, c1075453g, (C9O0) this.A03);
    }

    @Override // p000X.AbstractC36459HTy, p000X.InterfaceC60151UAv
    public void CXS(long j, Object obj) {
        if (this.f1031$t == 0) {
            HTZ htz = (HTZ) this.A02;
            C118825ig c118825ig = (C118825ig) this.A00;
            InterfaceC44543KyP interfaceC44543KyP = (InterfaceC44543KyP) this.A01;
            long jNow = ((C0Js) this.A03).now();
            C36443HSz c36443HSzA0k = AbstractC22355AkG.A0k("ImageRequested");
            c36443HSzA0k.A03(Long.valueOf(jNow));
            c36443HSzA0k.A04(c118825ig, 2);
            AbstractC22353AkE.A1S(htz, c118825ig, c36443HSzA0k, interfaceC44543KyP);
        }
    }

    public C22988Auz(C273418w c273418w, C1075453g c1075453g, B6V b6v, C9O0 c9o0) {
        this.A00 = c1075453g;
        this.A01 = b6v;
        this.A03 = c9o0;
        this.A02 = c273418w;
    }
}
