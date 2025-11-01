package p000X;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;

/* renamed from: X.6Pa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C133496Pa {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final C132756Mc A07;
    public final boolean A08;
    public final C6KZ[] A09;

    public C133496Pa(C132756Mc c132756Mc, C6KZ[] c6kzArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, boolean z) {
        this.A07 = c132756Mc;
        this.A01 = i;
        this.A04 = i2;
        this.A05 = i3;
        this.A06 = i4;
        this.A02 = i5;
        this.A03 = i6;
        this.A00 = i7;
        this.A09 = c6kzArr;
        this.A08 = z;
    }

    public static AudioAttributes A00(C132346Kn c132346Kn, boolean z) {
        if (z) {
            return new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
        }
        C133506Pb c133506Pb = c132346Kn.A00;
        if (c133506Pb == null) {
            c133506Pb = new C133506Pb(c132346Kn);
            c132346Kn.A00 = c133506Pb;
        }
        return c133506Pb.A00;
    }

    public static AudioTrack A01(C132346Kn c132346Kn, C133496Pa c133496Pa, int i, boolean z) {
        int i2 = c133496Pa.A06;
        return new AudioTrack.Builder().setAudioAttributes(A00(c132346Kn, z)).setAudioFormat(new AudioFormat.Builder().setSampleRate(i2).setChannelMask(c133496Pa.A02).setEncoding(c133496Pa.A03).build()).setTransferMode(1).setBufferSizeInBytes(c133496Pa.A00).setSessionId(i).setOffloadedPlayback(c133496Pa.A04 == 1).build();
    }
}
