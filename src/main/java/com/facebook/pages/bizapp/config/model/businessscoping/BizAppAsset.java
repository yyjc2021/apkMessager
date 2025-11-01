package com.facebook.pages.bizapp.config.model.businessscoping;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.pages.bizapp.config.model.BizAppConfigNode;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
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
import p000X.C4GG;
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
public final class BizAppAsset implements Parcelable {
    public static final Parcelable.Creator CREATOR = L8J.A00(38);
    public int A00;
    public long A01;
    public long A02;
    public SXU A03;
    public BizAppConfigNode A04;
    public ImmutableList A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public boolean A0A;
    public boolean A0B;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0028 A[Catch: Exception -> 0x0135, TryCatch #0 {Exception -> 0x0135, blocks: (B:3:0x0011, B:5:0x001b, B:6:0x0025, B:7:0x0028, B:11:0x0035, B:13:0x003d, B:14:0x0042, B:16:0x004a, B:17:0x0054, B:19:0x005c, B:20:0x0061, B:22:0x006a, B:23:0x0073, B:25:0x007b, B:26:0x0080, B:28:0x0089, B:29:0x0094, B:31:0x009c, B:32:0x00a1, B:34:0x00a9, B:35:0x00b5, B:37:0x00bd, B:38:0x00c3, B:40:0x00cb, B:41:0x00d6, B:43:0x00de, B:44:0x00e9, B:46:0x00f1, B:8:0x002b), top: B:52:0x0011 }] */
        /* JADX WARN: Type inference failed for: r13v1, types: [X.3k5] */
        /* JADX WARN: Type inference failed for: r13v2, types: [X.3k5] */
        /* JADX WARN: Type inference failed for: r13v3, types: [X.1nP] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            ?? r13;
            EnumC39391nP enumC39391nPA00;
            long jA16 = 0;
            SXU sxu = null;
            BizAppConfigNode bizAppConfigNode = null;
            int iA1y = 0;
            boolean zA1S = false;
            long jA162 = 0;
            ImmutableList immutableListA01 = null;
            String strA04 = "";
            String strA042 = "";
            boolean zA1S2 = true;
            String strA043 = "";
            String strA044 = "-1";
            do {
                try {
                    r13 = abstractC78133k5;
                    if (r13.A19() == EnumC39391nP.A03) {
                        String strA1q = r13.A1q();
                        switch (ECG.A03(r13, strA1q)) {
                            case -2001576335:
                                if (!strA1q.equals("is_tool_ready")) {
                                    r13.A2B();
                                    break;
                                } else {
                                    zA1S2 = r13.A1S();
                                    break;
                                }
                            case -1190799401:
                                if (strA1q.equals("iga_id")) {
                                    strA042 = AbstractC39481nm.A04(r13);
                                    C2N6.A07(strA042, "igaId");
                                    break;
                                }
                                break;
                            case -1075593786:
                                if (strA1q.equals("displayed_tool_count")) {
                                    iA1y = r13.A1y();
                                    break;
                                }
                                break;
                            case -907206904:
                                if (strA1q.equals("tab_list")) {
                                    immutableListA01 = AbstractC39481nm.A01(r13, c4mv, String.class);
                                    break;
                                }
                                break;
                            case -487349530:
                                if (strA1q.equals("scope_id")) {
                                    jA162 = r13.A16();
                                    break;
                                }
                                break;
                            case -460070514:
                                if (strA1q.equals("unlinked_wa_mailbox_id")) {
                                    strA044 = AbstractC39481nm.A04(r13);
                                    C2N6.A07(strA044, "unlinkedWaMailboxId");
                                    break;
                                }
                                break;
                            case -373202742:
                                if (strA1q.equals("asset_id")) {
                                    jA16 = r13.A16();
                                    break;
                                }
                                break;
                            case 16822407:
                                if (strA1q.equals("business_presence_node")) {
                                    bizAppConfigNode = (BizAppConfigNode) AbstractC39481nm.A03(r13, c4mv, BizAppConfigNode.class);
                                    break;
                                }
                                break;
                            case 716393440:
                                if (strA1q.equals("is_linked_whats_app")) {
                                    zA1S = r13.A1S();
                                    break;
                                }
                                break;
                            case 1782139044:
                                if (strA1q.equals("profile_pic_url")) {
                                    strA043 = AbstractC39481nm.A04(r13);
                                    C2N6.A07(strA043, "profilePicUrl");
                                    break;
                                }
                                break;
                            case 2129567354:
                                if (strA1q.equals("asset_name")) {
                                    strA04 = AbstractC39481nm.A04(r13);
                                    C2N6.A07(strA04, "assetName");
                                    break;
                                }
                                break;
                            case 2129769257:
                                if (strA1q.equals("asset_type")) {
                                    sxu = (SXU) AbstractC39481nm.A03(r13, c4mv, SXU.class);
                                    break;
                                }
                                break;
                        }
                    }
                    enumC39391nPA00 = AbstractC39461ni.A00(r13);
                    r13 = EnumC39391nP.A02;
                } catch (Exception e) {
                    AbstractC53796QbS.A01(r13, BizAppAsset.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (enumC39391nPA00 != r13);
            BizAppAsset bizAppAsset = new BizAppAsset();
            bizAppAsset.A01 = jA16;
            C2N6.A07(strA04, "assetName");
            bizAppAsset.A06 = strA04;
            bizAppAsset.A03 = sxu;
            bizAppAsset.A04 = bizAppConfigNode;
            bizAppAsset.A00 = iA1y;
            C2N6.A07(strA042, "igaId");
            bizAppAsset.A07 = strA042;
            bizAppAsset.A0A = zA1S;
            bizAppAsset.A0B = zA1S2;
            C2N6.A07(strA043, "profilePicUrl");
            bizAppAsset.A08 = strA043;
            bizAppAsset.A02 = jA162;
            bizAppAsset.A05 = immutableListA01;
            C2N6.A07(strA044, "unlinkedWaMailboxId");
            bizAppAsset.A09 = strA044;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return bizAppAsset;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            BizAppAsset bizAppAsset = (BizAppAsset) obj;
            c4mk.A0m();
            long j = bizAppAsset.A01;
            c4mk.A16("asset_id");
            c4mk.A0u(j);
            AbstractC39481nm.A0E(c4mk, "asset_name", bizAppAsset.A06);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, bizAppAsset.A03, "asset_type");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, bizAppAsset.A04, "business_presence_node");
            int i = bizAppAsset.A00;
            c4mk.A16("displayed_tool_count");
            c4mk.A0q(i);
            AbstractC39481nm.A0E(c4mk, "iga_id", bizAppAsset.A07);
            boolean z = bizAppAsset.A0A;
            c4mk.A16("is_linked_whats_app");
            c4mk.A1D(z);
            boolean z2 = bizAppAsset.A0B;
            c4mk.A16("is_tool_ready");
            c4mk.A1D(z2);
            AbstractC39481nm.A0E(c4mk, "profile_pic_url", bizAppAsset.A08);
            long j2 = bizAppAsset.A02;
            c4mk.A16("scope_id");
            c4mk.A0u(j2);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "tab_list", bizAppAsset.A05);
            AbstractC39481nm.A0E(c4mk, "unlinked_wa_mailbox_id", bizAppAsset.A09);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BizAppAsset) {
                BizAppAsset bizAppAsset = (BizAppAsset) obj;
                if (this.A01 != bizAppAsset.A01 || !C24750yX.areEqual(this.A06, bizAppAsset.A06) || this.A03 != bizAppAsset.A03 || !C24750yX.areEqual(this.A04, bizAppAsset.A04) || this.A00 != bizAppAsset.A00 || !C24750yX.areEqual(this.A07, bizAppAsset.A07) || this.A0A != bizAppAsset.A0A || this.A0B != bizAppAsset.A0B || !C24750yX.areEqual(this.A08, bizAppAsset.A08) || this.A02 != bizAppAsset.A02 || !C24750yX.areEqual(this.A05, bizAppAsset.A05) || !C24750yX.areEqual(this.A09, bizAppAsset.A09)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A09, C2N6.A04(this.A05, C2N6.A01(C2N6.A04(this.A08, C2N6.A02(C2N6.A02(C2N6.A04(this.A07, (C2N6.A04(this.A04, (C2N6.A04(this.A06, C18O.A00(this.A01) + 31) * 31) + AbstractC165647oU.A08(this.A03)) * 31) + this.A00), this.A0A), this.A0B)), this.A02)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.A01);
        parcel.writeString(this.A06);
        C18P.A0x(parcel, this.A03);
        BizAppConfigNode bizAppConfigNode = this.A04;
        if (bizAppConfigNode == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            bizAppConfigNode.writeToParcel(parcel, i);
        }
        parcel.writeInt(this.A00);
        parcel.writeString(this.A07);
        parcel.writeInt(this.A0A ? 1 : 0);
        parcel.writeInt(this.A0B ? 1 : 0);
        parcel.writeString(this.A08);
        parcel.writeLong(this.A02);
        ImmutableList immutableList = this.A05;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                C18O.A0z(parcel, c4ggA16);
            }
        }
        parcel.writeString(this.A09);
    }
}
