package p000X;

import android.opengl.Matrix;
import android.os.SystemClock;

/* loaded from: classes10.dex */
public class R3A implements InterfaceC22256Aic {
    public long A00;
    public EnumC52169Pdz A01;
    public QPw A02;
    public C9Y1 A03;
    public C2D2 A04;
    public final int A05;
    public final int A06;
    public final InterfaceC55637Rm0 A07;
    public final C190648yL A08 = new C190648yL();

    public R3A(InterfaceC55637Rm0 interfaceC55637Rm0, C2D2 c2d2) {
        AnonymousClass066.A01(c2d2, "Non-null bitmap required to create BitmapInput.");
        C2D2 c2d2A07 = c2d2.A07();
        this.A04 = c2d2A07;
        this.A06 = AbstractC22353AkE.A0D(c2d2A07).getWidth();
        this.A05 = AbstractC22353AkE.A0D(this.A04).getHeight();
        this.A01 = EnumC52169Pdz.A03;
        this.A03 = C9Y1.ENABLE;
        this.A07 = interfaceC55637Rm0 == null ? C51050OjC.A00 : interfaceC55637Rm0;
    }

    @Override // p000X.InterfaceC22256Aic
    public InterfaceC55637Rm0 Aey() {
        return this.A07;
    }

    @Override // p000X.InterfaceC22256Aic
    public int Af8() {
        return 0;
    }

    @Override // p000X.InterfaceC22256Aic
    public C8DF Apq() {
        C190648yL c190648yL = this.A08;
        c190648yL.A05(this, this.A02);
        return c190648yL;
    }

    @Override // p000X.InterfaceC22256Aic
    public int AtG() {
        return this.A05;
    }

    @Override // p000X.InterfaceC22256Aic
    public int AtR() {
        return this.A06;
    }

    @Override // p000X.InterfaceC22256Aic
    public String Ax5() {
        return "BitmapInput";
    }

    @Override // p000X.InterfaceC22256Aic
    public long B6v() {
        return this.A00;
    }

    @Override // p000X.InterfaceC22256Aic
    public int B73() {
        return this.A05;
    }

    @Override // p000X.InterfaceC22256Aic
    public int B7D() {
        return this.A06;
    }

    @Override // p000X.InterfaceC22256Aic
    public EnumC52169Pdz BAg() {
        return this.A01;
    }

    @Override // p000X.InterfaceC22256Aic
    public int BBH(int i) {
        return 0;
    }

    @Override // p000X.InterfaceC22256Aic
    public void BKs(float[] fArr) {
        if (fArr != null) {
            Matrix.setIdentityM(fArr, 0);
            AbstractC53948Qjf.A02(fArr);
        }
    }

    @Override // p000X.InterfaceC22256Aic
    public final boolean BRr() {
        return false;
    }

    @Override // p000X.InterfaceC22256Aic
    public void BTK(InterfaceC22161Agp interfaceC22161Agp) {
        interfaceC22161Agp.CzO(this.A03, this);
        C53901QiH c53901QiH = new C53901QiH();
        c53901QiH.A05 = AbstractC22353AkE.A0D(this.A04);
        c53901QiH.A06 = false;
        this.A02 = new QPw(c53901QiH);
        this.A00 = SystemClock.elapsedRealtimeNanos();
        interfaceC22161Agp.Blv(this);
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
        release();
        this.A04.close();
    }

    @Override // p000X.InterfaceC22256Aic
    public void release() {
        QPw qPw = this.A02;
        if (qPw != null) {
            qPw.A01();
            this.A02 = null;
        }
    }
}
