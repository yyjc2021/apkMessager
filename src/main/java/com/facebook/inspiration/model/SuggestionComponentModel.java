package com.facebook.inspiration.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.proxygen.TraceFieldType;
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
import p000X.C54145QqH;
import p000X.ECF;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class SuggestionComponentModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54145QqH.A04(8);
    public String A00;
    public String A01;
    public String A02;
    public String A03;

    public class Deserializer extends JsonDeserializer {
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String str;
            String strA04;
            String str2 = "";
            String str3 = "";
            String str4 = "";
            String str5 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode == 3355) {
                            str = "id";
                            if (strA0q.equals("id")) {
                                strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                str2 = strA04;
                                C2N6.A07(strA04, str);
                            }
                            abstractC78133k5.A2B();
                        } else if (iHashCode == 116076) {
                            str = TraceFieldType.Uri;
                            if (strA0q.equals(TraceFieldType.Uri)) {
                                strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                str5 = strA04;
                                C2N6.A07(strA04, str);
                            }
                            abstractC78133k5.A2B();
                        } else if (iHashCode != 3575610) {
                            if (iHashCode == 110371416) {
                                str = "title";
                                if (strA0q.equals("title")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    str3 = strA04;
                                    C2N6.A07(strA04, str);
                                }
                            }
                            abstractC78133k5.A2B();
                        } else {
                            str = "type";
                            if (strA0q.equals("type")) {
                                strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                str4 = strA04;
                                C2N6.A07(strA04, str);
                            }
                            abstractC78133k5.A2B();
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, SuggestionComponentModel.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            SuggestionComponentModel suggestionComponentModel = new SuggestionComponentModel();
            ECF.A1W(str2);
            suggestionComponentModel.A00 = str2;
            C2N6.A07(str3, "title");
            suggestionComponentModel.A01 = str3;
            C2N6.A07(str4, "type");
            suggestionComponentModel.A02 = str4;
            C2N6.A07(str5, TraceFieldType.Uri);
            suggestionComponentModel.A03 = str5;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return suggestionComponentModel;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            SuggestionComponentModel suggestionComponentModel = (SuggestionComponentModel) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "id", suggestionComponentModel.A00);
            AbstractC39481nm.A0E(c4mk, "title", suggestionComponentModel.A01);
            AbstractC39481nm.A0E(c4mk, "type", suggestionComponentModel.A02);
            AbstractC39481nm.A0E(c4mk, TraceFieldType.Uri, suggestionComponentModel.A03);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SuggestionComponentModel) {
                SuggestionComponentModel suggestionComponentModel = (SuggestionComponentModel) obj;
                if (!C24750yX.areEqual(this.A00, suggestionComponentModel.A00) || !C24750yX.areEqual(this.A01, suggestionComponentModel.A01) || !C24750yX.areEqual(this.A02, suggestionComponentModel.A02) || !C24750yX.areEqual(this.A03, suggestionComponentModel.A03)) {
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
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
    }
}
