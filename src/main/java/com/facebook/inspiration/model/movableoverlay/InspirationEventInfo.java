package com.facebook.inspiration.model.movableoverlay;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.proxygen.TraceFieldType;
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
import p000X.C54145QqH;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationEventInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54145QqH.A04(30);
    public String A00;
    public String A01;
    public String A02;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:24:0x005d A[Catch: Exception -> 0x0067, TRY_LEAVE, TryCatch #0 {Exception -> 0x0067, blocks: (B:3:0x0004, B:5:0x000c, B:18:0x0043, B:20:0x004b, B:24:0x005d, B:12:0x0024, B:14:0x002c, B:15:0x0031, B:17:0x0039, B:21:0x0054), top: B:30:0x0004 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            String strA042 = "";
            String strA043 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != 278118624) {
                            if (iHashCode != 506553748) {
                                if (iHashCode == 984174864 && strA0q.equals(TraceFieldType.AdhocEventName)) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA043, "eventName");
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA0q.equals("gradient_color")) {
                                strA04 = AbstractC39481nm.A04(abstractC78133k5);
                            }
                        } else if (strA0q.equals("event_id")) {
                            strA042 = AbstractC39481nm.A04(abstractC78133k5);
                            C2N6.A07(strA042, "eventId");
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationEventInfo.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationEventInfo(strA042, strA043, strA04);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationEventInfo inspirationEventInfo = (InspirationEventInfo) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "event_id", inspirationEventInfo.A00);
            AbstractC39481nm.A0E(c4mk, TraceFieldType.AdhocEventName, inspirationEventInfo.A01);
            AbstractC39481nm.A0E(c4mk, "gradient_color", inspirationEventInfo.A02);
            c4mk.A0j();
        }
    }

    public InspirationEventInfo(String str, String str2, String str3) {
        C2N6.A07(str, "eventId");
        this.A00 = str;
        C2N6.A07(str2, "eventName");
        this.A01 = str2;
        this.A02 = str3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationEventInfo) {
                InspirationEventInfo inspirationEventInfo = (InspirationEventInfo) obj;
                if (!C24750yX.areEqual(this.A00, inspirationEventInfo.A00) || !C24750yX.areEqual(this.A01, inspirationEventInfo.A01) || !C24750yX.areEqual(this.A02, inspirationEventInfo.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
        String str = this.A02;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            AbstractC50866Og1.A14(parcel, str);
        }
    }
}
