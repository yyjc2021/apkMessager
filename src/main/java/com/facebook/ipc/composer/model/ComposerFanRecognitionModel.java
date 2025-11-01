package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50865Og0;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class ComposerFanRecognitionModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(49);
    public String A00;
    public String A01;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:19:0x004b A[Catch: Exception -> 0x0066, TRY_LEAVE, TryCatch #0 {Exception -> 0x0066, blocks: (B:3:0x0004, B:5:0x000c, B:13:0x0031, B:15:0x0039, B:19:0x004b, B:10:0x001f, B:12:0x0027, B:16:0x0042), top: B:25:0x0004 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
            String strA042 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != -799136893) {
                            if (iHashCode == 1783628482 && strA0q.equals("recognition_type")) {
                                strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                C2N6.A07(strA042, "recognitionType");
                            } else {
                                abstractC78133k5.A2B();
                            }
                        } else if (strA0q.equals("entry_point")) {
                            strA04 = AbstractC39481nm.A04(abstractC78133k5);
                            C2N6.A07(strA04, "entryPoint");
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerFanRecognitionModel.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerFanRecognitionModel composerFanRecognitionModel = new ComposerFanRecognitionModel();
            C2N6.A07(strA04, "entryPoint");
            composerFanRecognitionModel.A00 = strA04;
            C2N6.A07(strA042, "recognitionType");
            composerFanRecognitionModel.A01 = strA042;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerFanRecognitionModel;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerFanRecognitionModel composerFanRecognitionModel = (ComposerFanRecognitionModel) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "entry_point", composerFanRecognitionModel.A00);
            AbstractC39481nm.A0E(c4mk, "recognition_type", composerFanRecognitionModel.A01);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerFanRecognitionModel) {
                ComposerFanRecognitionModel composerFanRecognitionModel = (ComposerFanRecognitionModel) obj;
                if (!C24750yX.areEqual(this.A00, composerFanRecognitionModel.A00) || !C24750yX.areEqual(this.A01, composerFanRecognitionModel.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A03(this.A00));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
    }
}
