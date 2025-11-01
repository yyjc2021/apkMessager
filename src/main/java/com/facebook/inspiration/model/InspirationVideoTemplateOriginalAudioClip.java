package com.facebook.inspiration.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54144QqG;
import p000X.ECK;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationVideoTemplateOriginalAudioClip implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(93);
    public int A00;
    public int A01;
    public String A02;
    public String A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0018 A[Catch: Exception -> 0x0068, TryCatch #0 {Exception -> 0x0068, blocks: (B:3:0x0005, B:5:0x000d, B:6:0x0015, B:7:0x0018, B:11:0x0024, B:13:0x002c, B:14:0x0031, B:16:0x0039, B:17:0x0043, B:19:0x004b, B:20:0x0050, B:22:0x0058, B:8:0x001b), top: B:28:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            int iA1y = 0;
            int iA1y2 = 0;
            String strA04 = "";
            String strA042 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1934549882:
                                if (!strA0q.equals("durations_ms")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    iA1y = abstractC78133k5.A1y();
                                    break;
                                }
                            case 6749434:
                                if (strA0q.equals("media_u_r_l")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA042, "mediaURL");
                                    break;
                                }
                                break;
                            case 1106770299:
                                if (strA0q.equals("start_time_ms")) {
                                    iA1y2 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 2140775219:
                                if (strA0q.equals("media_i_d")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA04, "mediaID");
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationVideoTemplateOriginalAudioClip.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationVideoTemplateOriginalAudioClip(iA1y, strA04, strA042, iA1y2);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationVideoTemplateOriginalAudioClip inspirationVideoTemplateOriginalAudioClip = (InspirationVideoTemplateOriginalAudioClip) obj;
            c4mk.A0m();
            int i = inspirationVideoTemplateOriginalAudioClip.A00;
            c4mk.A16("durations_ms");
            c4mk.A0q(i);
            AbstractC39481nm.A0E(c4mk, "media_i_d", inspirationVideoTemplateOriginalAudioClip.A02);
            AbstractC39481nm.A0E(c4mk, "media_u_r_l", inspirationVideoTemplateOriginalAudioClip.A03);
            ECK.A1W(c4mk, "start_time_ms", inspirationVideoTemplateOriginalAudioClip.A01);
        }
    }

    public InspirationVideoTemplateOriginalAudioClip(int i, String str, String str2, int i2) {
        this.A00 = i;
        C2N6.A07(str, "mediaID");
        this.A02 = str;
        C2N6.A07(str2, "mediaURL");
        this.A03 = str2;
        this.A01 = i2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationVideoTemplateOriginalAudioClip) {
                InspirationVideoTemplateOriginalAudioClip inspirationVideoTemplateOriginalAudioClip = (InspirationVideoTemplateOriginalAudioClip) obj;
                if (this.A00 != inspirationVideoTemplateOriginalAudioClip.A00 || !C24750yX.areEqual(this.A02, inspirationVideoTemplateOriginalAudioClip.A02) || !C24750yX.areEqual(this.A03, inspirationVideoTemplateOriginalAudioClip.A03) || this.A01 != inspirationVideoTemplateOriginalAudioClip.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C2N6.A04(this.A03, C2N6.A04(this.A02, this.A00 + 31)) * 31) + this.A01;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00);
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
        parcel.writeInt(this.A01);
    }
}
