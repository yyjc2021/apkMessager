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
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93764aE;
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
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes11.dex */
public final class ComposerBrandedContentData implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(37);
    public ImmutableList A00;
    public ImmutableList A01;
    public Boolean A02;
    public Boolean A03;
    public Boolean A04;
    public Boolean A05;
    public Integer A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0024 A[Catch: Exception -> 0x0112, TryCatch #0 {Exception -> 0x0112, blocks: (B:3:0x000d, B:5:0x0017, B:6:0x0021, B:7:0x0024, B:11:0x0031, B:13:0x0039, B:14:0x003e, B:16:0x0046, B:17:0x0050, B:19:0x0058, B:20:0x005d, B:22:0x0065, B:23:0x006a, B:25:0x0072, B:26:0x0077, B:28:0x007f, B:29:0x0084, B:31:0x008c, B:32:0x0091, B:34:0x0099, B:35:0x00a0, B:37:0x00a8, B:38:0x00b3, B:40:0x00bb, B:41:0x00c6, B:43:0x00ce, B:44:0x00d4, B:46:0x00dc, B:8:0x0027), top: B:52:0x000d }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            Boolean boolA0h = null;
            Boolean boolA0h2 = null;
            Boolean boolA0h3 = null;
            Integer numA0l = null;
            ImmutableList immutableListA0X = null;
            ImmutableList immutableListA01 = null;
            Boolean boolA0h4 = null;
            String strA042 = null;
            String strA043 = "";
            String strA044 = "";
            String strA045 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1927528099:
                                if (!strA1q.equals("enable_partner_cta")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    boolA0h3 = AbstractC50866Og1.A0h(abstractC78133k5, c4mv);
                                    break;
                                }
                            case -1676885872:
                                if (strA1q.equals("sponsor_name")) {
                                    strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA045, "sponsorName");
                                    break;
                                }
                                break;
                            case -1106255790:
                                if (strA1q.equals("should_create_ad_code")) {
                                    boolA0h4 = AbstractC50866Og1.A0h(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -636869816:
                                if (strA1q.equals("sponsor_subtext")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -570621553:
                                if (strA1q.equals("agency_insights_sharing_auth_token")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -427335994:
                                if (strA1q.equals("enable_audience_restrictions")) {
                                    boolA0h = AbstractC50866Og1.A0h(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -131466334:
                                if (strA1q.equals("post_restriction_countries")) {
                                    immutableListA0X = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -72975251:
                                if (strA1q.equals("post_restriction_regions")) {
                                    immutableListA01 = AbstractC39481nm.A01(abstractC78133k5, c4mv, Integer.class);
                                    break;
                                }
                                break;
                            case 722276448:
                                if (strA1q.equals("sponsor_id")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA043, "sponsorId");
                                    break;
                                }
                                break;
                            case 725101990:
                                if (strA1q.equals("sponsor_image_url")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA044, "sponsorImageUrl");
                                    break;
                                }
                                break;
                            case 862626925:
                                if (strA1q.equals("post_restriction_age")) {
                                    numA0l = AbstractC50866Og1.A0l(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 2082829874:
                                if (strA1q.equals("enable_partner_boosting")) {
                                    boolA0h2 = AbstractC50866Og1.A0h(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerBrandedContentData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerBrandedContentData composerBrandedContentData = new ComposerBrandedContentData();
            composerBrandedContentData.A07 = strA04;
            composerBrandedContentData.A02 = boolA0h;
            composerBrandedContentData.A03 = boolA0h2;
            composerBrandedContentData.A04 = boolA0h3;
            composerBrandedContentData.A06 = numA0l;
            composerBrandedContentData.A00 = immutableListA0X;
            composerBrandedContentData.A01 = immutableListA01;
            composerBrandedContentData.A05 = boolA0h4;
            C2N6.A07(strA043, "sponsorId");
            composerBrandedContentData.A08 = strA043;
            C2N6.A07(strA044, "sponsorImageUrl");
            composerBrandedContentData.A09 = strA044;
            C2N6.A07(strA045, "sponsorName");
            composerBrandedContentData.A0A = strA045;
            composerBrandedContentData.A0B = strA042;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerBrandedContentData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerBrandedContentData composerBrandedContentData = (ComposerBrandedContentData) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "agency_insights_sharing_auth_token", composerBrandedContentData.A07);
            AbstractC39481nm.A09(c4mk, composerBrandedContentData.A02, "enable_audience_restrictions");
            AbstractC39481nm.A09(c4mk, composerBrandedContentData.A03, "enable_partner_boosting");
            AbstractC39481nm.A09(c4mk, composerBrandedContentData.A04, "enable_partner_cta");
            AbstractC39481nm.A0C(c4mk, composerBrandedContentData.A06, "post_restriction_age");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "post_restriction_countries", composerBrandedContentData.A00);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "post_restriction_regions", composerBrandedContentData.A01);
            AbstractC39481nm.A09(c4mk, composerBrandedContentData.A05, "should_create_ad_code");
            AbstractC39481nm.A0E(c4mk, "sponsor_id", composerBrandedContentData.A08);
            AbstractC39481nm.A0E(c4mk, "sponsor_image_url", composerBrandedContentData.A09);
            AbstractC39481nm.A0E(c4mk, "sponsor_name", composerBrandedContentData.A0A);
            AbstractC39481nm.A0E(c4mk, "sponsor_subtext", composerBrandedContentData.A0B);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerBrandedContentData) {
                ComposerBrandedContentData composerBrandedContentData = (ComposerBrandedContentData) obj;
                if (!C24750yX.areEqual(this.A07, composerBrandedContentData.A07) || !C24750yX.areEqual(this.A02, composerBrandedContentData.A02) || !C24750yX.areEqual(this.A03, composerBrandedContentData.A03) || !C24750yX.areEqual(this.A04, composerBrandedContentData.A04) || !C24750yX.areEqual(this.A06, composerBrandedContentData.A06) || !C24750yX.areEqual(this.A00, composerBrandedContentData.A00) || !C24750yX.areEqual(this.A01, composerBrandedContentData.A01) || !C24750yX.areEqual(this.A05, composerBrandedContentData.A05) || !C24750yX.areEqual(this.A08, composerBrandedContentData.A08) || !C24750yX.areEqual(this.A09, composerBrandedContentData.A09) || !C24750yX.areEqual(this.A0A, composerBrandedContentData.A0A) || !C24750yX.areEqual(this.A0B, composerBrandedContentData.A0B)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A0B, C2N6.A04(this.A0A, C2N6.A04(this.A09, C2N6.A04(this.A08, C2N6.A04(this.A05, C2N6.A04(this.A01, C2N6.A04(this.A00, C2N6.A04(this.A06, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A03(this.A07))))))))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A07);
        AbstractC93764aE.A0o(parcel, this.A02);
        AbstractC93764aE.A0o(parcel, this.A03);
        AbstractC93764aE.A0o(parcel, this.A04);
        C18P.A0y(parcel, this.A06);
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
                parcel.writeInt(C18P.A08(c4ggA162));
            }
        }
        AbstractC93764aE.A0o(parcel, this.A05);
        parcel.writeString(this.A08);
        parcel.writeString(this.A09);
        parcel.writeString(this.A0A);
        String str = this.A0B;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
