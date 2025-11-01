package p000X;

import android.media.MediaRecorder;
import java.util.HashMap;

/* loaded from: classes9.dex */
public final class O14 implements InterfaceC55945Rsy {
    public MediaRecorder A00;

    @Override // p000X.InterfaceC55945Rsy
    public HashMap Aad() {
        return AnonymousClass001.A0w();
    }

    @Override // p000X.InterfaceC55945Rsy
    public int Axy() {
        return this.A00.getMaxAmplitude();
    }

    @Override // p000X.InterfaceC55945Rsy
    public void release() {
        MediaRecorder mediaRecorder = this.A00;
        mediaRecorder.reset();
        mediaRecorder.release();
    }

    @Override // p000X.InterfaceC55945Rsy
    public void start() throws IllegalStateException {
        this.A00.start();
    }

    @Override // p000X.InterfaceC55945Rsy
    public void stop() throws IllegalStateException {
        this.A00.stop();
    }
}
