package com.facebook.messaging.threadview.notificationbanner.model.animated;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECF;
import p000X.ECG;
import p000X.ECH;
import p000X.ECK;
import p000X.EnumC39391nP;
import p000X.GUZ;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes7.dex */
public final class AnimatedThreadActivityBannerSingleViewModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = GUZ.A01(81);
    public AnimatedThreadActivityBannerButtonModel A00;
    public Long A01;
    public Long A02;
    public Long A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0021 A[Catch: Exception -> 0x00cf, TryCatch #0 {Exception -> 0x00cf, blocks: (B:3:0x000c, B:5:0x0014, B:6:0x001e, B:7:0x0021, B:11:0x002e, B:13:0x0036, B:14:0x003b, B:16:0x0043, B:17:0x004c, B:19:0x0054, B:20:0x005e, B:22:0x0066, B:23:0x006b, B:25:0x0073, B:26:0x0078, B:28:0x0080, B:29:0x0085, B:31:0x008d, B:32:0x0092, B:34:0x009a, B:35:0x009f, B:37:0x00a7, B:38:0x00ad, B:40:0x00b5, B:41:0x00bb, B:43:0x00c3, B:8:0x0024), top: B:49:0x000c }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            AnimatedThreadActivityBannerButtonModel animatedThreadActivityBannerButtonModel = null;
            Long lA19 = null;
            String strA042 = null;
            Long lA192 = null;
            String strA043 = null;
            String strA044 = null;
            Long lA193 = null;
            String strA045 = "";
            String strA0z = "";
            String strA0z2 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1724546052:
                                if (!strA1q.equals("description")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case -1377687758:
                                if (strA1q.equals("button")) {
                                    animatedThreadActivityBannerButtonModel = (AnimatedThreadActivityBannerButtonModel) AbstractC39481nm.A03(abstractC78133k5, c4mv, AnimatedThreadActivityBannerButtonModel.class);
                                    break;
                                }
                                break;
                            case -737588058:
                                if (strA1q.equals("icon_uri")) {
                                    strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA045, "iconUri");
                                    break;
                                }
                                break;
                            case -612351174:
                                if (strA1q.equals("phone_number")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -392851860:
                                if (strA1q.equals("total_steps")) {
                                    lA193 = ECK.A19(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 3355:
                                if (strA1q.equals("id")) {
                                    strA0z = ECH.A0z(abstractC78133k5, "id");
                                    break;
                                }
                                break;
                            case 3373707:
                                if (strA1q.equals("name")) {
                                    strA0z2 = ECH.A0z(abstractC78133k5, "name");
                                    break;
                                }
                                break;
                            case 883692091:
                                if (strA1q.equals("page_name")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1231751219:
                                if (strA1q.equals("completed_steps")) {
                                    lA19 = ECK.A19(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 1725551537:
                                if (strA1q.equals("end_time")) {
                                    lA192 = ECK.A19(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 1852205027:
                                if (strA1q.equals("action_uri")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, AnimatedThreadActivityBannerSingleViewModel.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new AnimatedThreadActivityBannerSingleViewModel(animatedThreadActivityBannerButtonModel, lA19, lA192, lA193, strA04, strA042, strA045, strA0z, strA0z2, strA043, strA044);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            AnimatedThreadActivityBannerSingleViewModel animatedThreadActivityBannerSingleViewModel = (AnimatedThreadActivityBannerSingleViewModel) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "action_uri", animatedThreadActivityBannerSingleViewModel.A04);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, animatedThreadActivityBannerSingleViewModel.A00, "button");
            AbstractC39481nm.A0D(c4mk, animatedThreadActivityBannerSingleViewModel.A01, "completed_steps");
            AbstractC39481nm.A0E(c4mk, "description", animatedThreadActivityBannerSingleViewModel.A05);
            AbstractC39481nm.A0D(c4mk, animatedThreadActivityBannerSingleViewModel.A02, "end_time");
            AbstractC39481nm.A0E(c4mk, "icon_uri", animatedThreadActivityBannerSingleViewModel.A06);
            AbstractC39481nm.A0E(c4mk, "id", animatedThreadActivityBannerSingleViewModel.A07);
            AbstractC39481nm.A0E(c4mk, "name", animatedThreadActivityBannerSingleViewModel.A08);
            AbstractC39481nm.A0E(c4mk, "page_name", animatedThreadActivityBannerSingleViewModel.A09);
            AbstractC39481nm.A0E(c4mk, "phone_number", animatedThreadActivityBannerSingleViewModel.A0A);
            AbstractC39481nm.A0D(c4mk, animatedThreadActivityBannerSingleViewModel.A03, "total_steps");
            c4mk.A0j();
        }
    }

    public AnimatedThreadActivityBannerSingleViewModel(AnimatedThreadActivityBannerButtonModel animatedThreadActivityBannerButtonModel, Long l, Long l2, Long l3, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.A04 = str;
        this.A00 = animatedThreadActivityBannerButtonModel;
        this.A01 = l;
        this.A05 = str2;
        this.A02 = l2;
        C2N6.A07(str3, "iconUri");
        this.A06 = str3;
        ECF.A1W(str4);
        this.A07 = str4;
        ECF.A1X(str5);
        this.A08 = str5;
        this.A09 = str6;
        this.A0A = str7;
        this.A03 = l3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AnimatedThreadActivityBannerSingleViewModel) {
                AnimatedThreadActivityBannerSingleViewModel animatedThreadActivityBannerSingleViewModel = (AnimatedThreadActivityBannerSingleViewModel) obj;
                if (!C24750yX.areEqual(this.A04, animatedThreadActivityBannerSingleViewModel.A04) || !C24750yX.areEqual(this.A00, animatedThreadActivityBannerSingleViewModel.A00) || !C24750yX.areEqual(this.A01, animatedThreadActivityBannerSingleViewModel.A01) || !C24750yX.areEqual(this.A05, animatedThreadActivityBannerSingleViewModel.A05) || !C24750yX.areEqual(this.A02, animatedThreadActivityBannerSingleViewModel.A02) || !C24750yX.areEqual(this.A06, animatedThreadActivityBannerSingleViewModel.A06) || !C24750yX.areEqual(this.A07, animatedThreadActivityBannerSingleViewModel.A07) || !C24750yX.areEqual(this.A08, animatedThreadActivityBannerSingleViewModel.A08) || !C24750yX.areEqual(this.A09, animatedThreadActivityBannerSingleViewModel.A09) || !C24750yX.areEqual(this.A0A, animatedThreadActivityBannerSingleViewModel.A0A) || !C24750yX.areEqual(this.A03, animatedThreadActivityBannerSingleViewModel.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A03, C2N6.A04(this.A0A, C2N6.A04(this.A09, C2N6.A04(this.A08, C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A04(this.A02, C2N6.A04(this.A05, C2N6.A04(this.A01, C2N6.A04(this.A00, C2N6.A03(this.A04)))))))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A04);
        C18P.A0w(parcel, this.A00, i);
        C18P.A0z(parcel, this.A01);
        C18P.A10(parcel, this.A05);
        C18P.A0z(parcel, this.A02);
        parcel.writeString(this.A06);
        parcel.writeString(this.A07);
        parcel.writeString(this.A08);
        C18P.A10(parcel, this.A09);
        C18P.A10(parcel, this.A0A);
        Long l = this.A03;
        if (l == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l.longValue());
        }
    }
}
