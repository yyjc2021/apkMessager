package p000X;

/* renamed from: X.KEd, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42609KEd implements InterfaceC44311KuW {
    public final /* synthetic */ C118825ig A00;

    public C42609KEd(C118825ig c118825ig) {
        this.A00 = c118825ig;
    }

    @Override // p000X.InterfaceC44311KuW
    public void DL9(L02 l02) {
        C41676Jlb c41676Jlb = AbstractC42032JuC.A03(this.A00).A01;
        C42033JuD.A08(((C42731KJe) l02).A02);
        String strA03 = L02.A03(l02);
        if (strA03 != null) {
            c41676Jlb.A02.remove(strA03);
        }
        int iAeo = l02.Aeo();
        if (iAeo > 0) {
            c41676Jlb.A01.remove(iAeo);
        }
    }
}
