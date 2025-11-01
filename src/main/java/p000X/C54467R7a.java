package p000X;

import android.media.MediaRecorder;

/* renamed from: X.R7a, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54467R7a implements OYO {
    public final /* synthetic */ R8H A00;

    public C54467R7a(R8H r8h) {
        this.A00 = r8h;
    }

    @Override // p000X.OYO
    public void CEQ(int i, int i2, boolean z) {
        int i3 = AbstractC54007Qlg.A00;
        AbstractC54007Qlg.A00(z ? 28 : 29, 0, AbstractC36435HSq.A0e(Integer.valueOf(i), Integer.valueOf(i2)));
    }

    @Override // p000X.OYO
    public void CM6(MediaRecorder mediaRecorder) {
    }

    @Override // p000X.OYO
    public void CU4(MediaRecorder mediaRecorder) {
        try {
            this.A00.A0J(mediaRecorder);
        } catch (Exception e) {
            AbstractC54007Qlg.A02("Camera1Device.setVideoRecordingSource", e.getMessage() != null ? e.getMessage() : "");
        }
    }

    @Override // p000X.OYO
    public void CVx(MediaRecorder mediaRecorder) {
    }

    @Override // p000X.OYO
    public void CX2() {
    }
}
