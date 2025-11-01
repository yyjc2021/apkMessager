package com.facebook.photos.creativeediting.model;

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
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C44888LAh;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.ECH;
import p000X.ECK;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes9.dex */
public final class ExternalShareParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C44888LAh.A00(63);
    public String A00;
    public String A01;
    public String A02;
    public boolean A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0019 A[Catch: Exception -> 0x0065, TryCatch #0 {Exception -> 0x0065, blocks: (B:3:0x0006, B:5:0x000e, B:6:0x0016, B:7:0x0019, B:11:0x0025, B:13:0x002d, B:14:0x0032, B:16:0x003b, B:17:0x0040, B:19:0x0048, B:20:0x0052, B:22:0x005a, B:8:0x001c), top: B:28:0x0006 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            boolean zA1S = false;
            String strA042 = "PILL";
            String strA0z = "";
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
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case 116079:
                                if (strA1q.equals("url")) {
                                    strA0z = ECH.A0z(abstractC78133k5, "url");
                                    break;
                                }
                                break;
                            case 285947337:
                                if (strA1q.equals("overlay_type")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA042, "overlayType");
                                    break;
                                }
                                break;
                            case 554562664:
                                if (strA1q.equals("has_matching_f_b_song")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ExternalShareParams.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new ExternalShareParams(strA04, strA042, strA0z, zA1S);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ExternalShareParams externalShareParams = (ExternalShareParams) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "app_id", externalShareParams.A00);
            boolean z = externalShareParams.A03;
            c4mk.A16("has_matching_f_b_song");
            c4mk.A1D(z);
            AbstractC39481nm.A0E(c4mk, "overlay_type", externalShareParams.A01);
            AbstractC39481nm.A0E(c4mk, "url", externalShareParams.A02);
            c4mk.A0j();
        }
    }

    public ExternalShareParams(String str, String str2, String str3, boolean z) {
        this.A00 = str;
        this.A03 = z;
        C2N6.A07(str2, "overlayType");
        this.A01 = str2;
        C2N6.A07(str3, "url");
        this.A02 = str3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ExternalShareParams) {
                ExternalShareParams externalShareParams = (ExternalShareParams) obj;
                if (!C24750yX.areEqual(this.A00, externalShareParams.A00) || this.A03 != externalShareParams.A03 || !C24750yX.areEqual(this.A01, externalShareParams.A01) || !C24750yX.areEqual(this.A02, externalShareParams.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A02(C2N6.A03(this.A00), this.A03)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        ECK.A1N(parcel, this.A00);
        parcel.writeInt(this.A03 ? 1 : 0);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
    }
}
