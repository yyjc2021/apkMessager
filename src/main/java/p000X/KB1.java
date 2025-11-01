package p000X;

import android.media.MediaPlayer;
import android.media.PlaybackParams;
import android.net.Uri;
import java.io.FileDescriptor;
import java.io.IOException;

/* loaded from: classes8.dex */
public final class KB1 implements InterfaceC56007RuB {
    public final MediaPlayer A00 = new MediaPlayer();

    @Override // p000X.InterfaceC56007RuB
    public PlaybackParams B63() {
        PlaybackParams playbackParams = this.A00.getPlaybackParams();
        C24750yX.A0C(playbackParams);
        return playbackParams;
    }

    @Override // p000X.InterfaceC56007RuB
    public void CiR() throws IllegalStateException, IOException {
        this.A00.prepare();
    }

    @Override // p000X.InterfaceC56007RuB
    public void CyF(FileDescriptor fileDescriptor) throws IllegalStateException, IOException, IllegalArgumentException {
        this.A00.setDataSource(fileDescriptor);
    }

    @Override // p000X.InterfaceC56007RuB
    public void D0h(QP2 qp2) {
        MediaPlayer mediaPlayer = this.A00;
        mediaPlayer.setOnCompletionListener(new C42112Jvf(qp2, 0));
        mediaPlayer.setOnErrorListener(new DDP(qp2, 2));
    }

    @Override // p000X.InterfaceC56007RuB
    public void D2w(PlaybackParams playbackParams) {
        this.A00.setPlaybackParams(playbackParams);
    }

    @Override // p000X.InterfaceC56007RuB
    public void D5y(Uri uri) {
    }

    @Override // p000X.InterfaceC56007RuB
    public int getCurrentPosition() {
        return this.A00.getCurrentPosition();
    }

    @Override // p000X.InterfaceC56007RuB
    public int getDuration() {
        try {
            return this.A00.getDuration();
        } catch (Exception unused) {
            return 0;
        }
    }

    @Override // p000X.InterfaceC56007RuB
    public boolean isPlaying() {
        return this.A00.isPlaying();
    }

    @Override // p000X.InterfaceC56007RuB
    public void pause() throws IllegalStateException {
        this.A00.pause();
    }

    @Override // p000X.InterfaceC56007RuB
    public void release() {
        this.A00.release();
    }

    @Override // p000X.InterfaceC56007RuB
    public void seekTo(int i) throws IllegalStateException {
        this.A00.seekTo(i);
    }

    @Override // p000X.InterfaceC56007RuB
    public void start() throws IllegalStateException {
        this.A00.start();
    }
}
