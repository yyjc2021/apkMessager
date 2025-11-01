package p000X;

import android.media.AudioTrack;
import android.os.SystemClock;
import androidx.media3.common.util.Util;
import com.facebook.privacy.e2ee.KeyPairVersion;
import java.lang.reflect.Method;

/* renamed from: X.6Ki, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C132296Ki {
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public long A05;
    public long A06;
    public long A07;
    public long A08;
    public long A09;
    public long A0A;
    public long A0B;
    public long A0C;
    public long A0D;
    public long A0E;
    public long A0F;
    public long A0G;
    public long A0H;
    public long A0I;
    public long A0J;
    public AudioTrack A0K;
    public C133536Pe A0L;
    public Method A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;
    public long A0R;
    public final InterfaceC161207gk A0S;
    public final long[] A0T;

    public C132296Ki(InterfaceC161207gk interfaceC161207gk) {
        this.A0S = interfaceC161207gk;
        try {
            this.A0M = AudioTrack.class.getMethod("getLatency", null);
        } catch (NoSuchMethodException unused) {
        }
        this.A0T = new long[10];
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long A00(C132296Ki c132296Ki) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = c132296Ki.A0J;
        if (j != -9223372036854775807L) {
            return Math.min(c132296Ki.A06, c132296Ki.A0I + ((Util.A08(c132296Ki.A00, (jElapsedRealtime * 1000) - j) * c132296Ki.A03) / 1000000));
        }
        if (jElapsedRealtime - c132296Ki.A0R >= 5) {
            AudioTrack audioTrack = c132296Ki.A0K;
            if (audioTrack == null) {
                AbstractC116205dI.A01(audioTrack);
                throw C0RU.createAndThrow();
            }
            int playState = audioTrack.getPlayState();
            if (playState != 1) {
                long playbackHeadPosition = audioTrack.getPlaybackHeadPosition() & KeyPairVersion.UINT32MAX;
                if (Util.A00 > 29) {
                    if (c132296Ki.A0F > playbackHeadPosition) {
                        c132296Ki.A0G++;
                    }
                    c132296Ki.A0F = playbackHeadPosition;
                } else if (playbackHeadPosition != 0 || c132296Ki.A0F <= 0 || playState != 3) {
                    c132296Ki.A07 = -9223372036854775807L;
                    if (c132296Ki.A0F > playbackHeadPosition) {
                    }
                    c132296Ki.A0F = playbackHeadPosition;
                } else if (c132296Ki.A07 == -9223372036854775807L) {
                    c132296Ki.A07 = jElapsedRealtime;
                }
            }
            c132296Ki.A0R = jElapsedRealtime;
        }
        return c132296Ki.A0F + (c132296Ki.A0G << 32);
    }

    public void A01(AudioTrack audioTrack, int i, int i2, int i3) {
        this.A0K = audioTrack;
        this.A01 = i3;
        this.A0L = new C133536Pe(audioTrack);
        int sampleRate = audioTrack.getSampleRate();
        this.A03 = sampleRate;
        boolean zA0S = Util.A0S(i);
        this.A0O = zA0S;
        this.A05 = zA0S ? ((i3 / i2) * 1000000) / sampleRate : -9223372036854775807L;
        this.A0F = 0L;
        this.A0G = 0L;
        this.A0N = false;
        this.A0J = -9223372036854775807L;
        this.A07 = -9223372036854775807L;
        this.A08 = 0L;
        this.A0C = 0L;
        this.A00 = 1.0f;
    }
}
