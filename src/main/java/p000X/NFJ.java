package p000X;

import com.facebook.photos.creativeediting.model.audio.AudioTrackParams;
import com.google.common.collect.ImmutableList;

/* loaded from: classes9.dex */
public final class NFJ {
    public float A00;
    public int A01;
    public int A02;
    public ImmutableList A03;
    public String A04;
    public boolean A05;

    public NFJ(OZH ozh) {
        AudioTrackParams audioTrackParams;
        if (ozh instanceof AudioTrackParams) {
            audioTrackParams = (AudioTrackParams) ozh;
            this.A03 = audioTrackParams.A03;
        } else {
            audioTrackParams = (AudioTrackParams) ozh;
            A00(audioTrackParams.A03);
        }
        this.A01 = audioTrackParams.A01;
        this.A02 = audioTrackParams.A02;
        this.A05 = audioTrackParams.A05;
        this.A04 = audioTrackParams.A04;
        this.A00 = audioTrackParams.A00;
    }

    public void A00(ImmutableList immutableList) {
        this.A03 = immutableList;
        C2N6.A07(immutableList, "audioClips");
    }

    public NFJ() {
        this.A03 = ImmutableList.m410of();
    }
}
