package p000X;

import com.facebook.proxygen.TraceFieldType;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.4Kb */
/* loaded from: classes3.dex */
public abstract class AbstractC90454Kb {
    public static final void A01(AbstractC90454Kb abstractC90454Kb, String str, String str2, List list, Map map) {
        C56332fO c56332fOA03 = abstractC90454Kb.A03();
        if (c56332fOA03.A00.isSampled()) {
            c56332fOA03.A0C(TraceFieldType.AdhocEventName, str);
            c56332fOA03.A0C("use_case", str2);
            c56332fOA03.A0D("services", list);
            c56332fOA03.A00.A6Z("debug_data", map);
            c56332fOA03.Beo();
        }
    }

    public C56332fO A02() {
        InterfaceC12540aG interfaceC12540aG = ((C81533qR) this).A00;
        return new C56332fO(C1NF.A00((C1NF) interfaceC12540aG, C1OD.A02, C18M.A00(1346)), 60);
    }

    public C56332fO A03() {
        InterfaceC12540aG interfaceC12540aG = ((C81533qR) this).A00;
        return new C56332fO(C1NF.A00((C1NF) interfaceC12540aG, C1OD.A02, C18M.A00(1347)), 61);
    }

    public final void A04(String str, String str2) {
        A01(this, "cache_access", str, null, C05A.A03(new C03R("caller_class", str2)));
    }

    public final void A05(String str, String str2, String str3) {
        A01(this, "manual_fetch_failure", str, null, C05A.A03(C18N.A17("caller_class", str2), C18N.A17("error_message", str3)));
    }

    public final void A06(String str, String str2, String str3, List list) {
        A01(this, "service_manual_fetch_failure", str, list, C05A.A03(C18N.A17("caller_class", str2), C18N.A17("error_message", str3)));
    }

    public final void A07(String str, String str2, List list) {
        A01(this, "service_manual_fetch_attempt", str, list, AbstractC76803hP.A0K(str2));
    }

    public final void A08(String str, String str2, List list) {
        A01(this, "service_manual_fetch_success", str, list, AbstractC76803hP.A0K(str2));
    }

    public void A09(String str, Map map, Map map2, double d, boolean z) {
        C56332fO c56332fOA02 = A02();
        if (c56332fOA02.A00.isSampled()) {
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                map2.put(AbstractC10760Rg.A0Z(C24750yX.A04(AnonymousClass001.A0j(entryA13)), "AccountCount"), String.valueOf(AnonymousClass001.A01(entryA13.getValue())));
            }
            c56332fOA02.A0B("num_linked_accounts", Long.valueOf(AbstractC12100Xa.A0F(map.values())));
            c56332fOA02.A0A("is_rtdd", false);
            c56332fOA02.A0C(AbstractC93724aA.A00(12), str);
            c56332fOA02.A0C("msys_cache_status", z ? "none" : "ready");
            c56332fOA02.A00.A5g("time_elapsed_since_app_start_in_sec", Double.valueOf(d));
            c56332fOA02.A00.A6Z("debug_data", map2);
            c56332fOA02.Beo();
        }
    }
}
