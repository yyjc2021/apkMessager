package p000X;

import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes9.dex */
public final class OL8 extends LinkedHashMap {

    /* renamed from: $t */
    public final int f3038$t;

    /* JADX WARN: Illegal instructions before constructor call */
    public OL8(int i) {
        float f;
        boolean z;
        int i2;
        this.f3038$t = i;
        switch (i) {
            case 0:
                f = 0.75f;
                z = false;
                i2 = 10;
                break;
            case 1:
            case 2:
                return;
            default:
                f = 0.75f;
                z = true;
                i2 = 16;
                break;
        }
        super(i2, f, z);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        switch (this.f3038$t) {
            case 0:
                if (obj instanceof Integer) {
                    return super.containsKey(obj);
                }
                return false;
            case 1:
                if (obj instanceof Integer) {
                    return super.containsKey(obj);
                }
                return false;
            case 2:
                if (obj instanceof String) {
                    return super.containsKey(obj);
                }
                return false;
            case 3:
                if (obj instanceof String) {
                    return super.containsKey(obj);
                }
                return false;
            case 4:
                if (obj instanceof String) {
                    return super.containsKey(obj);
                }
                return false;
            default:
                return super.containsKey(obj);
        }
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        switch (this.f3038$t) {
            case 0:
                return false;
            case 1:
                if (!(obj instanceof Map)) {
                    return false;
                }
                if (!(obj instanceof C0SI) || (obj instanceof InterfaceC21290rP)) {
                    return super.containsValue(obj);
                }
                return false;
            case 2:
                if (!(obj instanceof IFJ)) {
                    return false;
                }
                IFJ ifj = (IFJ) obj;
                if (ifj.f2248$t == 0) {
                    return super.containsValue(ifj);
                }
                return false;
            default:
                return super.containsValue(obj);
        }
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set entrySet() {
        switch (this.f3038$t) {
            case 0:
                return super.entrySet();
            case 1:
                return super.entrySet();
            case 2:
                return super.entrySet();
            case 3:
                return super.entrySet();
            case 4:
                return super.entrySet();
            default:
                return super.entrySet();
        }
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        switch (this.f3038$t) {
            case 0:
                if (!(obj instanceof Integer)) {
                    return null;
                }
                super.get(obj);
                return null;
            case 1:
                if (obj instanceof Integer) {
                    return super.get(obj);
                }
                return null;
            case 2:
                if (obj instanceof String) {
                    return super.get(obj);
                }
                return null;
            case 3:
                if (obj instanceof String) {
                    return super.get(obj);
                }
                return null;
            case 4:
                if (obj instanceof String) {
                    return super.get(obj);
                }
                return null;
            default:
                return super.get(obj);
        }
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        switch (this.f3038$t) {
            case 0:
                if (obj instanceof Integer) {
                    super.getOrDefault(obj, null);
                    return null;
                }
                return obj2;
            case 1:
                if (obj instanceof Integer) {
                    return super.getOrDefault(obj, obj2);
                }
                return obj2;
            case 2:
                if (obj instanceof String) {
                    return super.getOrDefault(obj, obj2);
                }
                return obj2;
            case 3:
                if (obj instanceof String) {
                    return super.getOrDefault(obj, obj2);
                }
                return obj2;
            case 4:
                if (obj instanceof String) {
                    return super.getOrDefault(obj, obj2);
                }
                return obj2;
            default:
                return super.getOrDefault(obj, obj2);
        }
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set keySet() {
        switch (this.f3038$t) {
            case 0:
                return super.keySet();
            case 1:
                return super.keySet();
            case 2:
                return super.keySet();
            case 3:
                return super.keySet();
            case 4:
                return super.keySet();
            default:
                return super.keySet();
        }
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object remove(Object obj) {
        switch (this.f3038$t) {
            case 0:
                if (!(obj instanceof Integer)) {
                    return null;
                }
                super.remove(obj);
                return null;
            case 1:
                if (obj instanceof Integer) {
                    return super.remove(obj);
                }
                return null;
            case 2:
                if (obj instanceof String) {
                    return super.remove(obj);
                }
                return null;
            case 3:
                if (obj instanceof String) {
                    return super.remove(obj);
                }
                return null;
            case 4:
                if (obj instanceof String) {
                    return super.remove(obj);
                }
                return null;
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry entry) {
        int size;
        int i;
        switch (this.f3038$t) {
            case 0:
                size = size();
                i = 10;
                break;
            case 1:
                size = size();
                i = 3;
                break;
            case 2:
                C1BN.A0A();
                return ((long) size()) > C18N.A0B(C1CO.A08(), 36606006263881571L);
            case 3:
            case 4:
                size = size();
                i = SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                break;
            default:
                return super.removeEldestEntry(entry);
        }
        return size > i;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ int size() {
        switch (this.f3038$t) {
            case 0:
                return super.size();
            case 1:
                return super.size();
            case 2:
                return super.size();
            case 3:
                return super.size();
            case 4:
                return super.size();
            default:
                return super.size();
        }
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Collection values() {
        switch (this.f3038$t) {
            case 0:
                return super.values();
            case 1:
                return super.values();
            case 2:
                return super.values();
            case 3:
                return super.values();
            case 4:
                return super.values();
            default:
                return super.values();
        }
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        boolean z;
        switch (this.f3038$t) {
            case 0:
                return false;
            case 1:
                z = false;
                if ((obj instanceof Integer) && (obj2 instanceof Map) && (!(obj2 instanceof C0SI) || (obj2 instanceof InterfaceC21290rP))) {
                    return super.remove(obj, obj2);
                }
                return z;
            case 2:
                z = false;
                if ((obj instanceof String) && (obj2 instanceof IFJ)) {
                    IFJ ifj = (IFJ) obj2;
                    if (ifj.f2248$t == 0) {
                        return super.remove(obj, ifj);
                    }
                }
                return z;
            case 3:
                z = false;
                if ((obj instanceof String) && obj2 != null) {
                    return super.remove(obj, obj2);
                }
                return z;
            case 4:
                z = false;
                if ((obj instanceof String) && obj2 != null) {
                    return super.remove(obj, obj2);
                }
                return z;
            default:
                return super.remove(obj, obj2);
        }
    }
}
