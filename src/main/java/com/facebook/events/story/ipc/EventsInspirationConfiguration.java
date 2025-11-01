package com.facebook.events.story.ipc;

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
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class EventsInspirationConfiguration implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(74);
    public int A00;
    public int A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public boolean A0D;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0023 A[Catch: Exception -> 0x0112, TryCatch #0 {Exception -> 0x0112, blocks: (B:3:0x000e, B:5:0x0018, B:6:0x0020, B:7:0x0023, B:11:0x0030, B:13:0x0038, B:14:0x003d, B:16:0x0046, B:17:0x004b, B:19:0x0053, B:20:0x0058, B:22:0x0060, B:23:0x0065, B:25:0x006d, B:26:0x0072, B:28:0x007a, B:29:0x007f, B:31:0x0087, B:32:0x008c, B:34:0x0095, B:35:0x009a, B:37:0x00a2, B:38:0x00a7, B:40:0x00af, B:41:0x00b5, B:43:0x00bd, B:44:0x00c3, B:46:0x00cb, B:47:0x00d1, B:49:0x00d9, B:50:0x00df, B:52:0x00e7, B:8:0x0026), top: B:58:0x000e }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            int iA1y = 0;
            String strA04 = null;
            int iA1y2 = 0;
            String strA042 = null;
            String strA043 = null;
            String strA044 = null;
            String strA045 = null;
            String strA046 = null;
            String strA047 = null;
            String strA048 = null;
            String strA049 = null;
            String strA0410 = null;
            String strA0411 = null;
            boolean zA1S = false;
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
                                    strA049 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case -1853231955:
                                if (strA0q.equals("surface")) {
                                    strA0411 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -644914548:
                                if (strA0q.equals("event_cover_photo_width")) {
                                    iA1y2 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -533788415:
                                if (strA0q.equals("ref_surface")) {
                                    strA0410 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 84243378:
                                if (strA0q.equals("event_cover_photo_uri")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 166857942:
                                if (strA0q.equals("media_source")) {
                                    strA048 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 278118624:
                                if (strA0q.equals("event_id")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 764153668:
                                if (strA0q.equals("used_stories_source_picker")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 936051696:
                                if (strA0q.equals("event_profile_picture_uri")) {
                                    strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 943500218:
                                if (strA0q.equals("event_location")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 984174864:
                                if (strA0q.equals(TraceFieldType.AdhocEventName)) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1049490721:
                                if (strA0q.equals("event_cover_photo_height")) {
                                    iA1y = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 1225089881:
                                if (strA0q.equals("mechanism")) {
                                    strA047 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1512127152:
                                if (strA0q.equals("event_time_sentence")) {
                                    strA046 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, EventsInspirationConfiguration.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            EventsInspirationConfiguration eventsInspirationConfiguration = new EventsInspirationConfiguration();
            eventsInspirationConfiguration.A00 = iA1y;
            eventsInspirationConfiguration.A02 = strA04;
            eventsInspirationConfiguration.A01 = iA1y2;
            eventsInspirationConfiguration.A03 = strA042;
            eventsInspirationConfiguration.A04 = strA043;
            eventsInspirationConfiguration.A05 = strA044;
            eventsInspirationConfiguration.A06 = strA045;
            eventsInspirationConfiguration.A07 = strA046;
            eventsInspirationConfiguration.A08 = strA047;
            eventsInspirationConfiguration.A09 = strA048;
            eventsInspirationConfiguration.A0A = strA049;
            eventsInspirationConfiguration.A0B = strA0410;
            eventsInspirationConfiguration.A0C = strA0411;
            eventsInspirationConfiguration.A0D = zA1S;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return eventsInspirationConfiguration;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            EventsInspirationConfiguration eventsInspirationConfiguration = (EventsInspirationConfiguration) obj;
            c4mk.A0m();
            int i = eventsInspirationConfiguration.A00;
            c4mk.A16("event_cover_photo_height");
            c4mk.A0q(i);
            AbstractC39481nm.A0E(c4mk, "event_cover_photo_uri", eventsInspirationConfiguration.A02);
            int i2 = eventsInspirationConfiguration.A01;
            c4mk.A16("event_cover_photo_width");
            c4mk.A0q(i2);
            AbstractC39481nm.A0E(c4mk, "event_id", eventsInspirationConfiguration.A03);
            AbstractC39481nm.A0E(c4mk, "event_location", eventsInspirationConfiguration.A04);
            AbstractC39481nm.A0E(c4mk, TraceFieldType.AdhocEventName, eventsInspirationConfiguration.A05);
            AbstractC39481nm.A0E(c4mk, "event_profile_picture_uri", eventsInspirationConfiguration.A06);
            AbstractC39481nm.A0E(c4mk, "event_time_sentence", eventsInspirationConfiguration.A07);
            AbstractC39481nm.A0E(c4mk, "mechanism", eventsInspirationConfiguration.A08);
            AbstractC39481nm.A0E(c4mk, "media_source", eventsInspirationConfiguration.A09);
            AbstractC39481nm.A0E(c4mk, "ref_mechanism", eventsInspirationConfiguration.A0A);
            AbstractC39481nm.A0E(c4mk, "ref_surface", eventsInspirationConfiguration.A0B);
            AbstractC39481nm.A0E(c4mk, "surface", eventsInspirationConfiguration.A0C);
            AbstractC50866Og1.A1I(c4mk, "used_stories_source_picker", eventsInspirationConfiguration.A0D);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof EventsInspirationConfiguration) {
                EventsInspirationConfiguration eventsInspirationConfiguration = (EventsInspirationConfiguration) obj;
                if (this.A00 != eventsInspirationConfiguration.A00 || !C24750yX.areEqual(this.A02, eventsInspirationConfiguration.A02) || this.A01 != eventsInspirationConfiguration.A01 || !C24750yX.areEqual(this.A03, eventsInspirationConfiguration.A03) || !C24750yX.areEqual(this.A04, eventsInspirationConfiguration.A04) || !C24750yX.areEqual(this.A05, eventsInspirationConfiguration.A05) || !C24750yX.areEqual(this.A06, eventsInspirationConfiguration.A06) || !C24750yX.areEqual(this.A07, eventsInspirationConfiguration.A07) || !C24750yX.areEqual(this.A08, eventsInspirationConfiguration.A08) || !C24750yX.areEqual(this.A09, eventsInspirationConfiguration.A09) || !C24750yX.areEqual(this.A0A, eventsInspirationConfiguration.A0A) || !C24750yX.areEqual(this.A0B, eventsInspirationConfiguration.A0B) || !C24750yX.areEqual(this.A0C, eventsInspirationConfiguration.A0C) || this.A0D != eventsInspirationConfiguration.A0D) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C2N6.A04(this.A0C, C2N6.A04(this.A0B, C2N6.A04(this.A0A, C2N6.A04(this.A09, C2N6.A04(this.A08, C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, (C2N6.A04(this.A02, this.A00 + 31) * 31) + this.A01)))))))))), this.A0D);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00);
        C18P.A10(parcel, this.A02);
        parcel.writeInt(this.A01);
        C18P.A10(parcel, this.A03);
        C18P.A10(parcel, this.A04);
        C18P.A10(parcel, this.A05);
        C18P.A10(parcel, this.A06);
        C18P.A10(parcel, this.A07);
        C18P.A10(parcel, this.A08);
        C18P.A10(parcel, this.A09);
        C18P.A10(parcel, this.A0A);
        C18P.A10(parcel, this.A0B);
        C18P.A10(parcel, this.A0C);
        parcel.writeInt(this.A0D ? 1 : 0);
    }
}
