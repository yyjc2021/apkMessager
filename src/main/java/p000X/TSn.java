package p000X;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TSn {
    public static final TIH A03 = new TIH();
    public C57255Sjn A00;
    public NMM A01;
    public final Map A02 = new LinkedHashMap();

    public static final int A00(Rect rect, Rect rect2) {
        if (rect != null && rect2 != null) {
            int i = rect.bottom;
            int i2 = rect2.top;
            if (i - i2 > 0) {
                int i3 = rect.top;
                if (i3 - rect2.bottom >= 0) {
                    return 1;
                }
                int i4 = rect.left - rect2.left;
                if (i4 != 0) {
                    return i4;
                }
                int i5 = i3 - i2;
                if (i5 != 0) {
                    return i5;
                }
                int iHeight = rect.height() - rect2.height();
                if (iHeight != 0 || (iHeight = rect.width() - rect2.width()) != 0) {
                    return -iHeight;
                }
            }
        }
        return -1;
    }

    public static final C57255Sjn A01(TS4 ts4, C57255Sjn c57255Sjn, TSn tSn, NMM nmm) {
        Map map = tSn.A02;
        if (map.containsKey(nmm)) {
            return null;
        }
        C24750yX.A0G(nmm, 1);
        C57255Sjn c57255Sjn2 = new C57255Sjn();
        c57255Sjn2.A01 = nmm;
        c57255Sjn2.A00 = c57255Sjn;
        c57255Sjn2.A02 = AnonymousClass001.A0t();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        map.put(nmm, c57255Sjn2);
        ArrayList arrayListA0r = C18O.A0r(nmm.A0g());
        int size = nmm.A0g().size();
        for (int i = 0; i < size; i++) {
            Object obj = nmm.A0g().get(i);
            if (obj != null) {
                arrayListA0r.add(obj);
            }
        }
        if (arrayListA0r.size() != 1 && (!(arrayListA0r instanceof Collection) || !arrayListA0r.isEmpty())) {
            Iterator it = arrayListA0r.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                NMM nmm2 = (NMM) it.next();
                C24750yX.A0G(nmm2, 0);
                if (ts4.A01(nmm2) != null && (!C24750yX.areEqual(nmm2.A0n(), r1))) {
                    if (arrayListA0r.size() != 1) {
                        int size2 = arrayListA0r.size();
                        NMM[] nmmArr = (NMM[]) arrayListA0r.toArray(new NMM[0]);
                        for (int i2 = size2 - 2; i2 >= 0; i2--) {
                            NMM nmm3 = nmmArr[i2];
                            C24750yX.A0G(nmm3, 0);
                            if (ts4.A01(nmm3) != null && (!C24750yX.areEqual(nmm3.A0n(), r1))) {
                                int length = nmmArr.length;
                                NMM nmm4 = nmmArr[i2];
                                for (int i3 = i2 + 1; i3 < length; i3++) {
                                    NMM nmm5 = nmmArr[i3];
                                    if (A00(ts4.A01(nmm4), ts4.A01(nmm5)) > 0) {
                                        Rect rectA0n = nmm4.A0n();
                                        C24750yX.A0C(rectA0n);
                                        Rect rectA0n2 = nmm5.A0n();
                                        C24750yX.A0C(rectA0n2);
                                        if (A00(rectA0n, rectA0n2) < 0) {
                                            nmmArr[i3 - 1] = nmmArr[i3];
                                            nmmArr[i3] = nmm4;
                                        }
                                    }
                                }
                            }
                        }
                        arrayListA0r.clear();
                        arrayListA0r.addAll(AbstractC16250gj.A1H(Arrays.copyOf(nmmArr, nmmArr.length)));
                    }
                }
            }
        }
        int i4 = 0;
        while (i4 < arrayListA0r.size()) {
            NMM nmm6 = (NMM) arrayListA0r.get(i4);
            i4++;
            C57255Sjn c57255SjnA01 = A01(ts4, c57255Sjn2, tSn, nmm6);
            if (c57255SjnA01 != null) {
                c57255Sjn2.A02.add(c57255SjnA01);
            }
        }
        return c57255Sjn2;
    }
}
