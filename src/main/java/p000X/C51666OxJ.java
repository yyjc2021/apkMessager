package p000X;

import android.graphics.SurfaceTexture;
import java.util.HashMap;

/* renamed from: X.OxJ */
/* loaded from: classes10.dex */
public final class C51666OxJ extends R5S implements InterfaceC56146Rwl {
    public int A00;
    public InterfaceC55632Rlu A01;
    public InterfaceC55933Rsk A02;
    public C8F9 A03;
    public HashMap A04;

    @Override // p000X.InterfaceC56146Rwl
    public void A7F(SurfaceTexture surfaceTexture) {
        C24750yX.A0G(surfaceTexture, 0);
        HashMap map = this.A04;
        if (map.get(surfaceTexture) == null) {
            C53777Qau c53777Qau = new C53777Qau(surfaceTexture, false);
            c53777Qau.A0D = true;
            c53777Qau.A0A = 2;
            c53777Qau.A08 = 1;
            map.put(surfaceTexture, c53777Qau);
            ((InterfaceC56152Rwr) InterfaceC56103Rvt.A01(super.A00, InterfaceC56152Rwr.A00)).A7B(c53777Qau);
        }
    }

    @Override // p000X.InterfaceC56146Rwl
    public void CpJ(SurfaceTexture surfaceTexture) {
        C24750yX.A0G(surfaceTexture, 0);
        C53777Qau c53777Qau = (C53777Qau) this.A04.remove(surfaceTexture);
        if (c53777Qau != null) {
            ((InterfaceC56152Rwr) InterfaceC56103Rvt.A01(super.A00, InterfaceC56152Rwr.A00)).CpK(c53777Qau);
        }
    }
}
