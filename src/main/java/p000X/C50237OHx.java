package p000X;

import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import org.json.JSONArray;
import org.json.JSONException;

/* renamed from: X.OHx, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C50237OHx implements C0RO, Function1 {

    /* renamed from: $t */
    public final int f3032$t;
    public final Object A00;
    public final String A01;

    public C50237OHx(String str, Object obj, int i) {
        this.f3032$t = i;
        this.A00 = obj;
        this.A01 = str;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.L7o, int] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InterfaceC44831L7o interfaceC44831L7oCiQ;
        ArrayList arrayListA0t;
        ?? r0 = this.f3032$t;
        try {
            switch (r0) {
                case 0:
                    C102894rF c102894rF = (C102894rF) this.A00;
                    String str = this.A01;
                    InterfaceC50857OfT interfaceC50857OfT = (InterfaceC50857OfT) obj;
                    interfaceC44831L7oCiQ = interfaceC50857OfT.CiQ("SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)");
                    interfaceC44831L7oCiQ.ABy(1, str);
                    C06A c06aA0E = ECF.A0E(0);
                    C06A c06aA0E2 = ECF.A0E(0);
                    while (interfaceC44831L7oCiQ.DD4()) {
                        String strBIV = interfaceC44831L7oCiQ.BIV(0);
                        if (!c06aA0E.containsKey(strBIV)) {
                            c06aA0E.put(strBIV, AnonymousClass001.A0t());
                        }
                        String strBIV2 = interfaceC44831L7oCiQ.BIV(0);
                        if (!c06aA0E2.containsKey(strBIV2)) {
                            c06aA0E2.put(strBIV2, AnonymousClass001.A0t());
                        }
                    }
                    interfaceC44831L7oCiQ.reset();
                    C102894rF.A01(c06aA0E, interfaceC50857OfT, c102894rF);
                    C102894rF.A00(c06aA0E2, interfaceC50857OfT, c102894rF);
                    arrayListA0t = AnonymousClass001.A0t();
                    while (interfaceC44831L7oCiQ.DD4()) {
                        String strBIV3 = interfaceC44831L7oCiQ.BIV(0);
                        EnumC101844pI enumC101844pIA02 = AbstractC103324sN.A02(InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, 1));
                        byte[] blob = interfaceC44831L7oCiQ.getBlob(2);
                        C101854pJ c101854pJ = C101854pJ.A01;
                        C101854pJ c101854pJA00 = AbstractC101874pL.A00(blob);
                        int iA00 = InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, 3);
                        int iA002 = InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, 4);
                        long j = interfaceC44831L7oCiQ.getLong(14);
                        long j2 = interfaceC44831L7oCiQ.getLong(15);
                        long j3 = interfaceC44831L7oCiQ.getLong(16);
                        Integer numA04 = AbstractC103324sN.A04(InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, 17));
                        long j4 = interfaceC44831L7oCiQ.getLong(18);
                        long j5 = interfaceC44831L7oCiQ.getLong(19);
                        int iA003 = InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, 20);
                        long j6 = interfaceC44831L7oCiQ.getLong(21);
                        arrayListA0t.add(new C123905sP(new C101884pM(AbstractC103324sN.A03(interfaceC44831L7oCiQ.getBlob(6)), AbstractC103324sN.A05(InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, 5)), AbstractC103324sN.A07(interfaceC44831L7oCiQ.getBlob(13)), interfaceC44831L7oCiQ.getLong(11), interfaceC44831L7oCiQ.getLong(12), AnonymousClass001.A1N(InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, 7)), AnonymousClass001.A1N(InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, 8)), AnonymousClass001.A1N(InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, 9)), AnonymousClass001.A1N(InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, 10))), c101854pJA00, enumC101844pIA02, numA04, strBIV3, (ArrayList) c06aA0E.get(interfaceC44831L7oCiQ.BIV(0)), (ArrayList) c06aA0E2.get(interfaceC44831L7oCiQ.BIV(0)), iA00, iA003, iA002, InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, 22), j, j2, j3, j4, j5, j6));
                    }
                    break;
                case 1:
                    FY1 fy1 = (FY1) this.A00;
                    String str2 = this.A01;
                    interfaceC44831L7oCiQ = ((InterfaceC50857OfT) obj).CiQ("\n    SELECT \n      *\n    FROM threads\n    JOIN threads_fts ON threads.key = threads_fts.rowid \n    LEFT JOIN ranking_scores ON threads.key = ranking_scores.contact_id\n    WHERE threads_fts MATCH ?\n  ");
                    interfaceC44831L7oCiQ.ABy(1, str2);
                    int iA004 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "key");
                    int iA005 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, DevicePkeKeypairStoreImplKt.PRIVATE_KEY_JSON_KEY);
                    int iA006 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "type");
                    int iA007 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "name");
                    int iA008 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "default_name");
                    int iA009 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "secondary_default_name");
                    int iA0010 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "default_name_without_nickname");
                    int iA0011 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "profile_picture_urls");
                    int iA0012 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "last_activity_timestamp");
                    int iA0013 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "contact_id");
                    int iA0014 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "score");
                    int iA0015 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "odml_score");
                    int iA0016 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "contact_type");
                    arrayListA0t = AnonymousClass001.A0t();
                    while (interfaceC44831L7oCiQ.DD4()) {
                        long j7 = interfaceC44831L7oCiQ.getLong(iA004);
                        List listA00 = null;
                        Long lValueOf = interfaceC44831L7oCiQ.isNull(iA005) ? null : Long.valueOf(interfaceC44831L7oCiQ.getLong(iA005));
                        int iA0017 = InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA006);
                        String strBIV4 = interfaceC44831L7oCiQ.BIV(iA007);
                        String strBIV5 = interfaceC44831L7oCiQ.isNull(iA008) ? null : interfaceC44831L7oCiQ.BIV(iA008);
                        String strBIV6 = interfaceC44831L7oCiQ.isNull(iA009) ? null : interfaceC44831L7oCiQ.BIV(iA009);
                        String strBIV7 = interfaceC44831L7oCiQ.isNull(iA0010) ? null : interfaceC44831L7oCiQ.BIV(iA0010);
                        String strBIV8 = interfaceC44831L7oCiQ.isNull(iA0011) ? null : interfaceC44831L7oCiQ.BIV(iA0011);
                        if (strBIV8 != null) {
                            listA00 = C32432FJz.A00(fy1, strBIV8);
                        }
                        AbstractC44812L6r.A1U(new C31754Es1(lValueOf, strBIV4, strBIV5, strBIV6, strBIV7, listA00, iA0017, j7, interfaceC44831L7oCiQ.getLong(iA0012)), InterfaceC44831L7o.A01(interfaceC44831L7oCiQ, iA0013, iA0014, iA0015, iA0016), arrayListA0t, 33);
                    }
                    break;
                default:
                    AbstractC62992t9 abstractC62992t9 = (AbstractC62992t9) this.A00;
                    String str3 = this.A01;
                    C46863MTn c46863MTn = (C46863MTn) obj;
                    String strA00 = AbstractC93724aA.A00(160);
                    String strA002 = AbstractC93724aA.A00(88);
                    try {
                        JSONArray jSONArrayA12 = AbstractC44810L6p.A12();
                        Map map = c46863MTn.A03;
                        Set setEntrySet = map != null ? map.entrySet() : null;
                        if (setEntrySet != null) {
                            setEntrySet.size();
                        }
                        if (setEntrySet != null) {
                            Iterator it = setEntrySet.iterator();
                            while (it.hasNext()) {
                                Map.Entry entryA13 = AnonymousClass001.A13(it);
                                JSONArray jSONArrayA122 = AbstractC44810L6p.A12();
                                Iterator itA10 = AbstractC22353AkE.A10(entryA13.getValue());
                                while (itA10.hasNext()) {
                                    AbstractMap abstractMap = (AbstractMap) itA10.next();
                                    String str4 = abstractMap.get(strA002) != null ? abstractMap.get(strA002) : "";
                                    Object obj2 = abstractMap.get("kFTSResultSenderNameKey") != null ? abstractMap.get("kFTSResultSenderNameKey") : "";
                                    double dDoubleValue = abstractMap.get("kFTSResultDistanceKey") != null ? ((Number) abstractMap.get("kFTSResultDistanceKey")).doubleValue() : 0.0d;
                                    jSONArrayA122.put(AnonymousClass001.A15().put(ECE.A00(576), str4).put("senderName", obj2).put(ECE.A00(551), Boolean.valueOf(AnonymousClass001.A1O((dDoubleValue > 0.0d ? 1 : (dDoubleValue == 0.0d ? 0 : -1))))).put(AbstractC22351AkC.A00(497), dDoubleValue).put("timestampMs", abstractMap.get(strA00) != null ? AnonymousClass001.A07(abstractMap.get(strA00)) : 0L));
                                }
                                jSONArrayA12.put(AnonymousClass001.A15().put("messages", jSONArrayA122));
                            }
                        }
                        abstractC62992t9.set(GSH.success(jSONArrayA12.toString()));
                    } catch (JSONException e) {
                        C18960nH.A0N("RemotePSIRequestHandler", "PSI query failed for query: %s", str3, e);
                        abstractC62992t9.set(GSH.error(FN3.A0U));
                    }
                    return C0Es.A00;
            }
            interfaceC44831L7oCiQ.close();
            return arrayListA0t;
        } catch (Throwable th) {
            r0.close();
            throw th;
        }
    }
}
