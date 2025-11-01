package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.3qx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C81843qx implements C4I3 {
    public boolean A00;
    public Map A01;
    public final Map A02 = new LinkedHashMap();

    @NeverInline
    public C81843qx() {
    }

    public static final void A00(Map map) {
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            ((InterfaceC877046k) ((Map.Entry) it.next()).getValue()).AO1();
        }
    }

    @Override // p000X.C4I3
    public void BuR() {
        AbstractC42311tU.A00();
        Map map = this.A01;
        if (map != null) {
            A00(map);
        }
        this.A02.clear();
        this.A01 = null;
    }

    @Override // p000X.C4I3
    public Runnable DI0(final C2IE c2ie, List list) {
        LinkedHashMap linkedHashMap;
        AbstractC42311tU.A00();
        if (this.A00) {
            throw AnonymousClass001.A0P("The previously deferred effects have not yet been ran");
        }
        Map map = this.A01;
        if ((map != null && !map.isEmpty()) || (list != null && !list.isEmpty())) {
            Map map2 = this.A01;
            final LinkedHashMap linkedHashMap2 = null;
            if (list != null) {
                linkedHashMap = new LinkedHashMap();
                for (Object obj : list) {
                    linkedHashMap.put(((InterfaceC877046k) obj).BLr(), obj);
                }
                if (!linkedHashMap.isEmpty()) {
                    if (map2 == null || map2.isEmpty()) {
                        map2 = null;
                        linkedHashMap2 = linkedHashMap;
                    } else {
                        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                        linkedHashMap2 = new LinkedHashMap();
                        for (Map.Entry entry : map2.entrySet()) {
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            if (!linkedHashMap.containsKey(key)) {
                                linkedHashMap3.put(key, value);
                            }
                        }
                        C2JQ c2jqA00 = AbstractC81853qy.A00(this.A02, c2ie.A01, false);
                        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                            Object key2 = entry2.getKey();
                            InterfaceC877046k interfaceC877046k = (InterfaceC877046k) entry2.getValue();
                            InterfaceC877046k interfaceC877046k2 = (InterfaceC877046k) map2.get(key2);
                            if (interfaceC877046k2 != null) {
                                if (c2jqA00.A05(key2) || interfaceC877046k2.D93(interfaceC877046k)) {
                                    linkedHashMap3.put(key2, interfaceC877046k2);
                                } else if (!interfaceC877046k2.DK0()) {
                                    linkedHashMap.put(key2, interfaceC877046k2);
                                }
                            }
                            linkedHashMap2.put(key2, interfaceC877046k);
                        }
                        map2 = linkedHashMap3;
                    }
                }
            } else {
                linkedHashMap = null;
            }
            this.A01 = linkedHashMap;
            if (map2 != null) {
                A00(map2);
            }
            this.A02.clear();
            if (linkedHashMap2 != null && !linkedHashMap2.isEmpty()) {
                this.A00 = true;
                return new Runnable() { // from class: X.3r5
                    public static final String __redex_internal_original_name = "ContextualEffectHandler$updateEffects$1";

                    /* JADX WARN: Removed duplicated region for block: B:25:0x009d A[EDGE_INSN: B:25:0x009d->B:35:0x0017 BREAK  A[LOOP:1: B:13:0x004a->B:26:0x009f]] */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void run() {
                        C2JQ c2jqA002;
                        int i;
                        AbstractC42311tU.A00();
                        C81843qx c81843qx = this.A00;
                        if (c81843qx.A00) {
                            C2IE c2ie2 = c2ie;
                            Iterator it = linkedHashMap2.entrySet().iterator();
                            while (it.hasNext()) {
                                InterfaceC877046k interfaceC877046k3 = (InterfaceC877046k) ((Map.Entry) it.next()).getValue();
                                if (c2ie2.A02) {
                                    c2jqA002 = C81873r0.A03.A00(new C64212vY(interfaceC877046k3), new C4MC(interfaceC877046k3, 1), c2ie2.A00);
                                } else {
                                    interfaceC877046k3.AAO();
                                    c2jqA002 = C2JP.A00();
                                }
                                Object[] objArr = c2jqA002.A03;
                                long[] jArr = c2jqA002.A02;
                                int length = jArr.length - 2;
                                if (length >= 0) {
                                    while (true) {
                                        long j = jArr[i];
                                        if (((((-1) ^ j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i2 = 8 - (((i - length) ^ (-1)) >>> 31);
                                            for (int i3 = 0; i3 < i2; i3++) {
                                                if ((255 & j) < 128) {
                                                    Object obj2 = objArr[(i << 3) + i3];
                                                    Map map3 = c81843qx.A02;
                                                    Object c2jq = map3.get(obj2);
                                                    if (c2jq == null) {
                                                        C2JQ c2jq2 = C2JP.A00;
                                                        c2jq = new C2JQ(6);
                                                        map3.put(obj2, c2jq);
                                                    }
                                                    ((C2JQ) c2jq).A0C(interfaceC877046k3.BLr());
                                                }
                                                j >>= 8;
                                            }
                                            if (i2 == 8) {
                                                i = i != length ? i + 1 : 0;
                                            }
                                        }
                                    }
                                }
                            }
                            c81843qx.A00 = false;
                        }
                    }
                };
            }
        }
        return C81903r3.A00;
    }
}
