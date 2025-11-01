package com.facebook.video.creativeediting.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.location.platform.api.Location;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC36440HSv;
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
import p000X.C51248OoS;
import p000X.ECK;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class ClipMetaData implements Parcelable {
    public static final Parcelable.Creator CREATOR = C51248OoS.A00(77);
    public double A00;
    public float A01;
    public ImmutableList A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public boolean A08;
    public boolean A09;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:57:0x001e A[Catch: Exception -> 0x00b8, TryCatch #0 {Exception -> 0x00b8, blocks: (B:53:0x000b, B:55:0x0013, B:56:0x001b, B:57:0x001e, B:61:0x002b, B:63:0x0033, B:64:0x0038, B:66:0x0040, B:67:0x0045, B:69:0x004d, B:70:0x0052, B:72:0x005a, B:73:0x005f, B:75:0x0067, B:76:0x006c, B:78:0x0075, B:79:0x007a, B:81:0x0082, B:82:0x0087, B:84:0x0090, B:85:0x0095, B:87:0x009d, B:88:0x00a2, B:90:0x00aa, B:58:0x0021), top: B:96:0x000b }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            ImmutableList immutableListA01 = null;
            boolean zA1S = false;
            boolean zA1S2 = false;
            String strA042 = null;
            String strA043 = null;
            String strA044 = null;
            float fA1e = 0.0f;
            String strA045 = null;
            double dA12 = 0.0d;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1833928446:
                                if (!strA0q.equals("effects")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    immutableListA01 = AbstractC39481nm.A01(abstractC78133k5, c4mv, ClipEffectMeta.class);
                                    break;
                                }
                            case -1373602760:
                                if (strA0q.equals("is_camera_front_face")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -934799816:
                                if (strA0q.equals("video_description")) {
                                    strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -482270773:
                                if (strA0q.equals("device_serial_number")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -209702102:
                                if (strA0q.equals("video_length")) {
                                    dA12 = abstractC78133k5.A12();
                                    break;
                                }
                                break;
                            case -167584494:
                                if (strA0q.equals("is_video_muted")) {
                                    zA1S2 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 109641799:
                                if (strA0q.equals(Location.SPEED)) {
                                    fA1e = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 166857942:
                                if (strA0q.equals("media_source")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 226484026:
                                if (strA0q.equals("photo_maker_note")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1939875509:
                                if (strA0q.equals("media_type")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ClipMetaData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new ClipMetaData(immutableListA01, strA04, strA042, strA043, strA044, strA045, dA12, fA1e, zA1S, zA1S2);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ClipMetaData clipMetaData = (ClipMetaData) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "device_serial_number", clipMetaData.A03);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "effects", clipMetaData.A02);
            boolean z = clipMetaData.A08;
            c4mk.A16("is_camera_front_face");
            c4mk.A1D(z);
            boolean z2 = clipMetaData.A09;
            c4mk.A16("is_video_muted");
            c4mk.A1D(z2);
            AbstractC39481nm.A0E(c4mk, "media_source", clipMetaData.A04);
            AbstractC39481nm.A0E(c4mk, "media_type", clipMetaData.A05);
            AbstractC39481nm.A0E(c4mk, "photo_maker_note", clipMetaData.A06);
            float f = clipMetaData.A01;
            c4mk.A16(Location.SPEED);
            c4mk.A0p(f);
            AbstractC39481nm.A0E(c4mk, "video_description", clipMetaData.A07);
            double d = clipMetaData.A00;
            c4mk.A16("video_length");
            c4mk.A0o(d);
            c4mk.A0j();
        }
    }

    public ClipMetaData(ImmutableList immutableList, String str, String str2, String str3, String str4, String str5, double d, float f, boolean z, boolean z2) {
        this.A03 = str;
        this.A02 = immutableList;
        this.A08 = z;
        this.A09 = z2;
        this.A04 = str2;
        this.A05 = str3;
        this.A06 = str4;
        this.A01 = f;
        this.A07 = str5;
        this.A00 = d;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ClipMetaData) {
                ClipMetaData clipMetaData = (ClipMetaData) obj;
                if (!C24750yX.areEqual(this.A03, clipMetaData.A03) || !C24750yX.areEqual(this.A02, clipMetaData.A02) || this.A08 != clipMetaData.A08 || this.A09 != clipMetaData.A09 || !C24750yX.areEqual(this.A04, clipMetaData.A04) || !C24750yX.areEqual(this.A05, clipMetaData.A05) || !C24750yX.areEqual(this.A06, clipMetaData.A06) || this.A01 != clipMetaData.A01 || !C24750yX.areEqual(this.A07, clipMetaData.A07) || this.A00 != clipMetaData.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A00(this.A00, C2N6.A04(this.A07, AbstractC36440HSv.A05(C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A02(C2N6.A02(C2N6.A04(this.A02, C2N6.A03(this.A03)), this.A08), this.A09)))), this.A01)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A03);
        ImmutableList immutableList = this.A02;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                parcel.writeParcelable((ClipEffectMeta) c4ggA16.next(), i);
            }
        }
        parcel.writeInt(this.A08 ? 1 : 0);
        parcel.writeInt(this.A09 ? 1 : 0);
        C18P.A10(parcel, this.A04);
        C18P.A10(parcel, this.A05);
        C18P.A10(parcel, this.A06);
        parcel.writeFloat(this.A01);
        C18P.A10(parcel, this.A07);
        parcel.writeDouble(this.A00);
    }
}
