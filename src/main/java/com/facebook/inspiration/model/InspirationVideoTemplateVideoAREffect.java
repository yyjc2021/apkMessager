package com.facebook.inspiration.model;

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
import p000X.C54144QqG;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationVideoTemplateVideoAREffect implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(95);
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0019 A[Catch: Exception -> 0x0072, TryCatch #0 {Exception -> 0x0072, blocks: (B:3:0x0006, B:5:0x000e, B:6:0x0016, B:7:0x0019, B:11:0x0025, B:13:0x002d, B:14:0x0032, B:16:0x003b, B:17:0x0040, B:19:0x0048, B:20:0x004d, B:22:0x0055, B:23:0x005a, B:25:0x0062, B:8:0x001c), top: B:31:0x0006 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            String strA042 = null;
            String strA043 = null;
            String strA044 = null;
            String strA045 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case 3373707:
                                if (!strA0q.equals("name")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case 3575610:
                                if (strA0q.equals("type")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 50511102:
                                if (strA0q.equals("category")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 397440890:
                                if (strA0q.equals("programmatic_effect")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1716145760:
                                if (strA0q.equals("effect_i_d")) {
                                    strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA045, "effectID");
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationVideoTemplateVideoAREffect.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationVideoTemplateVideoAREffect(strA04, strA045, strA042, strA043, strA044);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationVideoTemplateVideoAREffect inspirationVideoTemplateVideoAREffect = (InspirationVideoTemplateVideoAREffect) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "category", inspirationVideoTemplateVideoAREffect.A00);
            AbstractC39481nm.A0E(c4mk, "effect_i_d", inspirationVideoTemplateVideoAREffect.A01);
            AbstractC39481nm.A0E(c4mk, "name", inspirationVideoTemplateVideoAREffect.A02);
            AbstractC39481nm.A0E(c4mk, "programmatic_effect", inspirationVideoTemplateVideoAREffect.A03);
            AbstractC39481nm.A0E(c4mk, "type", inspirationVideoTemplateVideoAREffect.A04);
            c4mk.A0j();
        }
    }

    public InspirationVideoTemplateVideoAREffect(String str, String str2, String str3, String str4, String str5) {
        this.A00 = str;
        C2N6.A07(str2, "effectID");
        this.A01 = str2;
        this.A02 = str3;
        this.A03 = str4;
        this.A04 = str5;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationVideoTemplateVideoAREffect) {
                InspirationVideoTemplateVideoAREffect inspirationVideoTemplateVideoAREffect = (InspirationVideoTemplateVideoAREffect) obj;
                if (!C24750yX.areEqual(this.A00, inspirationVideoTemplateVideoAREffect.A00) || !C24750yX.areEqual(this.A01, inspirationVideoTemplateVideoAREffect.A01) || !C24750yX.areEqual(this.A02, inspirationVideoTemplateVideoAREffect.A02) || !C24750yX.areEqual(this.A03, inspirationVideoTemplateVideoAREffect.A03) || !C24750yX.areEqual(this.A04, inspirationVideoTemplateVideoAREffect.A04)) {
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
        parcel.writeString(this.A01);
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
