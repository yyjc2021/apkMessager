package com.facebook.pages.bizapp.config.model.businessscoping;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC165647oU;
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
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.ECK;
import p000X.EnumC39391nP;
import p000X.L8J;
import p000X.SXU;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes9.dex */
public final class BizAppAssetSummary implements Parcelable {
    public static final Parcelable.Creator CREATOR = L8J.A00(39);
    public long A00;
    public long A01;
    public SXU A02;
    public Long A03;
    public Long A04;
    public Long A05;
    public Long A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0032 A[Catch: Exception -> 0x0177, TryCatch #0 {Exception -> 0x0177, blocks: (B:3:0x001b, B:5:0x0025, B:6:0x002f, B:7:0x0032, B:11:0x003f, B:13:0x0047, B:14:0x0050, B:16:0x0058, B:17:0x0062, B:19:0x006a, B:20:0x0074, B:22:0x007c, B:23:0x0081, B:25:0x0089, B:26:0x008e, B:28:0x0097, B:29:0x009c, B:31:0x00a4, B:32:0x00a9, B:34:0x00b1, B:35:0x00b6, B:37:0x00be, B:38:0x00c4, B:40:0x00cc, B:41:0x00d2, B:43:0x00da, B:44:0x00e0, B:46:0x00e8, B:47:0x00ee, B:49:0x00f6, B:50:0x00fc, B:52:0x0104, B:53:0x010a, B:55:0x0112, B:56:0x0118, B:58:0x0120, B:59:0x0126, B:61:0x012e, B:8:0x0035), top: B:67:0x001b }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            long jA16 = 0;
            SXU sxu = null;
            String strA04 = null;
            Long lA19 = null;
            boolean zA1S = false;
            boolean zA1S2 = false;
            boolean zA1S3 = false;
            Long lA192 = null;
            String strA042 = null;
            boolean zA1S4 = false;
            boolean zA1S5 = false;
            boolean zA1S6 = false;
            Long lA193 = null;
            long jA162 = 0;
            Long lA194 = null;
            String strA043 = "";
            String strA044 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -2001576335:
                                if (!strA1q.equals("is_tool_ready")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    zA1S6 = abstractC78133k5.A1S();
                                    break;
                                }
                            case -1956766558:
                                if (strA1q.equals("auth_token")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1382504486:
                                if (strA1q.equals("bpn_id")) {
                                    lA19 = ECK.A19(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -1096595367:
                                if (strA1q.equals("ig_business_id")) {
                                    lA192 = ECK.A19(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -830394046:
                                if (strA1q.equals("is_ig_only_presence")) {
                                    zA1S5 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -803548981:
                                if (strA1q.equals("page_id")) {
                                    lA193 = ECK.A19(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -706235483:
                                if (strA1q.equals("is_facebook_profile")) {
                                    zA1S4 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -685812624:
                                if (strA1q.equals("has_linked_whats_app")) {
                                    zA1S2 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -487349530:
                                if (strA1q.equals("scope_id")) {
                                    jA162 = abstractC78133k5.A16();
                                    break;
                                }
                                break;
                            case -373202742:
                                if (strA1q.equals("asset_id")) {
                                    jA16 = abstractC78133k5.A16();
                                    break;
                                }
                                break;
                            case -161579551:
                                if (strA1q.equals("has_presence_node")) {
                                    zA1S3 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 112883376:
                                if (strA1q.equals("wa_id")) {
                                    lA194 = ECK.A19(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 864595843:
                                if (strA1q.equals("ig_profile_pic_url")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1151016845:
                                if (strA1q.equals("has_linked_ig_account")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1782139044:
                                if (strA1q.equals("profile_pic_url")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA044, "profilePicUrl");
                                    break;
                                }
                                break;
                            case 2129567354:
                                if (strA1q.equals("asset_name")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA043, "assetName");
                                    break;
                                }
                                break;
                            case 2129769257:
                                if (strA1q.equals("asset_type")) {
                                    sxu = (SXU) AbstractC39481nm.A03(abstractC78133k5, c4mv, SXU.class);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, BizAppAssetSummary.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            BizAppAssetSummary bizAppAssetSummary = new BizAppAssetSummary();
            bizAppAssetSummary.A00 = jA16;
            C2N6.A07(strA043, "assetName");
            bizAppAssetSummary.A07 = strA043;
            bizAppAssetSummary.A02 = sxu;
            bizAppAssetSummary.A08 = strA04;
            bizAppAssetSummary.A03 = lA19;
            bizAppAssetSummary.A0B = zA1S;
            bizAppAssetSummary.A0C = zA1S2;
            bizAppAssetSummary.A0D = zA1S3;
            bizAppAssetSummary.A04 = lA192;
            bizAppAssetSummary.A09 = strA042;
            bizAppAssetSummary.A0E = zA1S4;
            bizAppAssetSummary.A0F = zA1S5;
            bizAppAssetSummary.A0G = zA1S6;
            bizAppAssetSummary.A05 = lA193;
            C2N6.A07(strA044, "profilePicUrl");
            bizAppAssetSummary.A0A = strA044;
            bizAppAssetSummary.A01 = jA162;
            bizAppAssetSummary.A06 = lA194;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return bizAppAssetSummary;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            BizAppAssetSummary bizAppAssetSummary = (BizAppAssetSummary) obj;
            c4mk.A0m();
            long j = bizAppAssetSummary.A00;
            c4mk.A16("asset_id");
            c4mk.A0u(j);
            AbstractC39481nm.A0E(c4mk, "asset_name", bizAppAssetSummary.A07);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, bizAppAssetSummary.A02, "asset_type");
            AbstractC39481nm.A0E(c4mk, "auth_token", bizAppAssetSummary.A08);
            AbstractC39481nm.A0D(c4mk, bizAppAssetSummary.A03, "bpn_id");
            boolean z = bizAppAssetSummary.A0B;
            c4mk.A16("has_linked_ig_account");
            c4mk.A1D(z);
            boolean z2 = bizAppAssetSummary.A0C;
            c4mk.A16("has_linked_whats_app");
            c4mk.A1D(z2);
            boolean z3 = bizAppAssetSummary.A0D;
            c4mk.A16("has_presence_node");
            c4mk.A1D(z3);
            AbstractC39481nm.A0D(c4mk, bizAppAssetSummary.A04, "ig_business_id");
            AbstractC39481nm.A0E(c4mk, "ig_profile_pic_url", bizAppAssetSummary.A09);
            boolean z4 = bizAppAssetSummary.A0E;
            c4mk.A16("is_facebook_profile");
            c4mk.A1D(z4);
            boolean z5 = bizAppAssetSummary.A0F;
            c4mk.A16("is_ig_only_presence");
            c4mk.A1D(z5);
            boolean z6 = bizAppAssetSummary.A0G;
            c4mk.A16("is_tool_ready");
            c4mk.A1D(z6);
            AbstractC39481nm.A0D(c4mk, bizAppAssetSummary.A05, "page_id");
            AbstractC39481nm.A0E(c4mk, "profile_pic_url", bizAppAssetSummary.A0A);
            long j2 = bizAppAssetSummary.A01;
            c4mk.A16("scope_id");
            c4mk.A0u(j2);
            AbstractC39481nm.A0D(c4mk, bizAppAssetSummary.A06, "wa_id");
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BizAppAssetSummary) {
                BizAppAssetSummary bizAppAssetSummary = (BizAppAssetSummary) obj;
                if (this.A00 != bizAppAssetSummary.A00 || !C24750yX.areEqual(this.A07, bizAppAssetSummary.A07) || this.A02 != bizAppAssetSummary.A02 || !C24750yX.areEqual(this.A08, bizAppAssetSummary.A08) || !C24750yX.areEqual(this.A03, bizAppAssetSummary.A03) || this.A0B != bizAppAssetSummary.A0B || this.A0C != bizAppAssetSummary.A0C || this.A0D != bizAppAssetSummary.A0D || !C24750yX.areEqual(this.A04, bizAppAssetSummary.A04) || !C24750yX.areEqual(this.A09, bizAppAssetSummary.A09) || this.A0E != bizAppAssetSummary.A0E || this.A0F != bizAppAssetSummary.A0F || this.A0G != bizAppAssetSummary.A0G || !C24750yX.areEqual(this.A05, bizAppAssetSummary.A05) || !C24750yX.areEqual(this.A0A, bizAppAssetSummary.A0A) || this.A01 != bizAppAssetSummary.A01 || !C24750yX.areEqual(this.A06, bizAppAssetSummary.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A06, C2N6.A01(C2N6.A04(this.A0A, C2N6.A04(this.A05, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A09, C2N6.A04(this.A04, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A03, C2N6.A04(this.A08, (C2N6.A04(this.A07, C18O.A00(this.A00) + 31) * 31) + AbstractC165647oU.A08(this.A02))), this.A0B), this.A0C), this.A0D))), this.A0E), this.A0F), this.A0G))), this.A01));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.A00);
        parcel.writeString(this.A07);
        C18P.A0x(parcel, this.A02);
        C18P.A10(parcel, this.A08);
        C18P.A0z(parcel, this.A03);
        parcel.writeInt(this.A0B ? 1 : 0);
        parcel.writeInt(this.A0C ? 1 : 0);
        parcel.writeInt(this.A0D ? 1 : 0);
        C18P.A0z(parcel, this.A04);
        C18P.A10(parcel, this.A09);
        parcel.writeInt(this.A0E ? 1 : 0);
        parcel.writeInt(this.A0F ? 1 : 0);
        parcel.writeInt(this.A0G ? 1 : 0);
        C18P.A0z(parcel, this.A05);
        parcel.writeString(this.A0A);
        parcel.writeLong(this.A01);
        Long l = this.A06;
        if (l == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l.longValue());
        }
    }
}
