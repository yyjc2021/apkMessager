package com.facebook.inspiration.model.movableoverlay;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93764aE;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54145QqH;
import p000X.ECH;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationReshareHeaderInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54145QqH.A04(68);
    public Boolean A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0019 A[Catch: Exception -> 0x0080, TryCatch #0 {Exception -> 0x0080, blocks: (B:3:0x0006, B:5:0x000e, B:6:0x0016, B:7:0x0019, B:11:0x0025, B:13:0x002d, B:14:0x0032, B:16:0x003a, B:17:0x003f, B:19:0x0048, B:20:0x004d, B:22:0x0055, B:23:0x005a, B:25:0x0063, B:8:0x001c), top: B:31:0x0006 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            Boolean boolA0h = null;
            String strA042 = null;
            String strA043 = null;
            String strA0z = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1154811441:
                                if (!strA0q.equals("to_name")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case 3373707:
                                if (strA0q.equals("name")) {
                                    strA0z = ECH.A0z(abstractC78133k5, "name");
                                    break;
                                }
                                break;
                            case 3649734:
                                if (strA0q.equals("with")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 715085077:
                                if (strA0q.equals("profile_picture_uri")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1815098941:
                                if (strA0q.equals("show_attribution")) {
                                    boolA0h = AbstractC50866Og1.A0h(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationReshareHeaderInfo.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            InspirationReshareHeaderInfo inspirationReshareHeaderInfo = new InspirationReshareHeaderInfo();
            C2N6.A07(strA0z, "name");
            inspirationReshareHeaderInfo.A01 = strA0z;
            inspirationReshareHeaderInfo.A02 = strA04;
            inspirationReshareHeaderInfo.A00 = boolA0h;
            inspirationReshareHeaderInfo.A03 = strA042;
            inspirationReshareHeaderInfo.A04 = strA043;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return inspirationReshareHeaderInfo;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationReshareHeaderInfo inspirationReshareHeaderInfo = (InspirationReshareHeaderInfo) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "name", inspirationReshareHeaderInfo.A01);
            AbstractC39481nm.A0E(c4mk, "profile_picture_uri", inspirationReshareHeaderInfo.A02);
            AbstractC39481nm.A09(c4mk, inspirationReshareHeaderInfo.A00, "show_attribution");
            AbstractC39481nm.A0E(c4mk, "to_name", inspirationReshareHeaderInfo.A03);
            AbstractC39481nm.A0E(c4mk, "with", inspirationReshareHeaderInfo.A04);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationReshareHeaderInfo) {
                InspirationReshareHeaderInfo inspirationReshareHeaderInfo = (InspirationReshareHeaderInfo) obj;
                if (!C24750yX.areEqual(this.A01, inspirationReshareHeaderInfo.A01) || !C24750yX.areEqual(this.A02, inspirationReshareHeaderInfo.A02) || !C24750yX.areEqual(this.A00, inspirationReshareHeaderInfo.A00) || !C24750yX.areEqual(this.A03, inspirationReshareHeaderInfo.A03) || !C24750yX.areEqual(this.A04, inspirationReshareHeaderInfo.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A00, C2N6.A04(this.A02, C2N6.A03(this.A01)))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A01);
        C18P.A10(parcel, this.A02);
        AbstractC93764aE.A0o(parcel, this.A00);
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
