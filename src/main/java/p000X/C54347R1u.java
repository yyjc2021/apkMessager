package p000X;

import android.graphics.Bitmap;

/* renamed from: X.R1u, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54347R1u implements InterfaceC22157Agl, InterfaceC22296AjJ {

    /* renamed from: $t */
    public final int f3159$t;
    public final Object A00;

    public C54347R1u(Object obj, int i) {
        this.f3159$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC22157Agl
    public void BtW(AbstractC52316PkX abstractC52316PkX) {
        if (this.f3159$t == 0) {
            C24750yX.A0G(abstractC52316PkX, 0);
            QNB qnb = (QNB) this.A00;
            qnb.A00.BtY(abstractC52316PkX.getCause());
        }
    }

    @Override // p000X.InterfaceC22157Agl
    public void Bta() {
    }

    @Override // p000X.InterfaceC22296AjJ
    public void Btf(String str, Bitmap bitmap) {
        int i = this.f3159$t;
        C24750yX.A0G(bitmap, 0);
        if (i == 0) {
            ((QNB) this.A00).A00.Btd(bitmap);
            return;
        }
        C53432QHb c53432QHb = (C53432QHb) this.A00;
        C42349K4c c42349K4c = c53432QHb.A01;
        InterfaceC44619Kzd interfaceC44619Kzd = c53432QHb.A00;
        if (interfaceC44619Kzd != null) {
            interfaceC44619Kzd.DA7(bitmap, C42349K4c.A02(c42349K4c));
        }
    }

    @Override // p000X.InterfaceC22157Agl
    public void Btj() {
    }
}
