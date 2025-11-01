package com.facebook.ipc.composer.model;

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
import p000X.AbstractC93764aE;
import p000X.C0RU;
import p000X.C18P;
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
public final class EventsTagData implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(21);
    public Boolean A00;
    public Long A01;
    public String A02;
    public String A03;
    public String A04;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0018 A[Catch: Exception -> 0x0078, TryCatch #0 {Exception -> 0x0078, blocks: (B:3:0x0005, B:5:0x000d, B:6:0x0015, B:7:0x0018, B:11:0x0024, B:13:0x002c, B:14:0x0031, B:16:0x0039, B:17:0x003e, B:19:0x0046, B:20:0x004b, B:22:0x0053, B:23:0x0058, B:25:0x0060, B:8:0x001b), top: B:31:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            String strA042 = null;
            String strA043 = null;
            Boolean boolA0h = null;
            Long lA19 = null;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1526966919:
                                if (!strA0q.equals("start_timestamp")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    lA19 = ECK.A19(abstractC78133k5, c4mv);
                                    break;
                                }
                            case 943500218:
                                if (strA0q.equals("event_location")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 984174864:
                                if (strA0q.equals(TraceFieldType.AdhocEventName)) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1796349783:
                                if (strA0q.equals("cover_photo_uri")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 2012368418:
                                if (strA0q.equals("is_from_intercept")) {
                                    boolA0h = AbstractC50866Og1.A0h(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, EventsTagData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            EventsTagData eventsTagData = new EventsTagData();
            eventsTagData.A02 = strA04;
            eventsTagData.A03 = strA042;
            eventsTagData.A04 = strA043;
            eventsTagData.A00 = boolA0h;
            eventsTagData.A01 = lA19;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return eventsTagData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            EventsTagData eventsTagData = (EventsTagData) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "cover_photo_uri", eventsTagData.A02);
            AbstractC39481nm.A0E(c4mk, "event_location", eventsTagData.A03);
            AbstractC39481nm.A0E(c4mk, TraceFieldType.AdhocEventName, eventsTagData.A04);
            AbstractC39481nm.A09(c4mk, eventsTagData.A00, "is_from_intercept");
            AbstractC39481nm.A0D(c4mk, eventsTagData.A01, "start_timestamp");
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof EventsTagData) {
                EventsTagData eventsTagData = (EventsTagData) obj;
                if (!C24750yX.areEqual(this.A02, eventsTagData.A02) || !C24750yX.areEqual(this.A03, eventsTagData.A03) || !C24750yX.areEqual(this.A04, eventsTagData.A04) || !C24750yX.areEqual(this.A00, eventsTagData.A00) || !C24750yX.areEqual(this.A01, eventsTagData.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A04(this.A00, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A03(this.A02)))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A02);
        C18P.A10(parcel, this.A03);
        C18P.A10(parcel, this.A04);
        AbstractC93764aE.A0o(parcel, this.A00);
        Long l = this.A01;
        if (l == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l.longValue());
        }
    }
}
