package p000X;

import java.util.AbstractCollection;
import java.util.List;
import java.util.Map;

/* loaded from: classes8.dex */
public abstract class JA7 {
    public HYN A00;
    public C36601HaC A01;
    public C40216J5f A02;
    public J7I A03;

    public final C36624HaZ A00(HTZ htz, InterfaceC44483KxP interfaceC44483KxP, InterfaceC44543KyP interfaceC44543KyP) {
        List list = htz.A0A;
        boolean z = this instanceof C39382Io3;
        Map map = z ? ((C39382Io3) this).A02 : ((C39381Io2) this).A02;
        C40216J5f c40216J5f = this.A02;
        HYN hyn = c40216J5f.A00;
        Map map2 = z ? ((C39382Io3) this).A04 : ((C39381Io2) this).A04;
        return new C36624HaZ(null, null, null, hyn, null, interfaceC44483KxP, C44871L9k.A01, c40216J5f.A03, interfaceC44543KyP, C0RG.A00, c40216J5f.A04, null, list, map, map2, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008d A[PHI: r2
      0x008d: PHI (r2v3 java.util.Map) = (r2v2 java.util.Map), (r2v4 java.util.Map) binds: [B:25:0x0079, B:27:0x0083] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0104  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A01(C39380Io1 c39380Io1) {
        Object obj;
        if (this instanceof C39382Io3) {
            C39382Io3 c39382Io3 = (C39382Io3) this;
            C24750yX.A0G(c39380Io1, 0);
            AbstractC56237Ryl abstractC56237Ryl = c39380Io1.A01;
            if (abstractC56237Ryl != null) {
                Object[] objArr = abstractC56237Ryl.A03;
                Object[] objArr2 = abstractC56237Ryl.A04;
                long[] jArr = abstractC56237Ryl.A02;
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
                                    Object obj2 = objArr[i4];
                                    Object obj3 = objArr2[i4];
                                    C24750yX.A0G(obj2, 0);
                                    c39382Io3.A01.A02.put(obj2, obj3);
                                }
                                j >>= 8;
                            }
                            if (i2 != 8) {
                                break;
                            } else if (i == length) {
                                break;
                            } else {
                                i++;
                            }
                        }
                    }
                }
            }
            String[] strArr = c39380Io1.A02;
            if (strArr != null) {
                for (String str : strArr) {
                    J7S j7s = c39382Io3.A01;
                    Map map = j7s.A02;
                    boolean zContainsKey = map.containsKey(str);
                    Map map2 = j7s.A03;
                    if (!zContainsKey) {
                        map = c39382Io3.A00.A09;
                        obj = !map.containsKey(str) ? JJJ.A00 : map.get(str);
                    }
                    map2.put(str, obj);
                }
                return;
            }
            return;
        }
        C39381Io2 c39381Io2 = (C39381Io2) this;
        C24750yX.A0G(c39380Io1, 0);
        AbstractC56237Ryl abstractC56237Ryl2 = c39380Io1.A01;
        if (abstractC56237Ryl2 != null) {
            Object[] objArr3 = abstractC56237Ryl2.A03;
            Object[] objArr4 = abstractC56237Ryl2.A04;
            long[] jArr2 = abstractC56237Ryl2.A02;
            int length2 = jArr2.length - 2;
            if (length2 >= 0) {
                int i5 = 0;
                while (true) {
                    long j2 = jArr2[i5];
                    if ((C18P.A0C(j2) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i6 = 8 - (((i5 - length2) ^ (-1)) >>> 31);
                        for (int i7 = 0; i7 < i6; i7++) {
                            if ((255 & j2) < 128) {
                                int i8 = (i5 << 3) + i7;
                                Object obj4 = objArr3[i8];
                                Object obj5 = objArr4[i8];
                                C24750yX.A0G(obj4, 0);
                                Map map3 = c39381Io2.A03;
                                Object obj6 = map3 != null ? map3.get(obj4) : null;
                                c39381Io2.A02.put(obj4, obj5);
                                C40136J2a c40136J2a = c39381Io2.A01;
                                if (c40136J2a != null && !AbstractC36679HbS.A00(obj6, obj5)) {
                                    C2JQ c2jq = c40136J2a.A00;
                                    synchronized (c2jq) {
                                        c2jq.A0C(obj4);
                                    }
                                }
                            }
                            j2 >>= 8;
                        }
                        if (i6 != 8) {
                            break;
                        } else if (i5 == length2) {
                            break;
                        } else {
                            i5++;
                        }
                    }
                }
            }
        }
        String[] strArr2 = c39380Io1.A02;
        if (strArr2 != null) {
            C09U c09u = new C09U(strArr2);
            while (c09u.hasNext()) {
                Object next = c09u.next();
                C43208Kaq c43208Kaq = c39381Io2.A00;
                if (!c43208Kaq.containsKey(next)) {
                    c43208Kaq.put(next, JJJ.A00);
                }
            }
        }
    }

    public boolean A02(String[] strArr) {
        boolean zA1O;
        int length;
        boolean zA05;
        boolean zContainsKey;
        if (!(this instanceof C39382Io3)) {
            C24750yX.A0G(strArr, 0);
            C40136J2a c40136J2a = ((C39381Io2) this).A01;
            if (c40136J2a == null) {
                return false;
            }
            C2JQ c2jq = c40136J2a.A00;
            synchronized (c2jq) {
                zA1O = AnonymousClass001.A1O(c2jq.A01);
            }
            if (zA1O || (length = strArr.length) == 0) {
                return false;
            }
            int i = 0;
            do {
                String str = strArr[i];
                C2JQ c2jq2 = c40136J2a.A00;
                synchronized (c2jq2) {
                    zA05 = c2jq2.A05(str);
                }
                if (!zA05) {
                    i++;
                }
            } while (i < length);
            return false;
        }
        C39382Io3 c39382Io3 = (C39382Io3) this;
        Map map = c39382Io3.A03;
        if (map != null) {
            int length2 = strArr.length;
            if (length2 == 0) {
                return false;
            }
            int i2 = 0;
            do {
                String str2 = strArr[i2];
                Object obj = map.get(str2);
                if (obj == JJJ.A00) {
                    zContainsKey = c39382Io3.A00.A09.containsKey(str2);
                } else {
                    C0K4 c0k4 = c39382Io3.A06;
                    if (!((AbstractCollection) c0k4.getValue()).contains(str2)) {
                        Map map2 = c39382Io3.A00.A09;
                        boolean zContainsKey2 = map2.containsKey(str2);
                        if (!zContainsKey2) {
                            map2 = c39382Io3.A01.A02;
                        }
                        boolean zA00 = AbstractC36679HbS.A00(map2.get(str2), obj);
                        zContainsKey = !zA00;
                        if (!zA00) {
                            ((AbstractCollection) c0k4.getValue()).add(str2);
                        } else if (!zContainsKey2) {
                            c39382Io3.A01.A02.put(str2, obj);
                        }
                    }
                }
                if (!zContainsKey) {
                    i2++;
                }
            } while (i2 < length2);
            return false;
        }
        return true;
    }
}
