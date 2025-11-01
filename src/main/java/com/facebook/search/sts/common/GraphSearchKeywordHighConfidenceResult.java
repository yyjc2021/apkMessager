package com.facebook.search.sts.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.mapbox.mapboxsdk.style.layers.Property;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C44839L7x;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.ECH;
import p000X.ECI;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes11.dex */
public final class GraphSearchKeywordHighConfidenceResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C44839L7x(56);
    public SearchKeywordResultIcon A00;
    public SearchKeywordStructuredText A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public boolean A08;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001d A[Catch: Exception -> 0x00d7, TryCatch #0 {Exception -> 0x00d7, blocks: (B:3:0x000a, B:5:0x0012, B:6:0x001a, B:7:0x001d, B:11:0x002a, B:13:0x0032, B:14:0x0037, B:16:0x003f, B:17:0x0044, B:19:0x004c, B:20:0x0051, B:22:0x0059, B:23:0x0062, B:25:0x006a, B:26:0x0074, B:28:0x007c, B:29:0x0081, B:31:0x0089, B:32:0x008e, B:34:0x0096, B:35:0x009f, B:37:0x00a7, B:8:0x0020), top: B:43:0x000a }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            SearchKeywordResultIcon searchKeywordResultIcon = null;
            boolean zA1S = false;
            String strA04 = null;
            String strA042 = null;
            SearchKeywordStructuredText searchKeywordStructuredText = null;
            String strA043 = null;
            String strA044 = "";
            String strA0z = "";
            String strA0z2 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -2061635299:
                                if (!strA1q.equals("snippet")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case -1934640208:
                                if (strA1q.equals("snippet_with_icon")) {
                                    searchKeywordStructuredText = (SearchKeywordStructuredText) AbstractC39481nm.A03(abstractC78133k5, c4mv, SearchKeywordStructuredText.class);
                                    break;
                                }
                                break;
                            case -1272274258:
                                if (strA1q.equals("picture_url")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -896505829:
                                if (strA1q.equals(Property.SYMBOL_Z_ORDER_SOURCE)) {
                                    strA0z = ECH.A0z(abstractC78133k5, Property.SYMBOL_Z_ORDER_SOURCE);
                                    break;
                                }
                                break;
                            case 3355:
                                if (strA1q.equals("id")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA044, "highConfidenceId");
                                    break;
                                }
                                break;
                            case 3226745:
                                if (strA1q.equals("icon")) {
                                    searchKeywordResultIcon = (SearchKeywordResultIcon) AbstractC39481nm.A03(abstractC78133k5, c4mv, SearchKeywordResultIcon.class);
                                    break;
                                }
                                break;
                            case 3556653:
                                if (strA1q.equals("text")) {
                                    strA0z2 = ECH.A0z(abstractC78133k5, "text");
                                    break;
                                }
                                break;
                            case 3575610:
                                if (strA1q.equals("type")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1565553213:
                                if (strA1q.equals("is_verified")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, GraphSearchKeywordHighConfidenceResult.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            GraphSearchKeywordHighConfidenceResult graphSearchKeywordHighConfidenceResult = new GraphSearchKeywordHighConfidenceResult();
            C2N6.A07(strA044, "highConfidenceId");
            graphSearchKeywordHighConfidenceResult.A02 = strA044;
            graphSearchKeywordHighConfidenceResult.A00 = searchKeywordResultIcon;
            graphSearchKeywordHighConfidenceResult.A08 = zA1S;
            graphSearchKeywordHighConfidenceResult.A03 = strA04;
            graphSearchKeywordHighConfidenceResult.A04 = strA042;
            graphSearchKeywordHighConfidenceResult.A01 = searchKeywordStructuredText;
            C2N6.A07(strA0z, Property.SYMBOL_Z_ORDER_SOURCE);
            graphSearchKeywordHighConfidenceResult.A05 = strA0z;
            C2N6.A07(strA0z2, "text");
            graphSearchKeywordHighConfidenceResult.A06 = strA0z2;
            graphSearchKeywordHighConfidenceResult.A07 = strA043;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return graphSearchKeywordHighConfidenceResult;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            GraphSearchKeywordHighConfidenceResult graphSearchKeywordHighConfidenceResult = (GraphSearchKeywordHighConfidenceResult) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "id", graphSearchKeywordHighConfidenceResult.A02);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, graphSearchKeywordHighConfidenceResult.A00, "icon");
            boolean z = graphSearchKeywordHighConfidenceResult.A08;
            c4mk.A16("is_verified");
            c4mk.A1D(z);
            AbstractC39481nm.A0E(c4mk, "picture_url", graphSearchKeywordHighConfidenceResult.A03);
            AbstractC39481nm.A0E(c4mk, "snippet", graphSearchKeywordHighConfidenceResult.A04);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, graphSearchKeywordHighConfidenceResult.A01, "snippet_with_icon");
            AbstractC39481nm.A0E(c4mk, Property.SYMBOL_Z_ORDER_SOURCE, graphSearchKeywordHighConfidenceResult.A05);
            AbstractC39481nm.A0E(c4mk, "text", graphSearchKeywordHighConfidenceResult.A06);
            AbstractC39481nm.A0E(c4mk, "type", graphSearchKeywordHighConfidenceResult.A07);
            c4mk.A0j();
        }
    }

    public GraphSearchKeywordHighConfidenceResult(Parcel parcel) {
        ClassLoader classLoaderA0Q = C18O.A0Q(this);
        this.A02 = parcel.readString();
        if (parcel.readInt() == 0) {
            this.A00 = null;
        } else {
            this.A00 = (SearchKeywordResultIcon) parcel.readParcelable(classLoaderA0Q);
        }
        this.A08 = ECI.A1X(parcel);
        if (parcel.readInt() == 0) {
            this.A03 = null;
        } else {
            this.A03 = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A04 = null;
        } else {
            this.A04 = parcel.readString();
        }
        this.A01 = parcel.readInt() != 0 ? (SearchKeywordStructuredText) parcel.readParcelable(classLoaderA0Q) : null;
        this.A05 = parcel.readString();
        this.A06 = parcel.readString();
        this.A07 = C18P.A0j(parcel);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof GraphSearchKeywordHighConfidenceResult) {
                GraphSearchKeywordHighConfidenceResult graphSearchKeywordHighConfidenceResult = (GraphSearchKeywordHighConfidenceResult) obj;
                if (!C24750yX.areEqual(this.A02, graphSearchKeywordHighConfidenceResult.A02) || !C24750yX.areEqual(this.A00, graphSearchKeywordHighConfidenceResult.A00) || this.A08 != graphSearchKeywordHighConfidenceResult.A08 || !C24750yX.areEqual(this.A03, graphSearchKeywordHighConfidenceResult.A03) || !C24750yX.areEqual(this.A04, graphSearchKeywordHighConfidenceResult.A04) || !C24750yX.areEqual(this.A01, graphSearchKeywordHighConfidenceResult.A01) || !C24750yX.areEqual(this.A05, graphSearchKeywordHighConfidenceResult.A05) || !C24750yX.areEqual(this.A06, graphSearchKeywordHighConfidenceResult.A06) || !C24750yX.areEqual(this.A07, graphSearchKeywordHighConfidenceResult.A07)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A01, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A02(C2N6.A04(this.A00, C2N6.A03(this.A02)), this.A08)))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A02);
        C18P.A0w(parcel, this.A00, i);
        parcel.writeInt(this.A08 ? 1 : 0);
        C18P.A10(parcel, this.A03);
        C18P.A10(parcel, this.A04);
        C18P.A0w(parcel, this.A01, i);
        parcel.writeString(this.A05);
        parcel.writeString(this.A06);
        String str = this.A07;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
