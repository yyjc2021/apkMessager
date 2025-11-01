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
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes11.dex */
public final class ComposerOfferData implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(84);
    public int A00;
    public ImmutableList A01;
    public ImmutableList A02;
    public Boolean A03;
    public Boolean A04;
    public Integer A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public String A0I;
    public String A0J;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0039 A[Catch: Exception -> 0x01ab, TryCatch #0 {Exception -> 0x01ab, blocks: (B:3:0x0022, B:5:0x002c, B:6:0x0036, B:7:0x0039, B:11:0x0046, B:13:0x004e, B:14:0x0053, B:16:0x005b, B:17:0x0060, B:19:0x0068, B:20:0x006d, B:22:0x0075, B:23:0x007a, B:25:0x0082, B:26:0x008c, B:28:0x0094, B:29:0x0099, B:31:0x00a1, B:32:0x00a6, B:34:0x00ae, B:35:0x00b3, B:37:0x00bb, B:38:0x00c1, B:40:0x00c9, B:41:0x00cf, B:43:0x00d7, B:44:0x00dd, B:46:0x00e5, B:47:0x00f0, B:49:0x00f8, B:50:0x00fe, B:52:0x0106, B:53:0x010c, B:55:0x0114, B:56:0x011a, B:58:0x0122, B:59:0x0128, B:61:0x0130, B:62:0x0136, B:64:0x013e, B:65:0x0144, B:67:0x014c, B:68:0x0152, B:70:0x015a, B:8:0x003c), top: B:76:0x0022 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            String strA042 = null;
            String strA043 = null;
            String strA044 = null;
            int iA1y = 0;
            String strA045 = null;
            Integer numA0l = null;
            String strA046 = null;
            String strA047 = null;
            String strA048 = null;
            String strA049 = null;
            String strA0410 = null;
            String strA0411 = null;
            String strA0412 = null;
            String strA0413 = null;
            String strA0414 = null;
            Boolean boolA0h = null;
            Boolean boolA0h2 = null;
            ImmutableList immutableListM410of = ImmutableList.m410of();
            ImmutableList immutableListM410of2 = ImmutableList.m410of();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1989758587:
                                if (!strA1q.equals("creation_placement")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case -1435539061:
                                if (strA1q.equals("offer_deal_spec")) {
                                    strA047 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1435500278:
                                if (strA1q.equals("offer_deal_type")) {
                                    strA048 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1274270136:
                                if (strA1q.equals("photo_id")) {
                                    strA0413 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1246408689:
                                if (strA1q.equals("redeem_methods")) {
                                    immutableListM410of2 = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    C2N6.A07(immutableListM410of2, "redeemMethods");
                                    break;
                                }
                                break;
                            case -847656478:
                                if (strA1q.equals("photo_url")) {
                                    strA0414 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -838364647:
                                if (strA1q.equals("availability_location")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -780988920:
                                if (strA1q.equals("instore_discount_code")) {
                                    strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -614102145:
                                if (strA1q.equals("min_spending_currency")) {
                                    strA046 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -240902274:
                                if (strA1q.equals("should_claim_to_messenger")) {
                                    boolA0h2 = AbstractC50866Og1.A0h(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -80573121:
                                if (strA1q.equals("online_discount_code")) {
                                    strA0412 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 18733515:
                                if (strA1q.equals("display_placements")) {
                                    immutableListM410of = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    C2N6.A07(immutableListM410of, "displayPlacements");
                                    break;
                                }
                                break;
                            case 161695549:
                                if (strA1q.equals("offer_type")) {
                                    strA0411 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 507156368:
                                if (strA1q.equals("description_text")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 717001188:
                                if (strA1q.equals("offer_terms")) {
                                    strA049 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 717122229:
                                if (strA1q.equals("offer_title")) {
                                    strA0410 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 767170141:
                                if (strA1q.equals("expiration_time")) {
                                    iA1y = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 1205173643:
                                if (strA1q.equals("destination_link")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1337978694:
                                if (strA1q.equals("min_spending_amount")) {
                                    numA0l = AbstractC50866Og1.A0l(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 1344755089:
                                if (strA1q.equals("should_broadcast_to_subscribers")) {
                                    boolA0h = AbstractC50866Og1.A0h(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerOfferData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerOfferData composerOfferData = new ComposerOfferData();
            composerOfferData.A06 = strA04;
            composerOfferData.A07 = strA042;
            composerOfferData.A08 = strA043;
            composerOfferData.A09 = strA044;
            C2N6.A07(immutableListM410of, "displayPlacements");
            composerOfferData.A01 = immutableListM410of;
            composerOfferData.A00 = iA1y;
            composerOfferData.A0A = strA045;
            composerOfferData.A05 = numA0l;
            composerOfferData.A0B = strA046;
            composerOfferData.A0C = strA047;
            composerOfferData.A0D = strA048;
            composerOfferData.A0E = strA049;
            composerOfferData.A0F = strA0410;
            composerOfferData.A0G = strA0411;
            composerOfferData.A0H = strA0412;
            composerOfferData.A0I = strA0413;
            composerOfferData.A0J = strA0414;
            C2N6.A07(immutableListM410of2, "redeemMethods");
            composerOfferData.A02 = immutableListM410of2;
            composerOfferData.A03 = boolA0h;
            composerOfferData.A04 = boolA0h2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerOfferData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerOfferData composerOfferData = (ComposerOfferData) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "availability_location", composerOfferData.A06);
            AbstractC39481nm.A0E(c4mk, "creation_placement", composerOfferData.A07);
            AbstractC39481nm.A0E(c4mk, "description_text", composerOfferData.A08);
            AbstractC39481nm.A0E(c4mk, "destination_link", composerOfferData.A09);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "display_placements", composerOfferData.A01);
            int i = composerOfferData.A00;
            c4mk.A16("expiration_time");
            c4mk.A0q(i);
            AbstractC39481nm.A0E(c4mk, "instore_discount_code", composerOfferData.A0A);
            AbstractC39481nm.A0C(c4mk, composerOfferData.A05, "min_spending_amount");
            AbstractC39481nm.A0E(c4mk, "min_spending_currency", composerOfferData.A0B);
            AbstractC39481nm.A0E(c4mk, "offer_deal_spec", composerOfferData.A0C);
            AbstractC39481nm.A0E(c4mk, "offer_deal_type", composerOfferData.A0D);
            AbstractC39481nm.A0E(c4mk, "offer_terms", composerOfferData.A0E);
            AbstractC39481nm.A0E(c4mk, "offer_title", composerOfferData.A0F);
            AbstractC39481nm.A0E(c4mk, "offer_type", composerOfferData.A0G);
            AbstractC39481nm.A0E(c4mk, "online_discount_code", composerOfferData.A0H);
            AbstractC39481nm.A0E(c4mk, "photo_id", composerOfferData.A0I);
            AbstractC39481nm.A0E(c4mk, "photo_url", composerOfferData.A0J);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "redeem_methods", composerOfferData.A02);
            AbstractC39481nm.A09(c4mk, composerOfferData.A03, "should_broadcast_to_subscribers");
            AbstractC39481nm.A09(c4mk, composerOfferData.A04, "should_claim_to_messenger");
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerOfferData) {
                ComposerOfferData composerOfferData = (ComposerOfferData) obj;
                if (!C24750yX.areEqual(this.A06, composerOfferData.A06) || !C24750yX.areEqual(this.A07, composerOfferData.A07) || !C24750yX.areEqual(this.A08, composerOfferData.A08) || !C24750yX.areEqual(this.A09, composerOfferData.A09) || !C24750yX.areEqual(this.A01, composerOfferData.A01) || this.A00 != composerOfferData.A00 || !C24750yX.areEqual(this.A0A, composerOfferData.A0A) || !C24750yX.areEqual(this.A05, composerOfferData.A05) || !C24750yX.areEqual(this.A0B, composerOfferData.A0B) || !C24750yX.areEqual(this.A0C, composerOfferData.A0C) || !C24750yX.areEqual(this.A0D, composerOfferData.A0D) || !C24750yX.areEqual(this.A0E, composerOfferData.A0E) || !C24750yX.areEqual(this.A0F, composerOfferData.A0F) || !C24750yX.areEqual(this.A0G, composerOfferData.A0G) || !C24750yX.areEqual(this.A0H, composerOfferData.A0H) || !C24750yX.areEqual(this.A0I, composerOfferData.A0I) || !C24750yX.areEqual(this.A0J, composerOfferData.A0J) || !C24750yX.areEqual(this.A02, composerOfferData.A02) || !C24750yX.areEqual(this.A03, composerOfferData.A03) || !C24750yX.areEqual(this.A04, composerOfferData.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A0J, C2N6.A04(this.A0I, C2N6.A04(this.A0H, C2N6.A04(this.A0G, C2N6.A04(this.A0F, C2N6.A04(this.A0E, C2N6.A04(this.A0D, C2N6.A04(this.A0C, C2N6.A04(this.A0B, C2N6.A04(this.A05, C2N6.A04(this.A0A, (C2N6.A04(this.A01, C2N6.A04(this.A09, C2N6.A04(this.A08, C2N6.A04(this.A07, C2N6.A03(this.A06))))) * 31) + this.A00))))))))))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A06);
        C18P.A10(parcel, this.A07);
        C18P.A10(parcel, this.A08);
        C18P.A10(parcel, this.A09);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A01);
        while (c4ggA0a.hasNext()) {
            C18O.A0z(parcel, c4ggA0a);
        }
        parcel.writeInt(this.A00);
        C18P.A10(parcel, this.A0A);
        C18P.A0y(parcel, this.A05);
        C18P.A10(parcel, this.A0B);
        C18P.A10(parcel, this.A0C);
        C18P.A10(parcel, this.A0D);
        C18P.A10(parcel, this.A0E);
        C18P.A10(parcel, this.A0F);
        C18P.A10(parcel, this.A0G);
        C18P.A10(parcel, this.A0H);
        C18P.A10(parcel, this.A0I);
        C18P.A10(parcel, this.A0J);
        C4GG c4ggA0a2 = C18P.A0a(parcel, this.A02);
        while (c4ggA0a2.hasNext()) {
            C18O.A0z(parcel, c4ggA0a2);
        }
        AbstractC93764aE.A0o(parcel, this.A03);
        Boolean bool = this.A04;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
    }
}
