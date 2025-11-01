package p000X;

import com.facebook.smartcapture.camera.sizesetter.FixedSizes;
import com.facebook.smartcapture.camera.sizesetter.Size;
import java.util.List;

/* renamed from: X.R7w, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54489R7w implements InterfaceC55913RsF {
    public FixedSizes A00;

    @Override // p000X.InterfaceC55913RsF
    public C53467QIr AfA(PfD pfD, PfD pfD2, List list, List list2, List list3, int i, int i2, int i3) {
        FixedSizes fixedSizes = this.A00;
        Size size = fixedSizes.A01;
        C53992Qki c53992Qki = new C53992Qki(size.A01, size.A00);
        Size size2 = fixedSizes.A00;
        return new C53467QIr(c53992Qki, new C53992Qki(size2.A01, size2.A00), null);
    }

    @Override // p000X.InterfaceC55913RsF
    public C53467QIr B5Q(List list, List list2, int i, int i2, int i3) {
        FixedSizes fixedSizes = this.A00;
        Size size = fixedSizes.A01;
        C53992Qki c53992Qki = new C53992Qki(size.A01, size.A00);
        Size size2 = fixedSizes.A00;
        return new C53467QIr(c53992Qki, new C53992Qki(size2.A01, size2.A00), null);
    }

    @Override // p000X.InterfaceC55913RsF
    public C53467QIr B76(List list, int i, int i2, int i3) {
        throw AnonymousClass001.A0q("Only photo mode is used");
    }

    @Override // p000X.InterfaceC55913RsF
    public C53467QIr BNM(List list, List list2, int i, int i2, int i3) {
        throw AnonymousClass001.A0q("Only photo mode is used");
    }
}
