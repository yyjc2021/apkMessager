package com.facebook.photos.creativeediting.model.audio;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC165647oU;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC50862Ofx;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C44888LAh;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes9.dex */
public final class AudioClip implements Parcelable {
    public static final Parcelable.Creator CREATOR = C44888LAh.A00(74);
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public String A04;
    public String A05;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:45:0x001a A[Catch: Exception -> 0x008b, TryCatch #0 {Exception -> 0x008b, blocks: (B:41:0x0007, B:43:0x000f, B:44:0x0017, B:45:0x001a, B:49:0x0026, B:51:0x002e, B:52:0x0038, B:54:0x0043, B:55:0x0048, B:57:0x0051, B:58:0x005c, B:60:0x0065, B:61:0x006a, B:63:0x0072, B:64:0x0077, B:66:0x0080, B:46:0x001d), top: B:72:0x0007 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            int iA1y = 0;
            int iA1y2 = 0;
            String strA04 = "";
            int iA1y3 = -1;
            int iA1y4 = -1;
            String strA042 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1316408056:
                                if (!strA1q.equals("file_path")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA04, "filePath");
                                    break;
                                }
                            case -557632268:
                                if (strA1q.equals(AbstractC50862Ofx.A00(5))) {
                                    iA1y = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -538310583:
                                if (strA1q.equals("unique_id")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA042, "uniqueId");
                                    break;
                                }
                                break;
                            case 515730079:
                                if (strA1q.equals("trimmed_end_time_ms")) {
                                    iA1y3 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 1106770299:
                                if (strA1q.equals("start_time_ms")) {
                                    iA1y2 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 1815834726:
                                if (strA1q.equals("trimmed_start_time_ms")) {
                                    iA1y4 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, AudioClip.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new AudioClip(strA04, strA042, iA1y, iA1y2, iA1y3, iA1y4);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            AudioClip audioClip = (AudioClip) obj;
            c4mk.A0m();
            String strA00 = AbstractC50862Ofx.A00(5);
            int i = audioClip.A00;
            c4mk.A16(strA00);
            c4mk.A0q(i);
            AbstractC39481nm.A0E(c4mk, "file_path", audioClip.A04);
            int i2 = audioClip.A01;
            c4mk.A16("start_time_ms");
            c4mk.A0q(i2);
            int i3 = audioClip.A02;
            c4mk.A16("trimmed_end_time_ms");
            c4mk.A0q(i3);
            int i4 = audioClip.A03;
            c4mk.A16("trimmed_start_time_ms");
            c4mk.A0q(i4);
            AbstractC39481nm.A0E(c4mk, "unique_id", audioClip.A05);
            c4mk.A0j();
        }
    }

    public AudioClip(String str, String str2, int i, int i2, int i3, int i4) {
        this.A00 = i;
        C2N6.A07(str, "filePath");
        this.A04 = str;
        this.A01 = i2;
        this.A02 = i3;
        this.A03 = i4;
        C2N6.A07(str2, "uniqueId");
        this.A05 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AudioClip) {
                AudioClip audioClip = (AudioClip) obj;
                if (this.A00 != audioClip.A00 || !C24750yX.areEqual(this.A04, audioClip.A04) || this.A01 != audioClip.A01 || this.A02 != audioClip.A02 || this.A03 != audioClip.A03 || !C24750yX.areEqual(this.A05, audioClip.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A05, (((((C2N6.A04(this.A04, this.A00 + 31) * 31) + this.A01) * 31) + this.A02) * 31) + this.A03);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AudioClip{endTimeMs=");
        sbA0k.append(this.A00);
        sbA0k.append(", filePath=");
        sbA0k.append(this.A04);
        sbA0k.append(", startTimeMs=");
        sbA0k.append(this.A01);
        sbA0k.append(", trimmedEndTimeMs=");
        sbA0k.append(this.A02);
        sbA0k.append(", trimmedStartTimeMs=");
        sbA0k.append(this.A03);
        sbA0k.append(", uniqueId=");
        return AbstractC165647oU.A0b(this.A05, sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00);
        parcel.writeString(this.A04);
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A02);
        parcel.writeInt(this.A03);
        parcel.writeString(this.A05);
    }
}
