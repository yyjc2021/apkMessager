package com.facebook.fbshorts.sharesheet.tagtopics.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECF;
import p000X.ECH;
import p000X.ECK;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class FbShareSheetSubTopicModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(86);
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public boolean A05;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001a A[Catch: Exception -> 0x00a5, TryCatch #0 {Exception -> 0x00a5, blocks: (B:3:0x0007, B:5:0x000f, B:6:0x0017, B:7:0x001a, B:11:0x0026, B:13:0x002e, B:14:0x0033, B:16:0x003b, B:17:0x0045, B:19:0x004d, B:20:0x0052, B:22:0x005a, B:23:0x005f, B:25:0x0067, B:26:0x006c, B:28:0x0074, B:8:0x001d), top: B:34:0x0007 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            boolean zA1S = false;
            String strA042 = "";
            String strA043 = "";
            String strA0z = "";
            String strA0z2 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -511276551:
                                if (!strA0q.equals("fit_name")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA043, "fitName");
                                    break;
                                }
                            case 3355:
                                if (strA0q.equals("id")) {
                                    strA0z = ECH.A0z(abstractC78133k5, "id");
                                    break;
                                }
                                break;
                            case 3373707:
                                if (strA0q.equals("name")) {
                                    strA0z2 = ECH.A0z(abstractC78133k5, "name");
                                    break;
                                }
                                break;
                            case 1191572123:
                                if (strA0q.equals("selected")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1615086568:
                                if (strA0q.equals("display_name")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA042, "displayName");
                                    break;
                                }
                                break;
                            case 2070327504:
                                if (strA0q.equals("parent_id")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, FbShareSheetSubTopicModel.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            FbShareSheetSubTopicModel fbShareSheetSubTopicModel = new FbShareSheetSubTopicModel();
            C2N6.A07(strA042, "displayName");
            fbShareSheetSubTopicModel.A00 = strA042;
            C2N6.A07(strA043, "fitName");
            fbShareSheetSubTopicModel.A01 = strA043;
            ECF.A1W(strA0z);
            fbShareSheetSubTopicModel.A02 = strA0z;
            C2N6.A07(strA0z2, "name");
            fbShareSheetSubTopicModel.A03 = strA0z2;
            fbShareSheetSubTopicModel.A04 = strA04;
            fbShareSheetSubTopicModel.A05 = zA1S;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return fbShareSheetSubTopicModel;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            FbShareSheetSubTopicModel fbShareSheetSubTopicModel = (FbShareSheetSubTopicModel) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "display_name", fbShareSheetSubTopicModel.A00);
            AbstractC39481nm.A0E(c4mk, "fit_name", fbShareSheetSubTopicModel.A01);
            AbstractC39481nm.A0E(c4mk, "id", fbShareSheetSubTopicModel.A02);
            AbstractC39481nm.A0E(c4mk, "name", fbShareSheetSubTopicModel.A03);
            AbstractC39481nm.A0E(c4mk, "parent_id", fbShareSheetSubTopicModel.A04);
            AbstractC50866Og1.A1I(c4mk, "selected", fbShareSheetSubTopicModel.A05);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof FbShareSheetSubTopicModel) {
                FbShareSheetSubTopicModel fbShareSheetSubTopicModel = (FbShareSheetSubTopicModel) obj;
                if (!C24750yX.areEqual(this.A00, fbShareSheetSubTopicModel.A00) || !C24750yX.areEqual(this.A01, fbShareSheetSubTopicModel.A01) || !C24750yX.areEqual(this.A02, fbShareSheetSubTopicModel.A02) || !C24750yX.areEqual(this.A03, fbShareSheetSubTopicModel.A03) || !C24750yX.areEqual(this.A04, fbShareSheetSubTopicModel.A04) || this.A05 != fbShareSheetSubTopicModel.A05) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00))))), this.A05);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
        ECK.A1N(parcel, this.A04);
        parcel.writeInt(this.A05 ? 1 : 0);
    }
}
