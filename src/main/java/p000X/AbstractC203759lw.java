package p000X;

import android.media.AudioFormat;
import android.media.AudioPlaybackCaptureConfiguration;
import android.media.AudioRecord;
import android.media.projection.MediaProjection;

/* renamed from: X.9lw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC203759lw {
    public static final AudioRecord A00(MediaProjection mediaProjection, int i) throws UnsupportedOperationException {
        C24750yX.A0G(mediaProjection, 0);
        AudioPlaybackCaptureConfiguration audioPlaybackCaptureConfigurationBuild = new AudioPlaybackCaptureConfiguration.Builder(mediaProjection).addMatchingUsage(14).addMatchingUsage(1).addMatchingUsage(0).build();
        C24750yX.A0C(audioPlaybackCaptureConfigurationBuild);
        AudioRecord audioRecordBuild = new AudioRecord.Builder().setAudioFormat(new AudioFormat.Builder().setEncoding(2).setSampleRate(16000).setChannelMask(16).build()).setAudioPlaybackCaptureConfig(audioPlaybackCaptureConfigurationBuild).setBufferSizeInBytes(i).build();
        C24750yX.A0C(audioRecordBuild);
        return audioRecordBuild;
    }
}
