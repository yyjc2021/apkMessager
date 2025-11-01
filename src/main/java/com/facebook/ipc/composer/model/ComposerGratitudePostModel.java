package com.facebook.ipc.composer.model;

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
import p000X.AbstractC50865Og0;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECH;
import p000X.ECK;
import p000X.EnumC39391nP;
import p000X.EnumC56756SUq;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class ComposerGratitudePostModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(57);
    public EnumC56756SUq A00;
    public String A01;
    public boolean A02;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:24:0x0057 A[Catch: Exception -> 0x006f, TRY_LEAVE, TryCatch #0 {Exception -> 0x006f, blocks: (B:3:0x0004, B:5:0x000c, B:18:0x0042, B:20:0x004a, B:24:0x0057, B:12:0x0024, B:14:0x002c, B:15:0x0031, B:17:0x0039, B:21:0x004e), top: B:30:0x0004 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            EnumC56756SUq enumC56756SUq = null;
            boolean zA1S = false;
            String strA0z = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != -1401589116) {
                            if (iHashCode != -979805852) {
                                if (iHashCode == 1427924202 && strA0q.equals("opened_only_me_composer")) {
                                    zA1S = abstractC78133k5.A1S();
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA0q.equals("prompt")) {
                                strA0z = ECH.A0z(abstractC78133k5, "prompt");
                            }
                        } else if (strA0q.equals("moment_of_gratitude")) {
                            enumC56756SUq = (EnumC56756SUq) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC56756SUq.class);
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerGratitudePostModel.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerGratitudePostModel composerGratitudePostModel = new ComposerGratitudePostModel();
            composerGratitudePostModel.A00 = enumC56756SUq;
            composerGratitudePostModel.A02 = zA1S;
            C2N6.A07(strA0z, "prompt");
            composerGratitudePostModel.A01 = strA0z;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerGratitudePostModel;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerGratitudePostModel composerGratitudePostModel = (ComposerGratitudePostModel) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerGratitudePostModel.A00, "moment_of_gratitude");
            boolean z = composerGratitudePostModel.A02;
            c4mk.A16("opened_only_me_composer");
            c4mk.A1D(z);
            AbstractC39481nm.A0E(c4mk, "prompt", composerGratitudePostModel.A01);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerGratitudePostModel) {
                ComposerGratitudePostModel composerGratitudePostModel = (ComposerGratitudePostModel) obj;
                if (this.A00 != composerGratitudePostModel.A00 || this.A02 != composerGratitudePostModel.A02 || !C24750yX.areEqual(this.A01, composerGratitudePostModel.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A02(AbstractC165647oU.A08(this.A00) + 31, this.A02));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(ECK.A02(parcel, this.A00));
        parcel.writeInt(this.A02 ? 1 : 0);
        parcel.writeString(this.A01);
    }
}
