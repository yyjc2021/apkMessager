package p000X;

import java.util.List;

/* renamed from: X.Hau, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36645Hau extends C4DG {
    public final C118825ig A00;
    public final C46818MRi A01;
    public final AbstractC36593Ha4 A02;
    public final List A03;
    public final C29X A04;
    public final InterfaceC89304El A05;
    public final Object A06;

    public C36645Hau(C29X c29x, InterfaceC89304El interfaceC89304El, C118825ig c118825ig, C46818MRi c46818MRi, AbstractC36593Ha4 abstractC36593Ha4, Object obj, List list) {
        C18P.A1I(c118825ig, interfaceC89304El);
        C24750yX.A0G(c29x, 8);
        this.A00 = c118825ig;
        this.A05 = interfaceC89304El;
        this.A06 = obj;
        this.A02 = abstractC36593Ha4;
        this.A03 = list;
        this.A01 = c46818MRi;
        this.A04 = c29x;
    }

    @Override // p000X.C4DG
    public C2G1 A0A(C49352Fl c49352Fl) {
        C24750yX.A0G(c49352Fl, 0);
        C49402Fq c49402FqA0o = AbstractC22358AkJ.A0o(c49352Fl, AbstractC36716Hc4.A00, C36646Hav.A00(this, c49352Fl, 2));
        return new C2G1(this.A04, new C36647Haw(this.A05, this.A00, this.A06), c49402FqA0o);
    }
}
