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
import p000X.ECH;
import p000X.ECK;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes11.dex */
public final class ComposerMarketplaceJobModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(78);
    public ImmutableList A00;
    public ImmutableList A01;
    public ImmutableList A02;
    public Double A03;
    public Double A04;
    public String A05;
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
    public String A0K;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0036 A[Catch: Exception -> 0x01aa, TryCatch #0 {Exception -> 0x01aa, blocks: (B:3:0x001f, B:5:0x0029, B:6:0x0033, B:7:0x0036, B:11:0x0043, B:13:0x004b, B:14:0x0050, B:16:0x0058, B:17:0x005d, B:19:0x0065, B:20:0x006a, B:22:0x0072, B:23:0x0077, B:25:0x007f, B:26:0x0084, B:28:0x008c, B:29:0x0091, B:31:0x0099, B:32:0x009e, B:34:0x00a6, B:35:0x00ab, B:37:0x00b3, B:38:0x00b8, B:40:0x00c0, B:41:0x00c6, B:43:0x00ce, B:44:0x00d4, B:46:0x00dc, B:47:0x00e2, B:49:0x00ea, B:50:0x00f0, B:52:0x00f8, B:53:0x00fe, B:55:0x0106, B:56:0x010c, B:58:0x0114, B:59:0x011a, B:61:0x0122, B:62:0x0128, B:64:0x0130, B:65:0x0136, B:67:0x013e, B:68:0x0144, B:70:0x014c, B:71:0x0152, B:73:0x015a, B:8:0x0039), top: B:79:0x001f }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            String strA042 = null;
            String strA043 = null;
            String strA044 = null;
            String strA045 = null;
            Double dA0h = null;
            String strA046 = null;
            String strA047 = null;
            Double dA0h2 = null;
            String strA048 = null;
            String strA049 = null;
            ImmutableList immutableListA0X = null;
            ImmutableList immutableListA0X2 = null;
            String strA0410 = null;
            String strA0411 = null;
            ImmutableList immutableListA0X3 = null;
            String strA0412 = null;
            String strA0413 = null;
            String strA0414 = null;
            String strA0415 = null;
            String strA0z = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1853231955:
                                if (!strA1q.equals("surface")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA0z = ECH.A0z(abstractC78133k5, "surface");
                                    break;
                                }
                            case -1796591228:
                                if (strA1q.equals("location_type")) {
                                    strA047 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1615559507:
                                if (strA1q.equals("job_city")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1439978388:
                                if (strA1q.equals(Location.LATITUDE)) {
                                    dA0h = AbstractC50865Og0.A0h(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -1368013067:
                                if (strA1q.equals("min_wage")) {
                                    strA049 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1106897928:
                                if (strA1q.equals("location_display_string")) {
                                    strA046 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -790957754:
                                if (strA1q.equals("virtual_job_category_id")) {
                                    strA0412 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -512355769:
                                if (strA1q.equals("contract_type")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -507922926:
                                if (strA1q.equals("photo_i_ds")) {
                                    immutableListA0X = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 21980740:
                                if (strA1q.equals("full_address")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 110371416:
                                if (strA1q.equals("title")) {
                                    strA0411 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 137365935:
                                if (strA1q.equals("longitude")) {
                                    dA0h2 = AbstractC50865Og0.A0h(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 408183587:
                                if (strA1q.equals("max_wage")) {
                                    strA048 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 507156368:
                                if (strA1q.equals("description_text")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 935655099:
                                if (strA1q.equals("referral_u_i_component")) {
                                    strA0410 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 971398472:
                                if (strA1q.equals("wage_currency")) {
                                    strA0413 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1116614641:
                                if (strA1q.equals("wage_type")) {
                                    strA0415 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1252306469:
                                if (strA1q.equals("wage_display_string")) {
                                    strA0414 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1416535130:
                                if (strA1q.equals("virtual_job_benefit_ids")) {
                                    immutableListA0X3 = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 1472348559:
                                if (strA1q.equals("job_state")) {
                                    strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1856290894:
                                if (strA1q.equals("photo_u_r_is")) {
                                    immutableListA0X2 = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerMarketplaceJobModel.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerMarketplaceJobModel composerMarketplaceJobModel = new ComposerMarketplaceJobModel();
            composerMarketplaceJobModel.A05 = strA04;
            composerMarketplaceJobModel.A06 = strA042;
            composerMarketplaceJobModel.A07 = strA043;
            composerMarketplaceJobModel.A08 = strA044;
            composerMarketplaceJobModel.A09 = strA045;
            composerMarketplaceJobModel.A03 = dA0h;
            composerMarketplaceJobModel.A0A = strA046;
            composerMarketplaceJobModel.A0B = strA047;
            composerMarketplaceJobModel.A04 = dA0h2;
            composerMarketplaceJobModel.A0C = strA048;
            composerMarketplaceJobModel.A0D = strA049;
            composerMarketplaceJobModel.A00 = immutableListA0X;
            composerMarketplaceJobModel.A01 = immutableListA0X2;
            composerMarketplaceJobModel.A0E = strA0410;
            C2N6.A07(strA0z, "surface");
            composerMarketplaceJobModel.A0F = strA0z;
            composerMarketplaceJobModel.A0G = strA0411;
            composerMarketplaceJobModel.A02 = immutableListA0X3;
            composerMarketplaceJobModel.A0H = strA0412;
            composerMarketplaceJobModel.A0I = strA0413;
            composerMarketplaceJobModel.A0J = strA0414;
            composerMarketplaceJobModel.A0K = strA0415;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerMarketplaceJobModel;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerMarketplaceJobModel composerMarketplaceJobModel = (ComposerMarketplaceJobModel) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "contract_type", composerMarketplaceJobModel.A05);
            AbstractC39481nm.A0E(c4mk, "description_text", composerMarketplaceJobModel.A06);
            AbstractC39481nm.A0E(c4mk, "full_address", composerMarketplaceJobModel.A07);
            AbstractC39481nm.A0E(c4mk, "job_city", composerMarketplaceJobModel.A08);
            AbstractC39481nm.A0E(c4mk, "job_state", composerMarketplaceJobModel.A09);
            AbstractC39481nm.A0A(c4mk, composerMarketplaceJobModel.A03, Location.LATITUDE);
            AbstractC39481nm.A0E(c4mk, "location_display_string", composerMarketplaceJobModel.A0A);
            AbstractC39481nm.A0E(c4mk, "location_type", composerMarketplaceJobModel.A0B);
            AbstractC39481nm.A0A(c4mk, composerMarketplaceJobModel.A04, "longitude");
            AbstractC39481nm.A0E(c4mk, "max_wage", composerMarketplaceJobModel.A0C);
            AbstractC39481nm.A0E(c4mk, "min_wage", composerMarketplaceJobModel.A0D);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "photo_i_ds", composerMarketplaceJobModel.A00);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "photo_u_r_is", composerMarketplaceJobModel.A01);
            AbstractC39481nm.A0E(c4mk, "referral_u_i_component", composerMarketplaceJobModel.A0E);
            AbstractC39481nm.A0E(c4mk, "surface", composerMarketplaceJobModel.A0F);
            AbstractC39481nm.A0E(c4mk, "title", composerMarketplaceJobModel.A0G);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "virtual_job_benefit_ids", composerMarketplaceJobModel.A02);
            AbstractC39481nm.A0E(c4mk, "virtual_job_category_id", composerMarketplaceJobModel.A0H);
            AbstractC39481nm.A0E(c4mk, "wage_currency", composerMarketplaceJobModel.A0I);
            AbstractC39481nm.A0E(c4mk, "wage_display_string", composerMarketplaceJobModel.A0J);
            AbstractC39481nm.A0E(c4mk, "wage_type", composerMarketplaceJobModel.A0K);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerMarketplaceJobModel) {
                ComposerMarketplaceJobModel composerMarketplaceJobModel = (ComposerMarketplaceJobModel) obj;
                if (!C24750yX.areEqual(this.A05, composerMarketplaceJobModel.A05) || !C24750yX.areEqual(this.A06, composerMarketplaceJobModel.A06) || !C24750yX.areEqual(this.A07, composerMarketplaceJobModel.A07) || !C24750yX.areEqual(this.A08, composerMarketplaceJobModel.A08) || !C24750yX.areEqual(this.A09, composerMarketplaceJobModel.A09) || !C24750yX.areEqual(this.A03, composerMarketplaceJobModel.A03) || !C24750yX.areEqual(this.A0A, composerMarketplaceJobModel.A0A) || !C24750yX.areEqual(this.A0B, composerMarketplaceJobModel.A0B) || !C24750yX.areEqual(this.A04, composerMarketplaceJobModel.A04) || !C24750yX.areEqual(this.A0C, composerMarketplaceJobModel.A0C) || !C24750yX.areEqual(this.A0D, composerMarketplaceJobModel.A0D) || !C24750yX.areEqual(this.A00, composerMarketplaceJobModel.A00) || !C24750yX.areEqual(this.A01, composerMarketplaceJobModel.A01) || !C24750yX.areEqual(this.A0E, composerMarketplaceJobModel.A0E) || !C24750yX.areEqual(this.A0F, composerMarketplaceJobModel.A0F) || !C24750yX.areEqual(this.A0G, composerMarketplaceJobModel.A0G) || !C24750yX.areEqual(this.A02, composerMarketplaceJobModel.A02) || !C24750yX.areEqual(this.A0H, composerMarketplaceJobModel.A0H) || !C24750yX.areEqual(this.A0I, composerMarketplaceJobModel.A0I) || !C24750yX.areEqual(this.A0J, composerMarketplaceJobModel.A0J) || !C24750yX.areEqual(this.A0K, composerMarketplaceJobModel.A0K)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A0K, C2N6.A04(this.A0J, C2N6.A04(this.A0I, C2N6.A04(this.A0H, C2N6.A04(this.A02, C2N6.A04(this.A0G, C2N6.A04(this.A0F, C2N6.A04(this.A0E, C2N6.A04(this.A01, C2N6.A04(this.A00, C2N6.A04(this.A0D, C2N6.A04(this.A0C, C2N6.A04(this.A04, C2N6.A04(this.A0B, C2N6.A04(this.A0A, C2N6.A04(this.A03, C2N6.A04(this.A09, C2N6.A04(this.A08, C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A03(this.A05)))))))))))))))))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A05);
        C18P.A10(parcel, this.A06);
        C18P.A10(parcel, this.A07);
        C18P.A10(parcel, this.A08);
        C18P.A10(parcel, this.A09);
        AbstractC44815L6u.A10(parcel, this.A03);
        C18P.A10(parcel, this.A0A);
        C18P.A10(parcel, this.A0B);
        AbstractC44815L6u.A10(parcel, this.A04);
        C18P.A10(parcel, this.A0C);
        C18P.A10(parcel, this.A0D);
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
                C18O.A0z(parcel, c4ggA162);
            }
        }
        C18P.A10(parcel, this.A0E);
        parcel.writeString(this.A0F);
        C18P.A10(parcel, this.A0G);
        ImmutableList immutableList3 = this.A02;
        if (immutableList3 == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA163 = ECK.A16(parcel, immutableList3);
            while (c4ggA163.hasNext()) {
                C18O.A0z(parcel, c4ggA163);
            }
        }
        C18P.A10(parcel, this.A0H);
        C18P.A10(parcel, this.A0I);
        C18P.A10(parcel, this.A0J);
        String str = this.A0K;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
