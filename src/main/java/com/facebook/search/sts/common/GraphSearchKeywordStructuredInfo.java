package com.facebook.search.sts.common;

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
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C44839L7x;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes9.dex */
public final class GraphSearchKeywordStructuredInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = C44839L7x.A0H(57);
    public GraphSearchKeywordDirectNavResult A00;
    public GraphSearchKeywordDisambiguationResult A01;
    public GraphSearchKeywordHighConfidenceResult A02;
    public SearchKeywordStructuredBadgeInfo A03;
    public String A04;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:42:0x0018 A[Catch: Exception -> 0x0088, TryCatch #0 {Exception -> 0x0088, blocks: (B:38:0x0005, B:40:0x000d, B:41:0x0015, B:42:0x0018, B:46:0x0024, B:48:0x002c, B:49:0x0035, B:51:0x003d, B:52:0x0042, B:54:0x004a, B:55:0x0053, B:57:0x005b, B:58:0x0064, B:60:0x006c, B:43:0x001b), top: B:66:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            SearchKeywordStructuredBadgeInfo searchKeywordStructuredBadgeInfo = null;
            GraphSearchKeywordDirectNavResult graphSearchKeywordDirectNavResult = null;
            GraphSearchKeywordDisambiguationResult graphSearchKeywordDisambiguationResult = null;
            GraphSearchKeywordHighConfidenceResult graphSearchKeywordHighConfidenceResult = null;
            String strA04 = null;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1837990705:
                                if (!strA1q.equals("direct_nav_result")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    graphSearchKeywordDirectNavResult = (GraphSearchKeywordDirectNavResult) AbstractC39481nm.A03(abstractC78133k5, c4mv, GraphSearchKeywordDirectNavResult.class);
                                    break;
                                }
                            case -1069612376:
                                if (strA1q.equals("meta_info")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 628345302:
                                if (strA1q.equals("disambiguation_result")) {
                                    graphSearchKeywordDisambiguationResult = (GraphSearchKeywordDisambiguationResult) AbstractC39481nm.A03(abstractC78133k5, c4mv, GraphSearchKeywordDisambiguationResult.class);
                                    break;
                                }
                                break;
                            case 1080577994:
                                if (strA1q.equals("badge_info")) {
                                    searchKeywordStructuredBadgeInfo = (SearchKeywordStructuredBadgeInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, SearchKeywordStructuredBadgeInfo.class);
                                    break;
                                }
                                break;
                            case 1679112725:
                                if (strA1q.equals("high_confidence_result")) {
                                    graphSearchKeywordHighConfidenceResult = (GraphSearchKeywordHighConfidenceResult) AbstractC39481nm.A03(abstractC78133k5, c4mv, GraphSearchKeywordHighConfidenceResult.class);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, GraphSearchKeywordStructuredInfo.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            GraphSearchKeywordStructuredInfo graphSearchKeywordStructuredInfo = new GraphSearchKeywordStructuredInfo();
            graphSearchKeywordStructuredInfo.A03 = searchKeywordStructuredBadgeInfo;
            graphSearchKeywordStructuredInfo.A00 = graphSearchKeywordDirectNavResult;
            graphSearchKeywordStructuredInfo.A01 = graphSearchKeywordDisambiguationResult;
            graphSearchKeywordStructuredInfo.A02 = graphSearchKeywordHighConfidenceResult;
            graphSearchKeywordStructuredInfo.A04 = strA04;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return graphSearchKeywordStructuredInfo;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            GraphSearchKeywordStructuredInfo graphSearchKeywordStructuredInfo = (GraphSearchKeywordStructuredInfo) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, graphSearchKeywordStructuredInfo.A03, "badge_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, graphSearchKeywordStructuredInfo.A00, "direct_nav_result");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, graphSearchKeywordStructuredInfo.A01, "disambiguation_result");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, graphSearchKeywordStructuredInfo.A02, "high_confidence_result");
            AbstractC39481nm.A0E(c4mk, "meta_info", graphSearchKeywordStructuredInfo.A04);
            c4mk.A0j();
        }
    }

    public GraphSearchKeywordStructuredInfo(Parcel parcel) {
        ClassLoader classLoaderA0Q = C18O.A0Q(this);
        if (parcel.readInt() == 0) {
            this.A03 = null;
        } else {
            this.A03 = (SearchKeywordStructuredBadgeInfo) parcel.readParcelable(classLoaderA0Q);
        }
        if (parcel.readInt() == 0) {
            this.A00 = null;
        } else {
            this.A00 = (GraphSearchKeywordDirectNavResult) parcel.readParcelable(classLoaderA0Q);
        }
        if (parcel.readInt() == 0) {
            this.A01 = null;
        } else {
            this.A01 = (GraphSearchKeywordDisambiguationResult) parcel.readParcelable(classLoaderA0Q);
        }
        this.A02 = parcel.readInt() != 0 ? (GraphSearchKeywordHighConfidenceResult) parcel.readParcelable(classLoaderA0Q) : null;
        this.A04 = C18P.A0j(parcel);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof GraphSearchKeywordStructuredInfo) {
                GraphSearchKeywordStructuredInfo graphSearchKeywordStructuredInfo = (GraphSearchKeywordStructuredInfo) obj;
                if (!C24750yX.areEqual(this.A03, graphSearchKeywordStructuredInfo.A03) || !C24750yX.areEqual(this.A00, graphSearchKeywordStructuredInfo.A00) || !C24750yX.areEqual(this.A01, graphSearchKeywordStructuredInfo.A01) || !C24750yX.areEqual(this.A02, graphSearchKeywordStructuredInfo.A02) || !C24750yX.areEqual(this.A04, graphSearchKeywordStructuredInfo.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A04, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A04(this.A00, C2N6.A03(this.A03)))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0w(parcel, this.A03, i);
        C18P.A0w(parcel, this.A00, i);
        C18P.A0w(parcel, this.A01, i);
        C18P.A0w(parcel, this.A02, i);
        String str = this.A04;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
