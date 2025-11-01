package com.facebook.messaging.magicwords.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC22353AkE;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.ECK;
import p000X.ELt;
import p000X.EnumC39391nP;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes7.dex */
public final class MagicWord implements Parcelable {
    public static final Parcelable.Creator CREATOR = ELt.A00(80);
    public final int A00;
    public final long A01;
    public final String A02;
    public final String A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0019 A[Catch: Exception -> 0x006f, TryCatch #0 {Exception -> 0x006f, blocks: (B:3:0x0006, B:5:0x000e, B:6:0x0016, B:7:0x0019, B:11:0x0025, B:13:0x002d, B:14:0x0032, B:16:0x003a, B:18:0x0042, B:24:0x0057, B:25:0x005b, B:19:0x0046, B:21:0x004e, B:23:0x0054, B:26:0x005c, B:28:0x0064, B:8:0x001c), top: B:34:0x0006 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            long jA16 = 0;
            String strA04 = "";
            String strA042 = "";
            int iA1y = 0;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1688664369:
                                if (!strA1q.equals("creation_timestamp_ms")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    jA16 = abstractC78133k5.A16();
                                    break;
                                }
                            case -968547798:
                                if (strA1q.equals("emoji_string")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    if (strA04 == null) {
                                        C2N6.A07(strA04, "emojiString");
                                        throw C0RU.createAndThrow();
                                    }
                                }
                                break;
                            case -814408215:
                                if (strA1q.equals("keyword")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    if (strA042 == null) {
                                        C2N6.A07(strA042, "keyword");
                                        throw C0RU.createAndThrow();
                                    }
                                }
                                break;
                            case 3575610:
                                if (strA1q.equals("type")) {
                                    iA1y = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, MagicWord.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new MagicWord(jA16, strA04, iA1y, strA042);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            MagicWord magicWord = (MagicWord) obj;
            c4mk.A0m();
            long j = magicWord.A01;
            c4mk.A16("creation_timestamp_ms");
            c4mk.A0u(j);
            AbstractC39481nm.A0E(c4mk, "emoji_string", magicWord.A02);
            AbstractC39481nm.A0E(c4mk, "keyword", magicWord.A03);
            ECK.A1W(c4mk, "type", magicWord.A00);
        }
    }

    public MagicWord(long j, String str, int i, String str2) {
        this.A01 = j;
        if (str != null) {
            this.A02 = str;
            if (str2 != null) {
                this.A03 = str2;
                this.A00 = i;
                return;
            }
            C2N6.A07(str2, "keyword");
        } else {
            C2N6.A07(str, "emojiString");
        }
        throw C0RU.createAndThrow();
    }

    public MagicWord(Parcel parcel) {
        AbstractC22353AkE.A1T(this);
        this.A01 = parcel.readLong();
        this.A02 = parcel.readString();
        this.A03 = parcel.readString();
        this.A00 = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MagicWord) {
                MagicWord magicWord = (MagicWord) obj;
                if (this.A01 != magicWord.A01 || !C24750yX.areEqual(this.A02, magicWord.A02) || !C24750yX.areEqual(this.A03, magicWord.A03) || this.A00 != magicWord.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        long j = this.A01;
        return (C2N6.A04(this.A03, C2N6.A04(this.A02, ((int) (j ^ (j >>> 32))) + 31)) * 31) + this.A00;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.A01);
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
        parcel.writeInt(this.A00);
    }
}
