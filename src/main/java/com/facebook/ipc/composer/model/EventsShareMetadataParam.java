package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54143QqF;
import p000X.ECH;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class EventsShareMetadataParam implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(20);
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001a A[Catch: Exception -> 0x00a4, TryCatch #0 {Exception -> 0x00a4, blocks: (B:3:0x0007, B:5:0x000f, B:6:0x0017, B:7:0x001a, B:11:0x0026, B:13:0x002e, B:14:0x0033, B:16:0x003b, B:17:0x0045, B:19:0x004d, B:20:0x0057, B:22:0x0060, B:23:0x0065, B:25:0x006d, B:8:0x001d), top: B:31:0x0007 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = ConstantsKt.CAMERA_ID_FRONT;
            String strA0z = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
            String strA042 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
            String strA043 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
            String strA0z2 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -2099987795:
                                if (!strA0q.equals("ref_mechanism")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA042, "refMechanism");
                                    break;
                                }
                            case -1853231955:
                                if (strA0q.equals("surface")) {
                                    strA0z2 = ECH.A0z(abstractC78133k5, "surface");
                                    break;
                                }
                                break;
                            case -533788415:
                                if (strA0q.equals("ref_surface")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA043, "refSurface");
                                    break;
                                }
                                break;
                            case 278118624:
                                if (strA0q.equals("event_id")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA04, "eventId");
                                    break;
                                }
                                break;
                            case 1225089881:
                                if (strA0q.equals("mechanism")) {
                                    strA0z = ECH.A0z(abstractC78133k5, "mechanism");
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, EventsShareMetadataParam.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            EventsShareMetadataParam eventsShareMetadataParam = new EventsShareMetadataParam();
            C2N6.A07(strA04, "eventId");
            eventsShareMetadataParam.A00 = strA04;
            C2N6.A07(strA0z, "mechanism");
            eventsShareMetadataParam.A01 = strA0z;
            C2N6.A07(strA042, "refMechanism");
            eventsShareMetadataParam.A02 = strA042;
            C2N6.A07(strA043, "refSurface");
            eventsShareMetadataParam.A03 = strA043;
            C2N6.A07(strA0z2, "surface");
            eventsShareMetadataParam.A04 = strA0z2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return eventsShareMetadataParam;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            EventsShareMetadataParam eventsShareMetadataParam = (EventsShareMetadataParam) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "event_id", eventsShareMetadataParam.A00);
            AbstractC39481nm.A0E(c4mk, "mechanism", eventsShareMetadataParam.A01);
            AbstractC39481nm.A0E(c4mk, "ref_mechanism", eventsShareMetadataParam.A02);
            AbstractC39481nm.A0E(c4mk, "ref_surface", eventsShareMetadataParam.A03);
            AbstractC39481nm.A0E(c4mk, "surface", eventsShareMetadataParam.A04);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof EventsShareMetadataParam) {
                EventsShareMetadataParam eventsShareMetadataParam = (EventsShareMetadataParam) obj;
                if (!C24750yX.areEqual(this.A00, eventsShareMetadataParam.A00) || !C24750yX.areEqual(this.A01, eventsShareMetadataParam.A01) || !C24750yX.areEqual(this.A02, eventsShareMetadataParam.A02) || !C24750yX.areEqual(this.A03, eventsShareMetadataParam.A03) || !C24750yX.areEqual(this.A04, eventsShareMetadataParam.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00)))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
        parcel.writeString(this.A04);
    }
}
