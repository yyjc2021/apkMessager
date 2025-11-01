package com.facebook.messaging.business.plugins.suggestedreply.model;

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
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECE;
import p000X.ECG;
import p000X.EnumC39391nP;
import p000X.EnumC39794Iv1;
import p000X.HVy;
import p000X.JUY;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes8.dex */
public final class ReplyEntry implements Parcelable {
    public static final Parcelable.Creator CREATOR = HVy.A00(94);
    public int A00;
    public EnumC39794Iv1 A01;
    public Long A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0018 A[Catch: Exception -> 0x00e6, TryCatch #0 {Exception -> 0x00e6, blocks: (B:3:0x0005, B:5:0x000d, B:6:0x0015, B:7:0x0018, B:11:0x0025, B:13:0x002d, B:14:0x0038, B:16:0x0040, B:17:0x0047, B:19:0x004f, B:20:0x005b, B:22:0x0063, B:23:0x006a, B:25:0x0072, B:26:0x0079, B:28:0x0081, B:29:0x008c, B:31:0x0094, B:32:0x009b, B:34:0x00a3, B:35:0x00ab, B:37:0x00b3, B:38:0x00c0, B:40:0x00c8, B:41:0x00d0, B:43:0x00d8, B:8:0x001b), top: B:49:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            JUY juy = new JUY();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -2110689535:
                                if (!strA1q.equals("catalog_id")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    juy.A02 = (Long) AbstractC39481nm.A03(abstractC78133k5, c4mv, Long.class);
                                    break;
                                }
                            case -1724546052:
                                if (strA1q.equals("description")) {
                                    juy.A05 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1286611238:
                                if (strA1q.equals("message_body")) {
                                    String strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    juy.A06 = strA04;
                                    C2N6.A07(strA04, "messageBody");
                                    break;
                                }
                                break;
                            case -752665388:
                                if (strA1q.equals("preview_image_url")) {
                                    juy.A07 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -714533241:
                                if (strA1q.equals("source_location_text_id")) {
                                    juy.A00 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -549161105:
                                if (strA1q.equals("reply_type")) {
                                    juy.A01 = (EnumC39794Iv1) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC39794Iv1.class);
                                    break;
                                }
                                break;
                            case 106934601:
                                if (strA1q.equals("price")) {
                                    juy.A08 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 110371416:
                                if (strA1q.equals("title")) {
                                    juy.A0A = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 303453779:
                                if (strA1q.equals("source_location_text")) {
                                    String strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    juy.A09 = strA042;
                                    C2N6.A07(strA042, "sourceLocationText");
                                    break;
                                }
                                break;
                            case 532481107:
                                if (strA1q.equals("attachment_url")) {
                                    juy.A04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 598896994:
                                if (strA1q.equals("attachment_fb_id")) {
                                    juy.A03 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ReplyEntry.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new ReplyEntry(juy);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ReplyEntry replyEntry = (ReplyEntry) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "attachment_fb_id", replyEntry.A03);
            AbstractC39481nm.A0E(c4mk, "attachment_url", replyEntry.A04);
            AbstractC39481nm.A0D(c4mk, replyEntry.A02, "catalog_id");
            AbstractC39481nm.A0E(c4mk, "description", replyEntry.A05);
            AbstractC39481nm.A0E(c4mk, "message_body", replyEntry.A06);
            AbstractC39481nm.A0E(c4mk, "preview_image_url", replyEntry.A07);
            AbstractC39481nm.A0E(c4mk, "price", replyEntry.A08);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, replyEntry.A01, "reply_type");
            AbstractC39481nm.A0E(c4mk, "source_location_text", replyEntry.A09);
            int i = replyEntry.A00;
            c4mk.A16("source_location_text_id");
            c4mk.A0q(i);
            AbstractC39481nm.A0E(c4mk, "title", replyEntry.A0A);
            c4mk.A0j();
        }
    }

    public ReplyEntry(JUY juy) {
        this.A03 = juy.A03;
        this.A04 = juy.A04;
        this.A02 = juy.A02;
        this.A05 = juy.A05;
        String str = juy.A06;
        C2N6.A07(str, "messageBody");
        this.A06 = str;
        this.A07 = juy.A07;
        this.A08 = juy.A08;
        this.A01 = juy.A01;
        String str2 = juy.A09;
        C2N6.A07(str2, "sourceLocationText");
        this.A09 = str2;
        this.A00 = juy.A00;
        this.A0A = juy.A0A;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ReplyEntry) {
                ReplyEntry replyEntry = (ReplyEntry) obj;
                if (!C24750yX.areEqual(this.A03, replyEntry.A03) || !C24750yX.areEqual(this.A04, replyEntry.A04) || !C24750yX.areEqual(this.A02, replyEntry.A02) || !C24750yX.areEqual(this.A05, replyEntry.A05) || !C24750yX.areEqual(this.A06, replyEntry.A06) || !C24750yX.areEqual(this.A07, replyEntry.A07) || !C24750yX.areEqual(this.A08, replyEntry.A08) || this.A01 != replyEntry.A01 || !C24750yX.areEqual(this.A09, replyEntry.A09) || this.A00 != replyEntry.A00 || !C24750yX.areEqual(this.A0A, replyEntry.A0A)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A0A, (C2N6.A04(this.A09, (C2N6.A04(this.A08, C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A02, C2N6.A04(this.A04, C2N6.A03(this.A03))))))) * 31) + AbstractC165647oU.A08(this.A01)) * 31) + this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ReplyEntry{attachmentFbId=");
        sbA0k.append(this.A03);
        sbA0k.append(ECE.A00(223));
        sbA0k.append(this.A04);
        sbA0k.append(", catalogId=");
        sbA0k.append(this.A02);
        sbA0k.append(", description=");
        sbA0k.append(this.A05);
        sbA0k.append(", messageBody=");
        sbA0k.append(this.A06);
        sbA0k.append(", previewImageUrl=");
        sbA0k.append(this.A07);
        sbA0k.append(", price=");
        sbA0k.append(this.A08);
        sbA0k.append(", replyType=");
        sbA0k.append(this.A01);
        sbA0k.append(", sourceLocationText=");
        sbA0k.append(this.A09);
        sbA0k.append(", sourceLocationTextId=");
        sbA0k.append(this.A00);
        sbA0k.append(", title=");
        return AbstractC165647oU.A0b(this.A0A, sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A03);
        C18P.A10(parcel, this.A04);
        C18P.A0z(parcel, this.A02);
        C18P.A10(parcel, this.A05);
        parcel.writeString(this.A06);
        C18P.A10(parcel, this.A07);
        C18P.A10(parcel, this.A08);
        C18P.A0x(parcel, this.A01);
        parcel.writeString(this.A09);
        parcel.writeInt(this.A00);
        String str = this.A0A;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
