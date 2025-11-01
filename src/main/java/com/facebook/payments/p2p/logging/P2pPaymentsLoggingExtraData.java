package com.facebook.payments.p2p.logging;

import com.facebook.proxygen.TraceFieldType;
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
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes9.dex */
public final class P2pPaymentsLoggingExtraData {
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;

    @Deprecated
    public String A06;
    public String A07;
    public String A08;
    public String A09;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:57:0x001d A[Catch: Exception -> 0x00d0, TryCatch #0 {Exception -> 0x00d0, blocks: (B:53:0x000a, B:55:0x0012, B:56:0x001a, B:57:0x001d, B:61:0x002a, B:63:0x0033, B:64:0x0038, B:66:0x0040, B:67:0x0045, B:69:0x004d, B:70:0x0052, B:72:0x005b, B:73:0x0060, B:75:0x0069, B:76:0x006e, B:78:0x0076, B:79:0x007b, B:81:0x0084, B:82:0x0089, B:84:0x0091, B:85:0x0096, B:87:0x009f, B:88:0x00a5, B:90:0x00ad, B:58:0x0020), top: B:96:0x000a }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            String strA042 = null;
            String strA043 = null;
            String strA044 = null;
            String strA045 = null;
            String strA046 = null;
            String strA047 = null;
            String strA048 = null;
            String strA049 = null;
            String strA0410 = null;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -2008797713:
                                if (!strA1q.equals("transfer_id")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA0410 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case -1921476529:
                                if (strA1q.equals("raw_amount")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -214193659:
                                if (strA1q.equals("sender_user_id")) {
                                    strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 5359410:
                                if (strA1q.equals("target_user_ids")) {
                                    strA046 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 17708777:
                                if (strA1q.equals("theme_key")) {
                                    strA048 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 37109963:
                                if (strA1q.equals(TraceFieldType.RequestID)) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 549259248:
                                if (strA1q.equals("theme_type")) {
                                    strA049 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 575402001:
                                if (strA1q.equals("currency")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1108949841:
                                if (strA1q.equals("theme_id")) {
                                    strA047 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1708924178:
                                if (strA1q.equals("memo_text")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, P2pPaymentsLoggingExtraData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            P2pPaymentsLoggingExtraData p2pPaymentsLoggingExtraData = new P2pPaymentsLoggingExtraData();
            p2pPaymentsLoggingExtraData.A00 = strA04;
            p2pPaymentsLoggingExtraData.A01 = strA042;
            p2pPaymentsLoggingExtraData.A02 = strA043;
            p2pPaymentsLoggingExtraData.A03 = strA044;
            p2pPaymentsLoggingExtraData.A04 = strA045;
            p2pPaymentsLoggingExtraData.A05 = strA046;
            p2pPaymentsLoggingExtraData.A06 = strA047;
            p2pPaymentsLoggingExtraData.A07 = strA048;
            p2pPaymentsLoggingExtraData.A08 = strA049;
            p2pPaymentsLoggingExtraData.A09 = strA0410;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return p2pPaymentsLoggingExtraData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            P2pPaymentsLoggingExtraData p2pPaymentsLoggingExtraData = (P2pPaymentsLoggingExtraData) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "currency", p2pPaymentsLoggingExtraData.A00);
            AbstractC39481nm.A0E(c4mk, "memo_text", p2pPaymentsLoggingExtraData.A01);
            AbstractC39481nm.A0E(c4mk, "raw_amount", p2pPaymentsLoggingExtraData.A02);
            AbstractC39481nm.A0E(c4mk, TraceFieldType.RequestID, p2pPaymentsLoggingExtraData.A03);
            AbstractC39481nm.A0E(c4mk, "sender_user_id", p2pPaymentsLoggingExtraData.A04);
            AbstractC39481nm.A0E(c4mk, "target_user_ids", p2pPaymentsLoggingExtraData.A05);
            AbstractC39481nm.A0E(c4mk, "theme_id", p2pPaymentsLoggingExtraData.A06);
            AbstractC39481nm.A0E(c4mk, "theme_key", p2pPaymentsLoggingExtraData.A07);
            AbstractC39481nm.A0E(c4mk, "theme_type", p2pPaymentsLoggingExtraData.A08);
            AbstractC39481nm.A0E(c4mk, "transfer_id", p2pPaymentsLoggingExtraData.A09);
            c4mk.A0j();
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof P2pPaymentsLoggingExtraData) {
                P2pPaymentsLoggingExtraData p2pPaymentsLoggingExtraData = (P2pPaymentsLoggingExtraData) obj;
                if (!C24750yX.areEqual(this.A00, p2pPaymentsLoggingExtraData.A00) || !C24750yX.areEqual(this.A01, p2pPaymentsLoggingExtraData.A01) || !C24750yX.areEqual(this.A02, p2pPaymentsLoggingExtraData.A02) || !C24750yX.areEqual(this.A03, p2pPaymentsLoggingExtraData.A03) || !C24750yX.areEqual(this.A04, p2pPaymentsLoggingExtraData.A04) || !C24750yX.areEqual(this.A05, p2pPaymentsLoggingExtraData.A05) || !C24750yX.areEqual(this.A06, p2pPaymentsLoggingExtraData.A06) || !C24750yX.areEqual(this.A07, p2pPaymentsLoggingExtraData.A07) || !C24750yX.areEqual(this.A08, p2pPaymentsLoggingExtraData.A08) || !C24750yX.areEqual(this.A09, p2pPaymentsLoggingExtraData.A09)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A09, C2N6.A04(this.A08, C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00))))))))));
    }
}
