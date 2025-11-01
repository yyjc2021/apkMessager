package com.facebook.ipc.inspiration.config.memories;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50865Og0;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54143QqF;
import p000X.ECK;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationThenAndNowModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(75);
    public ImmutableList A00;
    public ImmutableList A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001a A[Catch: Exception -> 0x00a5, TryCatch #0 {Exception -> 0x00a5, blocks: (B:3:0x0007, B:5:0x000f, B:6:0x0017, B:7:0x001a, B:11:0x0026, B:13:0x002f, B:14:0x0034, B:16:0x003d, B:17:0x0048, B:19:0x0051, B:20:0x0056, B:22:0x005f, B:23:0x006a, B:25:0x0072, B:26:0x0077, B:28:0x007f, B:8:0x001d), top: B:34:0x0007 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            ImmutableList immutableListA0X = null;
            ImmutableList immutableListA0X2 = null;
            String strA04 = null;
            String strA042 = null;
            String strA043 = "";
            String strA044 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1652324789:
                                if (!strA0q.equals("then_photo_blurred_url")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case -1588292313:
                                if (strA0q.equals("then_photo_timestamp")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA043, "thenPhotoTimestamp");
                                    break;
                                }
                                break;
                            case -1244683553:
                                if (strA0q.equals("then_photo_i_d")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1244671427:
                                if (strA0q.equals("then_photo_uri")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA044, "thenPhotoUri");
                                    break;
                                }
                                break;
                            case -1185863658:
                                if (strA0q.equals("ai_frames_ids")) {
                                    immutableListA0X = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 1893303110:
                                if (strA0q.equals("ai_frames_urls")) {
                                    immutableListA0X2 = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationThenAndNowModel.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            InspirationThenAndNowModel inspirationThenAndNowModel = new InspirationThenAndNowModel();
            inspirationThenAndNowModel.A00 = immutableListA0X;
            inspirationThenAndNowModel.A01 = immutableListA0X2;
            inspirationThenAndNowModel.A02 = strA04;
            inspirationThenAndNowModel.A03 = strA042;
            C2N6.A07(strA043, "thenPhotoTimestamp");
            inspirationThenAndNowModel.A04 = strA043;
            C2N6.A07(strA044, "thenPhotoUri");
            inspirationThenAndNowModel.A05 = strA044;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return inspirationThenAndNowModel;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationThenAndNowModel inspirationThenAndNowModel = (InspirationThenAndNowModel) obj;
            c4mk.A0m();
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "ai_frames_ids", inspirationThenAndNowModel.A00);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "ai_frames_urls", inspirationThenAndNowModel.A01);
            AbstractC39481nm.A0E(c4mk, "then_photo_blurred_url", inspirationThenAndNowModel.A02);
            AbstractC39481nm.A0E(c4mk, "then_photo_i_d", inspirationThenAndNowModel.A03);
            AbstractC39481nm.A0E(c4mk, "then_photo_timestamp", inspirationThenAndNowModel.A04);
            AbstractC39481nm.A0E(c4mk, "then_photo_uri", inspirationThenAndNowModel.A05);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationThenAndNowModel) {
                InspirationThenAndNowModel inspirationThenAndNowModel = (InspirationThenAndNowModel) obj;
                if (!C24750yX.areEqual(this.A00, inspirationThenAndNowModel.A00) || !C24750yX.areEqual(this.A01, inspirationThenAndNowModel.A01) || !C24750yX.areEqual(this.A02, inspirationThenAndNowModel.A02) || !C24750yX.areEqual(this.A03, inspirationThenAndNowModel.A03) || !C24750yX.areEqual(this.A04, inspirationThenAndNowModel.A04) || !C24750yX.areEqual(this.A05, inspirationThenAndNowModel.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        ImmutableList immutableList = this.A00;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                C18O.A0z(parcel, c4ggA16);
            }
        }
        ImmutableList immutableList2 = this.A01;
        if (immutableList2 == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA162 = ECK.A16(parcel, immutableList2);
            while (c4ggA162.hasNext()) {
                C18O.A0z(parcel, c4ggA162);
            }
        }
        C18P.A10(parcel, this.A02);
        C18P.A10(parcel, this.A03);
        parcel.writeString(this.A04);
        parcel.writeString(this.A05);
    }
}
