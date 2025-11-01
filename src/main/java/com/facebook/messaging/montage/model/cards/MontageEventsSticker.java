package com.facebook.messaging.montage.model.cards;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.proxygen.TraceFieldType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC50862Ofx;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.ECK;
import p000X.EDQ;
import p000X.EnumC39391nP;
import p000X.G5y;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes7.dex */
public final class MontageEventsSticker implements Parcelable {
    public static final Parcelable.Creator CREATOR = EDQ.A00(99);
    public MontageStickerOverlayBounds A00;
    public String A01;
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
    public boolean A0E;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0018 A[Catch: Exception -> 0x011c, TryCatch #0 {Exception -> 0x011c, blocks: (B:3:0x0005, B:5:0x000d, B:6:0x0015, B:7:0x0018, B:11:0x0025, B:13:0x002d, B:14:0x0034, B:16:0x003c, B:17:0x0043, B:19:0x004b, B:20:0x0052, B:22:0x005a, B:23:0x0061, B:25:0x0069, B:26:0x0070, B:28:0x0078, B:29:0x007f, B:31:0x0087, B:32:0x008e, B:34:0x0096, B:35:0x009e, B:37:0x00a6, B:38:0x00ae, B:40:0x00b6, B:41:0x00be, B:43:0x00c6, B:44:0x00ce, B:46:0x00d6, B:47:0x00de, B:49:0x00e6, B:50:0x00ee, B:52:0x00fa, B:53:0x0102, B:55:0x010a, B:8:0x001b), top: B:61:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            G5y g5y = new G5y();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -2136586340:
                                if (!strA1q.equals("event_place_contextual_name")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    g5y.A07 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case -1893791606:
                                if (strA1q.equals("can_viewer_change_guest_status")) {
                                    g5y.A0E = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1763614670:
                                if (strA1q.equals("day_time_sentence")) {
                                    g5y.A03 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1342372472:
                                if (strA1q.equals("event_place_name")) {
                                    g5y.A08 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1315146631:
                                if (strA1q.equals("event_info_bar_style")) {
                                    g5y.A05 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1217437898:
                                if (strA1q.equals("can_viewer_change_child_watch_status")) {
                                    g5y.A0D = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -938524714:
                                if (strA1q.equals("sticker_version")) {
                                    g5y.A0A = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 278118624:
                                if (strA1q.equals("event_id")) {
                                    g5y.A04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 506553748:
                                if (strA1q.equals("gradient_color")) {
                                    g5y.A09 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 984174864:
                                if (strA1q.equals(TraceFieldType.AdhocEventName)) {
                                    g5y.A06 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1143112006:
                                if (strA1q.equals("viewer_guest_status")) {
                                    g5y.A0B = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1211949328:
                                if (strA1q.equals("connection_style")) {
                                    g5y.A01 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1255634543:
                                if (strA1q.equals("viewer_watch_status")) {
                                    g5y.A0C = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1796349783:
                                if (strA1q.equals(AbstractC50862Ofx.A00(16))) {
                                    g5y.A02 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1900313591:
                                if (strA1q.equals("sticker_bounds")) {
                                    g5y.A00 = (MontageStickerOverlayBounds) AbstractC39481nm.A03(abstractC78133k5, c4mv, MontageStickerOverlayBounds.class);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, MontageEventsSticker.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new MontageEventsSticker(g5y);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            MontageEventsSticker montageEventsSticker = (MontageEventsSticker) obj;
            c4mk.A0m();
            boolean z = montageEventsSticker.A0D;
            c4mk.A16("can_viewer_change_child_watch_status");
            c4mk.A1D(z);
            boolean z2 = montageEventsSticker.A0E;
            c4mk.A16("can_viewer_change_guest_status");
            c4mk.A1D(z2);
            AbstractC39481nm.A0E(c4mk, "connection_style", montageEventsSticker.A01);
            AbstractC39481nm.A0E(c4mk, AbstractC50862Ofx.A00(16), montageEventsSticker.A02);
            AbstractC39481nm.A0E(c4mk, "day_time_sentence", montageEventsSticker.A03);
            AbstractC39481nm.A0E(c4mk, "event_id", montageEventsSticker.A04);
            AbstractC39481nm.A0E(c4mk, "event_info_bar_style", montageEventsSticker.A05);
            AbstractC39481nm.A0E(c4mk, TraceFieldType.AdhocEventName, montageEventsSticker.A06);
            AbstractC39481nm.A0E(c4mk, "event_place_contextual_name", montageEventsSticker.A07);
            AbstractC39481nm.A0E(c4mk, "event_place_name", montageEventsSticker.A08);
            AbstractC39481nm.A0E(c4mk, "gradient_color", montageEventsSticker.A09);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, montageEventsSticker.A00, "sticker_bounds");
            AbstractC39481nm.A0E(c4mk, "sticker_version", montageEventsSticker.A0A);
            AbstractC39481nm.A0E(c4mk, "viewer_guest_status", montageEventsSticker.A0B);
            AbstractC39481nm.A0E(c4mk, "viewer_watch_status", montageEventsSticker.A0C);
            c4mk.A0j();
        }
    }

    public MontageEventsSticker(G5y g5y) {
        this.A0D = g5y.A0D;
        this.A0E = g5y.A0E;
        this.A01 = g5y.A01;
        this.A02 = g5y.A02;
        this.A03 = g5y.A03;
        this.A04 = g5y.A04;
        this.A05 = g5y.A05;
        this.A06 = g5y.A06;
        this.A07 = g5y.A07;
        this.A08 = g5y.A08;
        this.A09 = g5y.A09;
        this.A00 = g5y.A00;
        this.A0A = g5y.A0A;
        this.A0B = g5y.A0B;
        this.A0C = g5y.A0C;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MontageEventsSticker) {
                MontageEventsSticker montageEventsSticker = (MontageEventsSticker) obj;
                if (this.A0D != montageEventsSticker.A0D || this.A0E != montageEventsSticker.A0E || !C24750yX.areEqual(this.A01, montageEventsSticker.A01) || !C24750yX.areEqual(this.A02, montageEventsSticker.A02) || !C24750yX.areEqual(this.A03, montageEventsSticker.A03) || !C24750yX.areEqual(this.A04, montageEventsSticker.A04) || !C24750yX.areEqual(this.A05, montageEventsSticker.A05) || !C24750yX.areEqual(this.A06, montageEventsSticker.A06) || !C24750yX.areEqual(this.A07, montageEventsSticker.A07) || !C24750yX.areEqual(this.A08, montageEventsSticker.A08) || !C24750yX.areEqual(this.A09, montageEventsSticker.A09) || !C24750yX.areEqual(this.A00, montageEventsSticker.A00) || !C24750yX.areEqual(this.A0A, montageEventsSticker.A0A) || !C24750yX.areEqual(this.A0B, montageEventsSticker.A0B) || !C24750yX.areEqual(this.A0C, montageEventsSticker.A0C)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A0C, C2N6.A04(this.A0B, C2N6.A04(this.A0A, C2N6.A04(this.A00, C2N6.A04(this.A09, C2N6.A04(this.A08, C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A02(C2N6.A05(this.A0D), this.A0E))))))))))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A0D ? 1 : 0);
        parcel.writeInt(this.A0E ? 1 : 0);
        C18P.A10(parcel, this.A01);
        C18P.A10(parcel, this.A02);
        C18P.A10(parcel, this.A03);
        C18P.A10(parcel, this.A04);
        C18P.A10(parcel, this.A05);
        C18P.A10(parcel, this.A06);
        C18P.A10(parcel, this.A07);
        C18P.A10(parcel, this.A08);
        C18P.A10(parcel, this.A09);
        ECK.A1M(parcel, this.A00, i);
        C18P.A10(parcel, this.A0A);
        C18P.A10(parcel, this.A0B);
        String str = this.A0C;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
