package com.facebook.messaging.montage.model.montagemetadata;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.user.profilepic.PicSquare;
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
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C61592qo;
import p000X.ECG;
import p000X.EnumC39391nP;
import p000X.G3E;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes2.dex */
public final class MontageActorInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C61592qo(52);
    public final PicSquare A00;
    public final String A01;
    public final String A02;
    public final String A03;

    /* loaded from: classes7.dex */
    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:43:0x0018 A[Catch: Exception -> 0x0075, TryCatch #0 {Exception -> 0x0075, blocks: (B:39:0x0005, B:41:0x000d, B:42:0x0015, B:43:0x0018, B:47:0x0024, B:49:0x002c, B:51:0x0036, B:52:0x003d, B:53:0x003e, B:55:0x0046, B:56:0x004d, B:58:0x0055, B:59:0x0060, B:61:0x0068, B:44:0x001b), top: B:67:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            G3E g3e = new G3E();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1340043452:
                                if (!strA1q.equals("actor_type")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    String strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    g3e.A01 = strA04;
                                    if (strA04 == null) {
                                        C2N6.A07(strA04, "actorType");
                                        throw C0RU.createAndThrow();
                                    }
                                }
                                break;
                            case 3373707:
                                if (strA1q.equals("name")) {
                                    g3e.A02 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1561734725:
                                if (strA1q.equals("fallback_profile_pic_square")) {
                                    g3e.A00 = (PicSquare) AbstractC39481nm.A03(abstractC78133k5, c4mv, PicSquare.class);
                                    break;
                                }
                                break;
                            case 1565793390:
                                if (strA1q.equals("short_name")) {
                                    g3e.A03 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, MontageActorInfo.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new MontageActorInfo(g3e);
        }
    }

    /* loaded from: classes7.dex */
    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            MontageActorInfo montageActorInfo = (MontageActorInfo) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "actor_type", montageActorInfo.A01);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, montageActorInfo.A00, "fallback_profile_pic_square");
            AbstractC39481nm.A0E(c4mk, "name", montageActorInfo.A02);
            AbstractC39481nm.A0E(c4mk, "short_name", montageActorInfo.A03);
            c4mk.A0j();
        }
    }

    public MontageActorInfo(Parcel parcel) {
        ClassLoader classLoaderA0Q = C18O.A0Q(this);
        this.A01 = parcel.readString();
        if (parcel.readInt() == 0) {
            this.A00 = null;
        } else {
            this.A00 = (PicSquare) parcel.readParcelable(classLoaderA0Q);
        }
        this.A02 = parcel.readInt() != 0 ? parcel.readString() : null;
        this.A03 = C18P.A0j(parcel);
    }

    public MontageActorInfo(String str, String str2, String str3) {
        this.A01 = str;
        this.A00 = null;
        this.A02 = str2;
        this.A03 = str3;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MontageActorInfo) {
                MontageActorInfo montageActorInfo = (MontageActorInfo) obj;
                if (!C24750yX.areEqual(this.A01, montageActorInfo.A01) || !C24750yX.areEqual(this.A00, montageActorInfo.A00) || !C24750yX.areEqual(this.A02, montageActorInfo.A02) || !C24750yX.areEqual(this.A03, montageActorInfo.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A00, C2N6.A03(this.A01))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A01);
        C18P.A0w(parcel, this.A00, i);
        C18P.A10(parcel, this.A02);
        String str = this.A03;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }

    public MontageActorInfo(G3E g3e) {
        String str = g3e.A01;
        if (str != null) {
            this.A01 = str;
            this.A00 = g3e.A00;
            this.A02 = g3e.A02;
            this.A03 = g3e.A03;
            return;
        }
        C2N6.A07(str, "actorType");
        throw C0RU.createAndThrow();
    }
}
