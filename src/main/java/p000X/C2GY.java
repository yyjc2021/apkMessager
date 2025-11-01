package p000X;

/* renamed from: X.2GY */
/* loaded from: classes2.dex */
public final class C2GY extends C29G {
    public C41681s6 A00;
    public C27O A01;
    public int[] A02;
    public boolean[] A03;
    public final C29G A04;
    public final C45111yW A05;

    public C2GY(C41681s6 c41681s6, C29G c29g, C45111yW c45111yW) {
        this.A04 = c29g;
        this.A00 = c41681s6;
        this.A05 = c45111yW == null ? null : AbstractC45101yV.A00(c45111yW);
    }

    @Override // p000X.C29G
    public /* bridge */ /* synthetic */ C2H3 A07(C2H2 c2h2) {
        C41681s6 c41681s6A06 = A06();
        C24750yX.A0G(c41681s6A06, 1);
        return new C2HD(c41681s6A06, this, c2h2);
    }

    public C2GY() {
        this(null, null, null);
    }
}
