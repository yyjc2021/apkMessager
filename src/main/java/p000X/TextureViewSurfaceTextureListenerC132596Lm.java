package p000X;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;

/* renamed from: X.6Lm */
/* loaded from: classes4.dex */
public final class TextureViewSurfaceTextureListenerC132596Lm implements TextureView.SurfaceTextureListener, InterfaceC164977n4, SurfaceHolder.Callback, InterfaceC161727ha, InterfaceC161147ge, InterfaceC161157gf, InterfaceC161187gi, InterfaceC161217gl, InterfaceC161247go, InterfaceC161257gp {
    public final /* synthetic */ C132586Ll A00;

    public TextureViewSurfaceTextureListenerC132596Lm(C132586Ll c132586Ll) {
        this.A00 = c132586Ll;
    }

    @Override // p000X.InterfaceC161727ha
    public void Bpy() {
        C132586Ll.A0G(this.A00, -1, 3, false);
    }

    @Override // p000X.InterfaceC164977n4
    public void Bq4(Exception exc) {
        C132586Ll c132586Ll = this.A00;
        C132586Ll c132586Ll2 = C132586Ll.$redex_init_class;
        c132586Ll.A0o.Bq4(exc);
    }

    @Override // p000X.InterfaceC164977n4
    public void Bq7(String str, long j) {
        C132586Ll c132586Ll = this.A00;
        C132586Ll c132586Ll2 = C132586Ll.$redex_init_class;
        c132586Ll.A0o.Bq6();
    }

    @Override // p000X.InterfaceC164977n4
    public void Bq9() {
        C132586Ll c132586Ll = this.A00;
        C132586Ll c132586Ll2 = C132586Ll.$redex_init_class;
        c132586Ll.A0o.Bq8();
    }

    @Override // p000X.InterfaceC164977n4
    public void BqA(C6P2 c6p2) {
        C132586Ll c132586Ll = this.A00;
        C132586Ll c132586Ll2 = C132586Ll.$redex_init_class;
        c132586Ll.A0o.BqA(c6p2);
        c132586Ll.A0A = null;
        c132586Ll.A0F = null;
    }

    @Override // p000X.InterfaceC164977n4
    public void BqB(C6P2 c6p2) {
        C132586Ll c132586Ll = this.A00;
        C132586Ll c132586Ll2 = C132586Ll.$redex_init_class;
        c132586Ll.A0F = c6p2;
        c132586Ll.A0o.BqB(c6p2);
    }

    @Override // p000X.InterfaceC164977n4
    public void BqE(C132756Mc c132756Mc, C53583QPp c53583QPp) {
        C132586Ll c132586Ll = this.A00;
        C132586Ll c132586Ll2 = C132586Ll.$redex_init_class;
        c132586Ll.A0A = c132756Mc;
        c132586Ll.A0o.BqE(c132756Mc, c53583QPp);
    }

    @Override // p000X.InterfaceC164977n4
    public void BqJ() {
        C132586Ll c132586Ll = this.A00;
        C132586Ll c132586Ll2 = C132586Ll.$redex_init_class;
        c132586Ll.A0o.BqI();
    }

    @Override // p000X.InterfaceC164977n4
    public void BqL(Exception exc) {
        C132586Ll c132586Ll = this.A00;
        C132586Ll c132586Ll2 = C132586Ll.$redex_init_class;
        c132586Ll.A0o.BqL(exc);
    }

    @Override // p000X.InterfaceC164977n4
    public /* synthetic */ void BqP() {
    }

    @Override // p000X.InterfaceC164977n4
    public /* synthetic */ void BqR() {
    }

    @Override // p000X.InterfaceC164977n4
    public void BqT() {
        C132586Ll c132586Ll = this.A00;
        C132586Ll c132586Ll2 = C132586Ll.$redex_init_class;
        c132586Ll.A0o.BqS();
    }

    @Override // p000X.InterfaceC164977n4
    public void CUo(boolean z) {
        C132586Ll c132586Ll = this.A00;
        C132586Ll c132586Ll2 = C132586Ll.$redex_init_class;
        if (c132586Ll.A0L != z) {
            c132586Ll.A0L = z;
            C6LQ c6lq = c132586Ll.A0j;
            c6lq.A03(new C54229Qyh(z, 3), 23);
            c6lq.A01();
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        C132586Ll c132586Ll = this.A00;
        C132586Ll c132586Ll2 = C132586Ll.$redex_init_class;
        Surface surface = new Surface(surfaceTexture);
        C132586Ll.A0I(c132586Ll, surface);
        c132586Ll.A08 = surface;
        C132586Ll.A0F(c132586Ll, i, i2);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        C132586Ll c132586Ll = this.A00;
        C132586Ll.A0I(c132586Ll, null);
        C132586Ll.A0F(c132586Ll, 0, 0);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        C132586Ll.A0F(this.A00, i, i2);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        C132586Ll.A0F(this.A00, i2, i3);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        C132586Ll c132586Ll = C132586Ll.$redex_init_class;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        C132586Ll.A0F(this.A00, 0, 0);
    }
}
