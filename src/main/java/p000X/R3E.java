package p000X;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public final class R3E implements InterfaceC56119RwK {
    public long A00;
    public long A01;
    public InterfaceC55637Rm0 A02;
    public InterfaceC22161Agp A03;
    public InterfaceC22161Agp A04;
    public R3A A05;
    public C2D2 A06;
    public List A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;

    @Override // p000X.InterfaceC22256Aic
    public InterfaceC55637Rm0 Aey() {
        return this.A02;
    }

    @Override // p000X.InterfaceC22256Aic
    public int Af8() {
        return this.A05.Af8();
    }

    @Override // p000X.InterfaceC22256Aic
    public C8DF Apq() {
        R3A r3a = this.A05;
        C190648yL c190648yL = r3a.A08;
        c190648yL.A05(r3a, r3a.A02);
        return c190648yL;
    }

    @Override // p000X.InterfaceC22256Aic
    public int AtG() {
        return this.A05.A05;
    }

    @Override // p000X.InterfaceC22256Aic
    public int AtR() {
        return this.A05.A06;
    }

    @Override // p000X.InterfaceC22256Aic
    public String Ax5() {
        return "AnimatedPhotoInput";
    }

    @Override // p000X.InterfaceC22256Aic
    public long B6v() {
        return this.A05.A00;
    }

    @Override // p000X.InterfaceC22256Aic
    public int B73() {
        return this.A05.A05;
    }

    @Override // p000X.InterfaceC22256Aic
    public int B7D() {
        return this.A05.A06;
    }

    @Override // p000X.InterfaceC22256Aic
    public EnumC52169Pdz BAg() {
        return this.A05.A01;
    }

    @Override // p000X.InterfaceC22256Aic
    public int BBH(int i) {
        return 0;
    }

    @Override // p000X.InterfaceC22256Aic
    public void BKs(float[] fArr) {
        C24750yX.A0G(fArr, 0);
        this.A05.BKs(fArr);
    }

    @Override // p000X.InterfaceC22256Aic
    public boolean BRr() {
        return false;
    }

    @Override // p000X.InterfaceC22256Aic
    public void BTK(InterfaceC22161Agp interfaceC22161Agp) {
        C24750yX.A0G(interfaceC22161Agp, 0);
        this.A04 = interfaceC22161Agp;
        this.A05.BTK(this.A03);
        InterfaceC22161Agp interfaceC22161Agp2 = this.A04;
        C24750yX.A0F(interfaceC22161Agp2);
        interfaceC22161Agp2.CzO(C9Y1.ENABLE, this);
        InterfaceC22161Agp interfaceC22161Agp3 = this.A04;
        C24750yX.A0F(interfaceC22161Agp3);
        interfaceC22161Agp3.Blv(this);
        Iterator it = this.A07.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    @Override // p000X.InterfaceC22256Aic
    public boolean Cq7() {
        return false;
    }

    @Override // p000X.InterfaceC22256Aic
    public boolean Cq8() {
        return true;
    }

    @Override // p000X.InterfaceC22256Aic
    public void destroy() {
        this.A0A = true;
        this.A06.close();
        this.A05.destroy();
    }

    @Override // p000X.InterfaceC22256Aic
    public void release() {
        this.A05.release();
    }
}
