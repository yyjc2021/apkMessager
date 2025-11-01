package p000X;

import android.media.AudioTrack;
import com.facebook.proxygen.LigerSamplePolicy;

/* renamed from: X.6Pe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C133536Pe {
    public int A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public final C133546Pf A05;

    public C133536Pe(AudioTrack audioTrack) {
        this.A05 = new C133546Pf(audioTrack);
        A00();
    }

    public void A00() {
        this.A00 = 0;
        this.A03 = 0L;
        this.A01 = -1L;
        this.A02 = System.nanoTime() / 1000;
        this.A04 = LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT;
    }
}
