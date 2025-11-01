package com.facebook.ipc.inspiration.config;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC165647oU;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AnonymousClass001;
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
public final class InspirationNUXConfiguration implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(66);
    public String A00;
    public String A01;
    public String A02;
    public boolean A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0017 A[Catch: Exception -> 0x005d, TryCatch #0 {Exception -> 0x005d, blocks: (B:3:0x0004, B:5:0x000c, B:6:0x0014, B:7:0x0017, B:11:0x0023, B:13:0x002b, B:14:0x0030, B:16:0x0038, B:17:0x003d, B:19:0x0045, B:20:0x004a, B:22:0x0052, B:8:0x001a), top: B:28:0x0004 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            boolean zA1S = false;
            String strA04 = null;
            String strA042 = null;
            String strA043 = null;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -2120284126:
                                if (!strA0q.equals("nux_title_text")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case -1191365216:
                                if (strA0q.equals("nux_subtitle2_text")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -273355578:
                                if (strA0q.equals("nux_subtitle_text")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 236645236:
                                if (strA0q.equals("is_new_design_enabled")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationNUXConfiguration.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationNUXConfiguration(zA1S, strA04, strA042, strA043);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationNUXConfiguration inspirationNUXConfiguration = (InspirationNUXConfiguration) obj;
            c4mk.A0m();
            boolean z = inspirationNUXConfiguration.A03;
            c4mk.A16("is_new_design_enabled");
            c4mk.A1D(z);
            AbstractC39481nm.A0E(c4mk, "nux_subtitle2_text", inspirationNUXConfiguration.A00);
            AbstractC39481nm.A0E(c4mk, "nux_subtitle_text", inspirationNUXConfiguration.A01);
            AbstractC39481nm.A0E(c4mk, "nux_title_text", inspirationNUXConfiguration.A02);
            c4mk.A0j();
        }
    }

    public InspirationNUXConfiguration(boolean z, String str, String str2, String str3) {
        this.A03 = z;
        this.A00 = str;
        this.A01 = str2;
        this.A02 = str3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationNUXConfiguration) {
                InspirationNUXConfiguration inspirationNUXConfiguration = (InspirationNUXConfiguration) obj;
                if (this.A03 != inspirationNUXConfiguration.A03 || !C24750yX.areEqual(this.A00, inspirationNUXConfiguration.A00) || !C24750yX.areEqual(this.A01, inspirationNUXConfiguration.A01) || !C24750yX.areEqual(this.A02, inspirationNUXConfiguration.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A04(this.A00, C2N6.A05(this.A03))));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("InspirationNUXConfiguration{isNewDesignEnabled=");
        sbA0k.append(this.A03);
        sbA0k.append(", nuxSubtitle2Text=");
        sbA0k.append(this.A00);
        sbA0k.append(", nuxSubtitleText=");
        sbA0k.append(this.A01);
        sbA0k.append(", nuxTitleText=");
        return AbstractC165647oU.A0b(this.A02, sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A03 ? 1 : 0);
        C18P.A10(parcel, this.A00);
        C18P.A10(parcel, this.A01);
        String str = this.A02;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
