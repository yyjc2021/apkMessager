package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.6hT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C140356hT {
    public final HashMap A02 = new HashMap();
    public final HashMap A01 = new HashMap();
    public final HashMap A04 = new HashMap();
    public final HashMap A06 = new HashMap();
    public final HashMap A03 = new HashMap();
    public final HashMap A00 = new HashMap();
    public final HashMap A05 = new HashMap();

    public final C03R A00(ThreadKey threadKey, Map map) {
        HashMap map2 = this.A06;
        C03R c03r = (C03R) map2.get(threadKey);
        if (c03r == null) {
            c03r = new C03R(null, null);
        }
        Number numberValueOf = (Number) c03r.first;
        Object c82p = c03r.second;
        int iHashCode = map.hashCode();
        if (numberValueOf == null || iHashCode != numberValueOf.intValue()) {
            if (map.isEmpty()) {
                map2.remove(threadKey);
                return new C03R(null, null);
            }
            c82p = new C82P(AbstractC12100Xa.A0m(map.keySet()));
            numberValueOf = Integer.valueOf(map.hashCode());
            map2.put(threadKey, new C03R(numberValueOf, c82p));
        }
        return new C03R(numberValueOf, c82p);
    }
}
