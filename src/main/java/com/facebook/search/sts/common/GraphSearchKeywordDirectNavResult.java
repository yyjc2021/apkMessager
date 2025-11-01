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
public final class GraphSearchKeywordDirectNavResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C44839L7x(53);
    public int A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public boolean A07;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001c A[Catch: Exception -> 0x00b3, TryCatch #0 {Exception -> 0x00b3, blocks: (B:3:0x0009, B:5:0x0011, B:6:0x0019, B:7:0x001c, B:11:0x0028, B:13:0x0030, B:14:0x0035, B:16:0x003d, B:17:0x0042, B:19:0x004a, B:20:0x004f, B:22:0x0057, B:23:0x005c, B:25:0x0064, B:26:0x0069, B:28:0x0071, B:29:0x0076, B:31:0x007e, B:32:0x0083, B:34:0x008b, B:8:0x001f), top: B:40:0x0009 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            String strA042 = null;
            boolean zA1S = false;
            String strA043 = null;
            int iA1y = 0;
            String strA044 = null;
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
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case 3136215:
                                if (strA1q.equals("fbid")) {
                                    strA0z = ECH.A0z(abstractC78133k5, "fbid");
                                    break;
                                }
                                break;
                            case 3575610:
                                if (strA1q.equals("type")) {
                                    iA1y = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 110371416:
                                if (strA1q.equals("title")) {
                                    strA0z2 = ECH.A0z(abstractC78133k5, "title");
                                    break;
                                }
                                break;
                            case 626954450:
                                if (strA1q.equals("grammar_type")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1194530730:
                                if (strA1q.equals("link_url")) {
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
                            case 1917252339:
                                if (strA1q.equals("img_url")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, GraphSearchKeywordDirectNavResult.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            GraphSearchKeywordDirectNavResult graphSearchKeywordDirectNavResult = new GraphSearchKeywordDirectNavResult();
            C2N6.A07(strA0z, "fbid");
            graphSearchKeywordDirectNavResult.A01 = strA0z;
            graphSearchKeywordDirectNavResult.A02 = strA04;
            graphSearchKeywordDirectNavResult.A03 = strA042;
            graphSearchKeywordDirectNavResult.A07 = zA1S;
            graphSearchKeywordDirectNavResult.A04 = strA043;
            graphSearchKeywordDirectNavResult.A00 = iA1y;
            graphSearchKeywordDirectNavResult.A05 = strA044;
            C2N6.A07(strA0z2, "title");
            graphSearchKeywordDirectNavResult.A06 = strA0z2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return graphSearchKeywordDirectNavResult;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            GraphSearchKeywordDirectNavResult graphSearchKeywordDirectNavResult = (GraphSearchKeywordDirectNavResult) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "fbid", graphSearchKeywordDirectNavResult.A01);
            AbstractC39481nm.A0E(c4mk, "grammar_type", graphSearchKeywordDirectNavResult.A02);
            AbstractC39481nm.A0E(c4mk, "img_url", graphSearchKeywordDirectNavResult.A03);
            boolean z = graphSearchKeywordDirectNavResult.A07;
            c4mk.A16("is_verified");
            c4mk.A1D(z);
            AbstractC39481nm.A0E(c4mk, "link_url", graphSearchKeywordDirectNavResult.A04);
            int i = graphSearchKeywordDirectNavResult.A00;
            c4mk.A16("type");
            c4mk.A0q(i);
            AbstractC39481nm.A0E(c4mk, "snippet", graphSearchKeywordDirectNavResult.A05);
            AbstractC39481nm.A0E(c4mk, "title", graphSearchKeywordDirectNavResult.A06);
            c4mk.A0j();
        }
    }

    public GraphSearchKeywordDirectNavResult(Parcel parcel) {
        this.A01 = ECI.A0x(parcel, this);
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
        this.A07 = ECI.A1X(parcel);
        this.A04 = parcel.readInt() != 0 ? parcel.readString() : null;
        this.A00 = parcel.readInt();
        this.A05 = C18P.A0j(parcel);
        this.A06 = parcel.readString();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof GraphSearchKeywordDirectNavResult) {
                GraphSearchKeywordDirectNavResult graphSearchKeywordDirectNavResult = (GraphSearchKeywordDirectNavResult) obj;
                if (!C24750yX.areEqual(this.A01, graphSearchKeywordDirectNavResult.A01) || !C24750yX.areEqual(this.A02, graphSearchKeywordDirectNavResult.A02) || !C24750yX.areEqual(this.A03, graphSearchKeywordDirectNavResult.A03) || this.A07 != graphSearchKeywordDirectNavResult.A07 || !C24750yX.areEqual(this.A04, graphSearchKeywordDirectNavResult.A04) || this.A00 != graphSearchKeywordDirectNavResult.A00 || !C24750yX.areEqual(this.A05, graphSearchKeywordDirectNavResult.A05) || !C24750yX.areEqual(this.A06, graphSearchKeywordDirectNavResult.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A06, C2N6.A04(this.A05, (C2N6.A04(this.A04, C2N6.A02(C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A03(this.A01))), this.A07)) * 31) + this.A00));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A01);
        C18P.A10(parcel, this.A02);
        C18P.A10(parcel, this.A03);
        parcel.writeInt(this.A07 ? 1 : 0);
        C18P.A10(parcel, this.A04);
        parcel.writeInt(this.A00);
        C18P.A10(parcel, this.A05);
        parcel.writeString(this.A06);
    }
}
