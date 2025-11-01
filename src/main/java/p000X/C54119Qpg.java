package p000X;

import android.media.AudioManager;
import android.os.Handler;
import com.facebook.cameracore.audiograph.AudioPipelineImpl;

/* renamed from: X.Qpg */
/* loaded from: classes10.dex */
public final class C54119Qpg implements AudioManager.OnAudioFocusChangeListener {
    public Handler A00;
    public volatile A16 A01;
    public volatile AudioPipelineImpl A02;

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public void onAudioFocusChange(int i) {
        Handler handler = this.A00;
        if (handler != null) {
            handler.post(new RunnableC54846RPx(this, i));
        }
    }
}
