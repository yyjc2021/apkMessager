package com.facebook.photos.creativeediting.model.audio;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC36440HSv;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44814L6t;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C44888LAh;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.ECK;
import p000X.EnumC39391nP;
import p000X.NFJ;
import p000X.OZH;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes9.dex */
public final class AudioTrackParams implements Parcelable, OZH {
    public static final Parcelable.Creator CREATOR = C44888LAh.A00(75);
    public float A00;
    public int A01;
    public int A02;
    public ImmutableList A03;
    public String A04;
    public boolean A05;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0018 A[Catch: Exception -> 0x0088, TryCatch #0 {Exception -> 0x0088, blocks: (B:3:0x0005, B:5:0x000d, B:6:0x0015, B:7:0x0018, B:11:0x0024, B:13:0x002c, B:14:0x0033, B:16:0x003c, B:17:0x0043, B:19:0x004b, B:20:0x0055, B:22:0x005d, B:23:0x0064, B:25:0x006c, B:26:0x0073, B:28:0x007b, B:8:0x001b), top: B:34:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            NFJ nfj = new NFJ();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -478065615:
                                if (!strA1q.equals("duration_ms")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    nfj.A02 = abstractC78133k5.A1y();
                                    break;
                                }
                            case 355127063:
                                if (strA1q.equals("audio_track_params_source")) {
                                    nfj.A01 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 481084080:
                                if (strA1q.equals("stitched_audio_file_path")) {
                                    nfj.A04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 769985914:
                                if (strA1q.equals("audio_clips")) {
                                    nfj.A00(AbstractC39481nm.A01(abstractC78133k5, c4mv, AudioClip.class));
                                    break;
                                }
                                break;
                            case 861613658:
                                if (strA1q.equals("volume_adjustment_in_d_b")) {
                                    nfj.A00 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 1171396330:
                                if (strA1q.equals("is_volume_manually_adjusted")) {
                                    nfj.A05 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, AudioTrackParams.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new AudioTrackParams(nfj);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            AudioTrackParams audioTrackParams = (AudioTrackParams) obj;
            c4mk.A0m();
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "audio_clips", audioTrackParams.A03);
            int i = audioTrackParams.A01;
            c4mk.A16("audio_track_params_source");
            c4mk.A0q(i);
            int i2 = audioTrackParams.A02;
            c4mk.A16("duration_ms");
            c4mk.A0q(i2);
            boolean z = audioTrackParams.A05;
            c4mk.A16("is_volume_manually_adjusted");
            c4mk.A1D(z);
            AbstractC39481nm.A0E(c4mk, "stitched_audio_file_path", audioTrackParams.A04);
            AbstractC44814L6t.A1M(c4mk, "volume_adjustment_in_d_b", audioTrackParams.A00);
        }
    }

    public AudioTrackParams(NFJ nfj) {
        ImmutableList immutableList = nfj.A03;
        C2N6.A07(immutableList, "audioClips");
        this.A03 = immutableList;
        this.A01 = nfj.A01;
        this.A02 = nfj.A02;
        this.A05 = nfj.A05;
        this.A04 = nfj.A04;
        this.A00 = nfj.A00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AudioTrackParams) {
                AudioTrackParams audioTrackParams = (AudioTrackParams) obj;
                if (!C24750yX.areEqual(this.A03, audioTrackParams.A03) || this.A01 != audioTrackParams.A01 || this.A02 != audioTrackParams.A02 || this.A05 != audioTrackParams.A05 || !C24750yX.areEqual(this.A04, audioTrackParams.A04) || this.A00 != audioTrackParams.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36440HSv.A05(C2N6.A04(this.A04, C2N6.A02((((C2N6.A03(this.A03) * 31) + this.A01) * 31) + this.A02, this.A05)), this.A00);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C4GG c4ggA0a = C18P.A0a(parcel, this.A03);
        while (c4ggA0a.hasNext()) {
            parcel.writeParcelable((AudioClip) c4ggA0a.next(), i);
        }
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A02);
        parcel.writeInt(this.A05 ? 1 : 0);
        ECK.A1N(parcel, this.A04);
        parcel.writeFloat(this.A00);
    }
}
