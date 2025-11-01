package com.facebook.audience.model.interfaces;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC50862Ofx;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.EnumC39391nP;
import p000X.L85;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes9.dex */
public final class SharesheetPageStoryData implements Parcelable {
    public static final Parcelable.Creator CREATOR = L85.A00(8);
    public String A00;
    public String A01;
    public String A02;
    public String A03;

    public class Deserializer extends JsonDeserializer {
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String str;
            String strA04;
            String strA042 = null;
            String strA043 = null;
            String str2 = "";
            String str3 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        int iA03 = ECG.A03(abstractC78133k5, strA1q);
                        if (iA03 != 3355) {
                            if (iA03 == 3373707) {
                                str = "name";
                                if (strA1q.equals("name")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    str3 = strA04;
                                    C2N6.A07(strA04, str);
                                }
                            } else if (iA03 != 610693735) {
                                if (iA03 == 1796349783 && strA1q.equals(AbstractC50862Ofx.A00(16))) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                }
                            } else if (strA1q.equals("original_page_story_id")) {
                                strA043 = AbstractC39481nm.A04(abstractC78133k5);
                            }
                            abstractC78133k5.A2B();
                        } else {
                            str = "id";
                            if (strA1q.equals("id")) {
                                strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                str2 = strA04;
                                C2N6.A07(strA04, str);
                            }
                            abstractC78133k5.A2B();
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, SharesheetPageStoryData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            SharesheetPageStoryData sharesheetPageStoryData = new SharesheetPageStoryData();
            sharesheetPageStoryData.A00 = strA042;
            C2N6.A07(str2, "id");
            sharesheetPageStoryData.A01 = str2;
            C2N6.A07(str3, "name");
            sharesheetPageStoryData.A02 = str3;
            sharesheetPageStoryData.A03 = strA043;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return sharesheetPageStoryData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            SharesheetPageStoryData sharesheetPageStoryData = (SharesheetPageStoryData) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, AbstractC50862Ofx.A00(16), sharesheetPageStoryData.A00);
            AbstractC39481nm.A0E(c4mk, "id", sharesheetPageStoryData.A01);
            AbstractC39481nm.A0E(c4mk, "name", sharesheetPageStoryData.A02);
            AbstractC39481nm.A0E(c4mk, "original_page_story_id", sharesheetPageStoryData.A03);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SharesheetPageStoryData) {
                SharesheetPageStoryData sharesheetPageStoryData = (SharesheetPageStoryData) obj;
                if (!C24750yX.areEqual(this.A00, sharesheetPageStoryData.A00) || !C24750yX.areEqual(this.A01, sharesheetPageStoryData.A01) || !C24750yX.areEqual(this.A02, sharesheetPageStoryData.A02) || !C24750yX.areEqual(this.A03, sharesheetPageStoryData.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A00);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        String str = this.A03;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
