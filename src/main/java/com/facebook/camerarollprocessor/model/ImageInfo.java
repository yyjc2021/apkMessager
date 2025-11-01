package com.facebook.camerarollprocessor.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.mapbox.mapboxsdk.style.layers.Property;
import p000X.AbstractC36440HSv;
import p000X.AbstractC39461ni;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44814L6t;
import p000X.AbstractC50865Og0;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C4MK;
import p000X.C4MV;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class ImageInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(3);
    public float A00;
    public float A01;
    public float A02;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:24:0x0053 A[Catch: Exception -> 0x0066, TRY_LEAVE, TryCatch #0 {Exception -> 0x0066, blocks: (B:3:0x0003, B:5:0x000b, B:18:0x003d, B:20:0x0046, B:24:0x0053, B:12:0x0023, B:14:0x002b, B:15:0x0030, B:17:0x0038, B:21:0x004a), top: B:30:0x0003 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            float fA1e = 0.0f;
            float fA1e2 = 0.0f;
            float fA1e3 = 0.0f;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != -1221029593) {
                            if (iHashCode != 109250890) {
                                if (iHashCode == 113126854 && strA0q.equals(Property.ICON_TEXT_FIT_WIDTH)) {
                                    fA1e3 = abstractC78133k5.A1e();
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA0q.equals("scale")) {
                                fA1e2 = abstractC78133k5.A1e();
                            }
                        } else if (strA0q.equals(Property.ICON_TEXT_FIT_HEIGHT)) {
                            fA1e = abstractC78133k5.A1e();
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ImageInfo.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ImageInfo imageInfo = new ImageInfo();
            imageInfo.A00 = fA1e;
            imageInfo.A01 = fA1e2;
            imageInfo.A02 = fA1e3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return imageInfo;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ImageInfo imageInfo = (ImageInfo) obj;
            c4mk.A0m();
            float f = imageInfo.A00;
            c4mk.A16(Property.ICON_TEXT_FIT_HEIGHT);
            c4mk.A0p(f);
            float f2 = imageInfo.A01;
            c4mk.A16("scale");
            c4mk.A0p(f2);
            AbstractC44814L6t.A1M(c4mk, Property.ICON_TEXT_FIT_WIDTH, imageInfo.A02);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ImageInfo) {
                ImageInfo imageInfo = (ImageInfo) obj;
                if (this.A00 != imageInfo.A00 || this.A01 != imageInfo.A01 || this.A02 != imageInfo.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36440HSv.A05(AbstractC36440HSv.A05(AbstractC50865Og0.A01(this.A00), this.A01), this.A02);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(this.A00);
        parcel.writeFloat(this.A01);
        parcel.writeFloat(this.A02);
    }
}
