package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.location.platform.api.Location;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44815L6u;
import p000X.AbstractC50865Og0;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC76793hO;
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
import p000X.ECH;
import p000X.ECK;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes11.dex */
public final class ComposerMarketplaceListingData implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(79);
    public ImmutableList A00;
    public ImmutableList A01;
    public ImmutableList A02;
    public ImmutableList A03;
    public ImmutableList A04;
    public ImmutableList A05;
    public ImmutableList A06;
    public Boolean A07;
    public Boolean A08;
    public Boolean A09;
    public Boolean A0A;
    public Boolean A0B;
    public Double A0C;
    public Double A0D;
    public Double A0E;
    public Integer A0F;
    public Integer A0G;
    public Integer A0H;
    public String A0I;
    public String A0J;
    public String A0K;
    public String A0L;
    public String A0M;
    public String A0N;
    public String A0O;
    public String A0P;
    public String A0Q;
    public String A0R;
    public String A0S;
    public String A0T;
    public String A0U;
    public String A0V;
    public String A0W;
    public String A0X;
    public String A0Y;
    public String A0Z;
    public String A0a;
    public String A0b;
    public String A0c;
    public String A0d;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x005c A[Catch: Exception -> 0x0329, TryCatch #0 {Exception -> 0x0329, blocks: (B:3:0x0045, B:5:0x004f, B:6:0x0059, B:7:0x005c, B:11:0x0069, B:13:0x0071, B:14:0x0076, B:16:0x007e, B:17:0x0083, B:19:0x008b, B:20:0x0090, B:22:0x0098, B:23:0x009d, B:25:0x00a5, B:26:0x00aa, B:28:0x00b2, B:29:0x00b7, B:31:0x00bf, B:32:0x00c4, B:34:0x00cc, B:35:0x00d1, B:37:0x00d9, B:38:0x00de, B:40:0x00e6, B:41:0x00ec, B:43:0x00f4, B:44:0x00fa, B:46:0x0102, B:47:0x0108, B:49:0x0110, B:50:0x0116, B:52:0x011e, B:53:0x0124, B:55:0x012c, B:56:0x0132, B:58:0x013a, B:59:0x0140, B:61:0x0148, B:62:0x014e, B:64:0x0156, B:65:0x015c, B:67:0x0164, B:68:0x016a, B:70:0x0172, B:71:0x0178, B:73:0x0180, B:74:0x0186, B:76:0x018e, B:77:0x0194, B:79:0x019f, B:80:0x01a5, B:82:0x01ad, B:83:0x01b3, B:85:0x01bb, B:86:0x01c1, B:88:0x01c9, B:89:0x01cf, B:91:0x01d7, B:92:0x01dd, B:94:0x01e5, B:95:0x01eb, B:97:0x01f3, B:98:0x01f9, B:100:0x0201, B:101:0x0207, B:103:0x020f, B:104:0x0215, B:106:0x021d, B:107:0x0223, B:109:0x022b, B:110:0x0231, B:112:0x0239, B:113:0x023f, B:115:0x0247, B:116:0x024d, B:118:0x0255, B:119:0x025b, B:121:0x0263, B:122:0x0269, B:124:0x0271, B:125:0x0277, B:127:0x027f, B:128:0x0285, B:130:0x028d, B:8:0x005f), top: B:136:0x0045 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            Integer numA0l = null;
            Integer numA0l2 = null;
            String strA042 = null;
            String strA043 = null;
            String strA044 = null;
            ImmutableList immutableListA0X = null;
            String strA045 = null;
            String strA046 = null;
            String strA047 = null;
            String strA048 = null;
            Double dA0h = null;
            String strA049 = null;
            Double dA0h2 = null;
            Boolean boolA0h = null;
            String strA0410 = null;
            ImmutableList immutableListA0X2 = null;
            ImmutableList immutableListA0X3 = null;
            Double dA0h3 = null;
            String strA0411 = null;
            ImmutableList immutableListA0X4 = null;
            Integer numA0l3 = null;
            String strA0412 = null;
            String strA0413 = null;
            String strA0414 = null;
            String strA0415 = null;
            String strA0416 = null;
            Boolean boolA0h2 = null;
            String strA0417 = null;
            ImmutableList immutableListA0X5 = null;
            Boolean boolA0h3 = null;
            String strA0418 = null;
            String strA0419 = null;
            ImmutableList immutableListA0X6 = null;
            Boolean boolA0h4 = null;
            String strA0420 = null;
            Boolean boolA0h5 = null;
            ImmutableList immutableListA0X7 = null;
            String strA0421 = null;
            String strA0z = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -2135108587:
                                if (!strA1q.equals("checkout_offer_min_acceptable_price")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case -2128868330:
                                if (strA1q.equals("shipping_cost_option")) {
                                    strA0415 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -2097027664:
                                if (strA1q.equals("parcel_type")) {
                                    strA0410 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1856141529:
                                if (strA1q.equals("source_story_id_during_creation")) {
                                    strA0418 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1853231955:
                                if (strA1q.equals("surface")) {
                                    strA0z = ECH.A0z(abstractC78133k5, "surface");
                                    break;
                                }
                                break;
                            case -1724546052:
                                if (strA1q.equals("description")) {
                                    strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1618188951:
                                if (strA1q.equals("video_i_ds")) {
                                    immutableListA0X7 = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -1473058865:
                                if (strA1q.equals("shipping_services")) {
                                    immutableListA0X5 = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -1463157648:
                                if (strA1q.equals("price_type")) {
                                    strA0411 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1447227282:
                                if (strA1q.equals("delivery_types")) {
                                    immutableListA0X = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -1439978388:
                                if (strA1q.equals(Location.LATITUDE)) {
                                    dA0h = AbstractC50865Og0.A0h(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -1391870523:
                                if (strA1q.equals("product_hashtag_names")) {
                                    immutableListA0X4 = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -1365595368:
                                if (strA1q.equals("draft_type")) {
                                    strA046 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1285004149:
                                if (strA1q.equals("quantity")) {
                                    numA0l3 = AbstractC50866Og1.A0l(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -1276275248:
                                if (strA1q.equals("shipping_label_rate_code")) {
                                    strA0416 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -751329215:
                                if (strA1q.equals("use_easy_pricing")) {
                                    boolA0h5 = AbstractC50866Og1.A0h(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -652896448:
                                if (strA1q.equals("auction_minimum_bid_increment")) {
                                    numA0l2 = AbstractC50866Og1.A0l(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -507922926:
                                if (strA1q.equals("photo_i_ds")) {
                                    immutableListA0X2 = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -338069640:
                                if (strA1q.equals("shipping_price")) {
                                    strA0417 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -305398846:
                                if (strA1q.equals("sync_product_item_edit")) {
                                    boolA0h4 = AbstractC50866Og1.A0h(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -290967801:
                                if (strA1q.equals("serialized_verticals_data")) {
                                    strA0414 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -281146226:
                                if (strA1q.equals("zipcode")) {
                                    strA0421 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -84625186:
                                if (strA1q.equals(AbstractC76793hO.A00(1))) {
                                    strA0419 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 18752220:
                                if (strA1q.equals("seller_email")) {
                                    strA0413 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 106934601:
                                if (strA1q.equals("price")) {
                                    dA0h3 = AbstractC50865Og0.A0h(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 110371416:
                                if (strA1q.equals("title")) {
                                    strA0420 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 124491072:
                                if (strA1q.equals("in_search_of_listing_type")) {
                                    strA048 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 137365935:
                                if (strA1q.equals("longitude")) {
                                    dA0h2 = AbstractC50865Og0.A0h(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 240823939:
                                if (strA1q.equals("seller_address_i_d")) {
                                    strA0412 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 254749205:
                                if (strA1q.equals("messenger_enabled")) {
                                    boolA0h = AbstractC50866Og1.A0h(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 298841706:
                                if (strA1q.equals("shipping_offered")) {
                                    boolA0h2 = AbstractC50866Og1.A0h(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 426562381:
                                if (strA1q.equals("category_i_d")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 531366522:
                                if (strA1q.equals("attribute_data_json")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 575402001:
                                if (strA1q.equals("currency")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 627357096:
                                if (strA1q.equals("location_page_i_d")) {
                                    strA049 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 823852828:
                                if (strA1q.equals("hidden_from_friends_visibility")) {
                                    strA047 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 854522896:
                                if (strA1q.equals("auction_duration")) {
                                    numA0l = AbstractC50866Og1.A0l(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 1740812537:
                                if (strA1q.equals("suggested_hashtag_names")) {
                                    immutableListA0X6 = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 1856290894:
                                if (strA1q.equals("photo_u_r_is")) {
                                    immutableListA0X3 = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 2093060380:
                                if (strA1q.equals("should_enable_reservation")) {
                                    boolA0h3 = AbstractC50866Og1.A0h(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerMarketplaceListingData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerMarketplaceListingData composerMarketplaceListingData = new ComposerMarketplaceListingData();
            composerMarketplaceListingData.A0I = strA04;
            composerMarketplaceListingData.A0F = numA0l;
            composerMarketplaceListingData.A0G = numA0l2;
            composerMarketplaceListingData.A0J = strA042;
            composerMarketplaceListingData.A0K = strA043;
            composerMarketplaceListingData.A0L = strA044;
            composerMarketplaceListingData.A00 = immutableListA0X;
            composerMarketplaceListingData.A0M = strA045;
            composerMarketplaceListingData.A0N = strA046;
            composerMarketplaceListingData.A0O = strA047;
            composerMarketplaceListingData.A0P = strA048;
            composerMarketplaceListingData.A0C = dA0h;
            composerMarketplaceListingData.A0Q = strA049;
            composerMarketplaceListingData.A0D = dA0h2;
            composerMarketplaceListingData.A07 = boolA0h;
            composerMarketplaceListingData.A0R = strA0410;
            composerMarketplaceListingData.A01 = immutableListA0X2;
            composerMarketplaceListingData.A02 = immutableListA0X3;
            composerMarketplaceListingData.A0E = dA0h3;
            composerMarketplaceListingData.A0S = strA0411;
            composerMarketplaceListingData.A03 = immutableListA0X4;
            composerMarketplaceListingData.A0H = numA0l3;
            composerMarketplaceListingData.A0T = strA0412;
            composerMarketplaceListingData.A0U = strA0413;
            composerMarketplaceListingData.A0V = strA0414;
            composerMarketplaceListingData.A0W = strA0415;
            composerMarketplaceListingData.A0X = strA0416;
            composerMarketplaceListingData.A08 = boolA0h2;
            composerMarketplaceListingData.A0Y = strA0417;
            composerMarketplaceListingData.A04 = immutableListA0X5;
            composerMarketplaceListingData.A09 = boolA0h3;
            composerMarketplaceListingData.A0Z = strA0418;
            composerMarketplaceListingData.A0a = strA0419;
            composerMarketplaceListingData.A05 = immutableListA0X6;
            C2N6.A07(strA0z, "surface");
            composerMarketplaceListingData.A0b = strA0z;
            composerMarketplaceListingData.A0A = boolA0h4;
            composerMarketplaceListingData.A0c = strA0420;
            composerMarketplaceListingData.A0B = boolA0h5;
            composerMarketplaceListingData.A06 = immutableListA0X7;
            composerMarketplaceListingData.A0d = strA0421;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerMarketplaceListingData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerMarketplaceListingData composerMarketplaceListingData = (ComposerMarketplaceListingData) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "attribute_data_json", composerMarketplaceListingData.A0I);
            AbstractC39481nm.A0C(c4mk, composerMarketplaceListingData.A0F, "auction_duration");
            AbstractC39481nm.A0C(c4mk, composerMarketplaceListingData.A0G, "auction_minimum_bid_increment");
            AbstractC39481nm.A0E(c4mk, "category_i_d", composerMarketplaceListingData.A0J);
            AbstractC39481nm.A0E(c4mk, "checkout_offer_min_acceptable_price", composerMarketplaceListingData.A0K);
            AbstractC39481nm.A0E(c4mk, "currency", composerMarketplaceListingData.A0L);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "delivery_types", composerMarketplaceListingData.A00);
            AbstractC39481nm.A0E(c4mk, "description", composerMarketplaceListingData.A0M);
            AbstractC39481nm.A0E(c4mk, "draft_type", composerMarketplaceListingData.A0N);
            AbstractC39481nm.A0E(c4mk, "hidden_from_friends_visibility", composerMarketplaceListingData.A0O);
            AbstractC39481nm.A0E(c4mk, "in_search_of_listing_type", composerMarketplaceListingData.A0P);
            AbstractC39481nm.A0A(c4mk, composerMarketplaceListingData.A0C, Location.LATITUDE);
            AbstractC39481nm.A0E(c4mk, "location_page_i_d", composerMarketplaceListingData.A0Q);
            AbstractC39481nm.A0A(c4mk, composerMarketplaceListingData.A0D, "longitude");
            AbstractC39481nm.A09(c4mk, composerMarketplaceListingData.A07, "messenger_enabled");
            AbstractC39481nm.A0E(c4mk, "parcel_type", composerMarketplaceListingData.A0R);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "photo_i_ds", composerMarketplaceListingData.A01);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "photo_u_r_is", composerMarketplaceListingData.A02);
            AbstractC39481nm.A0A(c4mk, composerMarketplaceListingData.A0E, "price");
            AbstractC39481nm.A0E(c4mk, "price_type", composerMarketplaceListingData.A0S);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "product_hashtag_names", composerMarketplaceListingData.A03);
            AbstractC39481nm.A0C(c4mk, composerMarketplaceListingData.A0H, "quantity");
            AbstractC39481nm.A0E(c4mk, "seller_address_i_d", composerMarketplaceListingData.A0T);
            AbstractC39481nm.A0E(c4mk, "seller_email", composerMarketplaceListingData.A0U);
            AbstractC39481nm.A0E(c4mk, "serialized_verticals_data", composerMarketplaceListingData.A0V);
            AbstractC39481nm.A0E(c4mk, "shipping_cost_option", composerMarketplaceListingData.A0W);
            AbstractC39481nm.A0E(c4mk, "shipping_label_rate_code", composerMarketplaceListingData.A0X);
            AbstractC39481nm.A09(c4mk, composerMarketplaceListingData.A08, "shipping_offered");
            AbstractC39481nm.A0E(c4mk, "shipping_price", composerMarketplaceListingData.A0Y);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "shipping_services", composerMarketplaceListingData.A04);
            AbstractC39481nm.A09(c4mk, composerMarketplaceListingData.A09, "should_enable_reservation");
            AbstractC39481nm.A0E(c4mk, "source_story_id_during_creation", composerMarketplaceListingData.A0Z);
            AbstractC39481nm.A0E(c4mk, AbstractC76793hO.A00(1), composerMarketplaceListingData.A0a);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "suggested_hashtag_names", composerMarketplaceListingData.A05);
            AbstractC39481nm.A0E(c4mk, "surface", composerMarketplaceListingData.A0b);
            AbstractC39481nm.A09(c4mk, composerMarketplaceListingData.A0A, "sync_product_item_edit");
            AbstractC39481nm.A0E(c4mk, "title", composerMarketplaceListingData.A0c);
            AbstractC39481nm.A09(c4mk, composerMarketplaceListingData.A0B, "use_easy_pricing");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "video_i_ds", composerMarketplaceListingData.A06);
            AbstractC39481nm.A0E(c4mk, "zipcode", composerMarketplaceListingData.A0d);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerMarketplaceListingData) {
                ComposerMarketplaceListingData composerMarketplaceListingData = (ComposerMarketplaceListingData) obj;
                if (!C24750yX.areEqual(this.A0I, composerMarketplaceListingData.A0I) || !C24750yX.areEqual(this.A0F, composerMarketplaceListingData.A0F) || !C24750yX.areEqual(this.A0G, composerMarketplaceListingData.A0G) || !C24750yX.areEqual(this.A0J, composerMarketplaceListingData.A0J) || !C24750yX.areEqual(this.A0K, composerMarketplaceListingData.A0K) || !C24750yX.areEqual(this.A0L, composerMarketplaceListingData.A0L) || !C24750yX.areEqual(this.A00, composerMarketplaceListingData.A00) || !C24750yX.areEqual(this.A0M, composerMarketplaceListingData.A0M) || !C24750yX.areEqual(this.A0N, composerMarketplaceListingData.A0N) || !C24750yX.areEqual(this.A0O, composerMarketplaceListingData.A0O) || !C24750yX.areEqual(this.A0P, composerMarketplaceListingData.A0P) || !C24750yX.areEqual(this.A0C, composerMarketplaceListingData.A0C) || !C24750yX.areEqual(this.A0Q, composerMarketplaceListingData.A0Q) || !C24750yX.areEqual(this.A0D, composerMarketplaceListingData.A0D) || !C24750yX.areEqual(this.A07, composerMarketplaceListingData.A07) || !C24750yX.areEqual(this.A0R, composerMarketplaceListingData.A0R) || !C24750yX.areEqual(this.A01, composerMarketplaceListingData.A01) || !C24750yX.areEqual(this.A02, composerMarketplaceListingData.A02) || !C24750yX.areEqual(this.A0E, composerMarketplaceListingData.A0E) || !C24750yX.areEqual(this.A0S, composerMarketplaceListingData.A0S) || !C24750yX.areEqual(this.A03, composerMarketplaceListingData.A03) || !C24750yX.areEqual(this.A0H, composerMarketplaceListingData.A0H) || !C24750yX.areEqual(this.A0T, composerMarketplaceListingData.A0T) || !C24750yX.areEqual(this.A0U, composerMarketplaceListingData.A0U) || !C24750yX.areEqual(this.A0V, composerMarketplaceListingData.A0V) || !C24750yX.areEqual(this.A0W, composerMarketplaceListingData.A0W) || !C24750yX.areEqual(this.A0X, composerMarketplaceListingData.A0X) || !C24750yX.areEqual(this.A08, composerMarketplaceListingData.A08) || !C24750yX.areEqual(this.A0Y, composerMarketplaceListingData.A0Y) || !C24750yX.areEqual(this.A04, composerMarketplaceListingData.A04) || !C24750yX.areEqual(this.A09, composerMarketplaceListingData.A09) || !C24750yX.areEqual(this.A0Z, composerMarketplaceListingData.A0Z) || !C24750yX.areEqual(this.A0a, composerMarketplaceListingData.A0a) || !C24750yX.areEqual(this.A05, composerMarketplaceListingData.A05) || !C24750yX.areEqual(this.A0b, composerMarketplaceListingData.A0b) || !C24750yX.areEqual(this.A0A, composerMarketplaceListingData.A0A) || !C24750yX.areEqual(this.A0c, composerMarketplaceListingData.A0c) || !C24750yX.areEqual(this.A0B, composerMarketplaceListingData.A0B) || !C24750yX.areEqual(this.A06, composerMarketplaceListingData.A06) || !C24750yX.areEqual(this.A0d, composerMarketplaceListingData.A0d)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A0d, C2N6.A04(this.A06, C2N6.A04(this.A0B, C2N6.A04(this.A0c, C2N6.A04(this.A0A, C2N6.A04(this.A0b, C2N6.A04(this.A05, C2N6.A04(this.A0a, C2N6.A04(this.A0Z, C2N6.A04(this.A09, C2N6.A04(this.A04, C2N6.A04(this.A0Y, C2N6.A04(this.A08, C2N6.A04(this.A0X, C2N6.A04(this.A0W, C2N6.A04(this.A0V, C2N6.A04(this.A0U, C2N6.A04(this.A0T, C2N6.A04(this.A0H, C2N6.A04(this.A03, C2N6.A04(this.A0S, C2N6.A04(this.A0E, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A04(this.A0R, C2N6.A04(this.A07, C2N6.A04(this.A0D, C2N6.A04(this.A0Q, C2N6.A04(this.A0C, C2N6.A04(this.A0P, C2N6.A04(this.A0O, C2N6.A04(this.A0N, C2N6.A04(this.A0M, C2N6.A04(this.A00, C2N6.A04(this.A0L, C2N6.A04(this.A0K, C2N6.A04(this.A0J, C2N6.A04(this.A0G, C2N6.A04(this.A0F, C2N6.A03(this.A0I))))))))))))))))))))))))))))))))))))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A0I);
        C18P.A0y(parcel, this.A0F);
        C18P.A0y(parcel, this.A0G);
        C18P.A10(parcel, this.A0J);
        C18P.A10(parcel, this.A0K);
        C18P.A10(parcel, this.A0L);
        ImmutableList immutableList = this.A00;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                C18O.A0z(parcel, c4ggA16);
            }
        }
        C18P.A10(parcel, this.A0M);
        C18P.A10(parcel, this.A0N);
        C18P.A10(parcel, this.A0O);
        C18P.A10(parcel, this.A0P);
        AbstractC44815L6u.A10(parcel, this.A0C);
        C18P.A10(parcel, this.A0Q);
        AbstractC44815L6u.A10(parcel, this.A0D);
        AbstractC93764aE.A0o(parcel, this.A07);
        C18P.A10(parcel, this.A0R);
        ImmutableList immutableList2 = this.A01;
        if (immutableList2 == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA162 = ECK.A16(parcel, immutableList2);
            while (c4ggA162.hasNext()) {
                C18O.A0z(parcel, c4ggA162);
            }
        }
        ImmutableList immutableList3 = this.A02;
        if (immutableList3 == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA163 = ECK.A16(parcel, immutableList3);
            while (c4ggA163.hasNext()) {
                C18O.A0z(parcel, c4ggA163);
            }
        }
        AbstractC44815L6u.A10(parcel, this.A0E);
        C18P.A10(parcel, this.A0S);
        ImmutableList immutableList4 = this.A03;
        if (immutableList4 == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA164 = ECK.A16(parcel, immutableList4);
            while (c4ggA164.hasNext()) {
                C18O.A0z(parcel, c4ggA164);
            }
        }
        C18P.A0y(parcel, this.A0H);
        C18P.A10(parcel, this.A0T);
        C18P.A10(parcel, this.A0U);
        C18P.A10(parcel, this.A0V);
        C18P.A10(parcel, this.A0W);
        C18P.A10(parcel, this.A0X);
        AbstractC93764aE.A0o(parcel, this.A08);
        C18P.A10(parcel, this.A0Y);
        ImmutableList immutableList5 = this.A04;
        if (immutableList5 == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA165 = ECK.A16(parcel, immutableList5);
            while (c4ggA165.hasNext()) {
                C18O.A0z(parcel, c4ggA165);
            }
        }
        AbstractC93764aE.A0o(parcel, this.A09);
        C18P.A10(parcel, this.A0Z);
        C18P.A10(parcel, this.A0a);
        ImmutableList immutableList6 = this.A05;
        if (immutableList6 == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA166 = ECK.A16(parcel, immutableList6);
            while (c4ggA166.hasNext()) {
                C18O.A0z(parcel, c4ggA166);
            }
        }
        parcel.writeString(this.A0b);
        AbstractC93764aE.A0o(parcel, this.A0A);
        C18P.A10(parcel, this.A0c);
        AbstractC93764aE.A0o(parcel, this.A0B);
        ImmutableList immutableList7 = this.A06;
        if (immutableList7 == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA167 = ECK.A16(parcel, immutableList7);
            while (c4ggA167.hasNext()) {
                C18O.A0z(parcel, c4ggA167);
            }
        }
        String str = this.A0d;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
