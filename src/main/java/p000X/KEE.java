package p000X;

import java.util.Iterator;

/* loaded from: classes8.dex */
public final class KEE implements InterfaceC36401HRb {
    public final /* synthetic */ C136426aV A00;

    public KEE(C136426aV c136426aV) {
        this.A00 = c136426aV;
    }

    @Override // p000X.InterfaceC36401HRb
    public void CcD() {
        C136426aV c136426aV = this.A00;
        C29T c29t = C136426aV.A0a;
        Iterator it = c136426aV.A0X.iterator();
        while (it.hasNext()) {
            ((InterfaceC44573Kyt) it.next()).CcE();
        }
    }
}
