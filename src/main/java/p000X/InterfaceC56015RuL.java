package p000X;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;

/* renamed from: X.RuL */
/* loaded from: classes10.dex */
public interface InterfaceC56015RuL {
    int ANk();

    int ANq(MediaCodec.BufferInfo bufferInfo);

    ByteBuffer AtC(int i);

    ByteBuffer B3j(int i);

    MediaFormat B3l();

    boolean Bl7();

    void CkX(int i, int i2, long j, int i3);

    void CkY(C6KJ c6kj, int i, long j);

    void Cmu(int i, long j);

    void Cmy(int i);

    void D22(Handler handler, InterfaceC55602RlP interfaceC55602RlP);

    void D2P(Surface surface);

    void D2W(Bundle bundle);

    void D6W(int i);

    void flush();

    void release();
}
