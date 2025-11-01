package com.facebook.inspiration.contextualmetadata.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ipc.inspiration.model.zoomcrop.InspirationZoomCropParams;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44815L6u;
import p000X.AbstractC50865Og0;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54144QqG;
import p000X.ECK;
import p000X.EnumC39391nP;
import p000X.QKH;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationContextualFeatureData implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(40);
    public InspirationZoomCropParams A00;
    public ImmutableList A01;
    public ImmutableList A02;
    public ImmutableList A03;
    public Double A04;
    public String A05;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0018 A[Catch: Exception -> 0x008a, TryCatch #0 {Exception -> 0x008a, blocks: (B:3:0x0005, B:5:0x000d, B:6:0x0015, B:7:0x0018, B:11:0x0024, B:13:0x002c, B:14:0x0035, B:16:0x003d, B:17:0x0044, B:19:0x004c, B:20:0x0055, B:22:0x005d, B:23:0x0064, B:25:0x006c, B:26:0x0073, B:28:0x007b, B:8:0x001b), top: B:34:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            QKH qkh = new QKH();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1874255346:
                                if (!strA0q.equals("embedding_feature")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    qkh.A01 = AbstractC39481nm.A01(abstractC78133k5, c4mv, Double.class);
                                    break;
                                }
                            case -1128704554:
                                if (strA0q.equals("dense_feature")) {
                                    qkh.A04 = AbstractC50865Og0.A0h(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -97328952:
                                if (strA0q.equals("string_feature")) {
                                    qkh.A05 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 657593593:
                                if (strA0q.equals("id_list_feature")) {
                                    qkh.A02 = AbstractC39481nm.A01(abstractC78133k5, c4mv, Integer.class);
                                    break;
                                }
                                break;
                            case 1618644733:
                                if (strA0q.equals("smart_crop_feature")) {
                                    qkh.A00 = AbstractC50866Og1.A0R(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 2003694214:
                                if (strA0q.equals("id_score_list_feature")) {
                                    qkh.A03 = AbstractC39481nm.A01(abstractC78133k5, c4mv, InspirationIdScoreFeatureValue.class);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationContextualFeatureData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationContextualFeatureData(qkh);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationContextualFeatureData inspirationContextualFeatureData = (InspirationContextualFeatureData) obj;
            c4mk.A0m();
            AbstractC39481nm.A0A(c4mk, inspirationContextualFeatureData.A04, "dense_feature");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "embedding_feature", inspirationContextualFeatureData.A01);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "id_list_feature", inspirationContextualFeatureData.A02);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "id_score_list_feature", inspirationContextualFeatureData.A03);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationContextualFeatureData.A00, "smart_crop_feature");
            AbstractC39481nm.A0E(c4mk, "string_feature", inspirationContextualFeatureData.A05);
            c4mk.A0j();
        }
    }

    public InspirationContextualFeatureData() {
        this.A04 = null;
        this.A01 = null;
        this.A02 = null;
        this.A03 = null;
        this.A00 = null;
        this.A05 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public InspirationContextualFeatureData(QKH qkh) {
        this.A04 = qkh.A04;
        this.A01 = qkh.A01;
        this.A02 = qkh.A02;
        this.A03 = qkh.A03;
        this.A00 = qkh.A00;
        this.A05 = qkh.A05;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationContextualFeatureData) {
                InspirationContextualFeatureData inspirationContextualFeatureData = (InspirationContextualFeatureData) obj;
                if (!C24750yX.areEqual(this.A04, inspirationContextualFeatureData.A04) || !C24750yX.areEqual(this.A01, inspirationContextualFeatureData.A01) || !C24750yX.areEqual(this.A02, inspirationContextualFeatureData.A02) || !C24750yX.areEqual(this.A03, inspirationContextualFeatureData.A03) || !C24750yX.areEqual(this.A00, inspirationContextualFeatureData.A00) || !C24750yX.areEqual(this.A05, inspirationContextualFeatureData.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A05, C2N6.A04(this.A00, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A04))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        AbstractC44815L6u.A10(parcel, this.A04);
        ImmutableList immutableList = this.A01;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                AbstractC50866Og1.A17(parcel, c4ggA16);
            }
        }
        ImmutableList immutableList2 = this.A02;
        if (immutableList2 == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA162 = ECK.A16(parcel, immutableList2);
            while (c4ggA162.hasNext()) {
                parcel.writeInt(C18P.A08(c4ggA162));
            }
        }
        ImmutableList immutableList3 = this.A03;
        if (immutableList3 == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA163 = ECK.A16(parcel, immutableList3);
            while (c4ggA163.hasNext()) {
                parcel.writeParcelable((InspirationIdScoreFeatureValue) c4ggA163.next(), i);
            }
        }
        AbstractC50866Og1.A0y(parcel, this.A00, i);
        String str = this.A05;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
