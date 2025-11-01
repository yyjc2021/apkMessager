package com.facebook.payments.p2p.service.model.request;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.proxygen.TraceFieldType;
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
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C48759NRt;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.ECH;
import p000X.ECK;
import p000X.EnumC37701k2;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes9.dex */
public final class CreateGroupRequestResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48759NRt.A00(75);
    public long A00;
    public EnumC37701k2 A01;
    public String A02;
    public String A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:68:0x0070 A[Catch: Exception -> 0x008f, TRY_LEAVE, TryCatch #0 {Exception -> 0x008f, blocks: (B:42:0x0006, B:44:0x000e, B:62:0x0057, B:64:0x005f, B:68:0x0070, B:53:0x002a, B:55:0x0032, B:56:0x0037, B:58:0x003f, B:59:0x0049, B:61:0x0052, B:65:0x0067), top: B:74:0x0006 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            EnumC37701k2 enumC37701k2 = null;
            long jA16 = 0;
            String strA04 = "";
            String strA0z = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        int iA03 = ECG.A03(abstractC78133k5, strA1q);
                        if (iA03 != -1562235024) {
                            if (iA03 != -481040315) {
                                if (iA03 != 3355) {
                                    if (iA03 == 1635686852 && strA1q.equals(TraceFieldType.ErrorCode)) {
                                        enumC37701k2 = (EnumC37701k2) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC37701k2.class);
                                    } else {
                                        abstractC78133k5.A2B();
                                    }
                                } else if (strA1q.equals("id")) {
                                    strA0z = ECH.A0z(abstractC78133k5, "id");
                                }
                            } else if (strA1q.equals(TraceFieldType.Error)) {
                                strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                C2N6.A07(strA04, "errorDescription");
                            }
                        } else if (strA1q.equals("thread_id")) {
                            jA16 = abstractC78133k5.A16();
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, CreateGroupRequestResult.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            CreateGroupRequestResult createGroupRequestResult = new CreateGroupRequestResult();
            createGroupRequestResult.A01 = enumC37701k2;
            C2N6.A07(strA04, "errorDescription");
            createGroupRequestResult.A02 = strA04;
            C2N6.A07(strA0z, "id");
            createGroupRequestResult.A03 = strA0z;
            createGroupRequestResult.A00 = jA16;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return createGroupRequestResult;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            CreateGroupRequestResult createGroupRequestResult = (CreateGroupRequestResult) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, createGroupRequestResult.A01, TraceFieldType.ErrorCode);
            AbstractC39481nm.A0E(c4mk, TraceFieldType.Error, createGroupRequestResult.A02);
            AbstractC39481nm.A0E(c4mk, "id", createGroupRequestResult.A03);
            ECK.A1X(c4mk, "thread_id", createGroupRequestResult.A00);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CreateGroupRequestResult) {
                CreateGroupRequestResult createGroupRequestResult = (CreateGroupRequestResult) obj;
                if (this.A01 != createGroupRequestResult.A01 || !C24750yX.areEqual(this.A02, createGroupRequestResult.A02) || !C24750yX.areEqual(this.A03, createGroupRequestResult.A03) || this.A00 != createGroupRequestResult.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A01(C2N6.A04(this.A03, C2N6.A04(this.A02, AbstractC165647oU.A08(this.A01) + 31)), this.A00);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(ECK.A02(parcel, this.A01));
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
        parcel.writeLong(this.A00);
    }
}
