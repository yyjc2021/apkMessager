package p000X;

import android.graphics.Bitmap;

/* loaded from: classes10.dex */
public final class R20 implements InterfaceC22296AjJ {
    public final /* synthetic */ QHA A00;
    public final /* synthetic */ C174668Dk A01;

    public R20(QHA qha, C174668Dk c174668Dk) {
        this.A01 = c174668Dk;
        this.A00 = qha;
    }

    @Override // p000X.InterfaceC22157Agl
    public void BtW(AbstractC52316PkX abstractC52316PkX) {
        QHA qha = this.A00;
        C54352R1z c54352R1z = qha.A00;
        boolean z = qha.A01;
        c54352R1z.A06.A00(abstractC52316PkX, C0RG.A00);
        c54352R1z.A0K = false;
        c54352R1z.A02.post(new RVF(null, c54352R1z, abstractC52316PkX, 1, z));
    }

    @Override // p000X.InterfaceC22157Agl
    public void Bta() {
    }

    @Override // p000X.InterfaceC22296AjJ
    public void Btf(String str, Bitmap bitmap) {
        QHA qha = this.A00;
        C54352R1z c54352R1z = qha.A00;
        C52765Pt0 c52765Pt0 = c54352R1z.A05;
        boolean z = qha.A01;
        if (z && c52765Pt0.A01) {
            C54352R1z.A00(bitmap, c54352R1z, null, 0, true, true);
            return;
        }
        c54352R1z.A06.A01(C0RG.A00);
        c54352R1z.A0K = false;
        c54352R1z.A02.post(new RVF(bitmap, c54352R1z, null, 0, z));
    }

    @Override // p000X.InterfaceC22157Agl
    public void Btj() {
    }
}
