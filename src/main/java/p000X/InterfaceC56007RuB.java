package p000X;

import android.media.PlaybackParams;
import android.net.Uri;
import java.io.FileDescriptor;

/* renamed from: X.RuB, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public interface InterfaceC56007RuB {
    PlaybackParams B63();

    void CiR();

    void CyF(FileDescriptor fileDescriptor);

    void D0h(QP2 qp2);

    void D2w(PlaybackParams playbackParams);

    void D5y(Uri uri);

    int getCurrentPosition();

    int getDuration();

    boolean isPlaying();

    void pause();

    void release();

    void seekTo(int i);

    void start();
}
