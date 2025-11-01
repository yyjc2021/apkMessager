package com.facebook.messaging.wellbeing.ixt.model;

import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AnonymousClass002;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.EnumC39391nP;
import p000X.InterfaceC50566OZa;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes9.dex */
public final class MessengerIXTEnrolmentInputType implements InterfaceC50566OZa {
    public final String A00;
    public final String A01;
    public final String A02;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:24:0x0066 A[Catch: Exception -> 0x0070, TRY_LEAVE, TryCatch #0 {Exception -> 0x0070, blocks: (B:3:0x0004, B:5:0x000c, B:18:0x004c, B:20:0x0054, B:24:0x0066, B:12:0x0024, B:14:0x002d, B:15:0x0038, B:17:0x0041, B:21:0x005d), top: B:30:0x0004 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = "";
            String strA042 = "";
            String strA043 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        int iA03 = ECG.A03(abstractC78133k5, strA1q);
                        if (iA03 != -1938873690) {
                            if (iA03 != -1261396917) {
                                if (iA03 == 976814134 && strA1q.equals("enrollment_id")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA04, "enrollmentId");
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA1q.equals("trigger_session_id")) {
                                strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                C2N6.A07(strA043, "triggerSessionId");
                            }
                        } else if (strA1q.equals("trigger_event_type")) {
                            strA042 = AbstractC39481nm.A04(abstractC78133k5);
                            C2N6.A07(strA042, "triggerEventType");
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, MessengerIXTEnrolmentInputType.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new MessengerIXTEnrolmentInputType(strA04, strA042, strA043);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            MessengerIXTEnrolmentInputType messengerIXTEnrolmentInputType = (MessengerIXTEnrolmentInputType) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "enrollment_id", messengerIXTEnrolmentInputType.A00);
            AbstractC39481nm.A0E(c4mk, "trigger_event_type", messengerIXTEnrolmentInputType.A01);
            AbstractC39481nm.A0E(c4mk, "trigger_session_id", messengerIXTEnrolmentInputType.A02);
            c4mk.A0j();
        }
    }

    @NeverInline
    public MessengerIXTEnrolmentInputType(String str, String str2, String str3) {
        C2N6.A07(str, "enrollmentId");
        this.A00 = str;
        C2N6.A07(str2, "triggerEventType");
        this.A01 = str2;
        C2N6.A07(str3, "triggerSessionId");
        this.A02 = str3;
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
        return this.A01;
    }

    @Override // p000X.InterfaceC50566OZa
    public String BLA() {
        return this.A02;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MessengerIXTEnrolmentInputType) {
                MessengerIXTEnrolmentInputType messengerIXTEnrolmentInputType = (MessengerIXTEnrolmentInputType) obj;
                "com.bloks.www.msg.ixt.triggers.enrolment".equals("com.bloks.www.msg.ixt.triggers.enrolment");
                if (C24750yX.areEqual(this.A00, messengerIXTEnrolmentInputType.A00)) {
                    "".equals("");
                    if (!C24750yX.areEqual(this.A01, messengerIXTEnrolmentInputType.A01) || !C24750yX.areEqual(this.A02, messengerIXTEnrolmentInputType.A02)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A04(this.A01, AnonymousClass002.A03("", C2N6.A04(this.A00, C2N6.A03("com.bloks.www.msg.ixt.triggers.enrolment") * 31) * 31)));
    }
}
