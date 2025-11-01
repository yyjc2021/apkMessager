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
public final class ComposerProfilePlusData implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(97);
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public boolean A05;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001a A[Catch: Exception -> 0x009d, TryCatch #0 {Exception -> 0x009d, blocks: (B:3:0x0007, B:5:0x000f, B:6:0x0017, B:7:0x001a, B:11:0x0026, B:13:0x002e, B:14:0x0033, B:16:0x003b, B:17:0x0040, B:19:0x0048, B:20:0x0052, B:22:0x005a, B:23:0x0064, B:25:0x006c, B:26:0x0071, B:28:0x0079, B:8:0x001d), top: B:34:0x0007 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            String strA042 = null;
            boolean zA1S = false;
            String strA043 = null;
            String strA044 = "";
            String strA045 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -208998995:
                                if (!strA1q.equals("connected_whats_app_number")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case -143913271:
                                if (strA1q.equals("profile_photo_uri")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 65077265:
                                if (strA1q.equals("delegate_page_id")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA044, "delegatePageId");
                                    break;
                                }
                                break;
                            case 883692091:
                                if (strA1q.equals("page_name")) {
                                    strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA045, "pageName");
                                    break;
                                }
                                break;
                            case 1408352882:
                                if (strA1q.equals("has_connected_whats_app_number")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1796349783:
                                if (strA1q.equals("cover_photo_uri")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerProfilePlusData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerProfilePlusData composerProfilePlusData = new ComposerProfilePlusData();
            composerProfilePlusData.A00 = strA04;
            composerProfilePlusData.A01 = strA042;
            C2N6.A07(strA044, "delegatePageId");
            composerProfilePlusData.A02 = strA044;
            composerProfilePlusData.A05 = zA1S;
            C2N6.A07(strA045, "pageName");
            composerProfilePlusData.A03 = strA045;
            composerProfilePlusData.A04 = strA043;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerProfilePlusData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerProfilePlusData composerProfilePlusData = (ComposerProfilePlusData) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "connected_whats_app_number", composerProfilePlusData.A00);
            AbstractC39481nm.A0E(c4mk, "cover_photo_uri", composerProfilePlusData.A01);
            AbstractC39481nm.A0E(c4mk, "delegate_page_id", composerProfilePlusData.A02);
            boolean z = composerProfilePlusData.A05;
            c4mk.A16("has_connected_whats_app_number");
            c4mk.A1D(z);
            AbstractC39481nm.A0E(c4mk, "page_name", composerProfilePlusData.A03);
            AbstractC39481nm.A0E(c4mk, "profile_photo_uri", composerProfilePlusData.A04);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerProfilePlusData) {
                ComposerProfilePlusData composerProfilePlusData = (ComposerProfilePlusData) obj;
                if (!C24750yX.areEqual(this.A00, composerProfilePlusData.A00) || !C24750yX.areEqual(this.A01, composerProfilePlusData.A01) || !C24750yX.areEqual(this.A02, composerProfilePlusData.A02) || this.A05 != composerProfilePlusData.A05 || !C24750yX.areEqual(this.A03, composerProfilePlusData.A03) || !C24750yX.areEqual(this.A04, composerProfilePlusData.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A02(C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00))), this.A05)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A00);
        C18P.A10(parcel, this.A01);
        parcel.writeString(this.A02);
        parcel.writeInt(this.A05 ? 1 : 0);
        parcel.writeString(this.A03);
        String str = this.A04;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
