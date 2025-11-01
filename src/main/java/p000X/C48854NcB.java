package p000X;

/* renamed from: X.NcB, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48854NcB implements C0NP {
    public final /* synthetic */ OYX A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ C03G A02;

    public C48854NcB(OYX oyx, String str, C03G c03g) {
        this.A01 = str;
        this.A00 = oyx;
        this.A02 = c03g;
    }

    @Override // p000X.C0NP
    public /* bridge */ /* synthetic */ void Bnz(Object obj) {
        MZU mzu = (MZU) obj;
        C24750yX.A0G(mzu, 0);
        this.A00.C2y(mzu, this.A01);
        AbstractC10740Re abstractC10740Re = (AbstractC10740Re) this.A02.element;
        if (abstractC10740Re != null) {
            abstractC10740Re.A00();
        }
    }
}
