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

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes9.dex */
public final class MessengerIXTDialogueInputType implements InterfaceC50566OZa {
    public final int A00;
    public final long A01;
    public final long A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001e A[Catch: Exception -> 0x00b0, TryCatch #0 {Exception -> 0x00b0, blocks: (B:3:0x000b, B:5:0x0013, B:6:0x001b, B:7:0x001e, B:11:0x002b, B:13:0x0034, B:14:0x003f, B:16:0x0048, B:17:0x0053, B:19:0x005c, B:20:0x0067, B:22:0x006f, B:23:0x0074, B:25:0x007c, B:26:0x0081, B:28:0x0089, B:29:0x008e, B:31:0x0096, B:32:0x009b, B:34:0x00a4, B:8:0x0021), top: B:40:0x000b }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            long jA16 = 0;
            int iA1y = 0;
            long jA162 = 0;
            String strA0z = "";
            String strA0z2 = "";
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
                            case -1562235024:
                                if (strA1q.equals("thread_id")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA04, "threadId");
                                    break;
                                }
                                break;
                            case -1261396917:
                                if (strA1q.equals("trigger_session_id")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA043, "triggerSessionId");
                                    break;
                                }
                                break;
                            case 3506294:
                                if (strA1q.equals("role")) {
                                    strA0z2 = ECH.A0z(abstractC78133k5, "role");
                                    break;
                                }
                                break;
                            case 1359186213:
                                if (strA1q.equals("responsible_user_type")) {
                                    iA1y = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 1896383942:
                                if (strA1q.equals("responsible_user_id")) {
                                    jA16 = abstractC78133k5.A16();
                                    break;
                                }
                                break;
                            case 1901043637:
                                if (strA1q.equals("location")) {
                                    strA0z = ECH.A0z(abstractC78133k5, "location");
                                    break;
                                }
                                break;
                            case 1931046991:
                                if (strA1q.equals("thread_type")) {
                                    jA162 = abstractC78133k5.A16();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, MessengerIXTDialogueInputType.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new MessengerIXTDialogueInputType(strA0z, strA0z2, strA04, strA042, strA043, iA1y, jA16, jA162);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            MessengerIXTDialogueInputType messengerIXTDialogueInputType = (MessengerIXTDialogueInputType) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "location", messengerIXTDialogueInputType.A03);
            long j = messengerIXTDialogueInputType.A01;
            c4mk.A16("responsible_user_id");
            c4mk.A0u(j);
            int i = messengerIXTDialogueInputType.A00;
            c4mk.A16("responsible_user_type");
            c4mk.A0q(i);
            AbstractC39481nm.A0E(c4mk, "role", messengerIXTDialogueInputType.A04);
            AbstractC39481nm.A0E(c4mk, "thread_id", messengerIXTDialogueInputType.A05);
            long j2 = messengerIXTDialogueInputType.A02;
            c4mk.A16("thread_type");
            c4mk.A0u(j2);
            AbstractC39481nm.A0E(c4mk, "trigger_event_type", messengerIXTDialogueInputType.A06);
            AbstractC39481nm.A0E(c4mk, "trigger_session_id", messengerIXTDialogueInputType.A07);
            c4mk.A0j();
        }
    }

    public MessengerIXTDialogueInputType(String str, String str2, String str3, String str4, String str5, int i, long j, long j2) {
        C2N6.A07(str, "location");
        this.A03 = str;
        this.A01 = j;
        this.A00 = i;
        C2N6.A07(str2, "role");
        this.A04 = str2;
        C2N6.A07(str3, "threadId");
        this.A05 = str3;
        this.A02 = j2;
        C2N6.A07(str4, "triggerEventType");
        this.A06 = str4;
        C2N6.A07(str5, "triggerSessionId");
        this.A07 = str5;
    }

    @Override // p000X.InterfaceC50566OZa
    public String AZO() {
        return "com.bloks.www.msg.ixt.triggers.dialogue";
    }

    @Override // p000X.InterfaceC50566OZa
    public String AgJ() {
        return null;
    }

    @Override // p000X.InterfaceC50566OZa
    public String BC7() {
        return null;
    }

    @Override // p000X.InterfaceC50566OZa
    public String BL9() {
        return this.A06;
    }

    @Override // p000X.InterfaceC50566OZa
    public String BLA() {
        return this.A07;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MessengerIXTDialogueInputType) {
                MessengerIXTDialogueInputType messengerIXTDialogueInputType = (MessengerIXTDialogueInputType) obj;
                "com.bloks.www.msg.ixt.triggers.dialogue".equals("com.bloks.www.msg.ixt.triggers.dialogue");
                if (!C24750yX.areEqual(this.A03, messengerIXTDialogueInputType.A03) || this.A01 != messengerIXTDialogueInputType.A01 || this.A00 != messengerIXTDialogueInputType.A00 || !C24750yX.areEqual(this.A04, messengerIXTDialogueInputType.A04) || !C24750yX.areEqual(this.A05, messengerIXTDialogueInputType.A05) || this.A02 != messengerIXTDialogueInputType.A02 || !C24750yX.areEqual(this.A06, messengerIXTDialogueInputType.A06) || !C24750yX.areEqual(this.A07, messengerIXTDialogueInputType.A07)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A01(C2N6.A04(this.A05, C2N6.A04(this.A04, (C2N6.A01(C2N6.A04(this.A03, C2N6.A03("com.bloks.www.msg.ixt.triggers.dialogue") * 31), this.A01) * 31) + this.A00) * 31), this.A02)));
    }
}
