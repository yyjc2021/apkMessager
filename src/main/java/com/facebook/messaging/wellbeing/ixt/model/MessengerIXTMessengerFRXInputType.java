package com.facebook.messaging.wellbeing.ixt.model;

import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECE;
import p000X.ECG;
import p000X.ECH;
import p000X.EnumC39391nP;
import p000X.InterfaceC50566OZa;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes9.dex */
public final class MessengerIXTMessengerFRXInputType implements InterfaceC50566OZa {
    public final long A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001d A[Catch: Exception -> 0x00a1, TryCatch #0 {Exception -> 0x00a1, blocks: (B:3:0x000a, B:5:0x0012, B:6:0x001a, B:7:0x001d, B:11:0x0029, B:13:0x0032, B:14:0x003d, B:16:0x0046, B:17:0x0051, B:19:0x0059, B:20:0x0063, B:22:0x006f, B:23:0x0074, B:25:0x007c, B:26:0x0081, B:28:0x0089, B:29:0x008e, B:31:0x0096, B:8:0x0020), top: B:37:0x000a }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            String strA042 = null;
            long jA16 = 0;
            String strA043 = "";
            String strA0z = "";
            String strA044 = "";
            String strA045 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1938873690:
                                if (!strA1q.equals("trigger_event_type")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA044, "triggerEventType");
                                    break;
                                }
                            case -1261396917:
                                if (strA1q.equals("trigger_session_id")) {
                                    strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA045, "triggerSessionId");
                                    break;
                                }
                                break;
                            case -799136893:
                                if (strA1q.equals("entry_point")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA043, "entryPoint");
                                    break;
                                }
                                break;
                            case -226345212:
                                if (strA1q.equals(ECE.A00(33))) {
                                    jA16 = abstractC78133k5.A16();
                                    break;
                                }
                                break;
                            case 264552097:
                                if (strA1q.equals("content_id")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 983812302:
                                if (strA1q.equals("reported_message_data")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1901043637:
                                if (strA1q.equals("location")) {
                                    strA0z = ECH.A0z(abstractC78133k5, "location");
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, MessengerIXTMessengerFRXInputType.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new MessengerIXTMessengerFRXInputType(jA16, strA04, strA043, strA0z, strA042, null, strA044, strA045);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            MessengerIXTMessengerFRXInputType messengerIXTMessengerFRXInputType = (MessengerIXTMessengerFRXInputType) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "content_id", messengerIXTMessengerFRXInputType.A01);
            AbstractC39481nm.A0E(c4mk, "entry_point", messengerIXTMessengerFRXInputType.A02);
            AbstractC39481nm.A0E(c4mk, "location", messengerIXTMessengerFRXInputType.A03);
            AbstractC39481nm.A0E(c4mk, "reported_message_data", messengerIXTMessengerFRXInputType.A04);
            String strA00 = ECE.A00(33);
            long j = messengerIXTMessengerFRXInputType.A00;
            c4mk.A16(strA00);
            c4mk.A0u(j);
            AbstractC39481nm.A0E(c4mk, "trigger_event_type", messengerIXTMessengerFRXInputType.A05);
            AbstractC39481nm.A0E(c4mk, "trigger_session_id", messengerIXTMessengerFRXInputType.A06);
            c4mk.A0j();
        }
    }

    public MessengerIXTMessengerFRXInputType(long j, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.A01 = str;
        C2N6.A07(str2, "entryPoint");
        this.A02 = str2;
        C2N6.A07(str3, "location");
        this.A03 = str3;
        this.A04 = str4;
        this.A00 = j;
        this.A07 = str5;
        C2N6.A07(str6, "triggerEventType");
        this.A05 = str6;
        C2N6.A07(str7, "triggerSessionId");
        this.A06 = str7;
    }

    @Override // p000X.InterfaceC50566OZa
    public String AZO() {
        return "com.bloks.www.msg.ixt.triggers.messenger_frx";
    }

    @Override // p000X.InterfaceC50566OZa
    public String AgJ() {
        return this.A01;
    }

    @Override // p000X.InterfaceC50566OZa
    public String BC7() {
        return this.A07;
    }

    @Override // p000X.InterfaceC50566OZa
    public String BL9() {
        return this.A05;
    }

    @Override // p000X.InterfaceC50566OZa
    public String BLA() {
        return this.A06;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MessengerIXTMessengerFRXInputType) {
                MessengerIXTMessengerFRXInputType messengerIXTMessengerFRXInputType = (MessengerIXTMessengerFRXInputType) obj;
                "com.bloks.www.msg.ixt.triggers.messenger_frx".equals("com.bloks.www.msg.ixt.triggers.messenger_frx");
                if (!C24750yX.areEqual(this.A01, messengerIXTMessengerFRXInputType.A01) || !C24750yX.areEqual(this.A02, messengerIXTMessengerFRXInputType.A02) || !C24750yX.areEqual(this.A03, messengerIXTMessengerFRXInputType.A03) || !C24750yX.areEqual(this.A04, messengerIXTMessengerFRXInputType.A04) || this.A00 != messengerIXTMessengerFRXInputType.A00 || !C24750yX.areEqual(this.A07, messengerIXTMessengerFRXInputType.A07) || !C24750yX.areEqual(this.A05, messengerIXTMessengerFRXInputType.A05) || !C24750yX.areEqual(this.A06, messengerIXTMessengerFRXInputType.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A07, C2N6.A01(C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03("com.bloks.www.msg.ixt.triggers.messenger_frx"))))), this.A00))));
    }
}
