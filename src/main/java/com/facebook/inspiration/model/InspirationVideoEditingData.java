package com.facebook.inspiration.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.inspiration.audiosharing.model.AudioTranscriptionParam;
import com.facebook.inspiration.model.movableoverlay.caption.InspirationCaptionStickerInfo;
import com.facebook.inspiration.mvabigrocks.model.TextAudioMVAFileRefs;
import com.facebook.photos.creativeediting.model.MusicTrackParams;
import com.facebook.photos.creativeediting.model.VideoTrimParams;
import com.facebook.photos.creativeediting.model.audio.AudioTrackParams;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableMap;
import p000X.AbstractC165637oT;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44809L6o;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C38151ky;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C53875Qhm;
import p000X.C54144QqG;
import p000X.ECJ;
import p000X.ECL;
import p000X.EnumC39391nP;
import p000X.InterfaceC56039Run;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationVideoEditingData implements Parcelable, InterfaceC56039Run {
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(87);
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

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:75:0x0018 A[Catch: Exception -> 0x016a, TryCatch #0 {Exception -> 0x016a, blocks: (B:71:0x0005, B:73:0x000d, B:74:0x0015, B:75:0x0018, B:79:0x0025, B:81:0x002d, B:82:0x0034, B:84:0x003c, B:85:0x0043, B:87:0x004b, B:88:0x005a, B:90:0x0063, B:91:0x006e, B:93:0x007a, B:94:0x0081, B:96:0x008a, B:97:0x0095, B:99:0x009d, B:100:0x00a9, B:102:0x00b1, B:103:0x00bd, B:105:0x00c5, B:106:0x00cd, B:108:0x00d9, B:109:0x00e1, B:111:0x00e9, B:112:0x00f1, B:114:0x00f9, B:115:0x0105, B:117:0x010d, B:118:0x0119, B:120:0x0122, B:121:0x012e, B:123:0x0137, B:124:0x0147, B:126:0x014f, B:76:0x001b), top: B:132:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            C53875Qhm c53875Qhm = new C53875Qhm();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -2089127268:
                                if (!strA0q.equals("audio_transcription_params")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    ImmutableMap immutableMapA0Z = AbstractC50866Og1.A0Z(abstractC78133k5, c4mv, C38151ky.A03(String.class), AudioTranscriptionParam.class);
                                    c53875Qhm.A08 = immutableMapA0Z;
                                    C2N6.A07(immutableMapA0Z, "audioTranscriptionParams");
                                    break;
                                }
                            case -1948911508:
                                if (strA0q.equals("text_transcripts_file_refs_map")) {
                                    c53875Qhm.A09 = AbstractC50866Og1.A0Z(abstractC78133k5, c4mv, C38151ky.A03(String.class), TextAudioMVAFileRefs.class);
                                    break;
                                }
                                break;
                            case -529233281:
                                if (strA0q.equals("video_trim_params")) {
                                    c53875Qhm.A03 = (VideoTrimParams) AbstractC39481nm.A03(abstractC78133k5, c4mv, VideoTrimParams.class);
                                    break;
                                }
                                break;
                            case -442600080:
                                if (strA0q.equals("suggested_music_track_params")) {
                                    c53875Qhm.A02 = (MusicTrackParams) AbstractC39481nm.A03(abstractC78133k5, c4mv, MusicTrackParams.class);
                                    break;
                                }
                                break;
                            case -308025489:
                                if (strA0q.equals("audio_description_audio_track_params")) {
                                    c53875Qhm.A04 = (AudioTrackParams) AbstractC39481nm.A03(abstractC78133k5, c4mv, AudioTrackParams.class);
                                    break;
                                }
                                break;
                            case -167584494:
                                if (strA0q.equals("is_video_muted")) {
                                    c53875Qhm.A0D = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -25092706:
                                if (strA0q.equals(AbstractC44809L6o.A00(162))) {
                                    c53875Qhm.A0B = AbstractC50866Og1.A0k(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 155868238:
                                if (strA0q.equals("audio_enhancement_adjustment_amount")) {
                                    c53875Qhm.A0A = AbstractC50866Og1.A0k(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 478374612:
                                if (strA0q.equals("music_track_params")) {
                                    c53875Qhm.A01 = (MusicTrackParams) AbstractC39481nm.A03(abstractC78133k5, c4mv, MusicTrackParams.class);
                                    break;
                                }
                                break;
                            case 880326409:
                                if (strA0q.equals("audio_caption_sticker_preview_info")) {
                                    c53875Qhm.A00 = (InspirationCaptionStickerInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationCaptionStickerInfo.class);
                                    break;
                                }
                                break;
                            case 1018381825:
                                if (strA0q.equals("voice_over_audio_track_params")) {
                                    c53875Qhm.A06 = (AudioTrackParams) AbstractC39481nm.A03(abstractC78133k5, c4mv, AudioTrackParams.class);
                                    break;
                                }
                                break;
                            case 1171396330:
                                if (strA0q.equals(AbstractC44809L6o.A00(130))) {
                                    c53875Qhm.A0E = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1314629263:
                                if (strA0q.equals("tts_audio_track_params")) {
                                    c53875Qhm.A05 = (AudioTrackParams) AbstractC39481nm.A03(abstractC78133k5, c4mv, AudioTrackParams.class);
                                    break;
                                }
                                break;
                            case 1599778305:
                                if (strA0q.equals("audio_descriptions_file_refs_map")) {
                                    c53875Qhm.A07 = AbstractC50866Og1.A0Z(abstractC78133k5, c4mv, C38151ky.A03(String.class), TextAudioMVAFileRefs.class);
                                    break;
                                }
                                break;
                            case 1633935847:
                                if (strA0q.equals("mute_video_volume_override")) {
                                    c53875Qhm.A0F = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 2103805808:
                                if (strA0q.equals("audio_transcription_locale")) {
                                    c53875Qhm.A0C = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationVideoEditingData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationVideoEditingData(c53875Qhm);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationVideoEditingData inspirationVideoEditingData = (InspirationVideoEditingData) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationVideoEditingData.A00, "audio_caption_sticker_preview_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationVideoEditingData.A04, "audio_description_audio_track_params");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationVideoEditingData.A07, "audio_descriptions_file_refs_map");
            AbstractC39481nm.A0B(c4mk, inspirationVideoEditingData.A0A, "audio_enhancement_adjustment_amount");
            AbstractC39481nm.A0E(c4mk, "audio_transcription_locale", inspirationVideoEditingData.A0C);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationVideoEditingData.A08, "audio_transcription_params");
            boolean z = inspirationVideoEditingData.A0D;
            c4mk.A16("is_video_muted");
            c4mk.A1D(z);
            String strA00 = AbstractC44809L6o.A00(130);
            boolean z2 = inspirationVideoEditingData.A0E;
            c4mk.A16(strA00);
            c4mk.A1D(z2);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationVideoEditingData.A01, "music_track_params");
            boolean z3 = inspirationVideoEditingData.A0F;
            c4mk.A16("mute_video_volume_override");
            c4mk.A1D(z3);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationVideoEditingData.A02, "suggested_music_track_params");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationVideoEditingData.A09, "text_transcripts_file_refs_map");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationVideoEditingData.A05, "tts_audio_track_params");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationVideoEditingData.A03, "video_trim_params");
            AbstractC39481nm.A0B(c4mk, inspirationVideoEditingData.A0B, AbstractC44809L6o.A00(162));
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationVideoEditingData.A06, "voice_over_audio_track_params");
            c4mk.A0j();
        }
    }

    public InspirationVideoEditingData(C53875Qhm c53875Qhm) {
        this.A00 = c53875Qhm.A00;
        this.A04 = c53875Qhm.A04;
        this.A07 = c53875Qhm.A07;
        this.A0A = c53875Qhm.A0A;
        this.A0C = c53875Qhm.A0C;
        ImmutableMap immutableMap = c53875Qhm.A08;
        C2N6.A07(immutableMap, "audioTranscriptionParams");
        this.A08 = immutableMap;
        this.A0D = c53875Qhm.A0D;
        this.A0E = c53875Qhm.A0E;
        this.A01 = c53875Qhm.A01;
        this.A0F = c53875Qhm.A0F;
        this.A02 = c53875Qhm.A02;
        this.A09 = c53875Qhm.A09;
        this.A05 = c53875Qhm.A05;
        this.A03 = c53875Qhm.A03;
        this.A0B = c53875Qhm.A0B;
        this.A06 = c53875Qhm.A06;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static C53875Qhm A00(InterfaceC56039Run interfaceC56039Run) {
        return interfaceC56039Run != null ? new C53875Qhm(interfaceC56039Run) : new C53875Qhm();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationVideoEditingData) {
                InspirationVideoEditingData inspirationVideoEditingData = (InspirationVideoEditingData) obj;
                if (!C24750yX.areEqual(this.A00, inspirationVideoEditingData.A00) || !C24750yX.areEqual(this.A04, inspirationVideoEditingData.A04) || !C24750yX.areEqual(this.A07, inspirationVideoEditingData.A07) || !C24750yX.areEqual(this.A0A, inspirationVideoEditingData.A0A) || !C24750yX.areEqual(this.A0C, inspirationVideoEditingData.A0C) || !C24750yX.areEqual(this.A08, inspirationVideoEditingData.A08) || this.A0D != inspirationVideoEditingData.A0D || this.A0E != inspirationVideoEditingData.A0E || !C24750yX.areEqual(this.A01, inspirationVideoEditingData.A01) || this.A0F != inspirationVideoEditingData.A0F || !C24750yX.areEqual(this.A02, inspirationVideoEditingData.A02) || !C24750yX.areEqual(this.A09, inspirationVideoEditingData.A09) || !C24750yX.areEqual(this.A05, inspirationVideoEditingData.A05) || !C24750yX.areEqual(this.A03, inspirationVideoEditingData.A03) || !C24750yX.areEqual(this.A0B, inspirationVideoEditingData.A0B) || !C24750yX.areEqual(this.A06, inspirationVideoEditingData.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A06, C2N6.A04(this.A0B, C2N6.A04(this.A03, C2N6.A04(this.A05, C2N6.A04(this.A09, C2N6.A04(this.A02, C2N6.A02(C2N6.A04(this.A01, C2N6.A02(C2N6.A02(C2N6.A04(this.A08, C2N6.A04(this.A0C, C2N6.A04(this.A0A, C2N6.A04(this.A07, C2N6.A04(this.A04, C2N6.A03(this.A00)))))), this.A0D), this.A0E)), this.A0F)))))));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("InspirationVideoEditingData{audioCaptionStickerPreviewInfo=");
        sbA0k.append(this.A00);
        sbA0k.append(", audioDescriptionAudioTrackParams=");
        sbA0k.append(this.A04);
        sbA0k.append(", audioDescriptionsFileRefsMap=");
        sbA0k.append(this.A07);
        sbA0k.append(", audioEnhancementAdjustmentAmount=");
        sbA0k.append(this.A0A);
        sbA0k.append(", audioTranscriptionLocale=");
        sbA0k.append(this.A0C);
        sbA0k.append(", audioTranscriptionParams=");
        sbA0k.append(this.A08);
        sbA0k.append(", isVideoMuted=");
        sbA0k.append(this.A0D);
        sbA0k.append(AbstractC44809L6o.A00(173));
        sbA0k.append(this.A0E);
        sbA0k.append(", musicTrackParams=");
        sbA0k.append(this.A01);
        sbA0k.append(", muteVideoVolumeOverride=");
        sbA0k.append(this.A0F);
        sbA0k.append(", suggestedMusicTrackParams=");
        sbA0k.append(this.A02);
        sbA0k.append(", textTranscriptsFileRefsMap=");
        sbA0k.append(this.A09);
        sbA0k.append(", ttsAudioTrackParams=");
        sbA0k.append(this.A05);
        sbA0k.append(", videoTrimParams=");
        sbA0k.append(this.A03);
        sbA0k.append(AbstractC44809L6o.A00(178));
        sbA0k.append(this.A0B);
        sbA0k.append(", voiceOverAudioTrackParams=");
        return AbstractC165637oT.A0v(this.A06, sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        InspirationCaptionStickerInfo inspirationCaptionStickerInfo = this.A00;
        if (inspirationCaptionStickerInfo == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            inspirationCaptionStickerInfo.writeToParcel(parcel, i);
        }
        AudioTrackParams audioTrackParams = this.A04;
        if (audioTrackParams == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            audioTrackParams.writeToParcel(parcel, i);
        }
        ImmutableMap immutableMap = this.A07;
        if (immutableMap == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C4GG c4ggA0Y = ECJ.A0Y(parcel, immutableMap);
            while (c4ggA0Y.hasNext()) {
                ((TextAudioMVAFileRefs) ECL.A0B(parcel, c4ggA0Y)).writeToParcel(parcel, i);
            }
        }
        AbstractC50866Og1.A13(parcel, this.A0A);
        C18P.A10(parcel, this.A0C);
        C4GG c4ggA0Y2 = ECJ.A0Y(parcel, this.A08);
        while (c4ggA0Y2.hasNext()) {
            ((AudioTranscriptionParam) ECL.A0B(parcel, c4ggA0Y2)).writeToParcel(parcel, i);
        }
        parcel.writeInt(this.A0D ? 1 : 0);
        parcel.writeInt(this.A0E ? 1 : 0);
        AbstractC50866Og1.A10(parcel, this.A01, i);
        parcel.writeInt(this.A0F ? 1 : 0);
        AbstractC50866Og1.A10(parcel, this.A02, i);
        ImmutableMap immutableMap2 = this.A09;
        if (immutableMap2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C4GG c4ggA0Y3 = ECJ.A0Y(parcel, immutableMap2);
            while (c4ggA0Y3.hasNext()) {
                ((TextAudioMVAFileRefs) ECL.A0B(parcel, c4ggA0Y3)).writeToParcel(parcel, i);
            }
        }
        AudioTrackParams audioTrackParams2 = this.A05;
        if (audioTrackParams2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            audioTrackParams2.writeToParcel(parcel, i);
        }
        AbstractC50866Og1.A11(parcel, this.A03, i);
        AbstractC50866Og1.A13(parcel, this.A0B);
        AudioTrackParams audioTrackParams3 = this.A06;
        if (audioTrackParams3 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            audioTrackParams3.writeToParcel(parcel, i);
        }
    }
}
