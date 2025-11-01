package p000X;

import android.media.AudioTrack;
import androidx.media3.exoplayer.audio.DefaultAudioSink;

/* renamed from: X.Or6, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51342Or6 extends AudioTrack.StreamEventCallback {
    public final /* synthetic */ QPR A00;
    public final /* synthetic */ DefaultAudioSink A01;

    public C51342Or6(QPR qpr, DefaultAudioSink defaultAudioSink) {
        this.A00 = qpr;
        this.A01 = defaultAudioSink;
    }

    @Override // android.media.AudioTrack.StreamEventCallback
    public void onDataRequest(AudioTrack audioTrack, int i) {
        InterfaceC164897mw interfaceC164897mw;
        DefaultAudioSink defaultAudioSink = this.A00.A02;
        if (audioTrack.equals(defaultAudioSink.A05) && (interfaceC164897mw = defaultAudioSink.A08) != null && defaultAudioSink.A0D) {
            interfaceC164897mw.CIB();
        }
    }

    @Override // android.media.AudioTrack.StreamEventCallback
    public void onTearDown(AudioTrack audioTrack) {
        InterfaceC164897mw interfaceC164897mw;
        DefaultAudioSink defaultAudioSink = this.A00.A02;
        if (audioTrack.equals(defaultAudioSink.A05) && (interfaceC164897mw = defaultAudioSink.A08) != null && defaultAudioSink.A0D) {
            interfaceC164897mw.CIB();
        }
    }
}
