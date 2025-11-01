package p000X;

import java.util.Iterator;

/* renamed from: X.R2t, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54369R2t implements InterfaceC55632Rlu {
    public final /* synthetic */ C51666OxJ A00;

    public C54369R2t(C51666OxJ c51666OxJ) {
        this.A00 = c51666OxJ;
    }

    @Override // p000X.InterfaceC55632Rlu
    public final void CIk(int i, int i2) {
        C51666OxJ c51666OxJ = this.A00;
        if (c51666OxJ.A00 != i) {
            c51666OxJ.A00 = i;
            Iterator itA11 = AnonymousClass001.A11(c51666OxJ.A04);
            while (itA11.hasNext()) {
                ((C53777Qau) C18N.A0o(itA11)).A07 = c51666OxJ.A00;
            }
        }
    }
}
