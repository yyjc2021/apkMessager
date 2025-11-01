package p000X;

import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.Io2 */
/* loaded from: classes8.dex */
public final class C39381Io2 extends JA7 {
    public final C43208Kaq A00;
    public final C40136J2a A01;
    public final Map A02;
    public final Map A03;
    public final Map A04;

    /* JADX WARN: Removed duplicated region for block: B:109:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x00f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C39381Io2(C40216J5f c40216J5f, C39381Io2 c39381Io2) {
        C2JQ c2jq;
        HashMap map;
        C42121sv c42121sv;
        C40136J2a c40136J2a = null;
        super.A02 = c40216J5f;
        super.A03 = c40216J5f.A02;
        super.A01 = c40216J5f.A01;
        super.A00 = c40216J5f.A00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Map mapSynchronizedMap = Collections.synchronizedMap(AnonymousClass001.A0w());
        C24750yX.A0C(mapSynchronizedMap);
        this.A02 = mapSynchronizedMap;
        this.A03 = c39381Io2 != null ? c39381Io2.A02 : null;
        Map map2 = c40216J5f.A00.A09;
        C24750yX.A0B(map2);
        C43208Kaq c43208Kaq = new C43208Kaq();
        c43208Kaq.A01 = AnonymousClass001.A0S();
        c43208Kaq.A02 = C36628Had.A00(c43208Kaq, 4);
        C42121sv c42121sv2 = new C42121sv(map2.size());
        Iterator itA12 = AnonymousClass001.A12(map2);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            c42121sv2.A0E(entryA13.getKey(), entryA13.getValue());
        }
        c43208Kaq.A00 = c42121sv2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c43208Kaq;
        if (AbstractC40851qU.A01.Bc3()) {
            AbstractC40851qU.A01("BindContext:createChangeset");
        }
        if (c39381Io2 != null) {
            c2jq = new C2JQ(6);
            C43208Kaq c43208Kaq2 = c39381Io2.A00;
            synchronized (c43208Kaq2.A01) {
                C42121sv c42121sv3 = c43208Kaq2.A00;
                c42121sv = new C42121sv(c42121sv3.A01);
                c42121sv.A0C(c42121sv3);
            }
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
                            if ((j & 255) < 128) {
                                int i4 = (i << 3) + i3;
                                Object obj = objArr[i4];
                                Object obj2 = objArr2[i4];
                                if (obj2 == JJJ.A00) {
                                    if (map2.containsKey(obj)) {
                                        c2jq.A0C(obj);
                                    }
                                } else if (!AbstractC36679HbS.A00(map2.get(obj), obj2)) {
                                }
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
            c40136J2a = new C40136J2a();
            c40136J2a.A00 = c2jq;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            c2jq = null;
        }
        this.A01 = c40136J2a;
        HashMap mapA0w = AnonymousClass001.A0w();
        if (c2jq != null && c39381Io2 != null) {
            synchronized (c39381Io2.A04) {
                map = new HashMap(c39381Io2.A04);
            }
            Iterator itA10 = AnonymousClass001.A10(map);
            while (itA10.hasNext()) {
                Map.Entry entryA132 = AnonymousClass001.A13(itA10);
                Object key = entryA132.getKey();
                MZL mzl = (MZL) entryA132.getValue();
                if (!A02((String[]) mzl.A01.toArray(new String[0]))) {
                    mapA0w.put(key, mzl);
                }
            }
        }
        this.A04 = Collections.synchronizedMap(mapA0w);
        if (AbstractC40851qU.A01.Bc3()) {
            AbstractC40851qU.A00();
        }
    }
}
