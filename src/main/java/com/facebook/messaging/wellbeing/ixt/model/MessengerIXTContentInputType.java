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
import p000X.ECG;
import p000X.ECH;
import p000X.EnumC39391nP;
import p000X.InterfaceC50566OZa;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes9.dex */
public final class MessengerIXTContentInputType implements InterfaceC50566OZa {
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0019 A[Catch: Exception -> 0x00b0, TryCatch #0 {Exception -> 0x00b0, blocks: (B:3:0x0006, B:5:0x000e, B:6:0x0016, B:7:0x0019, B:11:0x0025, B:13:0x002d, B:14:0x0032, B:16:0x003a, B:17:0x0044, B:19:0x004c, B:20:0x0056, B:22:0x005f, B:23:0x006a, B:25:0x0073, B:8:0x001c), top: B:31:0x0006 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = "";
            String strA042 = "";
            String strA0z = "";
            String strA043 = "";
            String strA044 = "";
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
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA043, "triggerEventType");
                                    break;
                                }
                            case -1261396917:
                                if (strA1q.equals("trigger_session_id")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA044, "triggerSessionId");
                                    break;
                                }
                                break;
                            case -799136893:
                                if (strA1q.equals("entry_point")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA042, "entryPoint");
                                    break;
                                }
                                break;
                            case 264552097:
                                if (strA1q.equals("content_id")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA04, "contentId");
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
                    AbstractC53796QbS.A01(abstractC78133k5, MessengerIXTContentInputType.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            MessengerIXTContentInputType messengerIXTContentInputType = new MessengerIXTContentInputType();
            messengerIXTContentInputType.A00 = "com.bloks.www.msg.ixt.triggers.content";
            C2N6.A07(strA04, "contentId");
            messengerIXTContentInputType.A01 = strA04;
            C2N6.A07(strA042, "entryPoint");
            messengerIXTContentInputType.A02 = strA042;
            C2N6.A07(strA0z, "location");
            messengerIXTContentInputType.A03 = strA0z;
            C2N6.A07(strA043, "triggerEventType");
            messengerIXTContentInputType.A04 = strA043;
            C2N6.A07(strA044, "triggerSessionId");
            messengerIXTContentInputType.A05 = strA044;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return messengerIXTContentInputType;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            MessengerIXTContentInputType messengerIXTContentInputType = (MessengerIXTContentInputType) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "content_id", messengerIXTContentInputType.A01);
            AbstractC39481nm.A0E(c4mk, "entry_point", messengerIXTContentInputType.A02);
            AbstractC39481nm.A0E(c4mk, "location", messengerIXTContentInputType.A03);
            AbstractC39481nm.A0E(c4mk, "trigger_event_type", messengerIXTContentInputType.A04);
            AbstractC39481nm.A0E(c4mk, "trigger_session_id", messengerIXTContentInputType.A05);
            c4mk.A0j();
        }
    }

    @Override // p000X.InterfaceC50566OZa
    public String AZO() {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC50566OZa
    public String AgJ() {
        return this.A01;
    }

    @Override // p000X.InterfaceC50566OZa
    public String BC7() {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC50566OZa
    public String BL9() {
        return this.A04;
    }

    @Override // p000X.InterfaceC50566OZa
    public String BLA() {
        return this.A05;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MessengerIXTContentInputType) {
                MessengerIXTContentInputType messengerIXTContentInputType = (MessengerIXTContentInputType) obj;
                if (!C24750yX.areEqual(this.A00, messengerIXTContentInputType.A00) || !C24750yX.areEqual(this.A01, messengerIXTContentInputType.A01) || !C24750yX.areEqual(this.A02, messengerIXTContentInputType.A02) || !C24750yX.areEqual(this.A03, messengerIXTContentInputType.A03) || !C24750yX.areEqual(this.A04, messengerIXTContentInputType.A04) || !C24750yX.areEqual(this.A05, messengerIXTContentInputType.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00)))) * 31));
    }
}
