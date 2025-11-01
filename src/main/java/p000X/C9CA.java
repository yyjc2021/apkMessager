package p000X;

import android.view.Surface;

/* renamed from: X.9CA */
/* loaded from: classes5.dex */
public class C9CA extends AbstractC190668yN implements InterfaceC22299AjM, InterfaceC21931Acq {
    public int A00;
    public int A01;
    public Surface A02;
    public InterfaceC22088AfV A03;
    public final C53909QiR A04;
    public final C8DT A05;

    public C9CA(Surface surface, C8DT c8dt, int i, int i2) {
        if (surface == null) {
            throw AnonymousClass001.A0L("surface cannot be null");
        }
        this.A02 = surface;
        this.A01 = i;
        this.A00 = i2;
        this.A05 = c8dt;
        this.A04 = new C53909QiR();
    }

    @Override // p000X.AbstractC190668yN, p000X.InterfaceC22252AiY
    public boolean ADS(long j, long j2) {
        Surface surface;
        return super.ADS(j, j2) && (surface = this.A02) != null && surface.isValid();
    }

    @Override // p000X.InterfaceC22299AjM
    public Integer ApZ() {
        return C0RG.A00;
    }

    @Override // p000X.InterfaceC22252AiY
    public EnumC52169Pdz AtI() {
        return null;
    }

    @Override // p000X.InterfaceC22252AiY
    public String Ax5() {
        return "SurfaceOutput";
    }

    @Override // p000X.InterfaceC22299AjM
    public int BBr() {
        return 0;
    }

    @Override // p000X.InterfaceC22252AiY
    public C8DT BNO() {
        return this.A05;
    }

    @Override // p000X.InterfaceC22252AiY
    public void BTL(InterfaceC22088AfV interfaceC22088AfV, InterfaceC55638Rm1 interfaceC55638Rm1) {
        this.A03 = interfaceC22088AfV;
        Surface surface = this.A02;
        if (surface != null) {
            interfaceC22088AfV.DEL(surface, this);
        }
    }

    @Override // p000X.AbstractC190668yN, p000X.InterfaceC21931Acq
    public void D3L(long j) {
        C8DT c8dt = this.A05;
        if (c8dt == C8DT.A02 || c8dt == C8DT.A05) {
            j = this.A04.A02(j);
        }
        super.D3L(j);
    }

    @Override // p000X.InterfaceC22252AiY
    public void destroy() {
        release();
    }

    @Override // p000X.AbstractC190668yN, p000X.InterfaceC22252AiY
    public int getHeight() {
        return this.A00;
    }

    @Override // p000X.AbstractC190668yN, p000X.InterfaceC22252AiY
    public int getWidth() {
        return this.A01;
    }
}
