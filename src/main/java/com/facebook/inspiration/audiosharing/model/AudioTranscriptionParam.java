package com.facebook.inspiration.audiosharing.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54144QqG;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class AudioTranscriptionParam implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(34);
    public ImmutableList A00;
    public ImmutableList A01;
    public String A02;
    public boolean A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001e A[Catch: Exception -> 0x0091, TryCatch #0 {Exception -> 0x0091, blocks: (B:3:0x000b, B:5:0x0013, B:6:0x001b, B:7:0x001e, B:11:0x002a, B:13:0x0032, B:14:0x0037, B:16:0x003f, B:17:0x004b, B:19:0x0053, B:20:0x005d, B:22:0x0065, B:8:0x0021), top: B:28:0x000b }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            boolean zA1S = false;
            ImmutableList immutableListM410of = ImmutableList.m410of();
            ImmutableList immutableListM410of2 = ImmutableList.m410of();
            String strA04 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1831719139:
                                if (!strA0q.equals("character_based")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                            case -1793753521:
                                if (strA0q.equals("original_transcriptions")) {
                                    immutableListM410of2 = AbstractC39481nm.A01(abstractC78133k5, c4mv, AudioTranscriptionTokenParam.class);
                                    C2N6.A07(immutableListM410of2, "originalTranscriptions");
                                    break;
                                }
                                break;
                            case 961120293:
                                if (strA0q.equals("shortwave_id")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA04, "shortwaveId");
                                    break;
                                }
                                break;
                            case 1508227472:
                                if (strA0q.equals("detailed_transcriptions")) {
                                    immutableListM410of = AbstractC39481nm.A01(abstractC78133k5, c4mv, AudioTranscriptionTokenParam.class);
                                    C2N6.A07(immutableListM410of, "detailedTranscriptions");
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, AudioTranscriptionParam.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            AudioTranscriptionParam audioTranscriptionParam = new AudioTranscriptionParam();
            audioTranscriptionParam.A03 = zA1S;
            C2N6.A07(immutableListM410of, "detailedTranscriptions");
            audioTranscriptionParam.A00 = immutableListM410of;
            C2N6.A07(immutableListM410of2, "originalTranscriptions");
            audioTranscriptionParam.A01 = immutableListM410of2;
            C2N6.A07(strA04, "shortwaveId");
            audioTranscriptionParam.A02 = strA04;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return audioTranscriptionParam;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            AudioTranscriptionParam audioTranscriptionParam = (AudioTranscriptionParam) obj;
            c4mk.A0m();
            boolean z = audioTranscriptionParam.A03;
            c4mk.A16("character_based");
            c4mk.A1D(z);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "detailed_transcriptions", audioTranscriptionParam.A00);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "original_transcriptions", audioTranscriptionParam.A01);
            AbstractC39481nm.A0E(c4mk, "shortwave_id", audioTranscriptionParam.A02);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AudioTranscriptionParam) {
                AudioTranscriptionParam audioTranscriptionParam = (AudioTranscriptionParam) obj;
                if (this.A03 != audioTranscriptionParam.A03 || !C24750yX.areEqual(this.A00, audioTranscriptionParam.A00) || !C24750yX.areEqual(this.A01, audioTranscriptionParam.A01) || !C24750yX.areEqual(this.A02, audioTranscriptionParam.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A04(this.A00, C2N6.A05(this.A03))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A03 ? 1 : 0);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A00);
        while (c4ggA0a.hasNext()) {
            parcel.writeParcelable((AudioTranscriptionTokenParam) c4ggA0a.next(), i);
        }
        C4GG c4ggA0a2 = C18P.A0a(parcel, this.A01);
        while (c4ggA0a2.hasNext()) {
            parcel.writeParcelable((AudioTranscriptionTokenParam) c4ggA0a2.next(), i);
        }
        parcel.writeString(this.A02);
    }
}
