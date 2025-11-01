package com.facebook.pages.bizapp.config.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.EnumC39391nP;
import p000X.L8J;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes9.dex */
public final class BizAppBusinessPermissions implements Parcelable {
    public static final Parcelable.Creator CREATOR = L8J.A00(34);
    public boolean A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001f A[Catch: Exception -> 0x00ec, TryCatch #0 {Exception -> 0x00ec, blocks: (B:3:0x000c, B:5:0x0014, B:6:0x001c, B:7:0x001f, B:11:0x002c, B:13:0x0034, B:14:0x0039, B:16:0x0041, B:17:0x0046, B:19:0x004e, B:20:0x0053, B:22:0x005b, B:23:0x0060, B:25:0x0068, B:26:0x006d, B:28:0x0075, B:29:0x007a, B:31:0x0082, B:32:0x0087, B:34:0x008f, B:35:0x0094, B:37:0x009c, B:38:0x00a1, B:40:0x00a9, B:41:0x00af, B:43:0x00b7, B:44:0x00bd, B:46:0x00c5, B:8:0x0022), top: B:52:0x000c }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            boolean zA1S = false;
            boolean zA1S2 = false;
            boolean zA1S3 = false;
            boolean zA1S4 = false;
            boolean zA1S5 = false;
            boolean zA1S6 = false;
            boolean zA1S7 = false;
            boolean zA1S8 = false;
            boolean zA1S9 = false;
            boolean zA1S10 = false;
            boolean zA1S11 = false;
            boolean zA1S12 = false;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1723908420:
                                if (!strA1q.equals("can_create_ads")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    zA1S5 = abstractC78133k5.A1S();
                                    break;
                                }
                            case -1576092154:
                                if (strA1q.equals("can_view_insights")) {
                                    zA1S12 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1304130977:
                                if (strA1q.equals("can_send_message")) {
                                    zA1S11 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -490388960:
                                if (strA1q.equals("can_access_activity_log")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -472062230:
                                if (strA1q.equals("can_edit_profile_info")) {
                                    zA1S6 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -295222847:
                                if (strA1q.equals("can_login_as_profile")) {
                                    zA1S8 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -268751362:
                                if (strA1q.equals("can_link_non_business_page_with_ig")) {
                                    zA1S7 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -236661366:
                                if (strA1q.equals("can_ban_user")) {
                                    zA1S4 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -114780807:
                                if (strA1q.equals("can_manage_permissions")) {
                                    zA1S10 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 15468876:
                                if (strA1q.equals("can_manage_leads")) {
                                    zA1S9 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 396595469:
                                if (strA1q.equals("can_add_post")) {
                                    zA1S3 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 862290642:
                                if (strA1q.equals("can_add_comment")) {
                                    zA1S2 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, BizAppBusinessPermissions.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            BizAppBusinessPermissions bizAppBusinessPermissions = new BizAppBusinessPermissions();
            bizAppBusinessPermissions.A00 = zA1S;
            bizAppBusinessPermissions.A01 = zA1S2;
            bizAppBusinessPermissions.A02 = zA1S3;
            bizAppBusinessPermissions.A03 = zA1S4;
            bizAppBusinessPermissions.A04 = zA1S5;
            bizAppBusinessPermissions.A05 = zA1S6;
            bizAppBusinessPermissions.A06 = zA1S7;
            bizAppBusinessPermissions.A07 = zA1S8;
            bizAppBusinessPermissions.A08 = zA1S9;
            bizAppBusinessPermissions.A09 = zA1S10;
            bizAppBusinessPermissions.A0A = zA1S11;
            bizAppBusinessPermissions.A0B = zA1S12;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return bizAppBusinessPermissions;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            BizAppBusinessPermissions bizAppBusinessPermissions = (BizAppBusinessPermissions) obj;
            c4mk.A0m();
            boolean z = bizAppBusinessPermissions.A00;
            c4mk.A16("can_access_activity_log");
            c4mk.A1D(z);
            boolean z2 = bizAppBusinessPermissions.A01;
            c4mk.A16("can_add_comment");
            c4mk.A1D(z2);
            boolean z3 = bizAppBusinessPermissions.A02;
            c4mk.A16("can_add_post");
            c4mk.A1D(z3);
            boolean z4 = bizAppBusinessPermissions.A03;
            c4mk.A16("can_ban_user");
            c4mk.A1D(z4);
            boolean z5 = bizAppBusinessPermissions.A04;
            c4mk.A16("can_create_ads");
            c4mk.A1D(z5);
            boolean z6 = bizAppBusinessPermissions.A05;
            c4mk.A16("can_edit_profile_info");
            c4mk.A1D(z6);
            boolean z7 = bizAppBusinessPermissions.A06;
            c4mk.A16("can_link_non_business_page_with_ig");
            c4mk.A1D(z7);
            boolean z8 = bizAppBusinessPermissions.A07;
            c4mk.A16("can_login_as_profile");
            c4mk.A1D(z8);
            boolean z9 = bizAppBusinessPermissions.A08;
            c4mk.A16("can_manage_leads");
            c4mk.A1D(z9);
            boolean z10 = bizAppBusinessPermissions.A09;
            c4mk.A16("can_manage_permissions");
            c4mk.A1D(z10);
            boolean z11 = bizAppBusinessPermissions.A0A;
            c4mk.A16("can_send_message");
            c4mk.A1D(z11);
            boolean z12 = bizAppBusinessPermissions.A0B;
            c4mk.A16("can_view_insights");
            c4mk.A1D(z12);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BizAppBusinessPermissions) {
                BizAppBusinessPermissions bizAppBusinessPermissions = (BizAppBusinessPermissions) obj;
                if (this.A00 != bizAppBusinessPermissions.A00 || this.A01 != bizAppBusinessPermissions.A01 || this.A02 != bizAppBusinessPermissions.A02 || this.A03 != bizAppBusinessPermissions.A03 || this.A04 != bizAppBusinessPermissions.A04 || this.A05 != bizAppBusinessPermissions.A05 || this.A06 != bizAppBusinessPermissions.A06 || this.A07 != bizAppBusinessPermissions.A07 || this.A08 != bizAppBusinessPermissions.A08 || this.A09 != bizAppBusinessPermissions.A09 || this.A0A != bizAppBusinessPermissions.A0A || this.A0B != bizAppBusinessPermissions.A0B) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A05(this.A00), this.A01), this.A02), this.A03), this.A04), this.A05), this.A06), this.A07), this.A08), this.A09), this.A0A), this.A0B);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00 ? 1 : 0);
        parcel.writeInt(this.A01 ? 1 : 0);
        parcel.writeInt(this.A02 ? 1 : 0);
        parcel.writeInt(this.A03 ? 1 : 0);
        parcel.writeInt(this.A04 ? 1 : 0);
        parcel.writeInt(this.A05 ? 1 : 0);
        parcel.writeInt(this.A06 ? 1 : 0);
        parcel.writeInt(this.A07 ? 1 : 0);
        parcel.writeInt(this.A08 ? 1 : 0);
        parcel.writeInt(this.A09 ? 1 : 0);
        parcel.writeInt(this.A0A ? 1 : 0);
        parcel.writeInt(this.A0B ? 1 : 0);
    }
}
