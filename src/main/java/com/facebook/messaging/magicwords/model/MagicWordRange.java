package com.facebook.messaging.magicwords.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.ELt;
import p000X.EnumC39391nP;
import p000X.MDq;
import p000X.OG9;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes5.dex */
public final class MagicWordRange implements Parcelable {
    public static final Parcelable.Creator CREATOR = new ELt(81);
    public int A00;
    public int A01;
    public MagicWord A02;
    public boolean A03;

    /* loaded from: classes7.dex */
    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:19:0x003e A[Catch: Exception -> 0x0049, TRY_LEAVE, TryCatch #0 {Exception -> 0x0049, blocks: (B:3:0x0003, B:5:0x000b, B:13:0x0029, B:15:0x0031, B:19:0x003e, B:10:0x001c, B:12:0x0024, B:16:0x0035), top: B:25:0x0003 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            int iA1y = 0;
            int iA1y2 = 0;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        int iA03 = ECG.A03(abstractC78133k5, strA1q);
                        if (iA03 != 108) {
                            if (iA03 == 111 && strA1q.equals(MDq.__redex_internal_original_name)) {
                                iA1y2 = abstractC78133k5.A1y();
                            } else {
                                abstractC78133k5.A2B();
                            }
                        } else if (strA1q.equals(OG9.__redex_internal_original_name)) {
                            iA1y = abstractC78133k5.A1y();
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, MagicWordRange.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new MagicWordRange(null, iA1y, iA1y2, false);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            MagicWordRange magicWordRange = (MagicWordRange) obj;
            c4mk.A0m();
            int i = magicWordRange.A00;
            c4mk.A16(OG9.__redex_internal_original_name);
            c4mk.A0q(i);
            int i2 = magicWordRange.A01;
            c4mk.A16(MDq.__redex_internal_original_name);
            c4mk.A0q(i2);
            c4mk.A0j();
        }
    }

    public MagicWordRange(MagicWord magicWord, int i, int i2, boolean z) {
        this.A03 = z;
        this.A00 = i;
        this.A02 = magicWord;
        this.A01 = i2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MagicWordRange) {
                MagicWordRange magicWordRange = (MagicWordRange) obj;
                if (this.A03 != magicWordRange.A03 || this.A00 != magicWordRange.A00 || !C24750yX.areEqual(this.A02, magicWordRange.A02) || this.A01 != magicWordRange.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C2N6.A04(this.A02, (C2N6.A05(this.A03) * 31) + this.A00) * 31) + this.A01;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A03 ? 1 : 0);
        parcel.writeInt(this.A00);
        MagicWord magicWord = this.A02;
        if (magicWord == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeParcelable(magicWord, i);
        }
        parcel.writeInt(this.A01);
    }
}
