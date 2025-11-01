package p000X;

import android.hardware.Camera;
import android.os.SystemClock;
import java.util.List;

/* renamed from: X.Qpb */
/* loaded from: classes10.dex */
public final class C54115Qpb implements Camera.PreviewCallback {

    /* renamed from: $t */
    public final int f3132$t;
    public final Object A00;

    public C54115Qpb(QRC qrc, int i) {
        this.f3132$t = i;
        this.A00 = qrc;
    }

    @Override // android.hardware.Camera.PreviewCallback
    public void onPreviewFrame(byte[] bArr, Camera camera) {
        if (this.f3132$t == 0) {
            if (bArr != null) {
                C53911QiT.A00().A02();
                C53726QZp c53726QZp = new C53726QZp();
                QRC qrc = (QRC) this.A00;
                int i = qrc.A00;
                C53992Qki c53992Qki = qrc.A01;
                int i2 = c53992Qki.A02;
                int i3 = c53992Qki.A01;
                c53726QZp.A09 = bArr;
                c53726QZp.A01 = i;
                c53726QZp.A02 = i2;
                c53726QZp.A00 = i3;
                c53726QZp.A03 = SystemClock.elapsedRealtimeNanos();
                List list = qrc.A03.A00;
                int size = list.size();
                for (int i4 = 0; i4 < size; i4++) {
                    ((InterfaceC55692Rmt) list.get(i4)).CMA(c53726QZp);
                }
                return;
            }
            return;
        }
        if (bArr != null) {
            C53911QiT.A00().A02();
            C53726QZp c53726QZp2 = new C53726QZp();
            QRC qrc2 = (QRC) this.A00;
            int i5 = qrc2.A00;
            C53992Qki c53992Qki2 = qrc2.A01;
            int i6 = c53992Qki2.A02;
            int i7 = c53992Qki2.A01;
            c53726QZp2.A09 = bArr;
            c53726QZp2.A01 = i5;
            c53726QZp2.A02 = i6;
            c53726QZp2.A00 = i7;
            c53726QZp2.A03 = SystemClock.elapsedRealtimeNanos();
            List list2 = qrc2.A03.A00;
            int size2 = list2.size();
            for (int i8 = 0; i8 < size2; i8++) {
                ((InterfaceC55692Rmt) list2.get(i8)).CMA(c53726QZp2);
            }
            camera.addCallbackBuffer(bArr);
        }
    }
}
