package p000X;

import android.content.Context;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.Spatializer;
import android.os.Handler;
import android.os.Looper;
import androidx.media3.common.util.Util;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QS2 {
    public Spatializer A00;
    public boolean A01;
    public Spatializer.OnSpatializerStateChangedListener A02;
    public Handler A03;

    public static QS2 A00(Context context) {
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        if (audioManager == null) {
            return null;
        }
        Spatializer spatializer = audioManager.getSpatializer();
        QS2 qs2 = new QS2();
        qs2.A00 = spatializer;
        qs2.A01 = AnonymousClass001.A1N(spatializer.getImmersiveAudioLevel());
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return qs2;
    }

    public void A01() {
        Spatializer.OnSpatializerStateChangedListener onSpatializerStateChangedListener = this.A02;
        if (onSpatializerStateChangedListener == null || this.A03 == null) {
            return;
        }
        this.A00.removeOnSpatializerStateChangedListener(onSpatializerStateChangedListener);
        this.A03.removeCallbacksAndMessages(null);
        this.A03 = null;
        this.A02 = null;
    }

    public void A02(Looper looper, C6LD c6ld) {
        if (this.A02 == null && this.A03 == null) {
            this.A02 = new C54127Qpp(this, c6ld);
            Handler handler = new Handler(looper);
            this.A03 = handler;
            this.A00.addOnSpatializerStateChangedListener(new ExecutorC28915Diq(handler, 0), this.A02);
        }
    }

    public boolean A03() {
        return this.A00.isAvailable();
    }

    public boolean A04() {
        return this.A00.isEnabled();
    }

    public boolean A05() {
        return this.A01;
    }

    public boolean A06(C132346Kn c132346Kn, C132756Mc c132756Mc) throws IllegalArgumentException {
        AudioFormat.Builder channelMask = new AudioFormat.Builder().setEncoding(2).setChannelMask(Util.A00(("audio/eac3-joc".equals(c132756Mc.A0b) && c132756Mc.A06 == 16) ? 12 : c132756Mc.A06));
        int i = c132756Mc.A0L;
        if (i != -1) {
            channelMask.setSampleRate(i);
        }
        Spatializer spatializer = this.A00;
        C133506Pb c133506Pb = c132346Kn.A00;
        if (c133506Pb == null) {
            c133506Pb = new C133506Pb(c132346Kn);
            c132346Kn.A00 = c133506Pb;
        }
        return spatializer.canBeSpatialized(c133506Pb.A00, channelMask.build());
    }
}
