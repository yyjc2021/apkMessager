package p000X;

import java.util.UUID;
import redex.C$StoreFenceHelper;

/* renamed from: X.QzI, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54263QzI implements InterfaceC55972RtY {
    public C155117Mh A00;

    public C54263QzI(C155117Mh c155117Mh) {
        this.A00 = c155117Mh;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.InterfaceC55972RtY
    public void A3n(C6N2 c6n2) {
    }

    @Override // p000X.InterfaceC55972RtY
    public InterfaceC55509Rja Ah4() {
        return null;
    }

    @Override // p000X.InterfaceC55972RtY
    public C155117Mh AmY() {
        return this.A00;
    }

    @Override // p000X.InterfaceC55972RtY
    public final UUID BBy() {
        return AbstractC51151Ol2.A03;
    }

    @Override // p000X.InterfaceC55972RtY
    public int BFJ() {
        return 1;
    }

    @Override // p000X.InterfaceC55972RtY
    public boolean ChM() {
        return false;
    }

    @Override // p000X.InterfaceC55972RtY
    public void Cmj(C6N2 c6n2) {
    }

    @Override // p000X.InterfaceC55972RtY
    public boolean Crk(String str) {
        return false;
    }
}
