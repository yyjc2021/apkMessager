package p000X;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.7pc */
/* loaded from: classes5.dex */
public final class C166187pc {
    public static final C166197pd A02 = new C166197pd();
    public final Map A00 = new ConcurrentHashMap();
    public final InterfaceC22294AjH A01;

    public C166187pc(InterfaceC22294AjH interfaceC22294AjH) {
        this.A01 = interfaceC22294AjH;
    }

    public static final String A00(C166187pc c166187pc, String str, String str2, int i, boolean z) {
        Map mapA07 = (Map) c166187pc.A00.get(Integer.valueOf(i));
        if (mapA07 == null) {
            mapA07 = C05A.A07(AbstractC93754aD.A1b(str, AbstractC165637oT.A0w("end", 0, C18N.A17("start", 0))));
        }
        Map mapA0w = (Map) mapA07.get(str);
        if (mapA0w == null) {
            mapA0w = AbstractC165637oT.A0w("end", 0, C18N.A17("start", 0));
        }
        Number number = (Number) mapA0w.get(str2);
        int iIntValue = number != null ? number.intValue() : 0;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append('_');
        if (z) {
            sb.append(iIntValue);
        } else {
            sb.append(iIntValue);
            sb.append('_');
            sb.append(str2);
        }
        return sb.toString();
    }

    public static final void A01(C166187pc c166187pc, String str, String str2, int i) {
        Map map = c166187pc.A00;
        Integer numValueOf = Integer.valueOf(i);
        Map mapA07 = (Map) map.get(numValueOf);
        if (mapA07 == null) {
            mapA07 = C05A.A07(new C03R(str, C05A.A07(new C03R("start", 0), new C03R("end", 0))));
        }
        Map mapA072 = (Map) mapA07.get(str);
        if (mapA072 == null) {
            mapA072 = C05A.A07(new C03R("start", 0), new C03R("end", 0));
        }
        Number number = (Number) mapA072.get(str2);
        int iIntValue = (number != null ? number.intValue() : 0) + 1;
        if (iIntValue <= 10) {
            mapA072.put(str2, Integer.valueOf(iIntValue));
            mapA07.put(str, mapA072);
            map.put(numValueOf, mapA07);
        } else {
            InterfaceC22294AjH interfaceC22294AjH = c166187pc.A01;
            StringBuilder sbA0n = AnonymousClass001.A0n(str);
            sbA0n.append(" + ");
            sbA0n.append(str2);
            sbA0n.append(" exceeds index cap of 10 with instanceKey as ");
            interfaceC22294AjH.report("ThreadPREMarkerPointIndexTracker", AbstractC93734aB.A1A(sbA0n, i));
        }
    }
}
