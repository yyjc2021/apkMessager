package com.facebook.ipc.inspiration.config;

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
import p000X.ECK;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationDraftTrackingInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(64);
    public String A00;
    public boolean A01;
    public boolean A02;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:24:0x0052 A[Catch: Exception -> 0x005c, TRY_LEAVE, TryCatch #0 {Exception -> 0x005c, blocks: (B:3:0x0003, B:5:0x000b, B:18:0x003d, B:20:0x0045, B:24:0x0052, B:12:0x0023, B:14:0x002b, B:15:0x0030, B:17:0x0038, B:21:0x0049), top: B:30:0x0003 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            boolean zA1S = false;
            boolean zA1S2 = false;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != -841643911) {
                            if (iHashCode != 131880067) {
                                if (iHashCode == 350154040 && strA0q.equals("is_auto_save")) {
                                    zA1S2 = abstractC78133k5.A1S();
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA0q.equals("is_auto_restored_from_reel_draft")) {
                                zA1S = abstractC78133k5.A1S();
                            }
                        } else if (strA0q.equals("draft_id")) {
                            strA04 = AbstractC39481nm.A04(abstractC78133k5);
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationDraftTrackingInfo.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationDraftTrackingInfo(strA04, zA1S, zA1S2);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationDraftTrackingInfo inspirationDraftTrackingInfo = (InspirationDraftTrackingInfo) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "draft_id", inspirationDraftTrackingInfo.A00);
            boolean z = inspirationDraftTrackingInfo.A01;
            c4mk.A16("is_auto_restored_from_reel_draft");
            c4mk.A1D(z);
            AbstractC50866Og1.A1I(c4mk, "is_auto_save", inspirationDraftTrackingInfo.A02);
        }
    }

    public InspirationDraftTrackingInfo(String str, boolean z, boolean z2) {
        this.A00 = str;
        this.A01 = z;
        this.A02 = z2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationDraftTrackingInfo) {
                InspirationDraftTrackingInfo inspirationDraftTrackingInfo = (InspirationDraftTrackingInfo) obj;
                if (!C24750yX.areEqual(this.A00, inspirationDraftTrackingInfo.A00) || this.A01 != inspirationDraftTrackingInfo.A01 || this.A02 != inspirationDraftTrackingInfo.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C2N6.A02(C2N6.A03(this.A00), this.A01), this.A02);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        ECK.A1N(parcel, this.A00);
        parcel.writeInt(this.A01 ? 1 : 0);
        parcel.writeInt(this.A02 ? 1 : 0);
    }
}
