package com.facebook.inspiration.model;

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
public final class InspirationVideoTemplateAudioTrack implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(91);
    public ImmutableList A00;
    public ImmutableList A01;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:19:0x0053 A[Catch: Exception -> 0x006e, TRY_LEAVE, TryCatch #0 {Exception -> 0x006e, blocks: (B:3:0x0008, B:5:0x0010, B:13:0x0037, B:15:0x003f, B:19:0x0053, B:10:0x0023, B:12:0x002b, B:16:0x004a), top: B:25:0x0008 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            ImmutableList immutableListM410of = ImmutableList.m410of();
            ImmutableList immutableListM410of2 = ImmutableList.m410of();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != -1224521120) {
                            if (iHashCode == 2004272140 && strA0q.equals("original_audio_clips")) {
                                immutableListM410of2 = AbstractC39481nm.A01(abstractC78133k5, c4mv, InspirationVideoTemplateOriginalAudioClip.class);
                                C2N6.A07(immutableListM410of2, "originalAudioClips");
                            } else {
                                abstractC78133k5.A2B();
                            }
                        } else if (strA0q.equals("music_audio_clips")) {
                            immutableListM410of = AbstractC39481nm.A01(abstractC78133k5, c4mv, InspirationVideoTemplateMusicAudioClip.class);
                            C2N6.A07(immutableListM410of, "musicAudioClips");
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationVideoTemplateAudioTrack.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            InspirationVideoTemplateAudioTrack inspirationVideoTemplateAudioTrack = new InspirationVideoTemplateAudioTrack();
            C2N6.A07(immutableListM410of, "musicAudioClips");
            inspirationVideoTemplateAudioTrack.A00 = immutableListM410of;
            C2N6.A07(immutableListM410of2, "originalAudioClips");
            inspirationVideoTemplateAudioTrack.A01 = immutableListM410of2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return inspirationVideoTemplateAudioTrack;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationVideoTemplateAudioTrack inspirationVideoTemplateAudioTrack = (InspirationVideoTemplateAudioTrack) obj;
            c4mk.A0m();
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "music_audio_clips", inspirationVideoTemplateAudioTrack.A00);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "original_audio_clips", inspirationVideoTemplateAudioTrack.A01);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationVideoTemplateAudioTrack) {
                InspirationVideoTemplateAudioTrack inspirationVideoTemplateAudioTrack = (InspirationVideoTemplateAudioTrack) obj;
                if (!C24750yX.areEqual(this.A00, inspirationVideoTemplateAudioTrack.A00) || !C24750yX.areEqual(this.A01, inspirationVideoTemplateAudioTrack.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A03(this.A00));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C4GG c4ggA0a = C18P.A0a(parcel, this.A00);
        while (c4ggA0a.hasNext()) {
            parcel.writeParcelable((InspirationVideoTemplateMusicAudioClip) c4ggA0a.next(), i);
        }
        C4GG c4ggA0a2 = C18P.A0a(parcel, this.A01);
        while (c4ggA0a2.hasNext()) {
            parcel.writeParcelable((InspirationVideoTemplateOriginalAudioClip) c4ggA0a2.next(), i);
        }
    }
}
