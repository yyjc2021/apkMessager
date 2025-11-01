package com.meta.images.metadata.gen_ai.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.mapbox.mapboxsdk.style.layers.Property;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C42123Jvq;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.EnumC39391nP;
import p000X.JUU;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes8.dex */
public final class ImageUploadProvenanceMetadata implements Parcelable {
    public static final Parcelable.Creator CREATOR = C42123Jvq.A00(20);
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:24:0x005f A[Catch: Exception -> 0x0069, TRY_LEAVE, TryCatch #0 {Exception -> 0x0069, blocks: (B:3:0x0005, B:5:0x000d, B:18:0x0048, B:20:0x0050, B:24:0x005f, B:12:0x0025, B:14:0x002d, B:15:0x0034, B:17:0x003c, B:21:0x0056), top: B:30:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            JUU juu = new JUU();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        int iA03 = ECG.A03(abstractC78133k5, strA1q);
                        if (iA03 != -2000653672) {
                            if (iA03 != -896505829) {
                                if (iA03 == -785478612 && strA1q.equals("is_gen_ai")) {
                                    juu.A08 = abstractC78133k5.A1S();
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA1q.equals(Property.SYMBOL_Z_ORDER_SOURCE)) {
                                juu.A05 = AbstractC39481nm.A04(abstractC78133k5);
                            }
                        } else if (strA1q.equals("provenance_type")) {
                            String strA04 = AbstractC39481nm.A04(abstractC78133k5);
                            juu.A04 = strA04;
                            C2N6.A07(strA04, "provenanceType");
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ImageUploadProvenanceMetadata.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new ImageUploadProvenanceMetadata(juu);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ImageUploadProvenanceMetadata imageUploadProvenanceMetadata = (ImageUploadProvenanceMetadata) obj;
            c4mk.A0m();
            boolean z = imageUploadProvenanceMetadata.A08;
            c4mk.A16("is_gen_ai");
            c4mk.A1D(z);
            AbstractC39481nm.A0E(c4mk, "provenance_type", imageUploadProvenanceMetadata.A04);
            AbstractC39481nm.A0E(c4mk, Property.SYMBOL_Z_ORDER_SOURCE, imageUploadProvenanceMetadata.A05);
            c4mk.A0j();
        }
    }

    public ImageUploadProvenanceMetadata(JUU juu) {
        this.A00 = juu.A00;
        this.A06 = juu.A06;
        this.A01 = juu.A01;
        this.A07 = juu.A07;
        this.A02 = juu.A02;
        this.A08 = juu.A08;
        this.A09 = juu.A09;
        this.A03 = juu.A03;
        String str = juu.A04;
        C2N6.A07(str, "provenanceType");
        this.A04 = str;
        this.A05 = juu.A05;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ImageUploadProvenanceMetadata) {
                ImageUploadProvenanceMetadata imageUploadProvenanceMetadata = (ImageUploadProvenanceMetadata) obj;
                if (!C24750yX.areEqual(this.A00, imageUploadProvenanceMetadata.A00) || this.A06 != imageUploadProvenanceMetadata.A06 || !C24750yX.areEqual(this.A01, imageUploadProvenanceMetadata.A01) || this.A07 != imageUploadProvenanceMetadata.A07 || !C24750yX.areEqual(this.A02, imageUploadProvenanceMetadata.A02) || this.A08 != imageUploadProvenanceMetadata.A08 || this.A09 != imageUploadProvenanceMetadata.A09 || !C24750yX.areEqual(this.A03, imageUploadProvenanceMetadata.A03) || !C24750yX.areEqual(this.A04, imageUploadProvenanceMetadata.A04) || !C24750yX.areEqual(this.A05, imageUploadProvenanceMetadata.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A02(C2N6.A02(C2N6.A04(this.A02, C2N6.A02(C2N6.A04(this.A01, C2N6.A02(C2N6.A03(this.A00), this.A06)), this.A07)), this.A08), this.A09))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A00);
        parcel.writeInt(this.A06 ? 1 : 0);
        C18P.A10(parcel, this.A01);
        parcel.writeInt(this.A07 ? 1 : 0);
        C18P.A10(parcel, this.A02);
        parcel.writeInt(this.A08 ? 1 : 0);
        parcel.writeInt(this.A09 ? 1 : 0);
        C18P.A10(parcel, this.A03);
        parcel.writeString(this.A04);
        String str = this.A05;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
