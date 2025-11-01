package p000X;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Kaq, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43208Kaq<K, V> implements Map<K, V>, InterfaceC21290rP {
    public Object A01 = AnonymousClass001.A0S();
    public Function2 A02 = C36628Had.A00(this, 4);
    public C42121sv A00 = new C42121sv(6);

    public C43208Kaq() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // java.util.Map
    public void clear() {
        synchronized (this.A01) {
            this.A00.A0B();
        }
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        boolean zA06;
        synchronized (this.A01) {
            zA06 = this.A00.A06(obj);
        }
        return zA06;
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        boolean zA07;
        synchronized (this.A01) {
            zA07 = this.A00.A07(obj);
        }
        return zA07;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006a  */
    @Override // java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ Set entrySet() {
        HashSet hashSet;
        synchronized (this.A01) {
            C42121sv c42121sv = this.A00;
            hashSet = new HashSet(c42121sv.A01);
            Object[] objArr = c42121sv.A03;
            Object[] objArr2 = c42121sv.A04;
            long[] jArr = c42121sv.A02;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    long j = jArr[i];
                    if ((C18P.A0C(j) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i2 = 8 - (((i - length) ^ (-1)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                int i4 = (i << 3) + i3;
                                Object obj = objArr[i4];
                                Object obj2 = objArr2[i4];
                                Function2 function2 = this.A02;
                                C24750yX.A0G(function2, 3);
                                C43207Kap c43207Kap = new C43207Kap();
                                c43207Kap.A00 = obj;
                                c43207Kap.A01 = obj2;
                                c43207Kap.A02 = function2;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                hashSet.add(c43207Kap);
                            }
                            j >>= 8;
                        }
                        if (i2 != 8) {
                            break;
                        }
                        if (i == length) {
                            break;
                        }
                        i++;
                    }
                }
            }
        }
        return hashSet;
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        Object objA04;
        synchronized (this.A01) {
            objA04 = this.A00.A04(obj);
        }
        return objA04;
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        boolean zA1O;
        synchronized (this.A01) {
            zA1O = AnonymousClass001.A1O(this.A00.A01);
        }
        return zA1O;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004d  */
    @Override // java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ Set keySet() {
        HashSet hashSet;
        synchronized (this.A01) {
            C42121sv c42121sv = this.A00;
            hashSet = new HashSet(c42121sv.A01);
            Object[] objArr = c42121sv.A03;
            long[] jArr = c42121sv.A02;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    long j = jArr[i];
                    if ((C18P.A0C(j) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i2 = 8 - (((i - length) ^ (-1)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                hashSet.add(objArr[(i << 3) + i3]);
                            }
                            j >>= 8;
                        }
                        if (i2 != 8) {
                            break;
                        }
                        if (i == length) {
                            break;
                        }
                        i++;
                    }
                }
            }
        }
        return hashSet;
    }

    @Override // java.util.Map
    public Object put(Object obj, Object obj2) {
        Object objA04;
        synchronized (this.A01) {
            C42121sv c42121sv = this.A00;
            objA04 = c42121sv.A04(obj);
            c42121sv.A0E(obj, obj2);
        }
        return objA04;
    }

    @Override // java.util.Map
    public void putAll(Map map) {
        C24750yX.A0G(map, 0);
        synchronized (this.A01) {
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                this.A00.A0E(entryA13.getKey(), entryA13.getValue());
            }
        }
    }

    @Override // java.util.Map
    public Object remove(Object obj) {
        Object objA0A;
        synchronized (this.A01) {
            objA0A = this.A00.A0A(obj);
        }
        return objA0A;
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        int i;
        synchronized (this.A01) {
            i = this.A00.A01;
        }
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004c  */
    @Override // java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ Collection values() {
        ArrayList arrayListA0u;
        synchronized (this.A01) {
            C42121sv c42121sv = this.A00;
            arrayListA0u = AnonymousClass001.A0u(c42121sv.A01);
            Object[] objArr = c42121sv.A04;
            long[] jArr = c42121sv.A02;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    long j = jArr[i];
                    if ((C18P.A0C(j) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i2 = 8 - (((i - length) ^ (-1)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                arrayListA0u.add(objArr[(i << 3) + i3]);
                            }
                            j >>= 8;
                        }
                        if (i2 != 8) {
                            break;
                        }
                        if (i == length) {
                            break;
                        }
                        i++;
                    }
                }
            }
        }
        return arrayListA0u;
    }
}
