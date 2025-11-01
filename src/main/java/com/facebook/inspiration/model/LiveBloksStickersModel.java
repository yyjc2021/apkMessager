package com.facebook.inspiration.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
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
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54145QqH;
import p000X.ECG;
import p000X.ECH;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes9.dex */
public final class LiveBloksStickersModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C54145QqH(3);
    public ImmutableList A00;
    public String A01;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:19:0x0049 A[Catch: Exception -> 0x0053, TRY_LEAVE, TryCatch #0 {Exception -> 0x0053, blocks: (B:3:0x0006, B:5:0x000e, B:13:0x002d, B:15:0x0035, B:19:0x0049, B:10:0x0020, B:12:0x0028, B:16:0x0040), top: B:25:0x0006 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA0z = "";
            ImmutableList immutableListM410of = ImmutableList.m410of();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        int iA03 = ECG.A03(abstractC78133k5, strA1q);
                        if (iA03 != 3355) {
                            if (iA03 == 1439551930 && strA1q.equals("response_ids")) {
                                immutableListM410of = AbstractC39481nm.A01(abstractC78133k5, c4mv, String.class);
                                C2N6.A07(immutableListM410of, "responseIds");
                            } else {
                                abstractC78133k5.A2B();
                            }
                        } else if (strA1q.equals("id")) {
                            strA0z = ECH.A0z(abstractC78133k5, "id");
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, LiveBloksStickersModel.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new LiveBloksStickersModel(immutableListM410of, strA0z);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            LiveBloksStickersModel liveBloksStickersModel = (LiveBloksStickersModel) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "id", liveBloksStickersModel.A01);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "response_ids", liveBloksStickersModel.A00);
            c4mk.A0j();
        }
    }

    public LiveBloksStickersModel(ImmutableList immutableList, String str) {
        C2N6.A07(str, "id");
        this.A01 = str;
        C2N6.A07(immutableList, "responseIds");
        this.A00 = immutableList;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof LiveBloksStickersModel) {
                LiveBloksStickersModel liveBloksStickersModel = (LiveBloksStickersModel) obj;
                if (!C24750yX.areEqual(this.A01, liveBloksStickersModel.A01) || !C24750yX.areEqual(this.A00, liveBloksStickersModel.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A00, C2N6.A03(this.A01));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A01);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A00);
        while (c4ggA0a.hasNext()) {
            C18O.A0z(parcel, c4ggA0a);
        }
    }
}
