package p000X;

import com.facebook.profilo.provider.qpl.QplEventsProvider;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.3kT */
/* loaded from: classes3.dex */
public abstract class AbstractC78323kT {
    public static final void A00(EnumC78313kS enumC78313kS, Boolean bool, String str, String str2, Map map) {
        A01(enumC78313kS.eventName, str, str2, enumC78313kS.tags, map, bool != null ? bool.booleanValue() : enumC78313kS.isCritical);
    }

    public static final void A01(String str, String str2, String str3, List list, Map map, boolean z) {
        List listA0m;
        C62112rg c62112rgA00;
        int i;
        C24750yX.A0G(str, 0);
        C24750yX.A0G(list, 1);
        C78333kU c78333kU = C78333kU.A00;
        StringBuilder sb = new StringBuilder();
        sb.append("Reliability event:\n");
        sb.append(str);
        sb.append("\nlocalCallId=");
        sb.append(str2);
        sb.append("\nsharedCallId=");
        sb.append(str3);
        sb.append("\neventData=");
        sb.append(map);
        c78333kU.A04("RpAnalyticsLog", sb.toString(), null);
        List list2 = C1WI.A00().A00;
        synchronized (list2) {
            listA0m = AbstractC12100Xa.A0m(list2);
        }
        Iterator it = listA0m.iterator();
        while (it.hasNext()) {
            C1WD c1wd = ((C1WE) it.next()).A00;
            C273418w c273418w = C1WD.A05;
            AbstractC22375Akb.A01(c1wd, new C22410AlA(str, c1wd, 22));
        }
        InterfaceC12540aG interfaceC12540aG = (InterfaceC12540aG) C272118f.A01(16518);
        if (interfaceC12540aG != null) {
            if (z) {
                c62112rgA00 = C1NF.A00((C1NF) interfaceC12540aG, C1OD.A02, "rp_client_reliability_critical_event");
                i = 203;
            } else {
                c62112rgA00 = C1NF.A00((C1NF) interfaceC12540aG, C1OD.A02, "rp_client_reliability_normal_event");
                i = 204;
            }
            C56332fO c56332fO = new C56332fO(c62112rgA00, i);
            if (c56332fO.A00.isSampled()) {
                c56332fO.A0C("event", str);
                c56332fO.A0D(QplEventsProvider.TAG_IDENTIFIER, list);
                if (map != null) {
                    c56332fO.A00.A6Z("event_data", map);
                }
                if (str2 != null) {
                    c56332fO.A0C("local_call_id", str2);
                }
                if (str3 != null) {
                    c56332fO.A0C("shared_call_id", str3);
                }
                c56332fO.Beo();
            }
        }
    }

    public static final void A02(String str, List list, Map map) {
        A01(str, null, null, list, map, true);
    }
}
