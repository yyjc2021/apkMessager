package p000X;

/* renamed from: X.8zG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC191178zG implements InterfaceC22230Ai8 {
    public final C4D5 A00;
    public final long A01;

    public AbstractC191178zG(C4D5 c4d5) {
        this.A00 = c4d5;
        this.A01 = c4d5.BLJ();
    }

    @Override // p000X.InterfaceC22230Ai8
    public void ADu(String str) {
        this.A00.Bdj(str);
    }

    @Override // p000X.InterfaceC22230Ai8
    public void ATA(String str) {
        this.A00.ATA(str);
    }

    @Override // p000X.InterfaceC22230Ai8
    public long BKY() {
        return this.A01;
    }

    @Override // p000X.InterfaceC22230Ai8
    public void Bia(String str, String str2) {
        C24750yX.A0G(str2, 1);
        this.A00.Bia(str, str2);
    }

    @Override // p000X.InterfaceC22230Ai8
    public void Bin(String str, String str2) {
        C24750yX.A0G(str, 0);
        this.A00.Bin(str, str2);
    }

    @Override // p000X.InterfaceC22230Ai8
    public void Bip(String str, String str2) {
        Bin(AbstractC10760Rg.A0Z(str, "_end"), str2);
    }

    @Override // p000X.InterfaceC22230Ai8
    public void Bir(String str) {
        Bin(AbstractC10760Rg.A0Z(str, "_start"), null);
    }
}
