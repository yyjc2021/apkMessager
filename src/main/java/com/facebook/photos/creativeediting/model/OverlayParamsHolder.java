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
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C44888LAh;
import p000X.C47961MrC;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes9.dex */
public final class OverlayParamsHolder implements Parcelable {
    public static final Parcelable.Creator CREATOR = C44888LAh.A00(66);
    public StickerParams A00;
    public TextParams A01;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:48:0x004f A[Catch: Exception -> 0x0059, TRY_LEAVE, TryCatch #0 {Exception -> 0x0059, blocks: (B:32:0x0005, B:34:0x000d, B:42:0x0033, B:44:0x003c, B:48:0x004f, B:39:0x0020, B:41:0x0028, B:45:0x0046), top: B:54:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            C47961MrC c47961MrC = new C47961MrC();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        int iA03 = ECG.A03(abstractC78133k5, strA1q);
                        if (iA03 != -2006876472) {
                            if (iA03 == -791546664 && strA1q.equals("text_params")) {
                                c47961MrC.A01 = (TextParams) AbstractC39481nm.A03(abstractC78133k5, c4mv, TextParams.class);
                            } else {
                                abstractC78133k5.A2B();
                            }
                        } else if (strA1q.equals("sticker_params")) {
                            c47961MrC.A00 = (StickerParams) AbstractC39481nm.A03(abstractC78133k5, c4mv, StickerParams.class);
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, OverlayParamsHolder.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new OverlayParamsHolder(c47961MrC);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            OverlayParamsHolder overlayParamsHolder = (OverlayParamsHolder) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, overlayParamsHolder.A00, "sticker_params");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, overlayParamsHolder.A01, "text_params");
            c4mk.A0j();
        }
    }

    public OverlayParamsHolder(C47961MrC c47961MrC) {
        StickerParams stickerParams = c47961MrC.A00;
        this.A00 = stickerParams;
        TextParams textParams = c47961MrC.A01;
        this.A01 = textParams;
        if (stickerParams == null) {
            if (textParams == null) {
                throw AnonymousClass001.A0P("Check failed.");
            }
        } else if (textParams != null) {
            throw AnonymousClass001.A0P("Check failed.");
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof OverlayParamsHolder) {
                OverlayParamsHolder overlayParamsHolder = (OverlayParamsHolder) obj;
                if (!C24750yX.areEqual(this.A00, overlayParamsHolder.A00) || !C24750yX.areEqual(this.A01, overlayParamsHolder.A01)) {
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
        StickerParams stickerParams = this.A00;
        if (stickerParams == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            stickerParams.writeToParcel(parcel, i);
        }
        TextParams textParams = this.A01;
        if (textParams == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            textParams.writeToParcel(parcel, i);
        }
    }
}
