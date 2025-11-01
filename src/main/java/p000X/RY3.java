package p000X;

import android.hardware.camera2.CaptureRequest;
import android.os.SystemClock;
import java.util.concurrent.Callable;

/* loaded from: classes10.dex */
public final class RY3 implements Callable {
    public final /* synthetic */ long A00;
    public final /* synthetic */ CaptureRequest.Builder A01;
    public final /* synthetic */ QRJ A02;
    public final /* synthetic */ C54482R7p A03;
    public final /* synthetic */ boolean A04;
    public final /* synthetic */ boolean A05;

    public RY3(CaptureRequest.Builder builder, QRJ qrj, C54482R7p c54482R7p, long j, boolean z, boolean z2) {
        this.A02 = qrj;
        this.A01 = builder;
        this.A05 = z;
        this.A03 = c54482R7p;
        this.A04 = z2;
        this.A00 = j;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() throws Exception {
        CaptureRequest.Key key;
        int i;
        CaptureRequest.Builder builder;
        InterfaceC56101Rvr interfaceC56101Rvr;
        QRJ qrj = this.A02;
        if (!qrj.A0D) {
            throw AnonymousClass001.A0P("Not recording video.");
        }
        if (qrj.A0B == null || qrj.A07 == null || qrj.A05 == null || qrj.A04 == null || qrj.A03 == null) {
            throw AnonymousClass001.A0P("Cannot stop recording video, camera is closed");
        }
        if (qrj.A09 == null) {
            throw AnonymousClass001.A0P("Cannot stop recording video, VideoCaptureInfo is null");
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - qrj.A00;
        if (jElapsedRealtime < 500) {
            SystemClock.sleep(500 - jElapsedRealtime);
        }
        C53759QaS c53759QaS = qrj.A09;
        boolean z = qrj.A0C;
        c53759QaS.A02(C53759QaS.A0Z, Long.valueOf(SystemClock.elapsedRealtime()));
        Exception excA01 = qrj.A01("stop_requested");
        C51801P3g c51801P3g = qrj.A05;
        C53393QFe c53393QFe = AbstractC53883Qhv.A0B;
        if (AbstractC50865Og0.A0D(c53393QFe, c51801P3g) != 0 && (builder = this.A01) != null && ((interfaceC56101Rvr = qrj.A06) == null || !AbstractC50864Ofz.A1Z(InterfaceC56101Rvr.A03, interfaceC56101Rvr))) {
            C53735QZy c53735QZy = new C53735QZy();
            C53735QZy.A00(c53393QFe, c53735QZy, 0);
            qrj.A05.A06(c53735QZy.A01());
            AbstractC53614QSz.A01(builder, qrj.A05, qrj.A07, 0);
            qrj.A04.A07();
        }
        if (this.A05) {
            C54055QnF c54055QnF = qrj.A04;
            if (!c54055QnF.A0M) {
                boolean z2 = c54055QnF.A0R;
                CaptureRequest.Builder builder2 = this.A01;
                if (z2) {
                    C06D.A02(builder2);
                    key = CaptureRequest.CONTROL_CAPTURE_INTENT;
                    i = 3;
                } else {
                    C06D.A02(builder2);
                    key = CaptureRequest.CONTROL_CAPTURE_INTENT;
                    i = 1;
                }
                builder2.set(key, i);
            }
            qrj.A03.A01(this.A01, this.A03);
            if (z) {
                qrj.A04.A0B(this.A04, true);
            }
            qrj.A04.A0C(null, false);
        }
        if (excA01 != null) {
            throw excA01;
        }
        c53759QaS.A02(C53759QaS.A0Y, Long.valueOf(this.A00));
        return c53759QaS;
    }
}
