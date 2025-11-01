package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.3z5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC85783z5 extends AbstractC90914Me {
    public static final C85803z7 A00 = new C85803z7();

    @NeverInline
    public static final C85823z9 A00(byte[] bArr, int i) {
        C24750yX.A0G(bArr, 0);
        C85813z8 c85813z8 = new C85813z8(bArr, i);
        return new C85823z9(C85793z6.A00(c85813z8), AbstractC90914Me.A00.A04(c85813z8));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final C85983zP A01(byte[] bArr, int i) {
        C85933zK c85933zK;
        Object obj;
        Object obj2;
        C85973zO c85973zO;
        C24750yX.A0G(bArr, 0);
        C85813z8 c85813z8 = new C85813z8(bArr, i);
        C85793z6 c85793z6 = AbstractC90914Me.A00;
        String strA03 = c85793z6.A03(c85813z8);
        C85913zI c85913zI = C85793z6.A02(c85813z8) ? new C85913zI(c85793z6.A04(c85813z8)) : null;
        C97054gb c97054gb = C85793z6.A02(c85813z8) ? new C97054gb(c85793z6.A03(c85813z8), c85793z6.A03(c85813z8)) : null;
        C92064Se c92064SeA01 = C85793z6.A02(c85813z8) ? C85803z7.A01(c85813z8) : null;
        C85923zJ c85923zJ = C85793z6.A02(c85813z8) ? new C85923zJ(C85793z6.A01(c85813z8), C85793z6.A00(c85813z8), C85793z6.A02(c85813z8), c85793z6.A03(c85813z8)) : null;
        if (C85793z6.A02(c85813z8)) {
            long jA01 = C85793z6.A01(c85813z8);
            long jA012 = C85793z6.A01(c85813z8);
            C85793z6.A01(c85813z8);
            C85793z6.A01(c85813z8);
            C85793z6.A01(c85813z8);
            C85793z6.A01(c85813z8);
            C85793z6.A01(c85813z8);
            C85793z6.A01(c85813z8);
            C85793z6.A01(c85813z8);
            long jA013 = C85793z6.A01(c85813z8);
            long jA014 = C85793z6.A01(c85813z8);
            long jA015 = C85793z6.A01(c85813z8);
            C85793z6.A01(c85813z8);
            C85793z6.A01(c85813z8);
            C85793z6.A01(c85813z8);
            C85793z6.A01(c85813z8);
            C85793z6.A01(c85813z8);
            C85793z6.A01(c85813z8);
            C85793z6.A00(c85813z8);
            C85793z6.A01(c85813z8);
            C85793z6.A01(c85813z8);
            c85813z8.A00();
            c85933zK = new C85933zK(jA01, jA012, jA013, jA014, jA015);
        } else {
            c85933zK = null;
        }
        C85943zL c85943zL = C85793z6.A02(c85813z8) ? new C85943zL(C85793z6.A00(c85813z8), c85793z6.A04(c85813z8)) : null;
        C86113ze c86113zeA00 = C85793z6.A02(c85813z8) ? C85803z7.A00(c85813z8) : null;
        if (C85793z6.A02(c85813z8)) {
            final HashMap mapA04 = c85793z6.A04(c85813z8);
            obj = new Object(mapA04) { // from class: X.3zM
                public final Map A00;

                {
                    this.A00 = mapA04;
                }
            };
        } else {
            obj = null;
        }
        C4D1 c4d1 = C85793z6.A02(c85813z8) ? new C4D1(c85793z6.A04(c85813z8)) : null;
        C127125yt c127125yt = C85793z6.A02(c85813z8) ? new C127125yt(c85793z6.A03(c85813z8), c85793z6.A03(c85813z8), c85793z6.A03(c85813z8), c85793z6.A03(c85813z8), C85793z6.A01(c85813z8), C85793z6.A01(c85813z8), C85793z6.A01(c85813z8)) : null;
        C61502qf c61502qf = C85793z6.A02(c85813z8) ? new C61502qf(c85793z6.A04(c85813z8)) : null;
        C85963zN c85963zN = C85793z6.A02(c85813z8) ? new C85963zN(c85793z6.A03(c85813z8)) : null;
        if (C85793z6.A02(c85813z8)) {
            int iA00 = C85793z6.A00(c85813z8);
            final HashMap map = new HashMap(iA00);
            for (int i2 = 0; i2 < iA00; i2++) {
                map.put(c85793z6.A03(c85813z8), Long.valueOf(C85793z6.A01(c85813z8)));
            }
            int iA002 = C85793z6.A00(c85813z8);
            final HashMap map2 = new HashMap(iA002);
            for (int i3 = 0; i3 < iA002; i3++) {
                map2.put(c85793z6.A03(c85813z8), Long.valueOf(C85793z6.A01(c85813z8)));
            }
            final HashMap mapA042 = c85793z6.A04(c85813z8);
            int iA003 = C85793z6.A00(c85813z8);
            final HashMap map3 = new HashMap(iA003);
            for (int i4 = 0; i4 < iA003; i4++) {
                map3.put(c85793z6.A03(c85813z8), Boolean.valueOf(C85793z6.A02(c85813z8)));
            }
            obj2 = new Object(map, map2, mapA042, map3) { // from class: X.5LE
                public final Map A00;
                public final Map A01;
                public final Map A02;
                public final Map A03;

                {
                    this.A03 = map;
                    this.A01 = map2;
                    this.A02 = mapA042;
                    this.A00 = map3;
                }
            };
        } else {
            obj2 = null;
        }
        if (C85793z6.A02(c85813z8)) {
            c85793z6.A03(c85813z8);
            c85973zO = new C85973zO(C85793z6.A00(c85813z8), c85793z6.A04(c85813z8));
        } else {
            c85973zO = null;
        }
        return new C85983zP(c86113zeA00, c92064SeA01, c85943zL, c4d1, obj, obj2, C85793z6.A02(c85813z8) ? new C867942b(C85793z6.A01(c85813z8)) : null, c85973zO, c85913zI, c85933zK, c85923zJ, c97054gb, c127125yt, c61502qf, c85963zN, strA03);
    }
}
