package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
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
public final class PlatformConfiguration implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(39);
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public boolean A06;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001a A[Catch: Exception -> 0x0098, TryCatch #0 {Exception -> 0x0098, blocks: (B:3:0x0007, B:5:0x000f, B:6:0x0017, B:7:0x001a, B:11:0x0026, B:13:0x002e, B:14:0x0033, B:16:0x003b, B:17:0x0040, B:19:0x0048, B:20:0x004d, B:22:0x0055, B:23:0x005a, B:25:0x0062, B:26:0x0067, B:28:0x006f, B:29:0x0074, B:31:0x007c, B:8:0x001d), top: B:37:0x0007 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            String strA042 = null;
            String strA043 = null;
            String strA044 = null;
            boolean zA1S = false;
            String strA045 = null;
            String strA046 = null;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -2026312533:
                                if (!strA0q.equals("insights_platform_ref")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case -1880816911:
                                if (strA0q.equals("picture_for_share_link")) {
                                    strA046 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -556312311:
                                if (strA0q.equals("caption_for_share_link")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -347520973:
                                if (strA0q.equals("description_for_share_link")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 697547724:
                                if (strA0q.equals("hashtag")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 911964612:
                                if (strA0q.equals("name_for_share_link")) {
                                    strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1672375310:
                                if (strA0q.equals("is_data_failures_fatal")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, PlatformConfiguration.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            PlatformConfiguration platformConfiguration = new PlatformConfiguration();
            platformConfiguration.A00 = strA04;
            platformConfiguration.A01 = strA042;
            platformConfiguration.A02 = strA043;
            platformConfiguration.A03 = strA044;
            platformConfiguration.A06 = zA1S;
            platformConfiguration.A04 = strA045;
            platformConfiguration.A05 = strA046;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return platformConfiguration;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            PlatformConfiguration platformConfiguration = (PlatformConfiguration) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "caption_for_share_link", platformConfiguration.A00);
            AbstractC39481nm.A0E(c4mk, "description_for_share_link", platformConfiguration.A01);
            AbstractC39481nm.A0E(c4mk, "hashtag", platformConfiguration.A02);
            AbstractC39481nm.A0E(c4mk, "insights_platform_ref", platformConfiguration.A03);
            boolean z = platformConfiguration.A06;
            c4mk.A16("is_data_failures_fatal");
            c4mk.A1D(z);
            AbstractC39481nm.A0E(c4mk, "name_for_share_link", platformConfiguration.A04);
            AbstractC39481nm.A0E(c4mk, "picture_for_share_link", platformConfiguration.A05);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PlatformConfiguration) {
                PlatformConfiguration platformConfiguration = (PlatformConfiguration) obj;
                if (!C24750yX.areEqual(this.A00, platformConfiguration.A00) || !C24750yX.areEqual(this.A01, platformConfiguration.A01) || !C24750yX.areEqual(this.A02, platformConfiguration.A02) || !C24750yX.areEqual(this.A03, platformConfiguration.A03) || this.A06 != platformConfiguration.A06 || !C24750yX.areEqual(this.A04, platformConfiguration.A04) || !C24750yX.areEqual(this.A05, platformConfiguration.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A02(C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00)))), this.A06)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A00);
        C18P.A10(parcel, this.A01);
        C18P.A10(parcel, this.A02);
        C18P.A10(parcel, this.A03);
        parcel.writeInt(this.A06 ? 1 : 0);
        C18P.A10(parcel, this.A04);
        String str = this.A05;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
