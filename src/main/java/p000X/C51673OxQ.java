package p000X;

import android.content.Context;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.OxQ */
/* loaded from: classes10.dex */
public final class C51673OxQ extends R5S implements InterfaceC56151Rwq, InterfaceC56160Rwz {
    public Context A00;
    public TextureView.SurfaceTextureListener A01;
    public C8F9 A02;
    public volatile int A03;
    public volatile int A04;
    public volatile TextureView A05;
    public volatile C52364Pm2 A06;
    public volatile C53777Qau A07;
    public volatile FrameLayout A08;

    @Override // p000X.InterfaceC56151Rwq
    /* renamed from: A00 */
    public synchronized TextureView B7A() {
        if (this.A05 == null) {
            C51380Os5 c51380Os5 = new C51380Os5(this.A00);
            QEL qel = new QEL(c51380Os5);
            C52364Pm2 c52364Pm2 = new C52364Pm2();
            c52364Pm2.A00 = qel;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c51380Os5.A00 = c52364Pm2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A06 = c52364Pm2;
            c51380Os5.setSurfaceTextureListener(this.A01);
            this.A05 = c51380Os5;
            Iterator it = this.A02.A00.iterator();
            while (it.hasNext()) {
                ((InterfaceC55933Rsk) it.next()).CMH(this.A05);
            }
        }
        return this.A05;
    }

    @Override // p000X.InterfaceC56151Rwq
    public void A7M(InterfaceC55933Rsk interfaceC55933Rsk) {
        if (this.A02.A01(interfaceC55933Rsk)) {
            if (this.A05 != null) {
                interfaceC55933Rsk.CMH(this.A05);
            }
            C53777Qau c53777Qau = this.A07;
            if (c53777Qau != null) {
                interfaceC55933Rsk.CMB(c53777Qau);
                int i = this.A04;
                int i2 = this.A03;
                if (i <= 0 || i2 <= 0) {
                    return;
                }
                interfaceC55933Rsk.CMD(c53777Qau, i, i2);
            }
        }
    }

    @Override // p000X.InterfaceC56151Rwq
    public View AgC() {
        if (this.A08 == null) {
            FrameLayout frameLayout = new FrameLayout(this.A00);
            frameLayout.addView(B7A(), new FrameLayout.LayoutParams(-1, -1, 17));
            this.A08 = frameLayout;
        }
        return this.A08;
    }

    @Override // p000X.InterfaceC56151Rwq
    public synchronized void B6w(R2P r2p) {
        IllegalStateException illegalStateExceptionA0h;
        TextureView textureView = this.A05;
        if (textureView == null) {
            illegalStateExceptionA0h = AnonymousClass001.A0P("Preview view is null");
        } else {
            try {
                R2P.A00(textureView, r2p, textureView.getWidth(), textureView.getHeight());
            } catch (Throwable th) {
                illegalStateExceptionA0h = AbstractC50863Ofy.A0h("Failed to acquire bitmap", th);
            }
        }
        r2p.BtV(illegalStateExceptionA0h);
    }

    @Override // p000X.InterfaceC56151Rwq
    public boolean BRk() {
        return this.A05 != null;
    }

    @Override // p000X.InterfaceC56151Rwq
    public void CpQ(InterfaceC55933Rsk interfaceC55933Rsk) {
        this.A02.A02(interfaceC55933Rsk);
    }

    @Override // p000X.InterfaceC56151Rwq
    public void D3T(View view) {
        throw AnonymousClass001.A0q("setPreviewView() is not supported");
    }
}
