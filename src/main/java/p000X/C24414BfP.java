package p000X;

import android.graphics.drawable.Drawable;

/* renamed from: X.BfP, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24414BfP extends C1H4 {
    public int A00;
    public int A01;
    public Drawable A02;
    public C29X A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29449Dso.A00);
        C1075453g c1075453gA00 = C5EN.A00(c479229a, C29448Dsn.A00);
        C2JI.A00(c479229a, new C22603AoM(c1075453gA00, 25), AbstractC22352AkD.A1a());
        C29Y c29y = C29X.A02;
        C29X c29xA00 = AbstractC165627oS.A0Y(null, C0RG.A00, new C22667ApT(16, c2jgA00, this, c1075453gA00)).A00(this.A03);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C49312Fh c49312FhA0V = AbstractC22353AkE.A0V(c2h4A0V, 0);
        c49312FhA0V.A2S(this.A02);
        c49312FhA0V.A19(this.A00);
        c49312FhA0V.A1J(this.A01);
        c49312FhA0V.A1W((C45441zC) c2jgA00.A00());
        AbstractC165607oQ.A1Q(c2h4A0V, c49312FhA0V);
        return C2H5.A0B(c41681s6, c2h4A0V, c29xA00);
    }
}
