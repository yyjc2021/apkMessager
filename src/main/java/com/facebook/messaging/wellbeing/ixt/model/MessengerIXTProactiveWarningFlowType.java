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
/* loaded from: classes11.dex */
public final class MessengerIXTProactiveWarningFlowType implements InterfaceC50566OZa {
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0018 A[Catch: Exception -> 0x0090, TryCatch #0 {Exception -> 0x0090, blocks: (B:3:0x0005, B:5:0x000d, B:6:0x0015, B:7:0x0018, B:11:0x0024, B:13:0x002c, B:14:0x0031, B:16:0x0039, B:17:0x0043, B:19:0x004b, B:20:0x0055, B:22:0x005d, B:8:0x001b), top: B:28:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA0z = "";
            String strA04 = "";
            String strA042 = "";
            String strA043 = "";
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
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA042, "triggerEventType");
                                    break;
                                }
                            case -1261396917:
                                if (strA1q.equals("trigger_session_id")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA043, "triggerSessionId");
                                    break;
                                }
                                break;
                            case 386921744:
                                if (strA1q.equals("proactive_warning_request_context")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA04, "proactiveWarningRequestContext");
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
                    AbstractC53796QbS.A01(abstractC78133k5, MessengerIXTProactiveWarningFlowType.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            MessengerIXTProactiveWarningFlowType messengerIXTProactiveWarningFlowType = new MessengerIXTProactiveWarningFlowType();
            messengerIXTProactiveWarningFlowType.A00 = "com.bloks.www.msg.ixt.triggers.proactive_warning_flow";
            C2N6.A07(strA0z, "location");
            messengerIXTProactiveWarningFlowType.A01 = strA0z;
            C2N6.A07(strA04, "proactiveWarningRequestContext");
            messengerIXTProactiveWarningFlowType.A02 = strA04;
            C2N6.A07(strA042, "triggerEventType");
            messengerIXTProactiveWarningFlowType.A03 = strA042;
            C2N6.A07(strA043, "triggerSessionId");
            messengerIXTProactiveWarningFlowType.A04 = strA043;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return messengerIXTProactiveWarningFlowType;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            MessengerIXTProactiveWarningFlowType messengerIXTProactiveWarningFlowType = (MessengerIXTProactiveWarningFlowType) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "location", messengerIXTProactiveWarningFlowType.A01);
            AbstractC39481nm.A0E(c4mk, "proactive_warning_request_context", messengerIXTProactiveWarningFlowType.A02);
            AbstractC39481nm.A0E(c4mk, "trigger_event_type", messengerIXTProactiveWarningFlowType.A03);
            AbstractC39481nm.A0E(c4mk, "trigger_session_id", messengerIXTProactiveWarningFlowType.A04);
            c4mk.A0j();
        }
    }

    @Override // p000X.InterfaceC50566OZa
    public String AZO() {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC50566OZa
    public String AgJ() {
        return null;
    }

    @Override // p000X.InterfaceC50566OZa
    public String BC7() {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC50566OZa
    public String BL9() {
        return this.A03;
    }

    @Override // p000X.InterfaceC50566OZa
    public String BLA() {
        return this.A04;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MessengerIXTProactiveWarningFlowType) {
                MessengerIXTProactiveWarningFlowType messengerIXTProactiveWarningFlowType = (MessengerIXTProactiveWarningFlowType) obj;
                if (!C24750yX.areEqual(this.A00, messengerIXTProactiveWarningFlowType.A00) || !C24750yX.areEqual(this.A01, messengerIXTProactiveWarningFlowType.A01) || !C24750yX.areEqual(this.A02, messengerIXTProactiveWarningFlowType.A02) || !C24750yX.areEqual(this.A03, messengerIXTProactiveWarningFlowType.A03) || !C24750yX.areEqual(this.A04, messengerIXTProactiveWarningFlowType.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00) * 31)) * 31));
    }
}
