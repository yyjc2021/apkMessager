package p000X;

import android.hardware.camera2.CaptureRequest;
import android.media.MediaRecorder;
import android.view.Surface;
import java.util.ArrayList;

/* renamed from: X.R7b, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54468R7b implements OYO {
    public final /* synthetic */ R8G A00;

    public C54468R7b(R8G r8g) {
        this.A00 = r8g;
    }

    @Override // p000X.OYO
    public void CEQ(int i, int i2, boolean z) {
    }

    @Override // p000X.OYO
    public void CM6(MediaRecorder mediaRecorder) {
    }

    @Override // p000X.OYO
    public void CU4(MediaRecorder mediaRecorder) throws IllegalStateException {
        try {
            mediaRecorder.setVideoSource(2);
        } catch (Exception e) {
            AbstractC54007Qlg.A02("Camera2Device.setVideoRecordingSource", e.getMessage() != null ? e.getMessage() : "");
        }
    }

    @Override // p000X.OYO
    public void CVx(MediaRecorder mediaRecorder) {
        R8G r8g = this.A00;
        r8g.A0b.A06("Method onStartMediaRecorder() must run on the Optic Background Thread.");
        C54055QnF c54055QnF = r8g.A0V;
        C52849PuT c52849PuT = c54055QnF.A06;
        c52849PuT.A01("Can only check if the prepared on the Optic thread");
        if (!c52849PuT.A01) {
            AbstractC54007Qlg.A03("Camera2Device", "Can not start video recording, PreviewController is not prepared");
            return;
        }
        r8g.A0W.A0C = true;
        Surface surface = mediaRecorder.getSurface();
        c54055QnF.A06.A00("Cannot start native video recording.");
        if (c54055QnF.A02 == null || c54055QnF.A04 == null) {
            throw AnonymousClass001.A0P("Cannot start native video recording, preview closed.");
        }
        C52849PuT c52849PuT2 = c54055QnF.A06;
        c52849PuT2.A01("Can only check if the prepared on the Optic thread");
        if (!c52849PuT2.A01) {
            throw AnonymousClass001.A0P("Cannot attachVideoCaptureSurface, preview controller is not prepared.");
        }
        QYE qye = c54055QnF.A0J;
        if (qye != null && !AbstractC50864Ofz.A1a(QYE.A0h, qye)) {
            throw AnonymousClass001.A0P("Cannot start native video native capture, not supported!");
        }
        C53466QIq c53466QIq = new C53466QIq(c54055QnF.A04, 0, 0L);
        if (c54055QnF.A0R) {
            c53466QIq = new C53466QIq(c54055QnF.A04, 1, 0L);
        }
        c54055QnF.A05 = surface;
        ArrayList arrayListA0u = AnonymousClass001.A0u(1);
        arrayListA0u.add(c53466QIq);
        boolean z = c54055QnF.A0R;
        Surface surface2 = c54055QnF.A05;
        if (surface2 != null) {
            arrayListA0u.add(new C53466QIq(surface2, z ? 1 : 0, 0L));
        }
        InterfaceC55937Rso interfaceC55937Rso = c54055QnF.A0B;
        if (interfaceC55937Rso != null) {
            interfaceC55937Rso.close();
        }
        c54055QnF.A0B = C54055QnF.A00(c54055QnF, "record_native_video_on_camera_thread", arrayListA0u, c54055QnF.A0R);
        c54055QnF.A02.addTarget(surface);
        C54482R7p c54482R7p = c54055QnF.A09;
        C06D.A02(c54482R7p);
        QIN qin = c54482R7p.A07;
        QIN.A00(qin);
        qin.A00 |= 2;
        c54482R7p.A0F = true;
        c54482R7p.A01 = null;
        C54055QnF.A02(c54055QnF);
        c54055QnF.A0A(false);
        C54055QnF.A03(c54055QnF, "Preview session was closed while starting recording.", true);
    }

    @Override // p000X.OYO
    public void CX2() {
        Surface surface;
        R8G r8g = this.A00;
        if (r8g.A0W.A0C) {
            C54055QnF c54055QnF = r8g.A0V;
            C52849PuT c52849PuT = c54055QnF.A06;
            c52849PuT.A01("Can only stop video recording on the Optic thread");
            c52849PuT.A01("Can only check if the prepared on the Optic thread");
            if (c52849PuT.A01) {
                CaptureRequest.Builder builder = c54055QnF.A02;
                if (builder != null && (surface = c54055QnF.A05) != null) {
                    builder.removeTarget(surface);
                }
                c54055QnF.A05 = null;
            }
        }
    }
}
