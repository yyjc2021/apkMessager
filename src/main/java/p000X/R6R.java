package p000X;

import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.textureloader.SimpleTextureLoader;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class R6R implements InterfaceC55801Rpv {
    public static final Q68 A03 = new Q68();
    public QHD A00;
    public SimpleTextureLoader A01;
    public InterfaceC55858RrB A02;

    @Override // p000X.InterfaceC55801Rpv
    public /* bridge */ /* synthetic */ InterfaceC56154Rwt ALZ() {
        QHD qhd = this.A00;
        SimpleTextureLoader simpleTextureLoader = this.A01;
        InterfaceC55858RrB interfaceC55858RrB = this.A02;
        C51787P2s c51787P2s = new C51787P2s(null);
        c51787P2s.A08 = AnonymousClass001.A0x();
        c51787P2s.A00 = qhd;
        c51787P2s.A01 = simpleTextureLoader;
        c51787P2s.A02 = interfaceC55858RrB;
        c51787P2s.A03 = new C53535QNa();
        c51787P2s.A07 = new C51793P2y();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c51787P2s;
    }

    @Override // p000X.InterfaceC55801Rpv
    public Q68 Aus() {
        return A03;
    }
}
