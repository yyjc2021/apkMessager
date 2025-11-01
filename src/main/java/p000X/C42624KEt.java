package p000X;

import com.meta.metaai.imagine.memu.camera.facebook.impl.C0507xff52074f;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.KEt, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42624KEt implements InterfaceC55952Rt8 {
    public final /* synthetic */ R7G A00;
    public final /* synthetic */ IRF A01;

    public C42624KEt(R7G r7g, IRF irf) {
        this.A01 = irf;
        this.A00 = r7g;
    }

    @Override // p000X.InterfaceC55952Rt8
    public void Bx9(C53689QWx c53689QWx) {
    }

    @Override // p000X.InterfaceC55952Rt8
    public void BxQ(C53689QWx c53689QWx) {
        IRF irf = this.A01;
        irf.A04.invoke(new C39548Iqp(KNK.A00));
        R7G r7g = this.A00;
        if (r7g != null) {
            C4D0 c4d0 = irf.A05;
            C41916Jrg c41916Jrg = irf.A02;
            C43989Kok c43989KokA01 = C43989Kok.A01(irf, 40);
            C24750yX.A0I(c4d0, c41916Jrg);
            AbstractC42681u7.A02(null, C0AQ.A02(AbstractC43031uk.A02(C0RG.A00), new C0507xff52074f(CoroutineExceptionHandler.Key, c43989KokA01)), new C43336Kdd(c41916Jrg, r7g, c43989KokA01, (InterfaceC09350Kg) null, 20), c4d0, 2);
        }
    }

    @Override // p000X.InterfaceC55952Rt8
    public void BxY(Exception exc) {
        this.A01.A04.invoke(new C39548Iqp(KNO.A00));
    }

    @Override // p000X.InterfaceC55952Rt8
    public /* synthetic */ void Bxb(String str, String str2) {
    }

    @Override // p000X.InterfaceC55952Rt8
    public void C0q() {
    }

    @Override // p000X.InterfaceC55952Rt8
    public void C0t(Exception exc) {
    }
}
