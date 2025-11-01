package com.facebook.messaging.wellbeing.ixt.model;

import com.facebook.profilo.provider.qpl.QplEventsProvider;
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
import p000X.ECK;
import p000X.EnumC39391nP;
import p000X.InterfaceC50566OZa;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes11.dex */
public final class MessengerIXTSupportResourcesInputType implements InterfaceC50566OZa {
    public final Long A00;
    public final Long A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final String A0B;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0024 A[Catch: Exception -> 0x00e1, TryCatch #0 {Exception -> 0x00e1, blocks: (B:3:0x000d, B:5:0x0017, B:6:0x0021, B:7:0x0024, B:11:0x0031, B:13:0x0039, B:14:0x0043, B:16:0x004b, B:17:0x0050, B:19:0x0058, B:20:0x005d, B:22:0x0065, B:23:0x006f, B:25:0x0077, B:26:0x007c, B:28:0x0084, B:29:0x0089, B:31:0x0091, B:32:0x0096, B:34:0x009e, B:35:0x00a3, B:37:0x00ab, B:38:0x00b1, B:40:0x00b9, B:41:0x00bf, B:43:0x00c7, B:44:0x00cd, B:46:0x00d5, B:8:0x0027), top: B:52:0x000d }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            Long lA19 = null;
            String strA04 = null;
            String strA042 = null;
            String strA043 = null;
            String strA044 = null;
            String strA045 = null;
            String strA046 = null;
            Long lA192 = null;
            String strA047 = null;
            String strA0z = "";
            String strA048 = "";
            String strA049 = "";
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
                                    strA048 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA048, "triggerEventType");
                                    break;
                                }
                            case -1567543704:
                                if (strA1q.equals("viewer_id")) {
                                    strA047 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1562235024:
                                if (strA1q.equals("thread_id")) {
                                    strA046 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1261396917:
                                if (strA1q.equals("trigger_session_id")) {
                                    strA049 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA049, "triggerSessionId");
                                    break;
                                }
                                break;
                            case -803548981:
                                if (strA1q.equals("page_id")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -799136893:
                                if (strA1q.equals("entry_point")) {
                                    lA19 = ECK.A19(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -561969509:
                                if (strA1q.equals("redirector_id")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 3552281:
                                if (strA1q.equals(QplEventsProvider.TAG_IDENTIFIER)) {
                                    strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1333068768:
                                if (strA1q.equals("other_user_id")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1661853540:
                                if (strA1q.equals("session_id")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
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
                                    lA192 = ECK.A19(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, MessengerIXTSupportResourcesInputType.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new MessengerIXTSupportResourcesInputType(lA19, lA192, strA0z, strA04, strA042, strA043, strA044, strA045, strA046, strA048, strA049, strA047);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            MessengerIXTSupportResourcesInputType messengerIXTSupportResourcesInputType = (MessengerIXTSupportResourcesInputType) obj;
            c4mk.A0m();
            AbstractC39481nm.A0D(c4mk, messengerIXTSupportResourcesInputType.A00, "entry_point");
            AbstractC39481nm.A0E(c4mk, "location", messengerIXTSupportResourcesInputType.A02);
            AbstractC39481nm.A0E(c4mk, "other_user_id", messengerIXTSupportResourcesInputType.A03);
            AbstractC39481nm.A0E(c4mk, "page_id", messengerIXTSupportResourcesInputType.A04);
            AbstractC39481nm.A0E(c4mk, "redirector_id", messengerIXTSupportResourcesInputType.A05);
            AbstractC39481nm.A0E(c4mk, "session_id", messengerIXTSupportResourcesInputType.A06);
            AbstractC39481nm.A0E(c4mk, QplEventsProvider.TAG_IDENTIFIER, messengerIXTSupportResourcesInputType.A07);
            AbstractC39481nm.A0E(c4mk, "thread_id", messengerIXTSupportResourcesInputType.A08);
            AbstractC39481nm.A0D(c4mk, messengerIXTSupportResourcesInputType.A01, "thread_type");
            AbstractC39481nm.A0E(c4mk, "trigger_event_type", messengerIXTSupportResourcesInputType.A09);
            AbstractC39481nm.A0E(c4mk, "trigger_session_id", messengerIXTSupportResourcesInputType.A0A);
            AbstractC39481nm.A0E(c4mk, "viewer_id", messengerIXTSupportResourcesInputType.A0B);
            c4mk.A0j();
        }
    }

    public MessengerIXTSupportResourcesInputType(Long l, Long l2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        this.A00 = l;
        C2N6.A07(str, "location");
        this.A02 = str;
        this.A03 = str2;
        this.A04 = str3;
        this.A05 = str4;
        this.A06 = str5;
        this.A07 = str6;
        this.A08 = str7;
        this.A01 = l2;
        C2N6.A07(str8, "triggerEventType");
        this.A09 = str8;
        C2N6.A07(str9, "triggerSessionId");
        this.A0A = str9;
        this.A0B = str10;
    }

    @Override // p000X.InterfaceC50566OZa
    public String AZO() {
        return "com.bloks.www.msg.ixt.triggers.support_resources";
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
        return this.A09;
    }

    @Override // p000X.InterfaceC50566OZa
    public String BLA() {
        return this.A0A;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MessengerIXTSupportResourcesInputType) {
                MessengerIXTSupportResourcesInputType messengerIXTSupportResourcesInputType = (MessengerIXTSupportResourcesInputType) obj;
                "com.bloks.www.msg.ixt.triggers.support_resources".equals("com.bloks.www.msg.ixt.triggers.support_resources");
                if (!C24750yX.areEqual(this.A00, messengerIXTSupportResourcesInputType.A00) || !C24750yX.areEqual(this.A02, messengerIXTSupportResourcesInputType.A02) || !C24750yX.areEqual(this.A03, messengerIXTSupportResourcesInputType.A03) || !C24750yX.areEqual(this.A04, messengerIXTSupportResourcesInputType.A04) || !C24750yX.areEqual(this.A05, messengerIXTSupportResourcesInputType.A05) || !C24750yX.areEqual(this.A06, messengerIXTSupportResourcesInputType.A06) || !C24750yX.areEqual(this.A07, messengerIXTSupportResourcesInputType.A07) || !C24750yX.areEqual(this.A08, messengerIXTSupportResourcesInputType.A08) || !C24750yX.areEqual(this.A01, messengerIXTSupportResourcesInputType.A01) || !C24750yX.areEqual(this.A09, messengerIXTSupportResourcesInputType.A09) || !C24750yX.areEqual(this.A0A, messengerIXTSupportResourcesInputType.A0A) || !C24750yX.areEqual(this.A0B, messengerIXTSupportResourcesInputType.A0B)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A0B, C2N6.A04(this.A0A, C2N6.A04(this.A09, C2N6.A04(this.A01, C2N6.A04(this.A08, C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A00, C2N6.A03("com.bloks.www.msg.ixt.triggers.support_resources") * 31))))) * 31)))))));
    }
}
