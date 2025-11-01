package p000X;

import android.graphics.Path;

/* renamed from: X.IFg, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38295IFg extends C0JW implements InterfaceC44325Kuk {
    public IFp A00;
    public IFx A01;

    @Override // p000X.InterfaceC44325Kuk
    public void A9H(Path path, C41722JmS c41722JmS) {
        C24750yX.A0I(path, c41722JmS);
        IFp iFp = this.A00;
        IFx iFx = this.A01;
        Path pathA00 = c41722JmS.A00(iFp, iFx);
        c41722JmS.A01(iFx, new C29976E3r(pathA00, 16));
        path.addPath(pathA00);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C38295IFg) {
                C38295IFg c38295IFg = (C38295IFg) obj;
                if (!C24750yX.areEqual(this.A00, c38295IFg.A00) || !C24750yX.areEqual(this.A01, c38295IFg.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, C18N.A06(this.A00));
    }
}
