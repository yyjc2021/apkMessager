package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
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
import p000X.C38151ky;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECJ;
import p000X.ECK;
import p000X.ECL;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class ComposerLocalAlertData implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(71);
    public int A00;
    public ImmutableList A01;
    public ImmutableList A02;
    public ImmutableMap A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public boolean A09;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001e A[Catch: Exception -> 0x00e0, TryCatch #0 {Exception -> 0x00e0, blocks: (B:3:0x000b, B:5:0x0013, B:6:0x001b, B:7:0x001e, B:11:0x002b, B:13:0x0033, B:14:0x0038, B:16:0x0040, B:17:0x0045, B:19:0x004e, B:20:0x0053, B:22:0x005c, B:23:0x0061, B:25:0x0069, B:26:0x006e, B:28:0x0076, B:29:0x0086, B:31:0x008e, B:32:0x0093, B:34:0x009b, B:35:0x00a0, B:37:0x00a8, B:38:0x00b0, B:40:0x00b8, B:8:0x0021), top: B:46:0x000b }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            String strA042 = null;
            ImmutableList immutableListA01 = null;
            int iA1y = 0;
            String strA043 = null;
            String strA044 = null;
            String strA045 = null;
            boolean zA1S = false;
            ImmutableList immutableListA0X = null;
            ImmutableMap immutableMapA0Z = RegularImmutableMap.A03;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -2088144529:
                                if (!strA0q.equals("page_geo_area_id")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case -957015585:
                                if (strA0q.equals("page_geo_area_name")) {
                                    strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -821868483:
                                if (strA0q.equals("use_usa_targeting")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 354984979:
                                if (strA0q.equals("valid_alert_types")) {
                                    immutableListA0X = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 767170141:
                                if (strA0q.equals("expiration_time")) {
                                    iA1y = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 987476760:
                                if (strA0q.equals("geo_areas")) {
                                    immutableMapA0Z = AbstractC50866Og1.A0Z(abstractC78133k5, c4mv, C38151ky.A03(String.class), String.class);
                                    C2N6.A07(immutableMapA0Z, "geoAreas");
                                    break;
                                }
                                break;
                            case 1182569042:
                                if (strA0q.equals("page_geo_area_category")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1920153661:
                                if (strA0q.equals("alert_type")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1999010039:
                                if (strA0q.equals("eligible_durations")) {
                                    immutableListA01 = AbstractC39481nm.A01(abstractC78133k5, c4mv, Integer.class);
                                    break;
                                }
                                break;
                            case 2099630408:
                                if (strA0q.equals("current_target_area_category")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerLocalAlertData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerLocalAlertData composerLocalAlertData = new ComposerLocalAlertData();
            composerLocalAlertData.A04 = strA04;
            composerLocalAlertData.A05 = strA042;
            composerLocalAlertData.A01 = immutableListA01;
            composerLocalAlertData.A00 = iA1y;
            C2N6.A07(immutableMapA0Z, "geoAreas");
            composerLocalAlertData.A03 = immutableMapA0Z;
            composerLocalAlertData.A06 = strA043;
            composerLocalAlertData.A07 = strA044;
            composerLocalAlertData.A08 = strA045;
            composerLocalAlertData.A09 = zA1S;
            composerLocalAlertData.A02 = immutableListA0X;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerLocalAlertData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerLocalAlertData composerLocalAlertData = (ComposerLocalAlertData) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "alert_type", composerLocalAlertData.A04);
            AbstractC39481nm.A0E(c4mk, "current_target_area_category", composerLocalAlertData.A05);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "eligible_durations", composerLocalAlertData.A01);
            int i = composerLocalAlertData.A00;
            c4mk.A16("expiration_time");
            c4mk.A0q(i);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerLocalAlertData.A03, "geo_areas");
            AbstractC39481nm.A0E(c4mk, "page_geo_area_category", composerLocalAlertData.A06);
            AbstractC39481nm.A0E(c4mk, "page_geo_area_id", composerLocalAlertData.A07);
            AbstractC39481nm.A0E(c4mk, "page_geo_area_name", composerLocalAlertData.A08);
            boolean z = composerLocalAlertData.A09;
            c4mk.A16("use_usa_targeting");
            c4mk.A1D(z);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "valid_alert_types", composerLocalAlertData.A02);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerLocalAlertData) {
                ComposerLocalAlertData composerLocalAlertData = (ComposerLocalAlertData) obj;
                if (!C24750yX.areEqual(this.A04, composerLocalAlertData.A04) || !C24750yX.areEqual(this.A05, composerLocalAlertData.A05) || !C24750yX.areEqual(this.A01, composerLocalAlertData.A01) || this.A00 != composerLocalAlertData.A00 || !C24750yX.areEqual(this.A03, composerLocalAlertData.A03) || !C24750yX.areEqual(this.A06, composerLocalAlertData.A06) || !C24750yX.areEqual(this.A07, composerLocalAlertData.A07) || !C24750yX.areEqual(this.A08, composerLocalAlertData.A08) || this.A09 != composerLocalAlertData.A09 || !C24750yX.areEqual(this.A02, composerLocalAlertData.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A02(C2N6.A04(this.A08, C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A04(this.A03, (C2N6.A04(this.A01, C2N6.A04(this.A05, C2N6.A03(this.A04))) * 31) + this.A00)))), this.A09));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A04);
        C18P.A10(parcel, this.A05);
        ImmutableList immutableList = this.A01;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                parcel.writeInt(C18P.A08(c4ggA16));
            }
        }
        parcel.writeInt(this.A00);
        C4GG c4ggA0Y = ECJ.A0Y(parcel, this.A03);
        while (c4ggA0Y.hasNext()) {
            parcel.writeString((String) ECL.A0B(parcel, c4ggA0Y));
        }
        C18P.A10(parcel, this.A06);
        C18P.A10(parcel, this.A07);
        C18P.A10(parcel, this.A08);
        parcel.writeInt(this.A09 ? 1 : 0);
        ImmutableList immutableList2 = this.A02;
        if (immutableList2 == null) {
            parcel.writeInt(0);
            return;
        }
        C4GG c4ggA162 = ECK.A16(parcel, immutableList2);
        while (c4ggA162.hasNext()) {
            C18O.A0z(parcel, c4ggA162);
        }
    }
}
