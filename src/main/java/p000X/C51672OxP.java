package p000X;

import android.content.Context;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import java.util.Iterator;

/* renamed from: X.OxP */
/* loaded from: classes10.dex */
public final class C51672OxP extends R5S implements InterfaceC56151Rwq {
    public final C8F9 A00;
    public final boolean A01;
    public final Context A02;
    public final TextureView.SurfaceTextureListener A03;
    public volatile int A04;
    public volatile int A05;
    public volatile TextureView A06;
    public volatile C53777Qau A07;

    public C51672OxP(InterfaceC56103Rvt interfaceC56103Rvt, boolean z) {
        super(interfaceC56103Rvt);
        Context context = super.A00.getContext();
        C24750yX.A0C(context);
        this.A02 = context;
        this.A00 = AbstractC50863Ofy.A0U();
        this.A01 = z;
        this.A03 = new TextureViewSurfaceTextureListenerC54161QxQ(this, 2);
    }

    @Override // p000X.InterfaceC56151Rwq
    public void A7M(InterfaceC55933Rsk interfaceC55933Rsk) {
        C24750yX.A0G(interfaceC55933Rsk, 0);
        if (this.A00.A01(interfaceC55933Rsk)) {
            if (this.A06 != null) {
                interfaceC55933Rsk.CMH(this.A06);
            }
            C53777Qau c53777Qau = this.A07;
            if (c53777Qau != null) {
                interfaceC55933Rsk.CMB(c53777Qau);
                int i = this.A05;
                int i2 = this.A04;
                if (i <= 0 || i2 <= 0) {
                    return;
                }
                interfaceC55933Rsk.CMD(c53777Qau, i, i2);
            }
        }
    }

    @Override // p000X.InterfaceC56151Rwq
    public View AgC() {
        return B7A();
    }

    @Override // p000X.InterfaceC56151Rwq
    public synchronized void B6w(R2P r2p) {
        IllegalStateException illegalStateExceptionA0h;
        C53777Qau c53777Qau;
        Surface surfaceA00;
        TextureView textureView = this.A06;
        if (textureView == null) {
            illegalStateExceptionA0h = AnonymousClass001.A0P("Preview view is null");
        } else {
            int width = textureView.getWidth();
            int height = textureView.getHeight();
            if (!this.A01 || (c53777Qau = this.A07) == null || (surfaceA00 = c53777Qau.A00()) == null) {
                try {
                    R2P.A00(textureView, r2p, width, height);
                } catch (Throwable th) {
                    illegalStateExceptionA0h = AbstractC50863Ofy.A0h("Failed to acquire bitmap", th);
                }
            } else {
                InterfaceC56103Rvt.A00(super.A00, InterfaceC56157Rww.A00).post(new RVG(textureView.getHandler(), surfaceA00, r2p, width, height));
            }
        }
        r2p.BtV(illegalStateExceptionA0h);
    }

    @Override // p000X.InterfaceC56151Rwq
    public synchronized View B7A() {
        TextureView textureView;
        textureView = this.A06;
        if (textureView == null) {
            textureView = new TextureView(this.A02);
            textureView.setSurfaceTextureListener(this.A03);
            this.A06 = textureView;
            Iterator it = this.A00.A00.iterator();
            while (it.hasNext()) {
                ((InterfaceC55933Rsk) it.next()).CMH(this.A06);
            }
        }
        return textureView;
    }

    @Override // p000X.InterfaceC56151Rwq
    public boolean BRk() {
        return this.A06 != null;
    }

    @Override // p000X.InterfaceC56151Rwq
    public void CpQ(InterfaceC55933Rsk interfaceC55933Rsk) {
        C24750yX.A0G(interfaceC55933Rsk, 0);
        this.A00.A02(interfaceC55933Rsk);
    }

    @Override // p000X.InterfaceC56151Rwq
    public void D3T(View view) {
        throw AnonymousClass001.A0q("setPreviewView() is not supported");
    }
}
