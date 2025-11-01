package com.facebook.inspiration.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.inspiration.genai.aibackdrop.model.AIBackdropImage;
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
import p000X.AbstractC50865Og0;
import p000X.AbstractC50866Og1;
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
import p000X.C54144QqG;
import p000X.ECJ;
import p000X.EnumC39391nP;
import p000X.EnumC52235Pgy;
import p000X.PhT;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationAIBackdropData implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(56);
    public int A00;
    public EnumC52235Pgy A01;
    public PhT A02;
    public PhT A03;
    public MediaData A04;
    public MediaData A05;
    public ImmutableList A06;
    public ImmutableList A07;
    public ImmutableList A08;
    public ImmutableList A09;
    public ImmutableList A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x003e A[Catch: Exception -> 0x0167, TryCatch #0 {Exception -> 0x0167, blocks: (B:3:0x0027, B:5:0x0031, B:6:0x003b, B:7:0x003e, B:11:0x004b, B:13:0x0053, B:14:0x005f, B:16:0x0067, B:17:0x006c, B:19:0x0074, B:20:0x0079, B:22:0x0081, B:23:0x0086, B:25:0x008e, B:26:0x0097, B:28:0x009f, B:29:0x00a4, B:31:0x00ac, B:32:0x00b8, B:34:0x00c0, B:35:0x00c6, B:37:0x00ce, B:38:0x00d9, B:40:0x00e1, B:41:0x00e7, B:43:0x00ef, B:44:0x00f5, B:46:0x00fd, B:47:0x0103, B:49:0x010b, B:50:0x0116, B:52:0x011e, B:53:0x0124, B:55:0x012c, B:56:0x0137, B:58:0x013f, B:59:0x0145, B:61:0x014d, B:62:0x0153, B:64:0x015b, B:8:0x0041), top: B:70:0x0027 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            MediaData mediaDataA0U = null;
            PhT phTA0O = null;
            boolean zA1S = false;
            EnumC52235Pgy enumC52235Pgy = null;
            int iA1y = 0;
            boolean zA1S2 = false;
            boolean zA1S3 = false;
            boolean zA1S4 = false;
            MediaData mediaDataA0U2 = null;
            String strA04 = null;
            String strA042 = null;
            PhT phTA0O2 = null;
            String strA043 = null;
            ImmutableList immutableListM410of = ImmutableList.m410of();
            ImmutableList immutableListM410of2 = ImmutableList.m410of();
            ImmutableList immutableListM410of3 = ImmutableList.m410of();
            ImmutableList immutableListM410of4 = ImmutableList.m410of();
            ImmutableList immutableListM410of5 = ImmutableList.m410of();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1876807724:
                                if (!strA0q.equals("prompt_for_generating_images")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case -1783256787:
                                if (strA0q.equals("original_image_id")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1771488664:
                                if (strA0q.equals("original_image_media_source")) {
                                    phTA0O2 = AbstractC50866Og1.A0O(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -1288292824:
                                if (strA0q.equals("pinned_prompts")) {
                                    immutableListM410of3 = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    C2N6.A07(immutableListM410of3, "pinnedPrompts");
                                    break;
                                }
                                break;
                            case -883372938:
                                if (strA0q.equals("is_canceling_a_i_backdrop")) {
                                    zA1S2 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -528216426:
                                if (strA0q.equals("suggested_prompt_reserves")) {
                                    immutableListM410of4 = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    C2N6.A07(immutableListM410of4, "suggestedPromptReserves");
                                    break;
                                }
                                break;
                            case -285308572:
                                if (strA0q.equals("is_currently_saving_image")) {
                                    zA1S3 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 25669946:
                                if (strA0q.equals("original_image_handle")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 48150913:
                                if (strA0q.equals("backed_up_media_source")) {
                                    phTA0O = AbstractC50866Og1.A0O(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 661869171:
                                if (strA0q.equals("suggested_prompts")) {
                                    immutableListM410of5 = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    C2N6.A07(immutableListM410of5, "suggestedPrompts");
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
                                    immutableListM410of2 = AbstractC39481nm.A01(abstractC78133k5, c4mv, AIBackdropImage.class);
                                    C2N6.A07(immutableListM410of2, "generatedImages");
                                    break;
                                }
                                break;
                            case 1543958801:
                                if (strA0q.equals("is_fetching_suggested_prompts")) {
                                    zA1S4 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1636203281:
                                if (strA0q.equals("error_type")) {
                                    enumC52235Pgy = (EnumC52235Pgy) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC52235Pgy.class);
                                    break;
                                }
                                break;
                            case 1652021598:
                                if (strA0q.equals("generating_image_count")) {
                                    iA1y = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 1897544463:
                                if (strA0q.equals("did_show_nux")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1920284013:
                                if (strA0q.equals("original_image")) {
                                    mediaDataA0U2 = AbstractC50866Og1.A0U(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 1999255123:
                                if (strA0q.equals("backed_up_generated_images")) {
                                    immutableListM410of = AbstractC39481nm.A01(abstractC78133k5, c4mv, AIBackdropImage.class);
                                    C2N6.A07(immutableListM410of, "backedUpGeneratedImages");
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationAIBackdropData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationAIBackdropData(enumC52235Pgy, phTA0O, phTA0O2, mediaDataA0U, mediaDataA0U2, immutableListM410of, immutableListM410of2, immutableListM410of3, immutableListM410of4, immutableListM410of5, strA04, strA042, strA043, iA1y, zA1S, zA1S2, zA1S3, zA1S4);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationAIBackdropData inspirationAIBackdropData = (InspirationAIBackdropData) obj;
            c4mk.A0m();
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "backed_up_generated_images", inspirationAIBackdropData.A06);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationAIBackdropData.A04, "backed_up_media_data");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationAIBackdropData.A02, "backed_up_media_source");
            boolean z = inspirationAIBackdropData.A0E;
            c4mk.A16("did_show_nux");
            c4mk.A1D(z);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationAIBackdropData.A01, "error_type");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "generated_images", inspirationAIBackdropData.A07);
            int i = inspirationAIBackdropData.A00;
            c4mk.A16("generating_image_count");
            c4mk.A0q(i);
            boolean z2 = inspirationAIBackdropData.A0F;
            c4mk.A16("is_canceling_a_i_backdrop");
            c4mk.A1D(z2);
            boolean z3 = inspirationAIBackdropData.A0G;
            c4mk.A16("is_currently_saving_image");
            c4mk.A1D(z3);
            boolean z4 = inspirationAIBackdropData.A0H;
            c4mk.A16("is_fetching_suggested_prompts");
            c4mk.A1D(z4);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationAIBackdropData.A05, "original_image");
            AbstractC39481nm.A0E(c4mk, "original_image_handle", inspirationAIBackdropData.A0B);
            AbstractC39481nm.A0E(c4mk, "original_image_id", inspirationAIBackdropData.A0C);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationAIBackdropData.A03, "original_image_media_source");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "pinned_prompts", inspirationAIBackdropData.A08);
            AbstractC39481nm.A0E(c4mk, "prompt_for_generating_images", inspirationAIBackdropData.A0D);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "suggested_prompt_reserves", inspirationAIBackdropData.A09);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "suggested_prompts", inspirationAIBackdropData.A0A);
            c4mk.A0j();
        }
    }

    public InspirationAIBackdropData(EnumC52235Pgy enumC52235Pgy, PhT phT, PhT phT2, MediaData mediaData, MediaData mediaData2, ImmutableList immutableList, ImmutableList immutableList2, ImmutableList immutableList3, ImmutableList immutableList4, ImmutableList immutableList5, String str, String str2, String str3, int i, boolean z, boolean z2, boolean z3, boolean z4) {
        C2N6.A07(immutableList, "backedUpGeneratedImages");
        this.A06 = immutableList;
        this.A04 = mediaData;
        this.A02 = phT;
        this.A0E = z;
        this.A01 = enumC52235Pgy;
        C2N6.A07(immutableList2, "generatedImages");
        this.A07 = immutableList2;
        this.A00 = i;
        this.A0F = z2;
        this.A0G = z3;
        this.A0H = z4;
        this.A05 = mediaData2;
        this.A0B = str;
        this.A0C = str2;
        this.A03 = phT2;
        C2N6.A07(immutableList3, "pinnedPrompts");
        this.A08 = immutableList3;
        this.A0D = str3;
        C2N6.A07(immutableList4, "suggestedPromptReserves");
        this.A09 = immutableList4;
        C2N6.A07(immutableList5, "suggestedPrompts");
        this.A0A = immutableList5;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationAIBackdropData) {
                InspirationAIBackdropData inspirationAIBackdropData = (InspirationAIBackdropData) obj;
                if (!C24750yX.areEqual(this.A06, inspirationAIBackdropData.A06) || !C24750yX.areEqual(this.A04, inspirationAIBackdropData.A04) || this.A02 != inspirationAIBackdropData.A02 || this.A0E != inspirationAIBackdropData.A0E || this.A01 != inspirationAIBackdropData.A01 || !C24750yX.areEqual(this.A07, inspirationAIBackdropData.A07) || this.A00 != inspirationAIBackdropData.A00 || this.A0F != inspirationAIBackdropData.A0F || this.A0G != inspirationAIBackdropData.A0G || this.A0H != inspirationAIBackdropData.A0H || !C24750yX.areEqual(this.A05, inspirationAIBackdropData.A05) || !C24750yX.areEqual(this.A0B, inspirationAIBackdropData.A0B) || !C24750yX.areEqual(this.A0C, inspirationAIBackdropData.A0C) || this.A03 != inspirationAIBackdropData.A03 || !C24750yX.areEqual(this.A08, inspirationAIBackdropData.A08) || !C24750yX.areEqual(this.A0D, inspirationAIBackdropData.A0D) || !C24750yX.areEqual(this.A09, inspirationAIBackdropData.A09) || !C24750yX.areEqual(this.A0A, inspirationAIBackdropData.A0A)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A0A, C2N6.A04(this.A09, C2N6.A04(this.A0D, C2N6.A04(this.A08, (C2N6.A04(this.A0C, C2N6.A04(this.A0B, C2N6.A04(this.A05, C2N6.A02(C2N6.A02(C2N6.A02((C2N6.A04(this.A07, (C2N6.A02((C2N6.A04(this.A04, C2N6.A03(this.A06)) * 31) + AbstractC165647oU.A08(this.A02), this.A0E) * 31) + AbstractC165647oU.A08(this.A01)) * 31) + this.A00, this.A0F), this.A0G), this.A0H)))) * 31) + ECJ.A01(this.A03)))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C4GG c4ggA0a = C18P.A0a(parcel, this.A06);
        while (c4ggA0a.hasNext()) {
            ((AIBackdropImage) c4ggA0a.next()).writeToParcel(parcel, i);
        }
        AbstractC50866Og1.A0z(parcel, this.A04, i);
        C18P.A0x(parcel, this.A02);
        parcel.writeInt(this.A0E ? 1 : 0);
        C18P.A0x(parcel, this.A01);
        C4GG c4ggA0a2 = C18P.A0a(parcel, this.A07);
        while (c4ggA0a2.hasNext()) {
            ((AIBackdropImage) c4ggA0a2.next()).writeToParcel(parcel, i);
        }
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A0F ? 1 : 0);
        parcel.writeInt(this.A0G ? 1 : 0);
        parcel.writeInt(this.A0H ? 1 : 0);
        AbstractC50866Og1.A0z(parcel, this.A05, i);
        C18P.A10(parcel, this.A0B);
        C18P.A10(parcel, this.A0C);
        C18P.A0x(parcel, this.A03);
        C4GG c4ggA0a3 = C18P.A0a(parcel, this.A08);
        while (c4ggA0a3.hasNext()) {
            C18O.A0z(parcel, c4ggA0a3);
        }
        C18P.A10(parcel, this.A0D);
        C4GG c4ggA0a4 = C18P.A0a(parcel, this.A09);
        while (c4ggA0a4.hasNext()) {
            C18O.A0z(parcel, c4ggA0a4);
        }
        C4GG c4ggA0a5 = C18P.A0a(parcel, this.A0A);
        while (c4ggA0a5.hasNext()) {
            C18O.A0z(parcel, c4ggA0a5);
        }
    }
}
