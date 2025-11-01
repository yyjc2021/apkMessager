package com.facebook.share.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C44839L7x;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.ECI;
import p000X.EnumC39391nP;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes7.dex */
public final class ComposerAppAttribution implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C44839L7x(64);
    public final String A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final String A04;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:42:0x0018 A[Catch: Exception -> 0x006b, TryCatch #0 {Exception -> 0x006b, blocks: (B:38:0x0005, B:40:0x000d, B:41:0x0015, B:42:0x0018, B:46:0x0024, B:48:0x002c, B:49:0x0031, B:51:0x0039, B:52:0x003e, B:54:0x0046, B:55:0x004b, B:57:0x0053, B:58:0x0058, B:60:0x0060, B:43:0x001b), top: B:66:0x0005 }] */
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
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1411074055:
                                if (!strA1q.equals("app_id")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case -1287742575:
                                if (strA1q.equals("app_attribution_url")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -653129843:
                                if (strA1q.equals("app_metadata")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 297634636:
                                if (strA1q.equals("app_key_hash")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1167648233:
                                if (strA1q.equals("app_name")) {
                                    strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerAppAttribution.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new ComposerAppAttribution(strA04, strA042, strA043, strA044, strA045);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerAppAttribution composerAppAttribution = (ComposerAppAttribution) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "app_attribution_url", composerAppAttribution.A00);
            AbstractC39481nm.A0E(c4mk, "app_id", composerAppAttribution.A01);
            AbstractC39481nm.A0E(c4mk, "app_key_hash", composerAppAttribution.A02);
            AbstractC39481nm.A0E(c4mk, "app_metadata", composerAppAttribution.A03);
            AbstractC39481nm.A0E(c4mk, "app_name", composerAppAttribution.A04);
            c4mk.A0j();
        }
    }

    public ComposerAppAttribution(Parcel parcel) {
        if (ECI.A03(parcel, this) == 0) {
            this.A00 = null;
        } else {
            this.A00 = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A01 = null;
        } else {
            this.A01 = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A02 = null;
        } else {
            this.A02 = parcel.readString();
        }
        this.A03 = parcel.readInt() != 0 ? parcel.readString() : null;
        this.A04 = C18P.A0j(parcel);
    }

    public ComposerAppAttribution(String str, String str2, String str3, String str4, String str5) {
        this.A00 = str;
        this.A01 = str2;
        this.A02 = str3;
        this.A03 = str4;
        this.A04 = str5;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerAppAttribution) {
                ComposerAppAttribution composerAppAttribution = (ComposerAppAttribution) obj;
                if (!C24750yX.areEqual(this.A00, composerAppAttribution.A00) || !C24750yX.areEqual(this.A01, composerAppAttribution.A01) || !C24750yX.areEqual(this.A02, composerAppAttribution.A02) || !C24750yX.areEqual(this.A03, composerAppAttribution.A03) || !C24750yX.areEqual(this.A04, composerAppAttribution.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00)))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A00);
        C18P.A10(parcel, this.A01);
        C18P.A10(parcel, this.A02);
        C18P.A10(parcel, this.A03);
        String str = this.A04;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
