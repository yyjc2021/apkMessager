package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC50865Og0;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.ECK;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes11.dex */
public final class ComposerBizData implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(33);
    public long A00;
    public Long A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0028 A[Catch: Exception -> 0x0126, TryCatch #0 {Exception -> 0x0126, blocks: (B:3:0x0011, B:5:0x001b, B:6:0x0025, B:7:0x0028, B:11:0x0035, B:13:0x003d, B:14:0x0042, B:16:0x004a, B:17:0x004f, B:19:0x0057, B:20:0x005c, B:22:0x0064, B:23:0x0069, B:25:0x0071, B:26:0x0076, B:28:0x007e, B:29:0x0088, B:31:0x0090, B:32:0x0099, B:34:0x00a1, B:35:0x00a6, B:37:0x00ae, B:38:0x00b4, B:40:0x00bc, B:41:0x00c2, B:43:0x00ca, B:44:0x00d0, B:46:0x00d8, B:47:0x00de, B:49:0x00e6, B:50:0x00ec, B:52:0x00f4, B:8:0x002b), top: B:58:0x0011 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            String strA042 = null;
            boolean zA1S = false;
            String strA043 = null;
            String strA044 = null;
            String strA045 = null;
            boolean zA1S2 = false;
            boolean zA1S3 = false;
            boolean zA1S4 = false;
            long jA16 = 0;
            String strA046 = null;
            Long lA19 = null;
            String strA047 = null;
            String strA048 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -833026540:
                                if (!strA1q.equals("ig_business_account_profile_pic_url")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case -803548981:
                                if (strA1q.equals("page_id")) {
                                    jA16 = abstractC78133k5.A16();
                                    break;
                                }
                                break;
                            case -799136893:
                                if (strA1q.equals("entry_point")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -709953183:
                                if (strA1q.equals("ig_business_presence_id")) {
                                    strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 93196698:
                                if (strA1q.equals("is_product_tagging_available")) {
                                    zA1S4 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 333183192:
                                if (strA1q.equals("is_f_b_video_unification_enabled")) {
                                    zA1S3 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 344179483:
                                if (strA1q.equals("ig_business_account_name")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 692873285:
                                if (strA1q.equals("publish_schedule_time")) {
                                    lA19 = ECK.A19(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 883692091:
                                if (strA1q.equals("page_name")) {
                                    strA048 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA048, "pageName");
                                    break;
                                }
                                break;
                            case 1180924656:
                                if (strA1q.equals("has_boost_permission")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1230072246:
                                if (strA1q.equals("is_f_b_video_unification_disclaimer_shown")) {
                                    zA1S2 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1299055348:
                                if (strA1q.equals("page_profile_pic_url")) {
                                    strA046 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1451067523:
                                if (strA1q.equals("fb_business_presence_id")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1661853540:
                                if (strA1q.equals("session_id")) {
                                    strA047 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerBizData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerBizData composerBizData = new ComposerBizData();
            composerBizData.A02 = strA04;
            composerBizData.A03 = strA042;
            composerBizData.A0A = zA1S;
            composerBizData.A04 = strA043;
            composerBizData.A05 = strA044;
            composerBizData.A06 = strA045;
            composerBizData.A0B = zA1S2;
            composerBizData.A0C = zA1S3;
            composerBizData.A0D = zA1S4;
            composerBizData.A00 = jA16;
            C2N6.A07(strA048, "pageName");
            composerBizData.A07 = strA048;
            composerBizData.A08 = strA046;
            composerBizData.A01 = lA19;
            composerBizData.A09 = strA047;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerBizData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerBizData composerBizData = (ComposerBizData) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "entry_point", composerBizData.A02);
            AbstractC39481nm.A0E(c4mk, "fb_business_presence_id", composerBizData.A03);
            boolean z = composerBizData.A0A;
            c4mk.A16("has_boost_permission");
            c4mk.A1D(z);
            AbstractC39481nm.A0E(c4mk, "ig_business_account_name", composerBizData.A04);
            AbstractC39481nm.A0E(c4mk, "ig_business_account_profile_pic_url", composerBizData.A05);
            AbstractC39481nm.A0E(c4mk, "ig_business_presence_id", composerBizData.A06);
            boolean z2 = composerBizData.A0B;
            c4mk.A16("is_f_b_video_unification_disclaimer_shown");
            c4mk.A1D(z2);
            boolean z3 = composerBizData.A0C;
            c4mk.A16("is_f_b_video_unification_enabled");
            c4mk.A1D(z3);
            boolean z4 = composerBizData.A0D;
            c4mk.A16("is_product_tagging_available");
            c4mk.A1D(z4);
            long j = composerBizData.A00;
            c4mk.A16("page_id");
            c4mk.A0u(j);
            AbstractC39481nm.A0E(c4mk, "page_name", composerBizData.A07);
            AbstractC39481nm.A0E(c4mk, "page_profile_pic_url", composerBizData.A08);
            AbstractC39481nm.A0D(c4mk, composerBizData.A01, "publish_schedule_time");
            AbstractC39481nm.A0E(c4mk, "session_id", composerBizData.A09);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerBizData) {
                ComposerBizData composerBizData = (ComposerBizData) obj;
                if (!C24750yX.areEqual(this.A02, composerBizData.A02) || !C24750yX.areEqual(this.A03, composerBizData.A03) || this.A0A != composerBizData.A0A || !C24750yX.areEqual(this.A04, composerBizData.A04) || !C24750yX.areEqual(this.A05, composerBizData.A05) || !C24750yX.areEqual(this.A06, composerBizData.A06) || this.A0B != composerBizData.A0B || this.A0C != composerBizData.A0C || this.A0D != composerBizData.A0D || this.A00 != composerBizData.A00 || !C24750yX.areEqual(this.A07, composerBizData.A07) || !C24750yX.areEqual(this.A08, composerBizData.A08) || !C24750yX.areEqual(this.A01, composerBizData.A01) || !C24750yX.areEqual(this.A09, composerBizData.A09)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A09, C2N6.A04(this.A01, C2N6.A04(this.A08, C2N6.A04(this.A07, C2N6.A01(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A02(C2N6.A04(this.A03, C2N6.A03(this.A02)), this.A0A)))), this.A0B), this.A0C), this.A0D), this.A00)))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A02);
        C18P.A10(parcel, this.A03);
        parcel.writeInt(this.A0A ? 1 : 0);
        C18P.A10(parcel, this.A04);
        C18P.A10(parcel, this.A05);
        C18P.A10(parcel, this.A06);
        parcel.writeInt(this.A0B ? 1 : 0);
        parcel.writeInt(this.A0C ? 1 : 0);
        parcel.writeInt(this.A0D ? 1 : 0);
        parcel.writeLong(this.A00);
        parcel.writeString(this.A07);
        C18P.A10(parcel, this.A08);
        C18P.A0z(parcel, this.A01);
        String str = this.A09;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
