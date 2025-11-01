package com.facebook.inspiration.model.movableoverlay;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.base.Preconditions;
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
import p000X.C54145QqH;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationOverlayParamsHolder implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54145QqH.A04(56);
    public InspirationStickerParams A00;
    public InspirationTextParams A01;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:48:0x0048 A[Catch: Exception -> 0x0052, TRY_LEAVE, TryCatch #0 {Exception -> 0x0052, blocks: (B:32:0x0002, B:34:0x000a, B:42:0x002e, B:44:0x0037, B:48:0x0048, B:39:0x001d, B:41:0x0025, B:45:0x003f), top: B:54:0x0002 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            InspirationStickerParams inspirationStickerParams = null;
            InspirationTextParams inspirationTextParams = null;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != -2006876472) {
                            if (iHashCode == -791546664 && strA0q.equals("text_params")) {
                                inspirationTextParams = (InspirationTextParams) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationTextParams.class);
                            } else {
                                abstractC78133k5.A2B();
                            }
                        } else if (strA0q.equals("sticker_params")) {
                            inspirationStickerParams = (InspirationStickerParams) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationStickerParams.class);
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationOverlayParamsHolder.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationOverlayParamsHolder(inspirationStickerParams, inspirationTextParams);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationOverlayParamsHolder inspirationOverlayParamsHolder = (InspirationOverlayParamsHolder) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationOverlayParamsHolder.A00, "sticker_params");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationOverlayParamsHolder.A01, "text_params");
            c4mk.A0j();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InspirationOverlayParamsHolder(InspirationStickerParams inspirationStickerParams, InspirationTextParams inspirationTextParams) {
        boolean z;
        this.A00 = inspirationStickerParams;
        this.A01 = inspirationTextParams;
        if (inspirationStickerParams == null) {
            z = inspirationTextParams != null;
        }
        Preconditions.checkArgument(z);
        Preconditions.checkArgument(inspirationStickerParams == null || this.A01 == null);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationOverlayParamsHolder) {
                InspirationOverlayParamsHolder inspirationOverlayParamsHolder = (InspirationOverlayParamsHolder) obj;
                if (!C24750yX.areEqual(this.A00, inspirationOverlayParamsHolder.A00) || !C24750yX.areEqual(this.A01, inspirationOverlayParamsHolder.A01)) {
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
        C18P.A0w(parcel, this.A00, i);
        InspirationTextParams inspirationTextParams = this.A01;
        if (inspirationTextParams == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeParcelable(inspirationTextParams, i);
        }
    }
}
