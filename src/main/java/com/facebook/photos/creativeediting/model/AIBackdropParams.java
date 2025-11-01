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
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes9.dex */
public final class AIBackdropParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C44888LAh.A00(59);
    public String A00;
    public String A01;
    public boolean A02;
    public boolean A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0018 A[Catch: Exception -> 0x0063, TryCatch #0 {Exception -> 0x0063, blocks: (B:3:0x0005, B:5:0x000d, B:6:0x0015, B:7:0x0018, B:11:0x0024, B:13:0x002c, B:14:0x0031, B:16:0x0039, B:17:0x0043, B:19:0x004b, B:20:0x0050, B:22:0x0058, B:8:0x001b), top: B:28:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            boolean zA1S = false;
            boolean zA1S2 = false;
            String strA04 = "";
            String strA0z = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -979805852:
                                if (!strA1q.equals("prompt")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA0z = ECH.A0z(abstractC78133k5, "prompt");
                                    break;
                                }
                            case -859601281:
                                if (strA1q.equals("image_id")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA04, "imageId");
                                    break;
                                }
                                break;
                            case -800380333:
                                if (strA1q.equals("is_default_segments")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -347177867:
                                if (strA1q.equals("is_suggested_prompt")) {
                                    zA1S2 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, AIBackdropParams.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new AIBackdropParams(strA04, strA0z, zA1S, zA1S2);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            AIBackdropParams aIBackdropParams = (AIBackdropParams) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "image_id", aIBackdropParams.A00);
            boolean z = aIBackdropParams.A02;
            c4mk.A16("is_default_segments");
            c4mk.A1D(z);
            boolean z2 = aIBackdropParams.A03;
            c4mk.A16("is_suggested_prompt");
            c4mk.A1D(z2);
            AbstractC39481nm.A0E(c4mk, "prompt", aIBackdropParams.A01);
            c4mk.A0j();
        }
    }

    public AIBackdropParams(String str, String str2, boolean z, boolean z2) {
        C2N6.A07(str, "imageId");
        this.A00 = str;
        this.A02 = z;
        this.A03 = z2;
        C2N6.A07(str2, "prompt");
        this.A01 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AIBackdropParams) {
                AIBackdropParams aIBackdropParams = (AIBackdropParams) obj;
                if (!C24750yX.areEqual(this.A00, aIBackdropParams.A00) || this.A02 != aIBackdropParams.A02 || this.A03 != aIBackdropParams.A03 || !C24750yX.areEqual(this.A01, aIBackdropParams.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A02(C2N6.A02(C2N6.A03(this.A00), this.A02), this.A03));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A00);
        parcel.writeInt(this.A02 ? 1 : 0);
        parcel.writeInt(this.A03 ? 1 : 0);
        parcel.writeString(this.A01);
    }
}
