package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50865Og0;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class ComposerFxCrossPostingUpsellModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(53);
    public boolean A00;
    public boolean A01;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:19:0x003f A[Catch: Exception -> 0x0050, TRY_LEAVE, TryCatch #0 {Exception -> 0x0050, blocks: (B:3:0x0002, B:5:0x000a, B:13:0x002a, B:15:0x0032, B:19:0x003f, B:10:0x001d, B:12:0x0025, B:16:0x0036), top: B:25:0x0002 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            boolean zA1S = false;
            boolean zA1S2 = false;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != -670999895) {
                            if (iHashCode == -226599914 && strA0q.equals("is_after_successful_cross_posting")) {
                                zA1S2 = abstractC78133k5.A1S();
                            } else {
                                abstractC78133k5.A2B();
                            }
                        } else if (strA0q.equals("is_after_successful_account_linking")) {
                            zA1S = abstractC78133k5.A1S();
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerFxCrossPostingUpsellModel.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerFxCrossPostingUpsellModel composerFxCrossPostingUpsellModel = new ComposerFxCrossPostingUpsellModel();
            composerFxCrossPostingUpsellModel.A00 = zA1S;
            composerFxCrossPostingUpsellModel.A01 = zA1S2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerFxCrossPostingUpsellModel;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerFxCrossPostingUpsellModel composerFxCrossPostingUpsellModel = (ComposerFxCrossPostingUpsellModel) obj;
            c4mk.A0m();
            boolean z = composerFxCrossPostingUpsellModel.A00;
            c4mk.A16("is_after_successful_account_linking");
            c4mk.A1D(z);
            AbstractC50866Og1.A1I(c4mk, "is_after_successful_cross_posting", composerFxCrossPostingUpsellModel.A01);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerFxCrossPostingUpsellModel) {
                ComposerFxCrossPostingUpsellModel composerFxCrossPostingUpsellModel = (ComposerFxCrossPostingUpsellModel) obj;
                if (this.A00 != composerFxCrossPostingUpsellModel.A00 || this.A01 != composerFxCrossPostingUpsellModel.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C2N6.A05(this.A00), this.A01);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00 ? 1 : 0);
        parcel.writeInt(this.A01 ? 1 : 0);
    }
}
