package com.facebook.composer.stories.camerarollinspiration.suggestions.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.proxygen.TraceFieldType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.mapbox.mapboxsdk.style.layers.Property;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44814L6t;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECH;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class PrivacyTextWithEntitiesImageData implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(28);
    public int A00;
    public Integer A01;
    public Integer A02;
    public Integer A03;
    public String A04;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0019 A[Catch: Exception -> 0x0081, TryCatch #0 {Exception -> 0x0081, blocks: (B:3:0x0006, B:5:0x000e, B:6:0x0016, B:7:0x0019, B:11:0x0025, B:13:0x002e, B:14:0x0033, B:16:0x003b, B:17:0x0040, B:19:0x0049, B:20:0x004e, B:22:0x0056, B:23:0x005b, B:25:0x0063, B:8:0x001c), top: B:31:0x0006 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            Integer numA0l = null;
            int iA1y = 0;
            Integer numA0l2 = null;
            Integer numA0l3 = null;
            String strA0z = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1221029593:
                                if (!strA0q.equals(Property.ICON_TEXT_FIT_HEIGHT)) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    numA0l = AbstractC50866Og1.A0l(abstractC78133k5, c4mv);
                                    break;
                                }
                            case -1019779949:
                                if (strA0q.equals("offset")) {
                                    iA1y = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 116076:
                                if (strA0q.equals(TraceFieldType.Uri)) {
                                    strA0z = ECH.A0z(abstractC78133k5, TraceFieldType.Uri);
                                    break;
                                }
                                break;
                            case 109250890:
                                if (strA0q.equals("scale")) {
                                    numA0l2 = AbstractC50866Og1.A0l(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 113126854:
                                if (strA0q.equals(Property.ICON_TEXT_FIT_WIDTH)) {
                                    numA0l3 = AbstractC50866Og1.A0l(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, PrivacyTextWithEntitiesImageData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            PrivacyTextWithEntitiesImageData privacyTextWithEntitiesImageData = new PrivacyTextWithEntitiesImageData();
            privacyTextWithEntitiesImageData.A01 = numA0l;
            privacyTextWithEntitiesImageData.A00 = iA1y;
            privacyTextWithEntitiesImageData.A02 = numA0l2;
            C2N6.A07(strA0z, TraceFieldType.Uri);
            privacyTextWithEntitiesImageData.A04 = strA0z;
            privacyTextWithEntitiesImageData.A03 = numA0l3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return privacyTextWithEntitiesImageData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            PrivacyTextWithEntitiesImageData privacyTextWithEntitiesImageData = (PrivacyTextWithEntitiesImageData) obj;
            c4mk.A0m();
            AbstractC39481nm.A0C(c4mk, privacyTextWithEntitiesImageData.A01, Property.ICON_TEXT_FIT_HEIGHT);
            int i = privacyTextWithEntitiesImageData.A00;
            c4mk.A16("offset");
            c4mk.A0q(i);
            AbstractC39481nm.A0C(c4mk, privacyTextWithEntitiesImageData.A02, "scale");
            AbstractC39481nm.A0E(c4mk, TraceFieldType.Uri, privacyTextWithEntitiesImageData.A04);
            AbstractC39481nm.A0C(c4mk, privacyTextWithEntitiesImageData.A03, Property.ICON_TEXT_FIT_WIDTH);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PrivacyTextWithEntitiesImageData) {
                PrivacyTextWithEntitiesImageData privacyTextWithEntitiesImageData = (PrivacyTextWithEntitiesImageData) obj;
                if (!C24750yX.areEqual(this.A01, privacyTextWithEntitiesImageData.A01) || this.A00 != privacyTextWithEntitiesImageData.A00 || !C24750yX.areEqual(this.A02, privacyTextWithEntitiesImageData.A02) || !C24750yX.areEqual(this.A04, privacyTextWithEntitiesImageData.A04) || !C24750yX.areEqual(this.A03, privacyTextWithEntitiesImageData.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A03, C2N6.A04(this.A04, C2N6.A04(this.A02, (C2N6.A03(this.A01) * 31) + this.A00)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0y(parcel, this.A01);
        parcel.writeInt(this.A00);
        C18P.A0y(parcel, this.A02);
        parcel.writeString(this.A04);
        Integer num = this.A03;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            AbstractC44814L6t.A16(parcel, num);
        }
    }
}
