package p000X;

import android.media.CamcorderProfile;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaRecorder;
import android.os.Build;
import android.util.Log;
import java.io.FileDescriptor;
import java.io.IOException;
import java.util.HashSet;

/* loaded from: classes9.dex */
public final class N2I {
    public MediaRecorder A00;
    public final OYO A03;
    public final MediaRecorder.OnInfoListener A02 = new NRO(this);
    public final MediaRecorder.OnErrorListener A01 = new NRN(this);

    public N2I(OYO oyo) {
        this.A03 = oyo;
    }

    public void A00() {
        MediaRecorder mediaRecorder = this.A00;
        if (mediaRecorder != null) {
            try {
                try {
                    mediaRecorder.stop();
                } catch (RuntimeException e) {
                    Log.e("SimpleMediaRecorder", "stopVideoRecording", e);
                    throw AnonymousClass001.A0U(e);
                }
            } finally {
                this.A00.reset();
                this.A00.release();
                this.A00 = null;
                this.A03.CX2();
            }
        }
    }

    public void A01(CamcorderProfile camcorderProfile, FileDescriptor fileDescriptor, int i, boolean z, boolean z2) throws IllegalStateException, IOException {
        int i2;
        MediaRecorder mediaRecorder = new MediaRecorder();
        this.A00 = mediaRecorder;
        OYO oyo = this.A03;
        oyo.CU4(mediaRecorder);
        MediaRecorder mediaRecorder2 = this.A00;
        if (z2) {
            mediaRecorder2.setAudioSource(5);
            mediaRecorder2.setOutputFormat(camcorderProfile.fileFormat);
            mediaRecorder2.setAudioEncodingBitRate(camcorderProfile.audioBitRate);
            mediaRecorder2.setAudioChannels(camcorderProfile.audioChannels);
            mediaRecorder2.setAudioSamplingRate(camcorderProfile.audioSampleRate);
            mediaRecorder2.setAudioEncoder(camcorderProfile.audioCodec);
        } else {
            mediaRecorder2.setOutputFormat(camcorderProfile.fileFormat);
        }
        mediaRecorder2.setVideoFrameRate(camcorderProfile.videoFrameRate);
        mediaRecorder2.setVideoSize(camcorderProfile.videoFrameWidth, camcorderProfile.videoFrameHeight);
        mediaRecorder2.setVideoEncodingBitRate(camcorderProfile.videoBitRate);
        if (z) {
            String[] strArr = MjP.A00;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            int codecCount = MediaCodecList.getCodecCount();
            for (int i3 = 0; i3 < codecCount; i3++) {
                MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i3);
                if (codecInfoAt.isEncoder()) {
                    for (String str : codecInfoAt.getSupportedTypes()) {
                        int i4 = 0;
                        do {
                            String str2 = strArr[i4];
                            if (str.equalsIgnoreCase(str2)) {
                                hashSetA0x.add(str2);
                            }
                            i4++;
                        } while (i4 < 2);
                    }
                }
            }
            if (hashSetA0x.contains("video/hevc")) {
                mediaRecorder2.setVideoEncoder(5);
                i2 = 131072;
            } else {
                if (Build.VERSION.SDK_INT >= 33 && hashSetA0x.contains("video/av01")) {
                    mediaRecorder2.setVideoEncoder(8);
                    i2 = 512;
                }
                mediaRecorder2.setVideoEncoder(camcorderProfile.videoCodec);
            }
            mediaRecorder2.setVideoEncodingProfileLevel(2, i2);
        } else {
            mediaRecorder2.setVideoEncoder(camcorderProfile.videoCodec);
        }
        mediaRecorder2.setOrientationHint(i);
        if (fileDescriptor != null) {
            mediaRecorder2.setOutputFile(fileDescriptor);
        }
        this.A00.setOnInfoListener(this.A02);
        this.A00.setOnErrorListener(this.A01);
        this.A00.prepare();
        oyo.CM6(this.A00);
        MediaRecorder mediaRecorder3 = this.A00;
        C06D.A02(mediaRecorder3);
        oyo.CVx(mediaRecorder3);
        this.A00.start();
    }
}
