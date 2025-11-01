package p000X;

import android.media.MediaRecorder;

/* loaded from: classes9.dex */
public final class NRO implements MediaRecorder.OnInfoListener {
    public final /* synthetic */ N2I A00;

    public NRO(N2I n2i) {
        this.A00 = n2i;
    }

    @Override // android.media.MediaRecorder.OnInfoListener
    public void onInfo(MediaRecorder mediaRecorder, int i, int i2) {
        this.A00.A03.CEQ(i, i2, false);
    }
}
