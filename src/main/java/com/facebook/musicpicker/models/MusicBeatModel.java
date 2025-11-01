package com.facebook.musicpicker.models;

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
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.ECK;
import p000X.EnumC39391nP;
import p000X.L8J;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes9.dex */
public final class MusicBeatModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = L8J.A00(17);
    public int A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:42:0x0018 A[Catch: Exception -> 0x006c, TryCatch #0 {Exception -> 0x006c, blocks: (B:38:0x0005, B:40:0x000d, B:41:0x0015, B:42:0x0018, B:46:0x0024, B:48:0x002c, B:49:0x0031, B:51:0x0039, B:52:0x003e, B:54:0x0046, B:55:0x004b, B:57:0x0053, B:58:0x0058, B:60:0x0061, B:43:0x001b), top: B:66:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            boolean zA1S = false;
            boolean zA1S2 = false;
            boolean zA1S3 = false;
            boolean zA1S4 = false;
            int iA1y = 0;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -524924050:
                                if (!strA1q.equals("is_phrase")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    zA1S2 = abstractC78133k5.A1S();
                                    break;
                                }
                            case -427941044:
                                if (strA1q.equals("is_strong")) {
                                    zA1S3 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -396643588:
                                if (strA1q.equals("is_twobar")) {
                                    zA1S4 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 692480717:
                                if (strA1q.equals("is_downbeat")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1126547214:
                                if (strA1q.equals("time_in_ms")) {
                                    iA1y = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, MusicBeatModel.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new MusicBeatModel(zA1S, zA1S2, zA1S3, zA1S4, iA1y);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            MusicBeatModel musicBeatModel = (MusicBeatModel) obj;
            c4mk.A0m();
            boolean z = musicBeatModel.A01;
            c4mk.A16("is_downbeat");
            c4mk.A1D(z);
            boolean z2 = musicBeatModel.A02;
            c4mk.A16("is_phrase");
            c4mk.A1D(z2);
            boolean z3 = musicBeatModel.A03;
            c4mk.A16("is_strong");
            c4mk.A1D(z3);
            boolean z4 = musicBeatModel.A04;
            c4mk.A16("is_twobar");
            c4mk.A1D(z4);
            ECK.A1W(c4mk, "time_in_ms", musicBeatModel.A00);
        }
    }

    public MusicBeatModel(boolean z, boolean z2, boolean z3, boolean z4, int i) {
        this.A01 = z;
        this.A02 = z2;
        this.A03 = z3;
        this.A04 = z4;
        this.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MusicBeatModel) {
                MusicBeatModel musicBeatModel = (MusicBeatModel) obj;
                if (this.A01 != musicBeatModel.A01 || this.A02 != musicBeatModel.A02 || this.A03 != musicBeatModel.A03 || this.A04 != musicBeatModel.A04 || this.A00 != musicBeatModel.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A05(this.A01), this.A02), this.A03), this.A04) * 31) + this.A00;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A01 ? 1 : 0);
        parcel.writeInt(this.A02 ? 1 : 0);
        parcel.writeInt(this.A03 ? 1 : 0);
        parcel.writeInt(this.A04 ? 1 : 0);
        parcel.writeInt(this.A00);
    }
}
