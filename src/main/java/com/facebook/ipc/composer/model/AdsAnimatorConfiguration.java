package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50865Og0;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class AdsAnimatorConfiguration implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(17);
    public int A00;
    public int A01;
    public String A02;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:24:0x0058 A[Catch: Exception -> 0x0070, TRY_LEAVE, TryCatch #0 {Exception -> 0x0070, blocks: (B:3:0x0004, B:5:0x000c, B:18:0x0043, B:20:0x004b, B:24:0x0058, B:12:0x0024, B:14:0x002c, B:15:0x0036, B:17:0x003e, B:21:0x004f), top: B:30:0x0004 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            int iA1y = 0;
            int iA1y2 = 0;
            String strA04 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != -1832051115) {
                            if (iHashCode != -803548981) {
                                if (iHashCode == -721612185 && strA0q.equals("max_photo_count")) {
                                    iA1y = abstractC78133k5.A1y();
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA0q.equals("page_id")) {
                                strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                C2N6.A07(strA04, "pageId");
                            }
                        } else if (strA0q.equals("min_photo_count")) {
                            iA1y2 = abstractC78133k5.A1y();
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, AdsAnimatorConfiguration.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            AdsAnimatorConfiguration adsAnimatorConfiguration = new AdsAnimatorConfiguration();
            adsAnimatorConfiguration.A00 = iA1y;
            adsAnimatorConfiguration.A01 = iA1y2;
            C2N6.A07(strA04, "pageId");
            adsAnimatorConfiguration.A02 = strA04;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return adsAnimatorConfiguration;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            AdsAnimatorConfiguration adsAnimatorConfiguration = (AdsAnimatorConfiguration) obj;
            c4mk.A0m();
            int i = adsAnimatorConfiguration.A00;
            c4mk.A16("max_photo_count");
            c4mk.A0q(i);
            int i2 = adsAnimatorConfiguration.A01;
            c4mk.A16("min_photo_count");
            c4mk.A0q(i2);
            AbstractC39481nm.A0E(c4mk, "page_id", adsAnimatorConfiguration.A02);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AdsAnimatorConfiguration) {
                AdsAnimatorConfiguration adsAnimatorConfiguration = (AdsAnimatorConfiguration) obj;
                if (this.A00 != adsAnimatorConfiguration.A00 || this.A01 != adsAnimatorConfiguration.A01 || !C24750yX.areEqual(this.A02, adsAnimatorConfiguration.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, ((this.A00 + 31) * 31) + this.A01);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
        parcel.writeString(this.A02);
    }
}
