package p000X;

import android.content.Context;
import android.content.Intent;
import android.media.AudioDeviceInfo;

/* loaded from: classes10.dex */
public final class RT5 implements Runnable {
    public static final String __redex_internal_original_name = "HeadsetDetector$AudioConnectionBR$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ Intent A01;
    public final /* synthetic */ Oqt A02;

    public RT5(Context context, Intent intent, Oqt oqt) {
        this.A02 = oqt;
        this.A00 = context;
        this.A01 = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        Oqt oqt = this.A02;
        Intent intent = this.A01;
        C52783PtJ c52783PtJ = oqt.A00;
        synchronized (c52783PtJ) {
            if (c52783PtJ.A05) {
                String action = intent.getAction();
                if (action != null) {
                    boolean z = true;
                    if (!action.equals("android.intent.action.HEADSET_PLUG")) {
                        if (!action.equals("android.bluetooth.adapter.action.CONNECTION_STATE_CHANGED")) {
                            return;
                        }
                        if (intent.getIntExtra("android.bluetooth.adapter.extra.CONNECTION_STATE", 0) != 2) {
                            for (AudioDeviceInfo audioDeviceInfo : c52783PtJ.A02.getDevices(2)) {
                                if (audioDeviceInfo.getType() == 4 || audioDeviceInfo.getType() == 3) {
                                    break;
                                }
                            }
                            z = false;
                        }
                    } else if (intent.getIntExtra("state", 0) == 0) {
                        for (AudioDeviceInfo audioDeviceInfo2 : c52783PtJ.A02.getDevices(2)) {
                            if (audioDeviceInfo2.getType() == 8 || audioDeviceInfo2.getType() == 7) {
                                break;
                            }
                        }
                        z = false;
                    }
                    c52783PtJ.A03.post(new RunnableC54848RPz(c52783PtJ, z));
                }
            }
        }
    }
}
