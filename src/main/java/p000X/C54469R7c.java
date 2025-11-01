package p000X;

import android.media.MediaRecorder;
import android.view.Surface;

/* renamed from: X.R7c, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54469R7c implements OYO {
    public final /* synthetic */ R8R A00;

    public C54469R7c(R8R r8r) {
        this.A00 = r8r;
    }

    @Override // p000X.OYO
    public void CEQ(int i, int i2, boolean z) {
    }

    @Override // p000X.OYO
    public void CM6(MediaRecorder mediaRecorder) {
        this.A00.A04 = mediaRecorder.getSurface();
    }

    @Override // p000X.OYO
    public void CU4(MediaRecorder mediaRecorder) throws IllegalStateException {
        mediaRecorder.setVideoSource(2);
    }

    @Override // p000X.OYO
    public void CVx(MediaRecorder mediaRecorder) {
        R8R r8r = this.A00;
        InterfaceC55809Rq3 interfaceC55809Rq3 = r8r.A07;
        Surface surface = r8r.A04;
        C06D.A02(surface);
        interfaceC55809Rq3.AAY(surface);
    }

    @Override // p000X.OYO
    public void CX2() {
    }
}
