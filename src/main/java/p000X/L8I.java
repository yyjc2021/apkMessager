package p000X;

import java.util.Collection;
import java.util.HashMap;
import java.util.Set;

/* loaded from: classes9.dex */
public final class L8I extends HashMap {

    /* renamed from: $t */
    public final int f2654$t;

    public L8I(int i) {
        this.f2654$t = i;
        if (i != 0) {
            C56Y c56y = C56Y.A02;
            EnumC1081956b enumC1081956b = EnumC1081956b.A03;
            put(c56y, enumC1081956b);
            put(C56Y.A0A, EnumC1081956b.A0B);
            put(C56Y.A05, EnumC1081956b.A06);
            put(C56Y.A07, EnumC1081956b.A09);
            put(C56Y.A08, EnumC1081956b.A08);
            put(C56Y.A06, enumC1081956b);
            put(C56Y.A04, enumC1081956b);
            return;
        }
        AbstractC44810L6p.A1L(50, this, 0.0f);
        AbstractC44810L6p.A1L(51, this, 0.03f);
        AbstractC44810L6p.A1L(52, this, 0.06f);
        AbstractC44810L6p.A1L(53, this, 0.08f);
        AbstractC44810L6p.A1L(54, this, 0.1f);
        AbstractC44810L6p.A1L(55, this, 0.13f);
        AbstractC44810L6p.A1L(56, this, 0.16f);
        AbstractC44810L6p.A1L(57, this, 0.18f);
        AbstractC44810L6p.A1L(58, this, 0.2f);
        AbstractC44810L6p.A1L(59, this, 0.23f);
        AbstractC44810L6p.A1L(60, this, 0.26f);
        AbstractC44810L6p.A1L(61, this, 0.28f);
        AbstractC44810L6p.A1L(62, this, 0.31f);
        AbstractC44810L6p.A1L(63, this, 0.33f);
        AbstractC44810L6p.A1L(64, this, 0.36f);
        AbstractC44810L6p.A1L(65, this, 0.39f);
        AbstractC44810L6p.A1L(66, this, 0.42f);
        AbstractC44810L6p.A1L(67, this, 0.44f);
        AbstractC44810L6p.A1L(68, this, 0.47f);
        AbstractC44810L6p.A1L(69, this, 0.5f);
        AbstractC44810L6p.A1L(70, this, 0.53f);
        AbstractC44810L6p.A1L(71, this, 0.56f);
        AbstractC44810L6p.A1L(72, this, 0.59f);
        AbstractC44810L6p.A1L(73, this, 0.62f);
        AbstractC44810L6p.A1L(74, this, 0.65f);
        AbstractC44810L6p.A1L(75, this, 0.68f);
        AbstractC44810L6p.A1L(76, this, 0.71f);
        AbstractC44810L6p.A1L(77, this, 0.74f);
        AbstractC44810L6p.A1L(78, this, 0.78f);
        AbstractC44810L6p.A1L(79, this, 0.81f);
        AbstractC44810L6p.A1L(80, this, 0.85f);
        AbstractC44810L6p.A1L(81, this, 0.88f);
        AbstractC44810L6p.A1L(82, this, 0.92f);
        AbstractC44810L6p.A1L(83, this, 0.96f);
        AbstractC44810L6p.A1L(84, this, 1.0f);
        AbstractC44810L6p.A1L(85, this, 1.04f);
        AbstractC44810L6p.A1L(86, this, 1.08f);
        AbstractC44810L6p.A1L(87, this, 1.13f);
        AbstractC44810L6p.A1L(88, this, 1.18f);
        AbstractC44810L6p.A1L(89, this, 1.23f);
        AbstractC44810L6p.A1L(90, this, 1.28f);
        AbstractC44810L6p.A1L(91, this, 1.34f);
        AbstractC44810L6p.A1L(92, this, 1.41f);
        AbstractC44810L6p.A1L(93, this, 1.48f);
        AbstractC44810L6p.A1L(94, this, 1.56f);
        AbstractC44810L6p.A1L(95, this, 1.65f);
        AbstractC44810L6p.A1L(96, this, 1.76f);
        AbstractC44810L6p.A1L(97, this, 1.89f);
        AbstractC44810L6p.A1L(98, this, 2.06f);
        AbstractC44810L6p.A1L(99, this, 2.33f);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        switch (this.f2654$t) {
            case 0:
                if (obj instanceof Integer) {
                    return super.containsKey(obj);
                }
                return false;
            case 1:
                if (obj == null || (obj instanceof String)) {
                    return super.containsKey(obj);
                }
                return false;
            case 2:
                if (obj == null || (obj instanceof String)) {
                    return super.containsKey(obj);
                }
                return false;
            case 3:
                if (obj == null || (obj instanceof C56Y)) {
                    return super.containsKey(obj);
                }
                return false;
            default:
                return super.containsKey(obj);
        }
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        switch (this.f2654$t) {
            case 0:
                if (obj instanceof Float) {
                    return super.containsValue(obj);
                }
                return false;
            case 1:
                if (obj == null || (obj instanceof String)) {
                    return super.containsValue(obj);
                }
                return false;
            case 2:
                if (obj == null || (obj instanceof String)) {
                    return super.containsValue(obj);
                }
                return false;
            case 3:
                if (obj == null || (obj instanceof EnumC1081956b)) {
                    return super.containsValue(obj);
                }
                return false;
            default:
                return super.containsValue(obj);
        }
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set entrySet() {
        switch (this.f2654$t) {
            case 0:
                return super.entrySet();
            case 1:
                return super.entrySet();
            case 2:
                return super.entrySet();
            case 3:
                return super.entrySet();
            default:
                return super.entrySet();
        }
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        switch (this.f2654$t) {
            case 0:
                if (obj instanceof Integer) {
                    return super.get(obj);
                }
                return null;
            case 1:
                if (obj == null || (obj instanceof String)) {
                    return super.get(obj);
                }
                return null;
            case 2:
                if (obj == null || (obj instanceof String)) {
                    return super.get(obj);
                }
                return null;
            case 3:
                if (obj == null || (obj instanceof C56Y)) {
                    return super.get(obj);
                }
                return null;
            default:
                return super.get(obj);
        }
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        switch (this.f2654$t) {
            case 0:
                if (obj instanceof Integer) {
                    return super.getOrDefault(obj, obj2);
                }
                return obj2;
            case 1:
                return (obj == null || (obj instanceof String)) ? super.getOrDefault(obj, obj2) : obj2;
            case 2:
                return (obj == null || (obj instanceof String)) ? super.getOrDefault(obj, obj2) : obj2;
            case 3:
                if (obj == null || (obj instanceof C56Y)) {
                    return super.getOrDefault(obj, obj2);
                }
                return obj2;
            default:
                return super.getOrDefault(obj, obj2);
        }
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set keySet() {
        switch (this.f2654$t) {
            case 0:
                return super.keySet();
            case 1:
                return super.keySet();
            case 2:
                return super.keySet();
            case 3:
                return super.keySet();
            default:
                return super.keySet();
        }
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object remove(Object obj) {
        switch (this.f2654$t) {
            case 0:
                if (obj instanceof Integer) {
                    return super.remove(obj);
                }
                return null;
            case 1:
                if (obj == null || (obj instanceof String)) {
                    return super.remove(obj);
                }
                return null;
            case 2:
                if (obj == null || (obj instanceof String)) {
                    return super.remove(obj);
                }
                return null;
            case 3:
                if (obj == null || (obj instanceof C56Y)) {
                    return super.remove(obj);
                }
                return null;
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ int size() {
        switch (this.f2654$t) {
            case 0:
                return super.size();
            case 1:
                return super.size();
            case 2:
                return super.size();
            case 3:
                return super.size();
            default:
                return super.size();
        }
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Collection values() {
        switch (this.f2654$t) {
            case 0:
                return super.values();
            case 1:
                return super.values();
            case 2:
                return super.values();
            case 3:
                return super.values();
            default:
                return super.values();
        }
    }

    public L8I(int i, int i2) {
        this.f2654$t = i2;
        AbstractC44810L6p.A1M("qt_count", this, i);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        switch (this.f2654$t) {
            case 0:
                if (!(obj instanceof Integer) || !(obj2 instanceof Float)) {
                    return false;
                }
                return super.remove(obj, obj2);
            case 1:
                if (obj != null && !(obj instanceof String)) {
                    return false;
                }
                if (obj2 != null && !(obj2 instanceof String)) {
                    return false;
                }
                return super.remove(obj, obj2);
            case 2:
                if (obj == null || (obj instanceof String)) {
                    if (obj2 == null || (obj2 instanceof String)) {
                        return super.remove(obj, obj2);
                    }
                    return false;
                }
                return false;
            case 3:
                if (obj == null || (obj instanceof C56Y)) {
                    if (obj2 == null || (obj2 instanceof EnumC1081956b)) {
                        return super.remove(obj, obj2);
                    }
                    return false;
                }
                return false;
            default:
                return super.remove(obj, obj2);
        }
    }

    public L8I(String str) {
        this.f2654$t = 2;
        put("qt_server_checksum", str);
    }
}
