package com.facebook.composer.stories.camerarollinspiration.suggestions.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.proxygen.TraceFieldType;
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
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECH;
import p000X.ECK;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class PrivacyTextWithEntitiesData implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(27);
    public int A00;
    public int A01;
    public ImmutableList A02;
    public String A03;
    public String A04;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0019 A[Catch: Exception -> 0x008b, TryCatch #0 {Exception -> 0x008b, blocks: (B:3:0x0006, B:5:0x000e, B:6:0x0016, B:7:0x0019, B:11:0x0025, B:13:0x002d, B:14:0x0034, B:16:0x003d, B:17:0x0042, B:19:0x004b, B:20:0x0050, B:22:0x0059, B:23:0x005e, B:25:0x0067, B:8:0x001c), top: B:31:0x0006 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            ImmutableList immutableListA01 = null;
            int iA1y = 0;
            int iA1y2 = 0;
            String strA0z = "";
            String strA0z2 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1185250696:
                                if (!strA0q.equals("images")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    immutableListA01 = AbstractC39481nm.A01(abstractC78133k5, c4mv, PrivacyTextWithEntitiesImageData.class);
                                    break;
                                }
                            case 116076:
                                if (strA0q.equals(TraceFieldType.Uri)) {
                                    strA0z2 = ECH.A0z(abstractC78133k5, TraceFieldType.Uri);
                                    break;
                                }
                                break;
                            case 3556653:
                                if (strA0q.equals("text")) {
                                    strA0z = ECH.A0z(abstractC78133k5, "text");
                                    break;
                                }
                                break;
                            case 1203813160:
                                if (strA0q.equals("uri_span_length")) {
                                    iA1y = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 1290396885:
                                if (strA0q.equals("uri_span_offset")) {
                                    iA1y2 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, PrivacyTextWithEntitiesData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            PrivacyTextWithEntitiesData privacyTextWithEntitiesData = new PrivacyTextWithEntitiesData();
            privacyTextWithEntitiesData.A02 = immutableListA01;
            C2N6.A07(strA0z, "text");
            privacyTextWithEntitiesData.A03 = strA0z;
            C2N6.A07(strA0z2, TraceFieldType.Uri);
            privacyTextWithEntitiesData.A04 = strA0z2;
            privacyTextWithEntitiesData.A00 = iA1y;
            privacyTextWithEntitiesData.A01 = iA1y2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return privacyTextWithEntitiesData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            PrivacyTextWithEntitiesData privacyTextWithEntitiesData = (PrivacyTextWithEntitiesData) obj;
            c4mk.A0m();
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "images", privacyTextWithEntitiesData.A02);
            AbstractC39481nm.A0E(c4mk, "text", privacyTextWithEntitiesData.A03);
            AbstractC39481nm.A0E(c4mk, TraceFieldType.Uri, privacyTextWithEntitiesData.A04);
            int i = privacyTextWithEntitiesData.A00;
            c4mk.A16("uri_span_length");
            c4mk.A0q(i);
            ECK.A1W(c4mk, "uri_span_offset", privacyTextWithEntitiesData.A01);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PrivacyTextWithEntitiesData) {
                PrivacyTextWithEntitiesData privacyTextWithEntitiesData = (PrivacyTextWithEntitiesData) obj;
                if (!C24750yX.areEqual(this.A02, privacyTextWithEntitiesData.A02) || !C24750yX.areEqual(this.A03, privacyTextWithEntitiesData.A03) || !C24750yX.areEqual(this.A04, privacyTextWithEntitiesData.A04) || this.A00 != privacyTextWithEntitiesData.A00 || this.A01 != privacyTextWithEntitiesData.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A03(this.A02))) * 31) + this.A00) * 31) + this.A01;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        ImmutableList immutableList = this.A02;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                parcel.writeParcelable((PrivacyTextWithEntitiesImageData) c4ggA16.next(), i);
            }
        }
        parcel.writeString(this.A03);
        parcel.writeString(this.A04);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
    }
}
