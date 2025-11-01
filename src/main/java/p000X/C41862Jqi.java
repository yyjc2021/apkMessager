package p000X;

import com.facebook.proxygen.TraceFieldType;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* renamed from: X.Jqi, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41862Jqi {
    public EnumC40063Izd A00;
    public final InterfaceC12540aG A01;
    public final AnonymousClass473 A02;
    public final C40933JYn A03;
    public final C41803Jns A04;
    public final C40971Ja0 A05;
    public final Set A06;
    public final Set A07;

    public /* synthetic */ C41862Jqi(AnonymousClass473 anonymousClass473, C40971Ja0 c40971Ja0) {
        MetaAILoggingParams metaAILoggingParams = c40971Ja0.A01;
        C41803Jns c41803JnsA00 = JHN.A00(anonymousClass473, metaAILoggingParams);
        C40933JYn c40933JYnA00 = JHM.A00(anonymousClass473, metaAILoggingParams);
        InterfaceC12540aG interfaceC12540aG = JJP.A00;
        C24750yX.A0C(interfaceC12540aG);
        AbstractC22360AkL.A1O(c41803JnsA00, c40933JYnA00);
        this.A02 = anonymousClass473;
        this.A05 = c40971Ja0;
        this.A04 = c41803JnsA00;
        this.A03 = c40933JYnA00;
        this.A01 = interfaceC12540aG;
        this.A07 = AbstractC165607oQ.A1B();
        this.A06 = AbstractC165607oQ.A1B();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(EnumC40063Izd enumC40063Izd, EnumC40065Izf enumC40065Izf, C41862Jqi c41862Jqi, Long l, String str, String str2, String str3, String str4) {
        String str5;
        String str6;
        String strA00;
        String str7 = str2;
        C40971Ja0 c40971Ja0 = c41862Jqi.A05;
        MetaAILoggingParams metaAILoggingParams = c40971Ja0.A01;
        C03R c03rA17 = C18N.A17("app_session_id", metaAILoggingParams.A02);
        boolean z = false;
        String str8 = c40971Ja0.A0A;
        Map mapA0D = C05A.A0D(c03rA17, C18N.A17("surface_session_id", str8), C18N.A17("camera_entry_point", metaAILoggingParams.A06), C18N.A17("camera_destination", metaAILoggingParams.A05), C18N.A17("entrypoint", metaAILoggingParams.A07));
        C62112rg c62112rgA0A = C18O.A0A(c41862Jqi.A01, "meta_ai_write_with_ai_events");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f(TraceFieldType.AdhocEventName, str);
            c62112rgA0A.A7f("intent_session_id", "");
            c62112rgA0A.A7f("bottom_sheet_session_id", metaAILoggingParams.A04);
            Integer num = c40971Ja0.A05;
            c62112rgA0A.A5q(AbstractC41151Jd0.A00(num), "surface");
            c62112rgA0A.A5q(enumC40065Izf, "trigger_action");
            if (C0RG.A0Y != num) {
                str5 = str7;
                if (str2 == null) {
                    str5 = "";
                }
            }
            c62112rgA0A.A7f("write_suggestion_content", str5);
            c62112rgA0A.A7f("write_suggestion_id", "");
            c62112rgA0A.A5q(enumC40063Izd, "prompt_source");
            C40946JZb c40946JZb = c40971Ja0.A02;
            String str9 = c40946JZb.A02;
            c62112rgA0A.A7f("initial_content", str9);
            c62112rgA0A.A7f("prompt_text", str3);
            c62112rgA0A.A7f("prompt_request_id", str4);
            c62112rgA0A.A6X("suggested_prompt_index", l);
            InterfaceC44198Ksg interfaceC44198Ksg = c40946JZb.A01;
            LinkedHashMap linkedHashMapA10 = C18N.A10();
            if (interfaceC44198Ksg instanceof C42879KPb) {
                C42879KPb c42879KPb = (C42879KPb) interfaceC44198Ksg;
                String str10 = c42879KPb.A01;
                if (str10 != null) {
                    linkedHashMapA10.put("prompt_id", str10);
                }
                str6 = c42879KPb.A00;
                strA00 = AbstractC165597oP.A00(22);
            } else {
                String strA002 = AbstractC93724aA.A00(395);
                if (!(interfaceC44198Ksg instanceof C42881KPd)) {
                    if (interfaceC44198Ksg instanceof C21484AOm) {
                        linkedHashMapA10.put("text", ((C21484AOm) interfaceC44198Ksg).A00);
                    }
                    if (linkedHashMapA10.isEmpty()) {
                        linkedHashMapA10 = null;
                    }
                    c62112rgA0A.A6Z("write_context", linkedHashMapA10);
                    if (str9 == null) {
                        str9 = "";
                    }
                    if (AbstractC22352AkD.A0y("@\\[\\d+:(.+?)]").A07(str9)) {
                        z = true;
                    } else {
                        if (str2 == null) {
                            str7 = "";
                        }
                        if (AbstractC22352AkD.A0y("@\\[\\d+:(.+?)]").A07(str7)) {
                        }
                    }
                    c62112rgA0A.A5N("has_mentions", Boolean.valueOf(z));
                    c62112rgA0A.A6Z("app_context_data", mapA0D);
                    c62112rgA0A.A7f("surface_session_id", str8);
                    c62112rgA0A.A7f("surface_string_override", null);
                    c62112rgA0A.A7f("entrypoint", null);
                    c62112rgA0A.A5q(EnumC40045IzL.LLM, "suggestion_source");
                    c62112rgA0A.Beo();
                }
                C42881KPd c42881KPd = (C42881KPd) interfaceC44198Ksg;
                linkedHashMapA10.put(strA002, c42881KPd.A02);
                str6 = c42881KPd.A00;
                strA00 = AbstractC93724aA.A00(35);
            }
            linkedHashMapA10.put(strA00, str6);
            if (linkedHashMapA10.isEmpty()) {
            }
            c62112rgA0A.A6Z("write_context", linkedHashMapA10);
            if (str9 == null) {
            }
            if (AbstractC22352AkD.A0y("@\\[\\d+:(.+?)]").A07(str9)) {
            }
            c62112rgA0A.A5N("has_mentions", Boolean.valueOf(z));
            c62112rgA0A.A6Z("app_context_data", mapA0D);
            c62112rgA0A.A7f("surface_session_id", str8);
            c62112rgA0A.A7f("surface_string_override", null);
            c62112rgA0A.A7f("entrypoint", null);
            c62112rgA0A.A5q(EnumC40045IzL.LLM, "suggestion_source");
            c62112rgA0A.Beo();
        }
    }

    public static final void A01(EnumC40063Izd enumC40063Izd, EnumC40065Izf enumC40065Izf, C41862Jqi c41862Jqi, String str, String str2) {
        c41862Jqi.A07.clear();
        A00(enumC40063Izd, enumC40065Izf, c41862Jqi, null, "generate_write_suggestions", null, str, str2);
        c41862Jqi.A00 = enumC40063Izd;
    }
}
