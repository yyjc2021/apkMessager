package com.facebook.ipc.facecast.config;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ipc.composer.model.ComposerBrandedContentData;
import com.facebook.privacy.audience.model.SelectablePrivacyData;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54143QqF;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class FacecastConfiguration implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(54);
    public ComposerBrandedContentData A00;
    public SelectablePrivacyData A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001f A[Catch: Exception -> 0x00f6, TryCatch #0 {Exception -> 0x00f6, blocks: (B:3:0x000c, B:5:0x0014, B:6:0x001c, B:7:0x001f, B:11:0x002c, B:13:0x0034, B:14:0x0039, B:16:0x0041, B:17:0x0046, B:19:0x004e, B:20:0x0059, B:22:0x0061, B:23:0x0066, B:25:0x006e, B:26:0x0073, B:28:0x007b, B:29:0x0080, B:31:0x0088, B:32:0x008d, B:34:0x0095, B:35:0x009a, B:37:0x00a2, B:38:0x00a8, B:40:0x00b0, B:41:0x00b6, B:43:0x00be, B:44:0x00c4, B:46:0x00cc, B:8:0x0022), top: B:52:0x000c }] */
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
            String strA046 = null;
            String strA047 = null;
            String strA048 = null;
            String strA049 = null;
            String strA0410 = null;
            String strA0411 = null;
            ComposerBrandedContentData composerBrandedContentData = null;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -2113201294:
                                if (!strA0q.equals("attached_event_target_privacy_text")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA046 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case -1666299553:
                                if (strA0q.equals("attached_event_live_tour_listing_i_d")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1504223894:
                                if (strA0q.equals("page_sponsor")) {
                                    composerBrandedContentData = (ComposerBrandedContentData) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerBrandedContentData.class);
                                    break;
                                }
                                break;
                            case -1331327717:
                                if (strA0q.equals("attached_event_id")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1268779017:
                                if (strA0q.equals("format")) {
                                    strA049 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1222877613:
                                if (strA0q.equals("formats_ranking")) {
                                    strA0411 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 494467723:
                                if (strA0q.equals("attached_event_name")) {
                                    strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 651191876:
                                if (strA0q.equals("attached_event_uri_string")) {
                                    strA048 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1811571299:
                                if (strA0q.equals("format_id")) {
                                    strA0410 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1876238261:
                                if (strA0q.equals("attached_event_location")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1906502032:
                                if (strA0q.equals("attached_event_day_time")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1967827240:
                                if (strA0q.equals("attached_event_target_type")) {
                                    strA047 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, FacecastConfiguration.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            FacecastConfiguration facecastConfiguration = new FacecastConfiguration();
            facecastConfiguration.A02 = strA04;
            facecastConfiguration.A03 = strA042;
            facecastConfiguration.A04 = strA043;
            facecastConfiguration.A05 = strA044;
            facecastConfiguration.A06 = strA045;
            facecastConfiguration.A07 = strA046;
            facecastConfiguration.A08 = strA047;
            facecastConfiguration.A09 = strA048;
            facecastConfiguration.A0A = strA049;
            facecastConfiguration.A0B = strA0410;
            facecastConfiguration.A0C = strA0411;
            facecastConfiguration.A00 = composerBrandedContentData;
            facecastConfiguration.A01 = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return facecastConfiguration;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            FacecastConfiguration facecastConfiguration = (FacecastConfiguration) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "attached_event_day_time", facecastConfiguration.A02);
            AbstractC39481nm.A0E(c4mk, "attached_event_id", facecastConfiguration.A03);
            AbstractC39481nm.A0E(c4mk, "attached_event_live_tour_listing_i_d", facecastConfiguration.A04);
            AbstractC39481nm.A0E(c4mk, "attached_event_location", facecastConfiguration.A05);
            AbstractC39481nm.A0E(c4mk, "attached_event_name", facecastConfiguration.A06);
            AbstractC39481nm.A0E(c4mk, "attached_event_target_privacy_text", facecastConfiguration.A07);
            AbstractC39481nm.A0E(c4mk, "attached_event_target_type", facecastConfiguration.A08);
            AbstractC39481nm.A0E(c4mk, "attached_event_uri_string", facecastConfiguration.A09);
            AbstractC39481nm.A0E(c4mk, "format", facecastConfiguration.A0A);
            AbstractC39481nm.A0E(c4mk, "format_id", facecastConfiguration.A0B);
            AbstractC39481nm.A0E(c4mk, "formats_ranking", facecastConfiguration.A0C);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, facecastConfiguration.A00, "page_sponsor");
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof FacecastConfiguration) {
                FacecastConfiguration facecastConfiguration = (FacecastConfiguration) obj;
                if (!C24750yX.areEqual(this.A02, facecastConfiguration.A02) || !C24750yX.areEqual(this.A03, facecastConfiguration.A03) || !C24750yX.areEqual(this.A04, facecastConfiguration.A04) || !C24750yX.areEqual(this.A05, facecastConfiguration.A05) || !C24750yX.areEqual(this.A06, facecastConfiguration.A06) || !C24750yX.areEqual(this.A07, facecastConfiguration.A07) || !C24750yX.areEqual(this.A08, facecastConfiguration.A08) || !C24750yX.areEqual(this.A09, facecastConfiguration.A09) || !C24750yX.areEqual(this.A0A, facecastConfiguration.A0A) || !C24750yX.areEqual(this.A0B, facecastConfiguration.A0B) || !C24750yX.areEqual(this.A0C, facecastConfiguration.A0C) || !C24750yX.areEqual(this.A00, facecastConfiguration.A00) || !C24750yX.areEqual(this.A01, facecastConfiguration.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A04(this.A00, C2N6.A04(this.A0C, C2N6.A04(this.A0B, C2N6.A04(this.A0A, C2N6.A04(this.A09, C2N6.A04(this.A08, C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A03(this.A02)))))))))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A02);
        C18P.A10(parcel, this.A03);
        C18P.A10(parcel, this.A04);
        C18P.A10(parcel, this.A05);
        C18P.A10(parcel, this.A06);
        C18P.A10(parcel, this.A07);
        C18P.A10(parcel, this.A08);
        C18P.A10(parcel, this.A09);
        C18P.A10(parcel, this.A0A);
        C18P.A10(parcel, this.A0B);
        C18P.A10(parcel, this.A0C);
        ComposerBrandedContentData composerBrandedContentData = this.A00;
        if (composerBrandedContentData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            composerBrandedContentData.writeToParcel(parcel, i);
        }
        SelectablePrivacyData selectablePrivacyData = this.A01;
        if (selectablePrivacyData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            selectablePrivacyData.writeToParcel(parcel, i);
        }
    }
}
