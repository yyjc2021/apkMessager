package p000X;

import com.facebook.inspiration.model.InspirationVideoEditingData;
import com.facebook.inspiration.model.movableoverlay.caption.InspirationCaptionStickerInfo;
import com.facebook.photos.creativeediting.model.MusicTrackParams;
import com.facebook.photos.creativeediting.model.VideoTrimParams;
import com.facebook.photos.creativeediting.model.audio.AudioTrackParams;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;

/* renamed from: X.Qhm, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53875Qhm {
    public InspirationCaptionStickerInfo A00;
    public MusicTrackParams A01;
    public MusicTrackParams A02;
    public VideoTrimParams A03;
    public AudioTrackParams A04;
    public AudioTrackParams A05;
    public AudioTrackParams A06;
    public ImmutableMap A07;
    public ImmutableMap A08;
    public ImmutableMap A09;
    public Float A0A;
    public Float A0B;
    public String A0C;

    @Deprecated
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;

    public C53875Qhm(InterfaceC56039Run interfaceC56039Run) {
        AudioTrackParams audioTrackParams;
        C2N6.A06(interfaceC56039Run);
        if (interfaceC56039Run instanceof InspirationVideoEditingData) {
            InspirationVideoEditingData inspirationVideoEditingData = (InspirationVideoEditingData) interfaceC56039Run;
            this.A00 = inspirationVideoEditingData.A00;
            this.A04 = inspirationVideoEditingData.A04;
            this.A07 = inspirationVideoEditingData.A07;
            this.A0A = inspirationVideoEditingData.A0A;
            this.A0C = inspirationVideoEditingData.A0C;
            this.A08 = inspirationVideoEditingData.A08;
            A00(this, inspirationVideoEditingData);
            audioTrackParams = inspirationVideoEditingData.A06;
        } else {
            InspirationVideoEditingData inspirationVideoEditingData2 = (InspirationVideoEditingData) interfaceC56039Run;
            this.A00 = inspirationVideoEditingData2.A00;
            this.A04 = inspirationVideoEditingData2.A04;
            this.A07 = inspirationVideoEditingData2.A07;
            this.A0A = inspirationVideoEditingData2.A0A;
            this.A0C = inspirationVideoEditingData2.A0C;
            ImmutableMap immutableMap = inspirationVideoEditingData2.A08;
            this.A08 = immutableMap;
            C2N6.A07(immutableMap, "audioTranscriptionParams");
            A00(this, inspirationVideoEditingData2);
            audioTrackParams = inspirationVideoEditingData2.A06;
        }
        this.A06 = audioTrackParams;
    }

    public static void A00(C53875Qhm c53875Qhm, InspirationVideoEditingData inspirationVideoEditingData) {
        c53875Qhm.A0D = inspirationVideoEditingData.A0D;
        c53875Qhm.A0E = inspirationVideoEditingData.A0E;
        c53875Qhm.A01 = inspirationVideoEditingData.A01;
        c53875Qhm.A0F = inspirationVideoEditingData.A0F;
        c53875Qhm.A02 = inspirationVideoEditingData.A02;
        c53875Qhm.A09 = inspirationVideoEditingData.A09;
        c53875Qhm.A05 = inspirationVideoEditingData.A05;
        c53875Qhm.A03 = inspirationVideoEditingData.A03;
        c53875Qhm.A0B = inspirationVideoEditingData.A0B;
    }

    public C53875Qhm() {
        this.A08 = RegularImmutableMap.A03;
    }
}
