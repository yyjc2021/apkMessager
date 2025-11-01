package com.facebook.inspiration.model.movableoverlay;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.crossposting.ipc.CxpDownstreamUseXpostMetadata;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC22362AkN;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93754aD;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54145QqH;
import p000X.ECE;
import p000X.ECJ;
import p000X.EnumC39391nP;
import p000X.EnumC52177Peh;
import p000X.Pdl;
import p000X.Pf1;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationPostAndStoryReshareInfo implements Parcelable {
    public static volatile Pf1 A0H;
    public static volatile Pdl A0I;
    public static volatile InspirationReshareMediaInfo A0J;
    public static volatile EnumC52177Peh A0K;
    public static final Parcelable.Creator CREATOR = C54145QqH.A04(64);
    public CxpDownstreamUseXpostMetadata A00;
    public Pf1 A01;
    public Pdl A02;
    public InspirationReshareHeaderInfo A03;
    public InspirationReshareLinkInfo A04;
    public InspirationReshareMediaInfo A05;
    public EnumC52177Peh A06;
    public Integer A07;
    public Integer A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public Set A0E;
    public boolean A0F;
    public boolean A0G;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:76:0x002f A[Catch: Exception -> 0x0187, TryCatch #0 {Exception -> 0x0187, blocks: (B:72:0x0018, B:74:0x0022, B:75:0x002c, B:76:0x002f, B:80:0x003c, B:82:0x0045, B:83:0x004a, B:85:0x0052, B:128:0x0148, B:86:0x0061, B:88:0x0069, B:89:0x006e, B:91:0x0077, B:92:0x007c, B:94:0x0084, B:95:0x0089, B:97:0x0091, B:98:0x009a, B:100:0x00a2, B:101:0x00a7, B:103:0x00af, B:104:0x00b9, B:106:0x00c1, B:107:0x00c7, B:109:0x00cf, B:110:0x00dd, B:112:0x00e5, B:113:0x00eb, B:115:0x00f3, B:116:0x00f9, B:118:0x0105, B:119:0x010b, B:121:0x0113, B:122:0x0121, B:124:0x0129, B:125:0x0133, B:127:0x013b, B:77:0x0032), top: B:134:0x0018 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String str;
            String strA04 = null;
            boolean zA1S = false;
            boolean zA1S2 = false;
            CxpDownstreamUseXpostMetadata cxpDownstreamUseXpostMetadata = null;
            EnumC52177Peh enumC52177Peh = null;
            String strA042 = null;
            String strA043 = null;
            InspirationReshareHeaderInfo inspirationReshareHeaderInfo = null;
            String strA044 = null;
            InspirationReshareLinkInfo inspirationReshareLinkInfo = null;
            InspirationReshareMediaInfo inspirationReshareMediaInfo = null;
            Pf1 pf1 = null;
            Pdl pdl = null;
            Integer numA0l = null;
            String strA045 = null;
            Integer numA0l2 = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1672984966:
                                if (!strA0q.equals("text_color_override")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    numA0l2 = AbstractC50866Og1.A0l(abstractC78133k5, c4mv);
                                    break;
                                }
                            case -1164511044:
                                if (strA0q.equals("reshare_media_info")) {
                                    inspirationReshareMediaInfo = (InspirationReshareMediaInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationReshareMediaInfo.class);
                                    str = "reshareMediaInfo";
                                    C2N6.A07(inspirationReshareMediaInfo, "reshareMediaInfo");
                                    hashSetA0x = AbstractC22362AkN.A13(str, hashSetA0x);
                                    break;
                                }
                                abstractC78133k5.A2B();
                                break;
                            case -982439980:
                                if (strA0q.equals("sticker_background_color")) {
                                    numA0l = AbstractC50866Og1.A0l(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -880905839:
                                if (strA0q.equals("target")) {
                                    strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -645197262:
                                if (strA0q.equals("post_story_permalink_url")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -616366368:
                                if (strA0q.equals("reshare_link_info")) {
                                    inspirationReshareLinkInfo = (InspirationReshareLinkInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationReshareLinkInfo.class);
                                    break;
                                }
                                break;
                            case -589317946:
                                if (strA0q.equals("reshare_content")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -552378131:
                                if (strA0q.equals("reshare_header_info")) {
                                    inspirationReshareHeaderInfo = (InspirationReshareHeaderInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationReshareHeaderInfo.class);
                                    break;
                                }
                                break;
                            case 232393465:
                                if (strA0q.equals("reshare_information")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 474201845:
                                if (strA0q.equals("reshare_target_type")) {
                                    pdl = (Pdl) AbstractC39481nm.A03(abstractC78133k5, c4mv, Pdl.class);
                                    str = "reshareTargetType";
                                    C2N6.A07(pdl, "reshareTargetType");
                                    hashSetA0x = AbstractC22362AkN.A13(str, hashSetA0x);
                                    break;
                                }
                                abstractC78133k5.A2B();
                                break;
                            case 552573414:
                                if (strA0q.equals("caption")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 891729142:
                                if (strA0q.equals("enable_sticker_redesign_for_comment_sharing")) {
                                    zA1S2 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1078651209:
                                if (strA0q.equals(ECE.A00(154))) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1118309263:
                                if (strA0q.equals("reshare_sticker_template")) {
                                    pf1 = (Pf1) AbstractC39481nm.A03(abstractC78133k5, c4mv, Pf1.class);
                                    str = "reshareStickerTemplate";
                                    C2N6.A07(pf1, "reshareStickerTemplate");
                                    hashSetA0x = AbstractC22362AkN.A13(str, hashSetA0x);
                                    break;
                                }
                                abstractC78133k5.A2B();
                                break;
                            case 1654687114:
                                if (strA0q.equals("ig_downstream_use_xpost_metadata")) {
                                    cxpDownstreamUseXpostMetadata = (CxpDownstreamUseXpostMetadata) AbstractC39481nm.A03(abstractC78133k5, c4mv, CxpDownstreamUseXpostMetadata.class);
                                    break;
                                }
                                break;
                            case 1939875509:
                                if (strA0q.equals("media_type")) {
                                    enumC52177Peh = (EnumC52177Peh) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC52177Peh.class);
                                    str = "mediaType";
                                    C2N6.A07(enumC52177Peh, "mediaType");
                                    hashSetA0x = AbstractC22362AkN.A13(str, hashSetA0x);
                                    break;
                                }
                                abstractC78133k5.A2B();
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationPostAndStoryReshareInfo.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            InspirationPostAndStoryReshareInfo inspirationPostAndStoryReshareInfo = new InspirationPostAndStoryReshareInfo();
            inspirationPostAndStoryReshareInfo.A09 = strA04;
            inspirationPostAndStoryReshareInfo.A0F = zA1S;
            inspirationPostAndStoryReshareInfo.A0G = zA1S2;
            inspirationPostAndStoryReshareInfo.A00 = cxpDownstreamUseXpostMetadata;
            inspirationPostAndStoryReshareInfo.A06 = enumC52177Peh;
            inspirationPostAndStoryReshareInfo.A0A = strA042;
            inspirationPostAndStoryReshareInfo.A0B = strA043;
            inspirationPostAndStoryReshareInfo.A03 = inspirationReshareHeaderInfo;
            inspirationPostAndStoryReshareInfo.A0C = strA044;
            inspirationPostAndStoryReshareInfo.A04 = inspirationReshareLinkInfo;
            inspirationPostAndStoryReshareInfo.A05 = inspirationReshareMediaInfo;
            inspirationPostAndStoryReshareInfo.A01 = pf1;
            inspirationPostAndStoryReshareInfo.A02 = pdl;
            inspirationPostAndStoryReshareInfo.A07 = numA0l;
            inspirationPostAndStoryReshareInfo.A0D = strA045;
            inspirationPostAndStoryReshareInfo.A08 = numA0l2;
            inspirationPostAndStoryReshareInfo.A0E = Collections.unmodifiableSet(hashSetA0x);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return inspirationPostAndStoryReshareInfo;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationPostAndStoryReshareInfo inspirationPostAndStoryReshareInfo = (InspirationPostAndStoryReshareInfo) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "caption", inspirationPostAndStoryReshareInfo.A09);
            String strA00 = ECE.A00(154);
            boolean z = inspirationPostAndStoryReshareInfo.A0F;
            c4mk.A16(strA00);
            c4mk.A1D(z);
            boolean z2 = inspirationPostAndStoryReshareInfo.A0G;
            c4mk.A16("enable_sticker_redesign_for_comment_sharing");
            c4mk.A1D(z2);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationPostAndStoryReshareInfo.A00, "ig_downstream_use_xpost_metadata");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationPostAndStoryReshareInfo.A03(), "media_type");
            AbstractC39481nm.A0E(c4mk, "post_story_permalink_url", inspirationPostAndStoryReshareInfo.A0A);
            AbstractC39481nm.A0E(c4mk, "reshare_content", inspirationPostAndStoryReshareInfo.A0B);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationPostAndStoryReshareInfo.A03, "reshare_header_info");
            AbstractC39481nm.A0E(c4mk, "reshare_information", inspirationPostAndStoryReshareInfo.A0C);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationPostAndStoryReshareInfo.A04, "reshare_link_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationPostAndStoryReshareInfo.A02(), "reshare_media_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationPostAndStoryReshareInfo.A00(), "reshare_sticker_template");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationPostAndStoryReshareInfo.A01(), "reshare_target_type");
            AbstractC39481nm.A0C(c4mk, inspirationPostAndStoryReshareInfo.A07, "sticker_background_color");
            AbstractC39481nm.A0E(c4mk, "target", inspirationPostAndStoryReshareInfo.A0D);
            AbstractC39481nm.A0C(c4mk, inspirationPostAndStoryReshareInfo.A08, "text_color_override");
            c4mk.A0j();
        }
    }

    public Pf1 A00() {
        if (this.A0E.contains("reshareStickerTemplate")) {
            return this.A01;
        }
        if (A0H == null) {
            synchronized (this) {
                if (A0H == null) {
                    A0H = Pf1.A0G;
                }
            }
        }
        return A0H;
    }

    public Pdl A01() {
        if (this.A0E.contains("reshareTargetType")) {
            return this.A02;
        }
        if (A0I == null) {
            synchronized (this) {
                if (A0I == null) {
                    A0I = Pdl.A02;
                }
            }
        }
        return A0I;
    }

    public InspirationReshareMediaInfo A02() {
        if (this.A0E.contains("reshareMediaInfo")) {
            return this.A05;
        }
        if (A0J == null) {
            synchronized (this) {
                if (A0J == null) {
                    HashSet hashSetA0x = AnonymousClass001.A0x();
                    A0J = new InspirationReshareMediaInfo(EnumC52177Peh.A02, ImmutableList.m410of(), ImmutableList.m410of(), null, null, AbstractC93764aE.A0e("mediaType", hashSetA0x, hashSetA0x), 0.0f, 0, false);
                }
            }
        }
        return A0J;
    }

    public EnumC52177Peh A03() {
        if (this.A0E.contains("mediaType")) {
            return this.A06;
        }
        if (A0K == null) {
            synchronized (this) {
                if (A0K == null) {
                    A0K = EnumC52177Peh.A02;
                }
            }
        }
        return A0K;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationPostAndStoryReshareInfo) {
                InspirationPostAndStoryReshareInfo inspirationPostAndStoryReshareInfo = (InspirationPostAndStoryReshareInfo) obj;
                if (!C24750yX.areEqual(this.A09, inspirationPostAndStoryReshareInfo.A09) || this.A0F != inspirationPostAndStoryReshareInfo.A0F || this.A0G != inspirationPostAndStoryReshareInfo.A0G || !C24750yX.areEqual(this.A00, inspirationPostAndStoryReshareInfo.A00) || A03() != inspirationPostAndStoryReshareInfo.A03() || !C24750yX.areEqual(this.A0A, inspirationPostAndStoryReshareInfo.A0A) || !C24750yX.areEqual(this.A0B, inspirationPostAndStoryReshareInfo.A0B) || !C24750yX.areEqual(this.A03, inspirationPostAndStoryReshareInfo.A03) || !C24750yX.areEqual(this.A0C, inspirationPostAndStoryReshareInfo.A0C) || !C24750yX.areEqual(this.A04, inspirationPostAndStoryReshareInfo.A04) || !C24750yX.areEqual(A02(), inspirationPostAndStoryReshareInfo.A02()) || A00() != inspirationPostAndStoryReshareInfo.A00() || A01() != inspirationPostAndStoryReshareInfo.A01() || !C24750yX.areEqual(this.A07, inspirationPostAndStoryReshareInfo.A07) || !C24750yX.areEqual(this.A0D, inspirationPostAndStoryReshareInfo.A0D) || !C24750yX.areEqual(this.A08, inspirationPostAndStoryReshareInfo.A08)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A08, C2N6.A04(this.A0D, C2N6.A04(this.A07, (((C2N6.A04(A02(), C2N6.A04(this.A04, C2N6.A04(this.A0C, C2N6.A04(this.A03, C2N6.A04(this.A0B, C2N6.A04(this.A0A, (C2N6.A04(this.A00, C2N6.A02(C2N6.A02(C2N6.A03(this.A09), this.A0F), this.A0G)) * 31) + AbstractC165647oU.A08(A03()))))))) * 31) + AbstractC165647oU.A08(A00())) * 31) + ECJ.A01(A01()))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A09);
        parcel.writeInt(this.A0F ? 1 : 0);
        parcel.writeInt(this.A0G ? 1 : 0);
        C18P.A0w(parcel, this.A00, i);
        C18P.A0x(parcel, this.A06);
        C18P.A10(parcel, this.A0A);
        C18P.A10(parcel, this.A0B);
        C18P.A0w(parcel, this.A03, i);
        C18P.A10(parcel, this.A0C);
        C18P.A0w(parcel, this.A04, i);
        C18P.A0w(parcel, this.A05, i);
        C18P.A0x(parcel, this.A01);
        C18P.A0x(parcel, this.A02);
        C18P.A0y(parcel, this.A07);
        C18P.A10(parcel, this.A0D);
        C18P.A0y(parcel, this.A08);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A0E);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
