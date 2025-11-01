package p000X;

import android.graphics.SurfaceTexture;

/* renamed from: X.A9n, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21131A9n implements InterfaceC22195AhT {
    public final /* synthetic */ A6J A00;

    public C21131A9n(A6J a6j) {
        this.A00 = a6j;
    }

    @Override // p000X.InterfaceC22195AhT
    public int BBI() {
        InterfaceC22263Aij interfaceC22263Aij = this.A00.A07;
        if (interfaceC22263Aij != null) {
            return interfaceC22263Aij.B9c();
        }
        throw AnonymousClass001.A0P("Camera not ready.");
    }

    @Override // p000X.InterfaceC22195AhT
    public void CYa(SurfaceTexture surfaceTexture) {
        A6J.A00(surfaceTexture, this.A00, null);
    }

    @Override // p000X.InterfaceC22195AhT
    public void CYi() {
        A6J.A03(this.A00);
    }

    @Override // p000X.InterfaceC22195AhT
    public void onDestroy() {
        A6J.A04(this.A00);
    }
}
