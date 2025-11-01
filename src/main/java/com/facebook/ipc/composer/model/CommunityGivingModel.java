package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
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
import p000X.ECG;
import p000X.ECH;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes11.dex */
public final class CommunityGivingModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(21);
    public ImmutableList A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001c A[Catch: Exception -> 0x00a4, TryCatch #0 {Exception -> 0x00a4, blocks: (B:3:0x0009, B:5:0x0011, B:6:0x0019, B:7:0x001c, B:11:0x0028, B:13:0x0030, B:14:0x003a, B:16:0x0042, B:17:0x004c, B:19:0x0054, B:20:0x0059, B:22:0x0061, B:23:0x0066, B:25:0x006e, B:8:0x001f), top: B:31:0x0009 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = "";
            ImmutableList immutableListM410of = ImmutableList.m410of();
            String strA042 = "";
            String strA0z = "";
            String strA0z2 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1443111799:
                                if (!strA1q.equals("image_i_ds")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    immutableListM410of = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    C2N6.A07(immutableListM410of, "imageIDs");
                                    break;
                                }
                            case -321157520:
                                if (strA1q.equals("draft_i_d")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA04, "draftID");
                                    break;
                                }
                                break;
                            case 3575610:
                                if (strA1q.equals("type")) {
                                    strA0z2 = ECH.A0z(abstractC78133k5, "type");
                                    break;
                                }
                                break;
                            case 110371416:
                                if (strA1q.equals("title")) {
                                    strA0z = ECH.A0z(abstractC78133k5, "title");
                                    break;
                                }
                                break;
                            case 1723879312:
                                if (strA1q.equals("publish_target_i_d")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA042, "publishTargetID");
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, CommunityGivingModel.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            CommunityGivingModel communityGivingModel = new CommunityGivingModel();
            C2N6.A07(strA04, "draftID");
            communityGivingModel.A01 = strA04;
            C2N6.A07(immutableListM410of, "imageIDs");
            communityGivingModel.A00 = immutableListM410of;
            C2N6.A07(strA042, "publishTargetID");
            communityGivingModel.A02 = strA042;
            C2N6.A07(strA0z, "title");
            communityGivingModel.A03 = strA0z;
            C2N6.A07(strA0z2, "type");
            communityGivingModel.A04 = strA0z2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return communityGivingModel;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            CommunityGivingModel communityGivingModel = (CommunityGivingModel) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "draft_i_d", communityGivingModel.A01);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "image_i_ds", communityGivingModel.A00);
            AbstractC39481nm.A0E(c4mk, "publish_target_i_d", communityGivingModel.A02);
            AbstractC39481nm.A0E(c4mk, "title", communityGivingModel.A03);
            AbstractC39481nm.A0E(c4mk, "type", communityGivingModel.A04);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CommunityGivingModel) {
                CommunityGivingModel communityGivingModel = (CommunityGivingModel) obj;
                if (!C24750yX.areEqual(this.A01, communityGivingModel.A01) || !C24750yX.areEqual(this.A00, communityGivingModel.A00) || !C24750yX.areEqual(this.A02, communityGivingModel.A02) || !C24750yX.areEqual(this.A03, communityGivingModel.A03) || !C24750yX.areEqual(this.A04, communityGivingModel.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A00, C2N6.A03(this.A01)))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A01);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A00);
        while (c4ggA0a.hasNext()) {
            C18O.A0z(parcel, c4ggA0a);
        }
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
        parcel.writeString(this.A04);
    }
}
