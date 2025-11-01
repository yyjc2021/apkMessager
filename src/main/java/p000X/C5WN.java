package p000X;

import com.facebook.xapp.messaging.threadview.model.highlightstab.HighlightsTabBirthdayReplyMetadata;
import com.facebook.xapp.messaging.threadview.model.highlightstab.HighlightsTabMetadata;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.5WN, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5WN implements InterfaceC163897lF {
    public final C5WO A00 = C5WO.A00;

    /* JADX WARN: Can't wrap try/catch for region: R(30:6|(4:(1:8)(2:10|(1:12)(28:14|16|(3:18|83|19)|20|70|(1:24)(1:23)|25|26|(2:81|28)|29|30|(2:79|34)(1:33)|35|36|68|37|38|77|(1:40)(1:41)|76|(2:43|44)(0)|46|66|53|54|74|55|56))|74|55|56)|9|72|13|15|16|(0)|20|70|(0)(0)|25|26|(0)|29|30|(0)(0)|35|36|68|37|38|77|(0)(0)|76|(0)(0)|46|66|53|54) */
    /* JADX WARN: Can't wrap try/catch for region: R(33:6|(1:8)(2:10|(1:12)(28:14|16|(3:18|83|19)|20|70|(1:24)(1:23)|25|26|(2:81|28)|29|30|(2:79|34)(1:33)|35|36|68|37|38|77|(1:40)(1:41)|76|(2:43|44)(0)|46|66|53|54|74|55|56))|9|72|13|15|16|(0)|20|70|(0)(0)|25|26|(0)|29|30|(0)(0)|35|36|68|37|38|77|(0)(0)|76|(0)(0)|46|66|53|54|74|55|56) */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005a A[Catch: JSONException -> 0x0064, TRY_ENTER, TryCatch #2 {JSONException -> 0x0064, blocks: (B:23:0x005a, B:25:0x0061, B:24:0x005f), top: B:70:0x0057 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005f A[Catch: JSONException -> 0x0064, TryCatch #2 {JSONException -> 0x0064, blocks: (B:23:0x005a, B:25:0x0061, B:24:0x005f), top: B:70:0x0057 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0092 A[Catch: JSONException -> 0x0099, TRY_ENTER, TryCatch #5 {JSONException -> 0x0099, blocks: (B:40:0x0092, B:41:0x0096), top: B:77:0x0090 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0096 A[Catch: JSONException -> 0x0099, TRY_LEAVE, TryCatch #5 {JSONException -> 0x0099, blocks: (B:40:0x0092, B:41:0x0096), top: B:77:0x0090 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0078 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0069 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // p000X.InterfaceC163897lF
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A6l(EES ees, InterfaceC118405he interfaceC118405he) {
        HighlightsTabMetadata highlightsTabMetadata;
        boolean z;
        EEM eem;
        String str;
        AnonymousClass636 anonymousClass636;
        boolean z2;
        MJB mjb;
        Object obj;
        JSONObject jSONObjectA15 = null;
        JSONObject jSONObject = null;
        boolean zA0V = C24750yX.A0V(ees, interfaceC118405he);
        boolean z3 = false;
        if (!(interfaceC118405he instanceof HighlightsTabMetadata) || (highlightsTabMetadata = (HighlightsTabMetadata) interfaceC118405he) == null) {
            return;
        }
        InterfaceC161617hP interfaceC161617hP = highlightsTabMetadata.A02;
        try {
            if (interfaceC161617hP instanceof HighlightsTabBirthdayReplyMetadata) {
                eem = new EEM() { // from class: X.7Gw
                    {
                        AnonymousClass001.A15();
                    }
                };
                str = "XMSGHighlightsTabBirthdayReplyMetadata";
            } else {
                if (!(interfaceC161617hP instanceof C154427Jf)) {
                    z = false;
                    anonymousClass636 = highlightsTabMetadata.A01;
                    if (anonymousClass636 == AnonymousClass636.A05) {
                        jSONObjectA15 = AnonymousClass001.A15();
                        z3 = true;
                        try {
                            jSONObjectA15.put("moment_card_type", AbstractC156457Vf.A00(anonymousClass636.A00()));
                        } catch (JSONException unused) {
                        }
                    }
                    JSONObject jSONObjectA152 = AnonymousClass001.A15();
                    EnumC140076h0 enumC140076h0 = highlightsTabMetadata.A00;
                    jSONObjectA152.put("reply_source_type", enumC140076h0 != null ? JSONObject.NULL : enumC140076h0.toString());
                    Object obj2 = jSONObject;
                    if (!z) {
                        try {
                            obj2 = JSONObject.NULL;
                        } catch (JSONException unused2) {
                        }
                    }
                    jSONObjectA152.put("reply_metadata", obj2);
                    if (z3) {
                        try {
                            obj = JSONObject.NULL;
                        } catch (JSONException unused3) {
                        }
                    } else {
                        C24750yX.A0G(jSONObjectA15, zA0V ? 1 : 0);
                        obj = jSONObjectA15;
                    }
                    jSONObjectA152.put("moment_card_metadata", obj);
                    AbstractC93734aB.A1O(ees, jSONObjectA152, "highlights_tab_metadata");
                    JSONObject jSONObjectA153 = AnonymousClass001.A15();
                    z2 = highlightsTabMetadata.A03;
                    if (Boolean.valueOf(z2) != null) {
                        AbstractC93734aB.A1Z("is_custom_card", jSONObjectA153);
                    } else {
                        jSONObjectA153.put("is_custom_card", z2);
                    }
                    if (anonymousClass636 == null) {
                        switch (anonymousClass636.ordinal()) {
                            case 1:
                                mjb = MJB.MOTHERS_DAY;
                                break;
                            case 2:
                                mjb = MJB.FATHERS_DAY;
                                break;
                            case 3:
                                mjb = MJB.GRADUATION;
                                break;
                            case 4:
                                mjb = MJB.NATIONAL_SELFIE;
                                break;
                            case 5:
                            default:
                                mjb = MJB.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                                break;
                            case 6:
                                mjb = MJB.JULY_FOURTH;
                                break;
                            case 7:
                                mjb = MJB.FRIENDSHIP_DAY;
                                break;
                        }
                    }
                    jSONObjectA153.put("moment", mjb.toString());
                    AbstractC93734aB.A1O(ees, jSONObjectA153, "highlights_tab_custom_card_metadata");
                    return;
                }
                eem = new EEM() { // from class: X.7Gv
                    {
                        AnonymousClass001.A15();
                    }
                };
                str = "XMSGHighlightsTabAttributionReplyMetadata";
            }
            AbstractC93734aB.A1O(ees, jSONObjectA153, "highlights_tab_custom_card_metadata");
            return;
        } catch (JSONException unused4) {
            return;
        }
        JSONObject jSONObject2 = eem.A00;
        jSONObject2.put("__typename", str);
        z = true;
        jSONObject = jSONObject2;
        anonymousClass636 = highlightsTabMetadata.A01;
        if (anonymousClass636 == AnonymousClass636.A05) {
        }
        JSONObject jSONObjectA1522 = AnonymousClass001.A15();
        EnumC140076h0 enumC140076h02 = highlightsTabMetadata.A00;
        jSONObjectA1522.put("reply_source_type", enumC140076h02 != null ? JSONObject.NULL : enumC140076h02.toString());
        Object obj22 = jSONObject;
        if (!z) {
        }
        jSONObjectA1522.put("reply_metadata", obj22);
        if (z3) {
        }
        jSONObjectA1522.put("moment_card_metadata", obj);
        AbstractC93734aB.A1O(ees, jSONObjectA1522, "highlights_tab_metadata");
        JSONObject jSONObjectA1532 = AnonymousClass001.A15();
        z2 = highlightsTabMetadata.A03;
        if (Boolean.valueOf(z2) != null) {
        }
        if (anonymousClass636 == null) {
        }
        jSONObjectA1532.put("moment", mjb.toString());
    }

    @Override // p000X.InterfaceC163897lF
    public /* bridge */ /* synthetic */ InterfaceC21907AcR Auz() {
        return this.A00;
    }
}
