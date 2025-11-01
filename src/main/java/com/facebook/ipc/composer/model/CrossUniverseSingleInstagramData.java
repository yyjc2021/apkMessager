package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54143QqF;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class CrossUniverseSingleInstagramData implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(16);
    public String A00;

    @Deprecated
    public boolean A01;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:19:0x0040 A[Catch: Exception -> 0x0051, TRY_LEAVE, TryCatch #0 {Exception -> 0x0051, blocks: (B:3:0x0002, B:5:0x000a, B:13:0x002a, B:15:0x0033, B:19:0x0040, B:10:0x001d, B:12:0x0025, B:16:0x0037), top: B:25:0x0002 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            boolean zA1S = false;
            String strA04 = null;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != -1335819217) {
                            if (iHashCode == -265713450 && strA0q.equals("username")) {
                                strA04 = AbstractC39481nm.A04(abstractC78133k5);
                            } else {
                                abstractC78133k5.A2B();
                            }
                        } else if (strA0q.equals("requires_additional_auth")) {
                            zA1S = abstractC78133k5.A1S();
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, CrossUniverseSingleInstagramData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            CrossUniverseSingleInstagramData crossUniverseSingleInstagramData = new CrossUniverseSingleInstagramData();
            crossUniverseSingleInstagramData.A01 = zA1S;
            crossUniverseSingleInstagramData.A00 = strA04;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return crossUniverseSingleInstagramData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            CrossUniverseSingleInstagramData crossUniverseSingleInstagramData = (CrossUniverseSingleInstagramData) obj;
            c4mk.A0m();
            boolean z = crossUniverseSingleInstagramData.A01;
            c4mk.A16("requires_additional_auth");
            c4mk.A1D(z);
            AbstractC39481nm.A0E(c4mk, "username", crossUniverseSingleInstagramData.A00);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CrossUniverseSingleInstagramData) {
                CrossUniverseSingleInstagramData crossUniverseSingleInstagramData = (CrossUniverseSingleInstagramData) obj;
                if (this.A01 != crossUniverseSingleInstagramData.A01 || !C24750yX.areEqual(this.A00, crossUniverseSingleInstagramData.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A00, C2N6.A05(this.A01));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A01 ? 1 : 0);
        String str = this.A00;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            AbstractC50866Og1.A14(parcel, str);
        }
    }
}
