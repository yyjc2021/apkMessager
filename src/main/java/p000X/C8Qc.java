package p000X;

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;

/* renamed from: X.8Qc, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8Qc extends AudioDeviceCallback {
    public final /* synthetic */ C174328Bz A00;

    public C8Qc(C174328Bz c174328Bz) {
        this.A00 = c174328Bz;
    }

    @Override // android.media.AudioDeviceCallback
    public void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        C24750yX.A0G(audioDeviceInfoArr, 0);
        super.onAudioDevicesAdded(audioDeviceInfoArr);
        for (AudioDeviceInfo audioDeviceInfo : audioDeviceInfoArr) {
            if (audioDeviceInfo.isSink()) {
                C174328Bz c174328Bz = this.A00;
                c174328Bz.A01 = AbstractC12100Xa.A0f(audioDeviceInfo, c174328Bz.A01);
            }
        }
    }

    @Override // android.media.AudioDeviceCallback
    public void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
        C24750yX.A0G(audioDeviceInfoArr, 0);
        super.onAudioDevicesRemoved(audioDeviceInfoArr);
        for (AudioDeviceInfo audioDeviceInfo : audioDeviceInfoArr) {
            if (audioDeviceInfo.isSink()) {
                AbstractC12100Xa.A0r(this.A00.A01, audioDeviceInfo);
            }
        }
    }
}
