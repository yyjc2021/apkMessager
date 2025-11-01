package com.facebook.spherical.photo.metadata;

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
import p000X.C18O;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C44839L7x;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECI;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class SphericalPhotoData implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C44839L7x(99);
    public int A00;
    public SphericalPhotoMetadata A01;
    public boolean A02;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:58:0x0056 A[Catch: Exception -> 0x0069, TRY_LEAVE, TryCatch #0 {Exception -> 0x0069, blocks: (B:37:0x0003, B:39:0x000b, B:52:0x0041, B:54:0x0049, B:58:0x0056, B:46:0x0023, B:48:0x002b, B:49:0x0034, B:51:0x003c, B:55:0x004d), top: B:64:0x0003 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            int iA1y = 0;
            boolean zA1S = false;
            SphericalPhotoMetadata sphericalPhotoMetadata = null;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != -879008303) {
                            if (iHashCode != 991515838) {
                                if (iHashCode == 2098356749 && strA0q.equals("should_render_as_spherical")) {
                                    zA1S = abstractC78133k5.A1S();
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA0q.equals("spherical_photo_metadata")) {
                                sphericalPhotoMetadata = (SphericalPhotoMetadata) AbstractC39481nm.A03(abstractC78133k5, c4mv, SphericalPhotoMetadata.class);
                            }
                        } else if (strA0q.equals("session_photo_id")) {
                            iA1y = abstractC78133k5.A1y();
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, SphericalPhotoData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            SphericalPhotoData sphericalPhotoData = new SphericalPhotoData();
            sphericalPhotoData.A00 = iA1y;
            sphericalPhotoData.A02 = zA1S;
            sphericalPhotoData.A01 = sphericalPhotoMetadata;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return sphericalPhotoData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            SphericalPhotoData sphericalPhotoData = (SphericalPhotoData) obj;
            c4mk.A0m();
            int i = sphericalPhotoData.A00;
            c4mk.A16("session_photo_id");
            c4mk.A0q(i);
            boolean z = sphericalPhotoData.A02;
            c4mk.A16("should_render_as_spherical");
            c4mk.A1D(z);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, sphericalPhotoData.A01, "spherical_photo_metadata");
            c4mk.A0j();
        }
    }

    public SphericalPhotoData(Parcel parcel) {
        ClassLoader classLoaderA0Q = C18O.A0Q(this);
        this.A00 = parcel.readInt();
        this.A02 = ECI.A1X(parcel);
        this.A01 = parcel.readInt() == 0 ? null : (SphericalPhotoMetadata) parcel.readParcelable(classLoaderA0Q);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SphericalPhotoData) {
                SphericalPhotoData sphericalPhotoData = (SphericalPhotoData) obj;
                if (this.A00 != sphericalPhotoData.A00 || this.A02 != sphericalPhotoData.A02 || !C24750yX.areEqual(this.A01, sphericalPhotoData.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A02(this.A00 + 31, this.A02));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A02 ? 1 : 0);
        SphericalPhotoMetadata sphericalPhotoMetadata = this.A01;
        if (sphericalPhotoMetadata == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeParcelable(sphericalPhotoMetadata, i);
        }
    }
}
