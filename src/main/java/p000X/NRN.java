package p000X;

import android.media.MediaRecorder;

/* loaded from: classes9.dex */
public final class NRN implements MediaRecorder.OnErrorListener {
    public final /* synthetic */ N2I A00;

    public NRN(N2I n2i) {
        this.A00 = n2i;
    }

    @Override // android.media.MediaRecorder.OnErrorListener
    public void onError(MediaRecorder mediaRecorder, int i, int i2) {
        this.A00.A03.CEQ(i, i2, true);
    }
}
