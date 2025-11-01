package com.facebook.video.creativeediting.model;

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
import p000X.C51248OoS;
import p000X.ECG;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes9.dex */
public final class ClipEffectMeta implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C51248OoS(76);
    public String A00;
    public String A01;
    public String A02;
    public String A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:29:0x0063 A[Catch: Exception -> 0x006d, TRY_LEAVE, TryCatch #0 {Exception -> 0x006d, blocks: (B:3:0x0004, B:5:0x000c, B:23:0x004e, B:25:0x0056, B:29:0x0063, B:14:0x0028, B:16:0x0031, B:17:0x0036, B:19:0x003e, B:20:0x0043, B:22:0x0049, B:26:0x005a), top: B:35:0x0004 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            String strA042 = null;
            String strA043 = null;
            String strA044 = null;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        int iA03 = ECG.A03(abstractC78133k5, strA1q);
                        if (iA03 != 3355) {
                            if (iA03 != 3373707) {
                                if (iA03 != 3575610) {
                                    if (iA03 == 50511102 && strA1q.equals("category")) {
                                        strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    } else {
                                        abstractC78133k5.A2B();
                                    }
                                } else if (strA1q.equals("type")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                }
                            } else if (strA1q.equals("name")) {
                                strA043 = AbstractC39481nm.A04(abstractC78133k5);
                            }
                        } else if (AbstractC44810L6p.A1V(strA1q)) {
                            strA042 = AbstractC39481nm.A04(abstractC78133k5);
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ClipEffectMeta.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new ClipEffectMeta(strA04, strA042, strA043, strA044);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ClipEffectMeta clipEffectMeta = (ClipEffectMeta) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "category", clipEffectMeta.A00);
            AbstractC39481nm.A0E(c4mk, "id", clipEffectMeta.A01);
            AbstractC39481nm.A0E(c4mk, "name", clipEffectMeta.A02);
            AbstractC39481nm.A0E(c4mk, "type", clipEffectMeta.A03);
            c4mk.A0j();
        }
    }

    public ClipEffectMeta(String str, String str2, String str3, String str4) {
        this.A00 = str;
        this.A01 = str2;
        this.A02 = str3;
        this.A03 = str4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ClipEffectMeta) {
                ClipEffectMeta clipEffectMeta = (ClipEffectMeta) obj;
                if (!C24750yX.areEqual(this.A00, clipEffectMeta.A00) || !C24750yX.areEqual(this.A01, clipEffectMeta.A01) || !C24750yX.areEqual(this.A02, clipEffectMeta.A02) || !C24750yX.areEqual(this.A03, clipEffectMeta.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A00);
        C18P.A10(parcel, this.A01);
        C18P.A10(parcel, this.A02);
        String str = this.A03;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
