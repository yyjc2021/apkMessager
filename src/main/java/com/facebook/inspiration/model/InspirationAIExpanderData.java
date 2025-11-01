package com.facebook.inspiration.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.inspiration.genai.aiexpander.model.AIExpanderImage;
import com.facebook.ipc.media.data.MediaData;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC165647oU;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93734aB;
import p000X.AbstractC93764aE;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54144QqG;
import p000X.ECJ;
import p000X.EnumC39391nP;
import p000X.EnumC52235Pgy;
import p000X.PhT;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationAIExpanderData implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(57);
    public EnumC52235Pgy A00;
    public AIExpanderImage A01;
    public PhT A02;
    public PhT A03;
    public MediaData A04;
    public MediaData A05;
    public ImmutableList A06;
    public Boolean A07;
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
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0030 A[Catch: Exception -> 0x016c, TryCatch #0 {Exception -> 0x016c, blocks: (B:3:0x0019, B:5:0x0023, B:6:0x002d, B:7:0x0030, B:11:0x003d, B:13:0x0045, B:14:0x004a, B:16:0x0052, B:17:0x0057, B:19:0x005f, B:20:0x0064, B:22:0x006c, B:23:0x0071, B:25:0x0079, B:26:0x0085, B:28:0x008d, B:29:0x0092, B:31:0x009a, B:32:0x009f, B:34:0x00a7, B:35:0x00ac, B:37:0x00b4, B:38:0x00be, B:40:0x00c6, B:41:0x00cc, B:43:0x00d4, B:44:0x00da, B:46:0x00e2, B:47:0x00e8, B:49:0x00f0, B:50:0x00f6, B:52:0x00fe, B:53:0x0108, B:55:0x0110, B:56:0x0116, B:58:0x011e, B:59:0x0124, B:61:0x012c, B:8:0x0033), top: B:67:0x0019 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            AIExpanderImage aIExpanderImage = null;
            MediaData mediaDataA0U = null;
            PhT phTA0O = null;
            boolean zA1S = false;
            boolean zA1S2 = false;
            EnumC52235Pgy enumC52235Pgy = null;
            String strA04 = null;
            boolean zA1S3 = false;
            boolean zA1S4 = false;
            boolean zA1S5 = false;
            boolean zA1S6 = false;
            Boolean boolA0h = null;
            MediaData mediaDataA0U2 = null;
            String strA042 = null;
            String strA043 = null;
            PhT phTA0O2 = null;
            ImmutableList immutableListM410of = ImmutableList.m410of();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -2058645611:
                                if (!strA0q.equals("ineligible_image_description")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case -1859085788:
                                if (strA0q.equals("did_request_apply_first_generated_media")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1771488664:
                                if (strA0q.equals("original_image_media_source")) {
                                    phTA0O2 = AbstractC50866Og1.A0O(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -1043886560:
                                if (strA0q.equals("backed_up_generated_image")) {
                                    aIExpanderImage = (AIExpanderImage) AbstractC39481nm.A03(abstractC78133k5, c4mv, AIExpanderImage.class);
                                    break;
                                }
                                break;
                            case -490579931:
                                if (strA0q.equals("did_request_cancel_fetch")) {
                                    zA1S2 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -285308572:
                                if (strA0q.equals("is_currently_saving_image")) {
                                    zA1S4 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 25669946:
                                if (strA0q.equals("original_image_handle")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 48150913:
                                if (strA0q.equals("backed_up_media_source")) {
                                    phTA0O = AbstractC50866Og1.A0O(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 546950178:
                                if (strA0q.equals("generating_image_error_type")) {
                                    enumC52235Pgy = (EnumC52235Pgy) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC52235Pgy.class);
                                    break;
                                }
                                break;
                            case 866503837:
                                if (strA0q.equals("is_checking_eligibility")) {
                                    zA1S3 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1199954697:
                                if (strA0q.equals("original_image_mask_handle")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1385063056:
                                if (strA0q.equals("backed_up_media_data")) {
                                    mediaDataA0U = AbstractC50866Og1.A0U(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 1393153832:
                                if (strA0q.equals("generated_images")) {
                                    immutableListM410of = AbstractC39481nm.A01(abstractC78133k5, c4mv, AIExpanderImage.class);
                                    C2N6.A07(immutableListM410of, "generatedImages");
                                    break;
                                }
                                break;
                            case 1823192148:
                                if (strA0q.equals("is_original_image_eligible")) {
                                    boolA0h = AbstractC50866Og1.A0h(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 1887607178:
                                if (strA0q.equals("is_generating_more_images")) {
                                    zA1S5 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1920284013:
                                if (strA0q.equals("original_image")) {
                                    mediaDataA0U2 = AbstractC50866Og1.A0U(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 1985943981:
                                if (strA0q.equals("is_nux_open")) {
                                    zA1S6 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationAIExpanderData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            InspirationAIExpanderData inspirationAIExpanderData = new InspirationAIExpanderData();
            inspirationAIExpanderData.A01 = aIExpanderImage;
            inspirationAIExpanderData.A04 = mediaDataA0U;
            inspirationAIExpanderData.A02 = phTA0O;
            inspirationAIExpanderData.A0B = zA1S;
            inspirationAIExpanderData.A0C = zA1S2;
            C2N6.A07(immutableListM410of, "generatedImages");
            inspirationAIExpanderData.A06 = immutableListM410of;
            inspirationAIExpanderData.A00 = enumC52235Pgy;
            inspirationAIExpanderData.A08 = strA04;
            inspirationAIExpanderData.A0D = zA1S3;
            inspirationAIExpanderData.A0E = zA1S4;
            inspirationAIExpanderData.A0F = zA1S5;
            inspirationAIExpanderData.A0G = zA1S6;
            inspirationAIExpanderData.A07 = boolA0h;
            inspirationAIExpanderData.A05 = mediaDataA0U2;
            inspirationAIExpanderData.A09 = strA042;
            inspirationAIExpanderData.A0A = strA043;
            inspirationAIExpanderData.A03 = phTA0O2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return inspirationAIExpanderData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationAIExpanderData inspirationAIExpanderData = (InspirationAIExpanderData) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationAIExpanderData.A01, "backed_up_generated_image");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationAIExpanderData.A04, "backed_up_media_data");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationAIExpanderData.A02, "backed_up_media_source");
            boolean z = inspirationAIExpanderData.A0B;
            c4mk.A16("did_request_apply_first_generated_media");
            c4mk.A1D(z);
            boolean z2 = inspirationAIExpanderData.A0C;
            c4mk.A16("did_request_cancel_fetch");
            c4mk.A1D(z2);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "generated_images", inspirationAIExpanderData.A06);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationAIExpanderData.A00, "generating_image_error_type");
            AbstractC39481nm.A0E(c4mk, "ineligible_image_description", inspirationAIExpanderData.A08);
            boolean z3 = inspirationAIExpanderData.A0D;
            c4mk.A16("is_checking_eligibility");
            c4mk.A1D(z3);
            boolean z4 = inspirationAIExpanderData.A0E;
            c4mk.A16("is_currently_saving_image");
            c4mk.A1D(z4);
            boolean z5 = inspirationAIExpanderData.A0F;
            c4mk.A16("is_generating_more_images");
            c4mk.A1D(z5);
            boolean z6 = inspirationAIExpanderData.A0G;
            c4mk.A16("is_nux_open");
            c4mk.A1D(z6);
            AbstractC39481nm.A09(c4mk, inspirationAIExpanderData.A07, "is_original_image_eligible");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationAIExpanderData.A05, "original_image");
            AbstractC39481nm.A0E(c4mk, "original_image_handle", inspirationAIExpanderData.A09);
            AbstractC39481nm.A0E(c4mk, "original_image_mask_handle", inspirationAIExpanderData.A0A);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationAIExpanderData.A03, "original_image_media_source");
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationAIExpanderData) {
                InspirationAIExpanderData inspirationAIExpanderData = (InspirationAIExpanderData) obj;
                if (!C24750yX.areEqual(this.A01, inspirationAIExpanderData.A01) || !C24750yX.areEqual(this.A04, inspirationAIExpanderData.A04) || this.A02 != inspirationAIExpanderData.A02 || this.A0B != inspirationAIExpanderData.A0B || this.A0C != inspirationAIExpanderData.A0C || !C24750yX.areEqual(this.A06, inspirationAIExpanderData.A06) || this.A00 != inspirationAIExpanderData.A00 || !C24750yX.areEqual(this.A08, inspirationAIExpanderData.A08) || this.A0D != inspirationAIExpanderData.A0D || this.A0E != inspirationAIExpanderData.A0E || this.A0F != inspirationAIExpanderData.A0F || this.A0G != inspirationAIExpanderData.A0G || !C24750yX.areEqual(this.A07, inspirationAIExpanderData.A07) || !C24750yX.areEqual(this.A05, inspirationAIExpanderData.A05) || !C24750yX.areEqual(this.A09, inspirationAIExpanderData.A09) || !C24750yX.areEqual(this.A0A, inspirationAIExpanderData.A0A) || this.A03 != inspirationAIExpanderData.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = C2N6.A04(this.A0A, C2N6.A04(this.A09, C2N6.A04(this.A05, C2N6.A04(this.A07, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A08, (C2N6.A04(this.A06, C2N6.A02(C2N6.A02((C2N6.A04(this.A04, C2N6.A03(this.A01)) * 31) + AbstractC165647oU.A08(this.A02), this.A0B), this.A0C)) * 31) + AbstractC165647oU.A08(this.A00)), this.A0D), this.A0E), this.A0F), this.A0G)))));
        return (iA04 * 31) + ECJ.A01(this.A03);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        AIExpanderImage aIExpanderImage = this.A01;
        if (aIExpanderImage == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            aIExpanderImage.writeToParcel(parcel, i);
        }
        AbstractC50866Og1.A0z(parcel, this.A04, i);
        C18P.A0x(parcel, this.A02);
        parcel.writeInt(this.A0B ? 1 : 0);
        parcel.writeInt(this.A0C ? 1 : 0);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A06);
        while (c4ggA0a.hasNext()) {
            ((AIExpanderImage) c4ggA0a.next()).writeToParcel(parcel, i);
        }
        C18P.A0x(parcel, this.A00);
        C18P.A10(parcel, this.A08);
        parcel.writeInt(this.A0D ? 1 : 0);
        parcel.writeInt(this.A0E ? 1 : 0);
        parcel.writeInt(this.A0F ? 1 : 0);
        parcel.writeInt(this.A0G ? 1 : 0);
        AbstractC93764aE.A0o(parcel, this.A07);
        AbstractC50866Og1.A0z(parcel, this.A05, i);
        C18P.A10(parcel, this.A09);
        C18P.A10(parcel, this.A0A);
        PhT phT = this.A03;
        if (phT == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            AbstractC93734aB.A1J(parcel, phT);
        }
    }
}
