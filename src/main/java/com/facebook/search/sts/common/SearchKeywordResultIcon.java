package com.facebook.search.sts.common;

import android.graphics.Color;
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
import p000X.C18N;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C44839L7x;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECH;
import p000X.ECI;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class SearchKeywordResultIcon implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C44839L7x(58);
    public int A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0019 A[Catch: Exception -> 0x00bb, TryCatch #0 {Exception -> 0x00bb, blocks: (B:3:0x0006, B:5:0x000e, B:6:0x0016, B:7:0x0019, B:11:0x0025, B:13:0x002d, B:14:0x0037, B:16:0x003f, B:17:0x0044, B:19:0x004c, B:20:0x0051, B:22:0x0059, B:23:0x005e, B:25:0x0067, B:8:0x001c), top: B:47:0x0006 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            int iA1y = 0;
            String strA0z = "";
            String strA04 = "";
            String strA0z2 = "";
            String strA0z3 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -994703824:
                                if (!strA0q.equals("dark_mode_color")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA04, "darkModeColor");
                                    break;
                                }
                            case 3373707:
                                if (strA0q.equals("name")) {
                                    strA0z2 = ECH.A0z(abstractC78133k5, "name");
                                    break;
                                }
                                break;
                            case 3530753:
                                if (strA0q.equals("size")) {
                                    iA1y = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 94842723:
                                if (strA0q.equals("color")) {
                                    strA0z = ECH.A0z(abstractC78133k5, "color");
                                    break;
                                }
                                break;
                            case 236785797:
                                if (strA0q.equals("variant")) {
                                    strA0z3 = ECH.A0z(abstractC78133k5, "variant");
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, SearchKeywordResultIcon.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            SearchKeywordResultIcon searchKeywordResultIcon = new SearchKeywordResultIcon();
            C2N6.A07(strA0z, "color");
            searchKeywordResultIcon.A01 = strA0z;
            C2N6.A07(strA04, "darkModeColor");
            searchKeywordResultIcon.A02 = strA04;
            C2N6.A07(strA0z2, "name");
            searchKeywordResultIcon.A03 = strA0z2;
            searchKeywordResultIcon.A00 = iA1y;
            C2N6.A07(strA0z3, "variant");
            searchKeywordResultIcon.A04 = strA0z3;
            if ((strA0z3 == null || !strA0z3.equalsIgnoreCase("filled")) && (strA0z3 == null || !strA0z3.equalsIgnoreCase("outline"))) {
                throw C18N.A0k();
            }
            String str = searchKeywordResultIcon.A01;
            if (str != null) {
                Color.parseColor(str);
            }
            String str2 = searchKeywordResultIcon.A02;
            if (str2 != null) {
                Color.parseColor(str2);
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return searchKeywordResultIcon;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            SearchKeywordResultIcon searchKeywordResultIcon = (SearchKeywordResultIcon) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "color", searchKeywordResultIcon.A01);
            AbstractC39481nm.A0E(c4mk, "dark_mode_color", searchKeywordResultIcon.A02);
            AbstractC39481nm.A0E(c4mk, "name", searchKeywordResultIcon.A03);
            int i = searchKeywordResultIcon.A00;
            c4mk.A16("size");
            c4mk.A0q(i);
            AbstractC39481nm.A0E(c4mk, "variant", searchKeywordResultIcon.A04);
            c4mk.A0j();
        }
    }

    public SearchKeywordResultIcon(Parcel parcel) {
        this.A01 = ECI.A0x(parcel, this);
        this.A02 = parcel.readString();
        this.A03 = parcel.readString();
        this.A00 = parcel.readInt();
        this.A04 = parcel.readString();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SearchKeywordResultIcon) {
                SearchKeywordResultIcon searchKeywordResultIcon = (SearchKeywordResultIcon) obj;
                if (!C24750yX.areEqual(this.A01, searchKeywordResultIcon.A01) || !C24750yX.areEqual(this.A02, searchKeywordResultIcon.A02) || !C24750yX.areEqual(this.A03, searchKeywordResultIcon.A03) || this.A00 != searchKeywordResultIcon.A00 || !C24750yX.areEqual(this.A04, searchKeywordResultIcon.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A04, (C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A03(this.A01))) * 31) + this.A00);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
        parcel.writeInt(this.A00);
        parcel.writeString(this.A04);
    }
}
