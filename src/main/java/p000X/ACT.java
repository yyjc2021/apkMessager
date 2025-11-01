package p000X;

/* loaded from: classes5.dex */
public final class ACT implements InterfaceC22166Agu {
    public final InterfaceC22166Agu A00;
    public final /* synthetic */ C5OS A01;
    public final /* synthetic */ boolean A02;

    public ACT(InterfaceC22166Agu interfaceC22166Agu, C5OS c5os, boolean z) {
        this.A01 = c5os;
        this.A02 = z;
        this.A00 = interfaceC22166Agu;
    }

    @Override // p000X.InterfaceC22166Agu
    public void CIc() {
        this.A00.CIc();
    }

    @Override // p000X.InterfaceC22166Agu
    public void CId(String str) {
        this.A00.CId(str);
    }

    @Override // p000X.InterfaceC22166Agu
    public void CIe() {
        this.A00.CIe();
        C5OS c5os = this.A01;
        boolean z = this.A02;
        if (c5os != null) {
            c5os.A02(z ? 1 : 0).D4A(new C187358rd((Object) null, 12));
        }
    }
}
