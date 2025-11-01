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
import p000X.ECH;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes11.dex */
public final class GraphSearchKeywordDisambiguationInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C44839L7x(54);
    public SearchKeywordResultIcon A00;
    public SearchKeywordStructuredText A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001a A[Catch: Exception -> 0x00a0, TryCatch #0 {Exception -> 0x00a0, blocks: (B:3:0x0007, B:5:0x000f, B:6:0x0017, B:7:0x001a, B:11:0x0026, B:13:0x002e, B:14:0x0033, B:16:0x003b, B:17:0x0040, B:19:0x0048, B:20:0x0052, B:22:0x005a, B:23:0x0063, B:25:0x006b, B:26:0x0070, B:28:0x0078, B:8:0x001d), top: B:34:0x0007 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            SearchKeywordResultIcon searchKeywordResultIcon = null;
            String strA04 = null;
            String strA042 = null;
            SearchKeywordStructuredText searchKeywordStructuredText = null;
            String strA043 = "";
            String strA0z = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1934640208:
                                if (!strA1q.equals("snippet_with_icon")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    searchKeywordStructuredText = (SearchKeywordStructuredText) AbstractC39481nm.A03(abstractC78133k5, c4mv, SearchKeywordStructuredText.class);
                                    break;
                                }
                            case -877823861:
                                if (strA1q.equals("image_url")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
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
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA043, "subtext");
                                    break;
                                }
                                break;
                            case 3575610:
                                if (strA1q.equals("type")) {
                                    strA0z = ECH.A0z(abstractC78133k5, "type");
                                    break;
                                }
                                break;
                            case 1194530730:
                                if (strA1q.equals("link_url")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, GraphSearchKeywordDisambiguationInfo.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            GraphSearchKeywordDisambiguationInfo graphSearchKeywordDisambiguationInfo = new GraphSearchKeywordDisambiguationInfo();
            graphSearchKeywordDisambiguationInfo.A00 = searchKeywordResultIcon;
            graphSearchKeywordDisambiguationInfo.A02 = strA04;
            graphSearchKeywordDisambiguationInfo.A03 = strA042;
            graphSearchKeywordDisambiguationInfo.A01 = searchKeywordStructuredText;
            C2N6.A07(strA043, "subtext");
            graphSearchKeywordDisambiguationInfo.A04 = strA043;
            C2N6.A07(strA0z, "type");
            graphSearchKeywordDisambiguationInfo.A05 = strA0z;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return graphSearchKeywordDisambiguationInfo;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            GraphSearchKeywordDisambiguationInfo graphSearchKeywordDisambiguationInfo = (GraphSearchKeywordDisambiguationInfo) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, graphSearchKeywordDisambiguationInfo.A00, "icon");
            AbstractC39481nm.A0E(c4mk, "image_url", graphSearchKeywordDisambiguationInfo.A02);
            AbstractC39481nm.A0E(c4mk, "link_url", graphSearchKeywordDisambiguationInfo.A03);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, graphSearchKeywordDisambiguationInfo.A01, "snippet_with_icon");
            AbstractC39481nm.A0E(c4mk, "text", graphSearchKeywordDisambiguationInfo.A04);
            AbstractC39481nm.A0E(c4mk, "type", graphSearchKeywordDisambiguationInfo.A05);
            c4mk.A0j();
        }
    }

    public GraphSearchKeywordDisambiguationInfo(Parcel parcel) {
        ClassLoader classLoaderA0Q = C18O.A0Q(this);
        if (parcel.readInt() == 0) {
            this.A00 = null;
        } else {
            this.A00 = (SearchKeywordResultIcon) parcel.readParcelable(classLoaderA0Q);
        }
        if (parcel.readInt() == 0) {
            this.A02 = null;
        } else {
            this.A02 = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A03 = null;
        } else {
            this.A03 = parcel.readString();
        }
        this.A01 = parcel.readInt() != 0 ? (SearchKeywordStructuredText) parcel.readParcelable(classLoaderA0Q) : null;
        this.A04 = parcel.readString();
        this.A05 = parcel.readString();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof GraphSearchKeywordDisambiguationInfo) {
                GraphSearchKeywordDisambiguationInfo graphSearchKeywordDisambiguationInfo = (GraphSearchKeywordDisambiguationInfo) obj;
                if (!C24750yX.areEqual(this.A00, graphSearchKeywordDisambiguationInfo.A00) || !C24750yX.areEqual(this.A02, graphSearchKeywordDisambiguationInfo.A02) || !C24750yX.areEqual(this.A03, graphSearchKeywordDisambiguationInfo.A03) || !C24750yX.areEqual(this.A01, graphSearchKeywordDisambiguationInfo.A01) || !C24750yX.areEqual(this.A04, graphSearchKeywordDisambiguationInfo.A04) || !C24750yX.areEqual(this.A05, graphSearchKeywordDisambiguationInfo.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A01, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A03(this.A00))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0w(parcel, this.A00, i);
        C18P.A10(parcel, this.A02);
        C18P.A10(parcel, this.A03);
        C18P.A0w(parcel, this.A01, i);
        parcel.writeString(this.A04);
        parcel.writeString(this.A05);
    }
}
