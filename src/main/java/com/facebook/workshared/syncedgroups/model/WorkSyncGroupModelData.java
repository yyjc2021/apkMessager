package com.facebook.workshared.syncedgroups.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC165647oU;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C36455HTq;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.ECK;
import p000X.EnumC39391nP;
import p000X.PgQ;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes7.dex */
public final class WorkSyncGroupModelData implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C36455HTq(21);
    public int A00;
    public int A01;
    public long A02;
    public PgQ A03;
    public String A04;
    public String A05;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:45:0x001a A[Catch: Exception -> 0x008d, TryCatch #0 {Exception -> 0x008d, blocks: (B:41:0x0007, B:43:0x000f, B:44:0x0017, B:45:0x001a, B:49:0x0026, B:51:0x002e, B:52:0x0033, B:54:0x003b, B:55:0x0044, B:57:0x004c, B:58:0x0051, B:60:0x0059, B:61:0x005e, B:63:0x0066, B:64:0x006b, B:66:0x0073, B:46:0x001d), top: B:72:0x0007 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            int iA1y = 0;
            String strA04 = null;
            long jA16 = 0;
            String strA042 = null;
            PgQ pgQ = null;
            int iA1y2 = 0;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1515352681:
                                if (!strA1q.equals("group_cover_photo_uri")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case -169235618:
                                if (strA1q.equals("group_purpose")) {
                                    pgQ = (PgQ) AbstractC39481nm.A03(abstractC78133k5, c4mv, PgQ.class);
                                    break;
                                }
                                break;
                            case 396681559:
                                if (strA1q.equals("saved_count")) {
                                    iA1y2 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 506361563:
                                if (strA1q.equals("group_id")) {
                                    jA16 = abstractC78133k5.A16();
                                    break;
                                }
                                break;
                            case 1041931881:
                                if (strA1q.equals("events_count")) {
                                    iA1y = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 1138026527:
                                if (strA1q.equals("group_photo_uri")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, WorkSyncGroupModelData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            WorkSyncGroupModelData workSyncGroupModelData = new WorkSyncGroupModelData();
            workSyncGroupModelData.A00 = iA1y;
            workSyncGroupModelData.A04 = strA04;
            workSyncGroupModelData.A02 = jA16;
            workSyncGroupModelData.A05 = strA042;
            workSyncGroupModelData.A03 = pgQ;
            workSyncGroupModelData.A01 = iA1y2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return workSyncGroupModelData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            WorkSyncGroupModelData workSyncGroupModelData = (WorkSyncGroupModelData) obj;
            c4mk.A0m();
            int i = workSyncGroupModelData.A00;
            c4mk.A16("events_count");
            c4mk.A0q(i);
            AbstractC39481nm.A0E(c4mk, "group_cover_photo_uri", workSyncGroupModelData.A04);
            long j = workSyncGroupModelData.A02;
            c4mk.A16("group_id");
            c4mk.A0u(j);
            AbstractC39481nm.A0E(c4mk, "group_photo_uri", workSyncGroupModelData.A05);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, workSyncGroupModelData.A03, "group_purpose");
            ECK.A1W(c4mk, "saved_count", workSyncGroupModelData.A01);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof WorkSyncGroupModelData) {
                WorkSyncGroupModelData workSyncGroupModelData = (WorkSyncGroupModelData) obj;
                if (this.A00 != workSyncGroupModelData.A00 || !C24750yX.areEqual(this.A04, workSyncGroupModelData.A04) || this.A02 != workSyncGroupModelData.A02 || !C24750yX.areEqual(this.A05, workSyncGroupModelData.A05) || this.A03 != workSyncGroupModelData.A03 || this.A01 != workSyncGroupModelData.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = C2N6.A04(this.A05, C2N6.A01(C2N6.A04(this.A04, this.A00 + 31), this.A02));
        return (((iA04 * 31) + AbstractC165647oU.A08(this.A03)) * 31) + this.A01;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00);
        C18P.A10(parcel, this.A04);
        parcel.writeLong(this.A02);
        C18P.A10(parcel, this.A05);
        C18P.A0x(parcel, this.A03);
        parcel.writeInt(this.A01);
    }
}
