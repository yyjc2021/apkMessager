package p000X;

import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.Ayz, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23207Ayz extends AbstractC89334Eq {
    public final C118825ig A00;
    public final HTZ A01;
    public final InterfaceC44543KyP A02;

    public C23207Ayz(C118825ig c118825ig, HTZ htz, InterfaceC44543KyP interfaceC44543KyP) {
        this.A01 = htz;
        this.A00 = c118825ig;
        this.A02 = interfaceC44543KyP;
    }

    @Override // p000X.AbstractC89334Eq
    public void A07(RecyclerView recyclerView, int i, int i2) {
        if (i == 0 && i2 == 0) {
            return;
        }
        HTZ htz = this.A01;
        InterfaceC44543KyP interfaceC44543KyP = this.A02;
        AbstractC36766Hcw.A01(htz, this.A00, AbstractC22355AkG.A0k(htz).A01(), interfaceC44543KyP);
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof C23207Ayz) {
                C23207Ayz c23207Ayz = (C23207Ayz) obj;
                if (c23207Ayz.A02 != this.A02 || c23207Ayz.A01 != this.A01) {
                }
            }
            return false;
        }
        return true;
    }
}
