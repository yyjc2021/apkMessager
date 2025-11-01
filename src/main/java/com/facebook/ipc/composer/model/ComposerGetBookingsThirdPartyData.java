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
import p000X.C18M;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes11.dex */
public final class ComposerGetBookingsThirdPartyData implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(54);
    public ComposerLocalDevPlatformPostDefinitionAdditionalData A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001c A[Catch: Exception -> 0x00c6, TryCatch #0 {Exception -> 0x00c6, blocks: (B:3:0x0009, B:5:0x0011, B:6:0x0019, B:7:0x001c, B:11:0x0028, B:13:0x0030, B:14:0x003a, B:16:0x0042, B:17:0x0047, B:19:0x004f, B:20:0x0054, B:22:0x0060, B:23:0x0069, B:25:0x0071, B:26:0x007b, B:28:0x0083, B:29:0x0088, B:31:0x0090, B:32:0x0095, B:34:0x009d, B:8:0x001f), top: B:40:0x0009 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            ComposerLocalDevPlatformPostDefinitionAdditionalData composerLocalDevPlatformPostDefinitionAdditionalData = null;
            String strA04 = null;
            String strA042 = null;
            String strA043 = null;
            String strA044 = null;
            String strA045 = null;
            String strA046 = "";
            String strA047 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -2060497896:
                                if (!strA1q.equals("subtitle")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case -1759410662:
                                if (strA1q.equals("button_text")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1376517498:
                                if (strA1q.equals("default_photo_id")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1098398609:
                                if (strA1q.equals("app_config_i_d")) {
                                    strA046 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA046, "appConfigID");
                                    break;
                                }
                                break;
                            case -118443838:
                                if (strA1q.equals(C18M.A00(8))) {
                                    composerLocalDevPlatformPostDefinitionAdditionalData = (ComposerLocalDevPlatformPostDefinitionAdditionalData) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerLocalDevPlatformPostDefinitionAdditionalData.class);
                                    break;
                                }
                                break;
                            case 110371416:
                                if (strA1q.equals("title")) {
                                    strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 277642593:
                                if (strA1q.equals("default_photo_uri")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 859785310:
                                if (strA1q.equals("page_i_d")) {
                                    strA047 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA047, "pageID");
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerGetBookingsThirdPartyData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerGetBookingsThirdPartyData composerGetBookingsThirdPartyData = new ComposerGetBookingsThirdPartyData();
            composerGetBookingsThirdPartyData.A00 = composerLocalDevPlatformPostDefinitionAdditionalData;
            C2N6.A07(strA046, "appConfigID");
            composerGetBookingsThirdPartyData.A01 = strA046;
            composerGetBookingsThirdPartyData.A02 = strA04;
            composerGetBookingsThirdPartyData.A03 = strA042;
            composerGetBookingsThirdPartyData.A04 = strA043;
            C2N6.A07(strA047, "pageID");
            composerGetBookingsThirdPartyData.A05 = strA047;
            composerGetBookingsThirdPartyData.A06 = strA044;
            composerGetBookingsThirdPartyData.A07 = strA045;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerGetBookingsThirdPartyData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerGetBookingsThirdPartyData composerGetBookingsThirdPartyData = (ComposerGetBookingsThirdPartyData) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerGetBookingsThirdPartyData.A00, C18M.A00(8));
            AbstractC39481nm.A0E(c4mk, "app_config_i_d", composerGetBookingsThirdPartyData.A01);
            AbstractC39481nm.A0E(c4mk, "button_text", composerGetBookingsThirdPartyData.A02);
            AbstractC39481nm.A0E(c4mk, "default_photo_id", composerGetBookingsThirdPartyData.A03);
            AbstractC39481nm.A0E(c4mk, "default_photo_uri", composerGetBookingsThirdPartyData.A04);
            AbstractC39481nm.A0E(c4mk, "page_i_d", composerGetBookingsThirdPartyData.A05);
            AbstractC39481nm.A0E(c4mk, "subtitle", composerGetBookingsThirdPartyData.A06);
            AbstractC39481nm.A0E(c4mk, "title", composerGetBookingsThirdPartyData.A07);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerGetBookingsThirdPartyData) {
                ComposerGetBookingsThirdPartyData composerGetBookingsThirdPartyData = (ComposerGetBookingsThirdPartyData) obj;
                if (!C24750yX.areEqual(this.A00, composerGetBookingsThirdPartyData.A00) || !C24750yX.areEqual(this.A01, composerGetBookingsThirdPartyData.A01) || !C24750yX.areEqual(this.A02, composerGetBookingsThirdPartyData.A02) || !C24750yX.areEqual(this.A03, composerGetBookingsThirdPartyData.A03) || !C24750yX.areEqual(this.A04, composerGetBookingsThirdPartyData.A04) || !C24750yX.areEqual(this.A05, composerGetBookingsThirdPartyData.A05) || !C24750yX.areEqual(this.A06, composerGetBookingsThirdPartyData.A06) || !C24750yX.areEqual(this.A07, composerGetBookingsThirdPartyData.A07)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00))))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0w(parcel, this.A00, i);
        parcel.writeString(this.A01);
        C18P.A10(parcel, this.A02);
        C18P.A10(parcel, this.A03);
        C18P.A10(parcel, this.A04);
        parcel.writeString(this.A05);
        C18P.A10(parcel, this.A06);
        String str = this.A07;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
