package p000X;

import android.graphics.ImageFormat;
import com.facebook.smartcapture.docauth.DocAuthManager;

/* loaded from: classes10.dex */
public final class R8D implements InterfaceC55807Rq1 {
    public final /* synthetic */ C51408Osg A00;

    public R8D(C51408Osg c51408Osg) {
        this.A00 = c51408Osg;
    }

    @Override // p000X.InterfaceC55807Rq1
    public void C3o(Exception exc) {
        C24750yX.A0G(exc, 0);
        InterfaceC55807Rq1 interfaceC55807Rq1 = (InterfaceC55807Rq1) this.A00.A05.BMe(C51408Osg.A06[1]);
        if (interfaceC55807Rq1 != null) {
            interfaceC55807Rq1.C3o(exc);
        }
    }

    @Override // p000X.InterfaceC55807Rq1
    public void C9I(C53689QWx c53689QWx) {
        C24750yX.A0G(c53689QWx, 0);
        C51408Osg c51408Osg = this.A00;
        c51408Osg.A01 = c53689QWx;
        int bitsPerPixel = ImageFormat.getBitsPerPixel(17);
        DocAuthManager docAuthManager = (DocAuthManager) c51408Osg.A04.BMe(C51408Osg.A06[0]);
        if (docAuthManager != null) {
            docAuthManager.bytesPerPixel = bitsPerPixel / 8;
        }
        C53735QZy c53735QZy = new C53735QZy();
        C53735QZy.A00(AbstractC53883Qhv.A0n, c53735QZy, 17);
        TextureViewSurfaceTextureListenerC51385OsA textureViewSurfaceTextureListenerC51385OsA = c51408Osg.A02;
        if (textureViewSurfaceTextureListenerC51385OsA == null) {
            C24750yX.A0O("cameraPreview");
            throw C0RU.createAndThrow();
        }
        textureViewSurfaceTextureListenerC51385OsA.A0Q.BkU(new C51795P3a(c51408Osg, 25), c53735QZy.A01());
    }
}
