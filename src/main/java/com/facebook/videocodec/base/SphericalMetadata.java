package com.facebook.videocodec.base;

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
import p000X.C51248OoS;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class SphericalMetadata implements Parcelable {
    public static final Parcelable.Creator CREATOR = C51248OoS.A00(98);
    public String A00;
    public String A01;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:48:0x004a A[Catch: Exception -> 0x0065, TRY_LEAVE, TryCatch #0 {Exception -> 0x0065, blocks: (B:32:0x0003, B:34:0x000b, B:42:0x0030, B:44:0x0038, B:48:0x004a, B:39:0x001e, B:41:0x0026, B:45:0x0041), top: B:54:0x0003 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = "";
            String strA042 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != -151612022) {
                            if (iHashCode == 823760682 && strA0q.equals("projection_type")) {
                                strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                C2N6.A07(strA04, "projectionType");
                            } else {
                                abstractC78133k5.A2B();
                            }
                        } else if (strA0q.equals("stereo_mode")) {
                            strA042 = AbstractC39481nm.A04(abstractC78133k5);
                            C2N6.A07(strA042, "stereoMode");
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, SphericalMetadata.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            SphericalMetadata sphericalMetadata = new SphericalMetadata();
            C2N6.A07(strA04, "projectionType");
            sphericalMetadata.A00 = strA04;
            C2N6.A07(strA042, "stereoMode");
            sphericalMetadata.A01 = strA042;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return sphericalMetadata;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            SphericalMetadata sphericalMetadata = (SphericalMetadata) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "projection_type", sphericalMetadata.A00);
            AbstractC39481nm.A0E(c4mk, "stereo_mode", sphericalMetadata.A01);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SphericalMetadata) {
                SphericalMetadata sphericalMetadata = (SphericalMetadata) obj;
                if (!C24750yX.areEqual(this.A00, sphericalMetadata.A00) || !C24750yX.areEqual(this.A01, sphericalMetadata.A01)) {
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
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
    }
}
