package com.facebook.messaging.model.threads;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC22362AkN;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.ECK;
import p000X.EDQ;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes7.dex */
public final class ThreadRtcRoomInfoData implements Parcelable {
    public static volatile String A06;
    public static volatile String A07;
    public static final Parcelable.Creator CREATOR = EDQ.A00(59);
    public int A00;
    public int A01;
    public String A02;
    public String A03;
    public String A04;
    public Set A05;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001d A[Catch: Exception -> 0x009f, TryCatch #0 {Exception -> 0x009f, blocks: (B:3:0x000a, B:5:0x0012, B:6:0x001a, B:7:0x001d, B:11:0x0029, B:13:0x0031, B:14:0x0036, B:16:0x003e, B:17:0x004c, B:19:0x0054, B:20:0x0062, B:22:0x006a, B:23:0x0074, B:25:0x007c, B:8:0x0020), top: B:31:0x000a }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            int iA1y = 0;
            String strA04 = null;
            String strA042 = null;
            int iA1y2 = 0;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            String strA043 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1407711492:
                                if (!strA1q.equals("room_expiration_timestamp_sec")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    iA1y = abstractC78133k5.A1y();
                                    break;
                                }
                            case -172978165:
                                if (strA1q.equals("room_url")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA043, "roomUrl");
                                    break;
                                }
                                break;
                            case 544397849:
                                if (strA1q.equals("room_thread_use_case")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA042, "roomThreadUseCase");
                                    hashSetA0x = AbstractC22362AkN.A13("roomThreadUseCase", hashSetA0x);
                                    break;
                                }
                                break;
                            case 1269913645:
                                if (strA1q.equals("room_state")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA04, "roomState");
                                    hashSetA0x = AbstractC22362AkN.A13("roomState", hashSetA0x);
                                    break;
                                }
                                break;
                            case 1460342422:
                                if (strA1q.equals("show_cta_until_timestamp_sec")) {
                                    iA1y2 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ThreadRtcRoomInfoData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ThreadRtcRoomInfoData threadRtcRoomInfoData = new ThreadRtcRoomInfoData();
            threadRtcRoomInfoData.A00 = iA1y;
            threadRtcRoomInfoData.A02 = strA04;
            threadRtcRoomInfoData.A03 = strA042;
            C2N6.A07(strA043, "roomUrl");
            threadRtcRoomInfoData.A04 = strA043;
            threadRtcRoomInfoData.A01 = iA1y2;
            threadRtcRoomInfoData.A05 = Collections.unmodifiableSet(hashSetA0x);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return threadRtcRoomInfoData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ThreadRtcRoomInfoData threadRtcRoomInfoData = (ThreadRtcRoomInfoData) obj;
            c4mk.A0m();
            int i = threadRtcRoomInfoData.A00;
            c4mk.A16("room_expiration_timestamp_sec");
            c4mk.A0q(i);
            AbstractC39481nm.A0E(c4mk, "room_state", threadRtcRoomInfoData.A00());
            AbstractC39481nm.A0E(c4mk, "room_thread_use_case", threadRtcRoomInfoData.A01());
            AbstractC39481nm.A0E(c4mk, "room_url", threadRtcRoomInfoData.A04);
            ECK.A1W(c4mk, "show_cta_until_timestamp_sec", threadRtcRoomInfoData.A01);
        }
    }

    public String A00() {
        if (this.A05.contains("roomState")) {
            return this.A02;
        }
        if (A06 == null) {
            synchronized (this) {
                if (A06 == null) {
                    A06 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                }
            }
        }
        return A06;
    }

    public String A01() {
        if (this.A05.contains("roomThreadUseCase")) {
            return this.A03;
        }
        if (A07 == null) {
            synchronized (this) {
                if (A07 == null) {
                    A07 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                }
            }
        }
        return A07;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ThreadRtcRoomInfoData) {
                ThreadRtcRoomInfoData threadRtcRoomInfoData = (ThreadRtcRoomInfoData) obj;
                if (this.A00 != threadRtcRoomInfoData.A00 || !C24750yX.areEqual(A00(), threadRtcRoomInfoData.A00()) || !C24750yX.areEqual(A01(), threadRtcRoomInfoData.A01()) || !C24750yX.areEqual(this.A04, threadRtcRoomInfoData.A04) || this.A01 != threadRtcRoomInfoData.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C2N6.A04(this.A04, C2N6.A04(A01(), C2N6.A04(A00(), this.A00 + 31))) * 31) + this.A01;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ThreadRtcRoomInfoData{roomExpirationTimestampSec=");
        sbA0k.append(this.A00);
        sbA0k.append(", roomState=");
        sbA0k.append(A00());
        sbA0k.append(", roomThreadUseCase=");
        sbA0k.append(A01());
        sbA0k.append(", roomUrl=");
        sbA0k.append(this.A04);
        sbA0k.append(", showCtaUntilTimestampSec=");
        sbA0k.append(this.A01);
        return AnonymousClass001.A0e("}", sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00);
        C18P.A10(parcel, this.A02);
        C18P.A10(parcel, this.A03);
        parcel.writeString(this.A04);
        parcel.writeInt(this.A01);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A05);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
