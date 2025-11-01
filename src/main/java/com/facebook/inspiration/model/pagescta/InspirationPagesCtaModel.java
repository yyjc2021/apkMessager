package com.facebook.inspiration.model.pagescta;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ipc.composer.model.ComposerLocation;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC53796QbS;
import p000X.AbstractC56223RyW;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54145QqH;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationPagesCtaModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54145QqH.A04(95);
    public ComposerLocation A00;
    public ImmutableList A01;
    public ImmutableList A02;
    public ImmutableList A03;
    public ImmutableList A04;
    public String A05;
    public String A06;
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
        /* JADX WARN: Removed duplicated region for block: B:7:0x0039 A[Catch: Exception -> 0x01a4, TryCatch #0 {Exception -> 0x01a4, blocks: (B:3:0x0022, B:5:0x002c, B:6:0x0036, B:7:0x0039, B:11:0x0046, B:13:0x004e, B:14:0x0053, B:16:0x005f, B:17:0x0064, B:19:0x006c, B:20:0x0071, B:22:0x007a, B:23:0x0087, B:25:0x008f, B:26:0x0094, B:28:0x009c, B:29:0x00a1, B:31:0x00aa, B:32:0x00b7, B:34:0x00bf, B:35:0x00c5, B:37:0x00cd, B:38:0x00d3, B:40:0x00db, B:41:0x00e5, B:43:0x00ed, B:44:0x00fa, B:46:0x0102, B:47:0x0108, B:49:0x0111, B:50:0x0117, B:52:0x0120, B:53:0x012e, B:55:0x0136, B:56:0x013c, B:58:0x0144, B:59:0x014a, B:61:0x0152, B:8:0x003c), top: B:67:0x0022 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            boolean zA1S = false;
            String strA04 = null;
            boolean zA1S2 = false;
            String strA042 = null;
            ComposerLocation composerLocation = null;
            String strA043 = null;
            String strA044 = null;
            String strA045 = null;
            boolean zA1S3 = false;
            boolean zA1S4 = false;
            boolean zA1S5 = false;
            boolean zA1S6 = false;
            String strA046 = null;
            ImmutableList immutableListM410of = ImmutableList.m410of();
            ImmutableList immutableListM410of2 = ImmutableList.m410of();
            ImmutableList immutableListM410of3 = ImmutableList.m410of();
            ImmutableList immutableListM410of4 = ImmutableList.m410of();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1861743534:
                                if (!strA0q.equals("shop_website")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case -1852758697:
                                if (strA0q.equals(AbstractC56223RyW.A00(35))) {
                                    zA1S2 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1221674500:
                                if (strA0q.equals("facebook_shop_uri")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -835458246:
                                if (strA0q.equals("valid_offers")) {
                                    immutableListM410of4 = AbstractC39481nm.A01(abstractC78133k5, c4mv, InspirationPagesStructuredCtaModel.class);
                                    C2N6.A07(immutableListM410of4, "validOffers");
                                    break;
                                }
                                break;
                            case -785269852:
                                if (strA0q.equals("show_structured_cta")) {
                                    zA1S6 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -653023676:
                                if (strA0q.equals("page_address")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -503702116:
                                if (strA0q.equals("upcoming_events")) {
                                    immutableListM410of3 = AbstractC39481nm.A01(abstractC78133k5, c4mv, InspirationPagesStructuredCtaModel.class);
                                    C2N6.A07(immutableListM410of3, "upcomingEvents");
                                    break;
                                }
                                break;
                            case -432160852:
                                if (strA0q.equals("show_post_links_in_u_e_g")) {
                                    zA1S5 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -150633661:
                                if (strA0q.equals("show_learn_more_cta")) {
                                    zA1S3 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 55893861:
                                if (strA0q.equals("page_location")) {
                                    composerLocation = (ComposerLocation) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerLocation.class);
                                    break;
                                }
                                break;
                            case 707776605:
                                if (strA0q.equals("job_openings")) {
                                    immutableListM410of = AbstractC39481nm.A01(abstractC78133k5, c4mv, InspirationPagesStructuredCtaModel.class);
                                    C2N6.A07(immutableListM410of, "jobOpenings");
                                    break;
                                }
                                break;
                            case 778889854:
                                if (strA0q.equals("facebook_shop_published")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1224335515:
                                if (strA0q.equals("website")) {
                                    strA046 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1500404668:
                                if (strA0q.equals("taggable_products")) {
                                    immutableListM410of2 = AbstractC39481nm.A01(abstractC78133k5, c4mv, InspirationPagesStructuredCtaModel.class);
                                    C2N6.A07(immutableListM410of2, "taggableProducts");
                                    break;
                                }
                                break;
                            case 1685990122:
                                if (strA0q.equals("page_phone_number")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 2088799482:
                                if (strA0q.equals("show_link_nux_in_u_e_g")) {
                                    zA1S4 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 2104861779:
                                if (strA0q.equals("page_shop_uri")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationPagesCtaModel.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            InspirationPagesCtaModel inspirationPagesCtaModel = new InspirationPagesCtaModel();
            inspirationPagesCtaModel.A0B = zA1S;
            inspirationPagesCtaModel.A05 = strA04;
            inspirationPagesCtaModel.A0C = zA1S2;
            C2N6.A07(immutableListM410of, "jobOpenings");
            inspirationPagesCtaModel.A01 = immutableListM410of;
            inspirationPagesCtaModel.A06 = strA042;
            inspirationPagesCtaModel.A00 = composerLocation;
            inspirationPagesCtaModel.A07 = strA043;
            inspirationPagesCtaModel.A08 = strA044;
            inspirationPagesCtaModel.A09 = strA045;
            inspirationPagesCtaModel.A0D = zA1S3;
            inspirationPagesCtaModel.A0E = zA1S4;
            inspirationPagesCtaModel.A0F = zA1S5;
            inspirationPagesCtaModel.A0G = zA1S6;
            C2N6.A07(immutableListM410of2, "taggableProducts");
            inspirationPagesCtaModel.A02 = immutableListM410of2;
            C2N6.A07(immutableListM410of3, "upcomingEvents");
            inspirationPagesCtaModel.A03 = immutableListM410of3;
            C2N6.A07(immutableListM410of4, "validOffers");
            inspirationPagesCtaModel.A04 = immutableListM410of4;
            inspirationPagesCtaModel.A0A = strA046;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return inspirationPagesCtaModel;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationPagesCtaModel inspirationPagesCtaModel = (InspirationPagesCtaModel) obj;
            c4mk.A0m();
            boolean z = inspirationPagesCtaModel.A0B;
            c4mk.A16("facebook_shop_published");
            c4mk.A1D(z);
            AbstractC39481nm.A0E(c4mk, "facebook_shop_uri", inspirationPagesCtaModel.A05);
            String strA00 = AbstractC56223RyW.A00(35);
            boolean z2 = inspirationPagesCtaModel.A0C;
            c4mk.A16(strA00);
            c4mk.A1D(z2);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "job_openings", inspirationPagesCtaModel.A01);
            AbstractC39481nm.A0E(c4mk, "page_address", inspirationPagesCtaModel.A06);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationPagesCtaModel.A00, "page_location");
            AbstractC39481nm.A0E(c4mk, "page_phone_number", inspirationPagesCtaModel.A07);
            AbstractC39481nm.A0E(c4mk, "page_shop_uri", inspirationPagesCtaModel.A08);
            AbstractC39481nm.A0E(c4mk, "shop_website", inspirationPagesCtaModel.A09);
            boolean z3 = inspirationPagesCtaModel.A0D;
            c4mk.A16("show_learn_more_cta");
            c4mk.A1D(z3);
            boolean z4 = inspirationPagesCtaModel.A0E;
            c4mk.A16("show_link_nux_in_u_e_g");
            c4mk.A1D(z4);
            boolean z5 = inspirationPagesCtaModel.A0F;
            c4mk.A16("show_post_links_in_u_e_g");
            c4mk.A1D(z5);
            boolean z6 = inspirationPagesCtaModel.A0G;
            c4mk.A16("show_structured_cta");
            c4mk.A1D(z6);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "taggable_products", inspirationPagesCtaModel.A02);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "upcoming_events", inspirationPagesCtaModel.A03);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "valid_offers", inspirationPagesCtaModel.A04);
            AbstractC39481nm.A0E(c4mk, "website", inspirationPagesCtaModel.A0A);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationPagesCtaModel) {
                InspirationPagesCtaModel inspirationPagesCtaModel = (InspirationPagesCtaModel) obj;
                if (this.A0B != inspirationPagesCtaModel.A0B || !C24750yX.areEqual(this.A05, inspirationPagesCtaModel.A05) || this.A0C != inspirationPagesCtaModel.A0C || !C24750yX.areEqual(this.A01, inspirationPagesCtaModel.A01) || !C24750yX.areEqual(this.A06, inspirationPagesCtaModel.A06) || !C24750yX.areEqual(this.A00, inspirationPagesCtaModel.A00) || !C24750yX.areEqual(this.A07, inspirationPagesCtaModel.A07) || !C24750yX.areEqual(this.A08, inspirationPagesCtaModel.A08) || !C24750yX.areEqual(this.A09, inspirationPagesCtaModel.A09) || this.A0D != inspirationPagesCtaModel.A0D || this.A0E != inspirationPagesCtaModel.A0E || this.A0F != inspirationPagesCtaModel.A0F || this.A0G != inspirationPagesCtaModel.A0G || !C24750yX.areEqual(this.A02, inspirationPagesCtaModel.A02) || !C24750yX.areEqual(this.A03, inspirationPagesCtaModel.A03) || !C24750yX.areEqual(this.A04, inspirationPagesCtaModel.A04) || !C24750yX.areEqual(this.A0A, inspirationPagesCtaModel.A0A)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A0A, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A09, C2N6.A04(this.A08, C2N6.A04(this.A07, C2N6.A04(this.A00, C2N6.A04(this.A06, C2N6.A04(this.A01, C2N6.A02(C2N6.A04(this.A05, C2N6.A05(this.A0B)), this.A0C))))))), this.A0D), this.A0E), this.A0F), this.A0G)))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A0B ? 1 : 0);
        C18P.A10(parcel, this.A05);
        parcel.writeInt(this.A0C ? 1 : 0);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A01);
        while (c4ggA0a.hasNext()) {
            parcel.writeParcelable((InspirationPagesStructuredCtaModel) c4ggA0a.next(), i);
        }
        C18P.A10(parcel, this.A06);
        ComposerLocation composerLocation = this.A00;
        if (composerLocation == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            composerLocation.writeToParcel(parcel, i);
        }
        C18P.A10(parcel, this.A07);
        C18P.A10(parcel, this.A08);
        C18P.A10(parcel, this.A09);
        parcel.writeInt(this.A0D ? 1 : 0);
        parcel.writeInt(this.A0E ? 1 : 0);
        parcel.writeInt(this.A0F ? 1 : 0);
        parcel.writeInt(this.A0G ? 1 : 0);
        C4GG c4ggA0a2 = C18P.A0a(parcel, this.A02);
        while (c4ggA0a2.hasNext()) {
            parcel.writeParcelable((InspirationPagesStructuredCtaModel) c4ggA0a2.next(), i);
        }
        C4GG c4ggA0a3 = C18P.A0a(parcel, this.A03);
        while (c4ggA0a3.hasNext()) {
            parcel.writeParcelable((InspirationPagesStructuredCtaModel) c4ggA0a3.next(), i);
        }
        C4GG c4ggA0a4 = C18P.A0a(parcel, this.A04);
        while (c4ggA0a4.hasNext()) {
            parcel.writeParcelable((InspirationPagesStructuredCtaModel) c4ggA0a4.next(), i);
        }
        String str = this.A0A;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
