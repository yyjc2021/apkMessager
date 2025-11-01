package p000X;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.view.Surface;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QKZ {
    public int A00;
    public long A01;
    public SurfaceTexture A02;
    public HandlerThread A03;
    public Surface A04;
    public C54109QpU A05;
    public final /* synthetic */ QNM A06;

    /* JADX WARN: Removed duplicated region for block: B:6:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public QKZ(QNM qnm, QSX qsx, int i) {
        boolean z;
        this.A06 = qnm;
        if (qsx.A13()) {
            z = qsx.A15();
        }
        InterfaceC56029Rua interfaceC56029Rua = qnm.A00;
        if (interfaceC56029Rua == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        SurfaceTexture surfaceTextureAtK = interfaceC56029Rua.AtK(i, z);
        if (surfaceTextureAtK == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A00 = i;
        if (z) {
            this.A02 = surfaceTextureAtK;
        }
        C54109QpU c54109QpU = new C54109QpU();
        c54109QpU.A01 = surfaceTextureAtK;
        c54109QpU.A02 = AnonymousClass001.A0S();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A05 = c54109QpU;
        c54109QpU.A04 = qsx.A0x();
        c54109QpU.A03 = qnm.A01;
        HandlerThread handlerThreadA08 = AbstractC93744aC.A08("videotranscoder-framecallback", -19);
        this.A03 = handlerThreadA08;
        handlerThreadA08.start();
        C54109QpU c54109QpU2 = this.A05;
        Looper looper = handlerThreadA08.getLooper();
        if (looper == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        surfaceTextureAtK.setOnFrameAvailableListener(c54109QpU2, new Handler(looper));
        this.A04 = new Surface(surfaceTextureAtK);
    }
}
