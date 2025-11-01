package com.facebook.messaging.montage.model.montagemetadata;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93724aA;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.EIV;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes7.dex */
public final class MontageStoryLocationData implements Parcelable {
    public static final Parcelable.Creator CREATOR = EIV.A00(11);
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0019 A[Catch: Exception -> 0x008c, TryCatch #0 {Exception -> 0x008c, blocks: (B:3:0x0006, B:5:0x000e, B:6:0x0016, B:7:0x0019, B:11:0x0025, B:13:0x002d, B:14:0x0032, B:16:0x003a, B:17:0x003f, B:19:0x0047, B:20:0x004c, B:22:0x0054, B:23:0x0059, B:25:0x0065, B:26:0x006a, B:28:0x0072, B:8:0x001c), top: B:34:0x0006 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            String strA042 = null;
            String strA043 = null;
            String strA044 = null;
            String strA045 = null;
            String strA046 = null;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1737619624:
                                if (!strA1q.equals("footer_description")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case -1214645724:
                                if (strA1q.equals("poster_location_description")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1170385640:
                                if (strA1q.equals("secondary_text")) {
                                    strA046 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1114218166:
                                if (strA1q.equals("primary_text")) {
                                    strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1090636345:
                                if (strA1q.equals(AbstractC93724aA.A00(15))) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 549649749:
                                if (strA1q.equals("location_mismatch_description")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, MontageStoryLocationData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            MontageStoryLocationData montageStoryLocationData = new MontageStoryLocationData();
            montageStoryLocationData.A00 = strA04;
            montageStoryLocationData.A01 = strA042;
            montageStoryLocationData.A02 = strA043;
            montageStoryLocationData.A03 = strA044;
            montageStoryLocationData.A04 = strA045;
            montageStoryLocationData.A05 = strA046;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return montageStoryLocationData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            MontageStoryLocationData montageStoryLocationData = (MontageStoryLocationData) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "footer_description", montageStoryLocationData.A00);
            AbstractC39481nm.A0E(c4mk, AbstractC93724aA.A00(15), montageStoryLocationData.A01);
            AbstractC39481nm.A0E(c4mk, "location_mismatch_description", montageStoryLocationData.A02);
            AbstractC39481nm.A0E(c4mk, "poster_location_description", montageStoryLocationData.A03);
            AbstractC39481nm.A0E(c4mk, "primary_text", montageStoryLocationData.A04);
            AbstractC39481nm.A0E(c4mk, "secondary_text", montageStoryLocationData.A05);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MontageStoryLocationData) {
                MontageStoryLocationData montageStoryLocationData = (MontageStoryLocationData) obj;
                if (!C24750yX.areEqual(this.A00, montageStoryLocationData.A00) || !C24750yX.areEqual(this.A01, montageStoryLocationData.A01) || !C24750yX.areEqual(this.A02, montageStoryLocationData.A02) || !C24750yX.areEqual(this.A03, montageStoryLocationData.A03) || !C24750yX.areEqual(this.A04, montageStoryLocationData.A04) || !C24750yX.areEqual(this.A05, montageStoryLocationData.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A00);
        C18P.A10(parcel, this.A01);
        C18P.A10(parcel, this.A02);
        C18P.A10(parcel, this.A03);
        C18P.A10(parcel, this.A04);
        String str = this.A05;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
