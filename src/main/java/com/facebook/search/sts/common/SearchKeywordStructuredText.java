package com.facebook.search.sts.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C44839L7x;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes9.dex */
public final class SearchKeywordStructuredText implements Parcelable {
    public static final Parcelable.Creator CREATOR = C44839L7x.A0H(60);
    public ImmutableList A00;
    public String A01;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.String] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String str;
            ImmutableList immutableList;
            ImmutableList immutableListM410of = ImmutableList.m410of();
            String str2 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        int iA03 = ECG.A03(abstractC78133k5, strA1q);
                        if (iA03 != 3556653) {
                            if (iA03 == 100029210) {
                                str = "icons";
                                if (strA1q.equals("icons")) {
                                    ImmutableList immutableListA01 = AbstractC39481nm.A01(abstractC78133k5, c4mv, SearchKeywordResultIcon.class);
                                    immutableListM410of = immutableListA01;
                                    immutableList = immutableListA01;
                                    C2N6.A07(immutableList, str);
                                }
                            }
                            abstractC78133k5.A2B();
                        } else {
                            str = "text";
                            if (strA1q.equals("text")) {
                                ?? A04 = AbstractC39481nm.A04(abstractC78133k5);
                                str2 = A04;
                                immutableList = A04;
                                C2N6.A07(immutableList, str);
                            }
                            abstractC78133k5.A2B();
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, SearchKeywordStructuredText.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            SearchKeywordStructuredText searchKeywordStructuredText = new SearchKeywordStructuredText();
            C2N6.A07(immutableListM410of, "icons");
            searchKeywordStructuredText.A00 = immutableListM410of;
            C2N6.A07(str2, "text");
            searchKeywordStructuredText.A01 = str2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return searchKeywordStructuredText;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            SearchKeywordStructuredText searchKeywordStructuredText = (SearchKeywordStructuredText) obj;
            c4mk.A0m();
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "icons", searchKeywordStructuredText.A00);
            AbstractC39481nm.A0E(c4mk, "text", searchKeywordStructuredText.A01);
            c4mk.A0j();
        }
    }

    public SearchKeywordStructuredText(Parcel parcel) {
        ClassLoader classLoaderA0Q = C18O.A0Q(this);
        int i = parcel.readInt();
        ArrayList arrayListA0u = AnonymousClass001.A0u(i);
        int iA01 = 0;
        while (iA01 < i) {
            iA01 = C18O.A01(parcel, classLoaderA0Q, arrayListA0u, iA01);
        }
        this.A00 = ImmutableList.copyOf((Collection) arrayListA0u);
        this.A01 = parcel.readString();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SearchKeywordStructuredText) {
                SearchKeywordStructuredText searchKeywordStructuredText = (SearchKeywordStructuredText) obj;
                if (!C24750yX.areEqual(this.A00, searchKeywordStructuredText.A00) || !C24750yX.areEqual(this.A01, searchKeywordStructuredText.A01)) {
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
        C4GG c4ggA0a = C18P.A0a(parcel, this.A00);
        while (c4ggA0a.hasNext()) {
            parcel.writeParcelable((SearchKeywordResultIcon) c4ggA0a.next(), i);
        }
        parcel.writeString(this.A01);
    }
}
