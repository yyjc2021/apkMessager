package p000X;

import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.common.dextricks.Constants;
import com.facebook.common.dextricks.OdexSchemeArtXdex;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.2GS, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C2GS {
    public static final SparseArray A00(List list, boolean z) {
        SparseArray sparseArray;
        SparseArray sparseArray2 = new SparseArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AnonymousClass205 anonymousClass205 = ((AnonymousClass260) it.next()).A01;
            if (anonymousClass205 != null && (sparseArray = anonymousClass205.A05) != null) {
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    int iKeyAt = sparseArray.keyAt(i);
                    Object obj = sparseArray.get(iKeyAt);
                    if (obj != null) {
                        sparseArray2.append(iKeyAt, obj);
                    }
                }
            }
        }
        if (sparseArray2.size() != 0 || z) {
            return sparseArray2;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final AbstractC63602uL A01(Drawable drawable, InterfaceC44806L6l interfaceC44806L6l, C29G c29g, int i, int i2, int i3) {
        AbstractC63602uL abstractC63602uL;
        boolean z;
        long j;
        C20G c20g;
        int i4;
        C1GB c2jn = new C2JN(drawable, i, i2);
        C41681s6 c41681s6A06 = c29g.A06();
        String strA0A = c29g.A0A();
        if (interfaceC44806L6l != null) {
            if (i3 == 1) {
                abstractC63602uL = ((C49882Hp) interfaceC44806L6l).A04;
            } else if (i3 == 2) {
                abstractC63602uL = ((C49882Hp) interfaceC44806L6l).A07;
            } else {
                if (i3 == 3) {
                    throw AbstractC10760Rg.A05("OutputUnitType ", " not supported", 3);
                }
                abstractC63602uL = ((C49882Hp) interfaceC44806L6l).A05;
            }
            if (abstractC63602uL != null) {
                try {
                    z = !c2jn.shouldComponentUpdate(null, abstractC63602uL.A03, null, c2jn);
                } catch (Exception e) {
                    C82753sd.A01(c2jn, c41681s6A06, e);
                }
            }
            c20g = c41681s6A06.A03.A00;
            if (c20g != null) {
                throw AnonymousClass001.A0P("Cannot generate IDs with a null renderUnitIdGenerator");
            }
            long jA00 = c20g.A00(strA0A, i3);
            if (j != jA00) {
                i4 = 0;
            } else {
                i4 = 2;
                if (z) {
                    i4 = 1;
                }
            }
            boolean z2 = c29g.A0n;
            boolean zA0J = c29g.A0J();
            c29g.A0A();
            return A02(null, c2jn, c41681s6A06, c29g, null, null, 2, i4, jA00, z2, false, zA0J, false);
        }
        abstractC63602uL = null;
        z = false;
        j = abstractC63602uL == null ? -1L : abstractC63602uL.A01;
        c20g = c41681s6A06.A03.A00;
        if (c20g != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final AbstractC63602uL A02(SparseArray sparseArray, C1GB c1gb, C41681s6 c41681s6, C29G c29g, C2Hc c2Hc, Map map, int i, int i2, long j, boolean z, boolean z2, boolean z3, boolean z4) {
        int i3;
        C42051so c42051so;
        C24750yX.A0G(c41681s6, 3);
        C42051so c42051so2 = c29g.A0M;
        if (z4) {
            c42051so = c42051so2;
            i3 = 0;
        } else if (c42051so2 != null) {
            i3 = c42051so2.A0B != 2 ? 0 : 2;
            c42051so = null;
        }
        if (z) {
            i3 |= 1;
        }
        if (z2) {
            i3 |= 16;
        }
        if (z3) {
            i3 |= 4;
        }
        if (c29g.A05().A03.A01.A0T) {
            i3 |= 8;
        }
        if (c42051so2 != null && c42051so2.A02()) {
            i3 |= 32;
        }
        C2G2 c2g2 = c29g.A0R;
        if (c2g2 != null && C1GB.isPrimitive(c1gb)) {
            C49462Fx c49462Fx = c2g2.A01.A02;
            if (c49462Fx != null) {
                return new C2HY(sparseArray, c1gb, c41681s6, c42051so, c49462Fx, i3, i);
            }
            C24750yX.A0K(c49462Fx, "null cannot be cast to non-null type com.facebook.rendercore.primitives.PrimitiveRenderUnit<kotlin.Any>");
            throw C0RU.createAndThrow();
        }
        C49782Hf c49782Hf = new C49782Hf(sparseArray, c1gb, c41681s6, c42051so, i3, i, i2, j);
        if (map != null) {
            Iterator it = map.values().iterator();
            while (it.hasNext()) {
                c49782Hf.A0I((C49452Fw) it.next());
            }
        }
        AnonymousClass050 anonymousClass050 = c29g.A05().A03.A01;
        if (c2Hc != null) {
            c49782Hf.A0I(new C49452Fw(C49832Hk.A00, new C49812Hi(c2Hc, c49782Hf, j == 0, anonymousClass050.A0C)));
        }
        if (!anonymousClass050.A0P || !(c1gb instanceof C49752Hb)) {
            return c49782Hf;
        }
        c49782Hf.A0I(new C49452Fw(new C3TY(), null));
        return c49782Hf;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0023, code lost:
    
        if (r1 == 1) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C2GT A03(C29G c29g) {
        int i;
        if (c29g == null) {
            return null;
        }
        String str = c29g.A0b;
        EnumC51922Rv enumC51922Rv = c29g.A0N;
        String str2 = c29g.A0c;
        String strA0A = c29g.A0A();
        if (str != null && str.length() != 0) {
            if (enumC51922Rv != null) {
                int iOrdinal = enumC51922Rv.ordinal();
                i = 1;
                if (iOrdinal != 0) {
                    i = 2;
                }
                return new C2GT(i, str, str2);
            }
            throw AnonymousClass002.A05(enumC51922Rv, "Unhandled transition key type ", AnonymousClass001.A0k());
        }
        i = 3;
        str = strA0A;
        str2 = null;
        if (str == null) {
            return null;
        }
        return new C2GT(i, str, str2);
    }

    public static final C2Hc A04(C1GB c1gb, C41681s6 c41681s6, C29G c29g, int i) {
        C24750yX.A0G(c41681s6, 0);
        C42051so c42051so = c29g.A0M;
        boolean z = c41681s6.A03.A01.A0T;
        C2Hc c2Hc = new C2Hc();
        c2Hc.A0f = c1gb instanceof C49752Hb;
        String simpleName = c1gb.getSimpleName();
        C24750yX.A0C(simpleName);
        c2Hc.A0V = simpleName;
        c2Hc.A08 = i;
        c2Hc.A0b = z;
        if (c42051so != null) {
            long j = c42051so.A0H;
            if ((j & 8) != 0) {
                c2Hc.A0K = c42051so.A0K;
            }
            if ((j & 16) != 0) {
                c2Hc.A0N = c42051so.A0O;
            }
            if ((j & 131072) != 0) {
                c2Hc.A0L = c42051so.A0M;
            }
            if ((j & 32) != 0) {
                c2Hc.A0O = c42051so.A0Z;
            }
            if ((j & 262144) != 0) {
                c2Hc.A0M = c42051so.A0N;
            }
            if ((j & 1) != 0) {
                c2Hc.A0S = c42051so.A0g;
            }
            if ((j & 274877906944L) != 0) {
                c2Hc.A0R = c42051so.A0d;
            }
            if ((j & 549755813888L) != 0) {
                c2Hc.A0T = c42051so.A0i;
            }
            if ((j & 8589934592L) != 0) {
                c2Hc.A0W = c42051so.A0n;
            }
            if ((j & OdexSchemeArtXdex.STATE_DO_PERIODIC_PGO_COMP_NEEDED) != 0) {
                c2Hc.A05 = c42051so.A05;
                c2Hc.A07 |= 4096;
            }
            if ((j & 134217728) != 0) {
                c2Hc.A06 = c42051so.A06;
                c2Hc.A07 |= Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED;
            }
            if ((j & 268435456) != 0) {
                c2Hc.A0B = c42051so.A07;
                c2Hc.A07 |= Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET;
            }
            if ((j & OdexSchemeArtXdex.STATE_DO_PERIODIC_PGO_COMP_ATTEMPTED) != 0) {
                c2Hc.A0J = c42051so.A0J;
            }
            if ((j & 8796093022208L) != 0) {
                c2Hc.A0P = c42051so.A0b;
            }
            if ((j & OdexSchemeArtXdex.STATE_DO_PERIODIC_PGO_COMP_FINISHED) != 0) {
                c2Hc.A0a = c42051so.A0q;
                c2Hc.A07 |= 128;
            }
            if ((j & 8388608) != 0) {
                c2Hc.A0Z = c42051so.A0p;
                c2Hc.A07 |= 64;
            }
            if ((j & 1073741824) != 0) {
                c2Hc.A0D = c42051so.A08;
                c2Hc.A07 |= 65536;
            }
            Object obj = c42051so.A0l;
            if (obj != null) {
                c2Hc.A0U = obj;
                c2Hc.A07 |= Constants.LOAD_RESULT_PGO;
            }
            SparseArray sparseArrayA00 = c42051so.A0I;
            if (sparseArrayA00 != null) {
                SparseArray sparseArray = c2Hc.A0I;
                if (sparseArray != null) {
                    sparseArrayA00 = AbstractC65222xO.A00(sparseArray, sparseArrayA00);
                }
                c2Hc.A0I = sparseArrayA00;
            }
            String str = c42051so.A0o;
            if (str != null) {
                c2Hc.A0X = str;
            }
            int i2 = c42051so.A0C;
            if (i2 != 0) {
                c2Hc.A0e = i2 == 1;
                c2Hc.A07 |= 256;
            }
            int i3 = c42051so.A0A;
            if (i3 != 0) {
                c2Hc.A0c = i3 == 1;
                c2Hc.A07 |= 512;
            }
            int i4 = c42051so.A0B;
            if (i4 != 0) {
                c2Hc.A0d = i4 == 1;
                c2Hc.A07 |= 1024;
            }
            int i5 = c42051so.A0G;
            if (i5 != 0) {
                c2Hc.A0h = i5 == 1;
                c2Hc.A07 |= EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
            }
            int i6 = c42051so.A0E;
            if (i6 != 0) {
                c2Hc.A0g = i6 == 1;
                c2Hc.A07 |= 131072;
            }
            long j2 = c42051so.A0H;
            if ((j2 & 524288) != 0) {
                float f = c42051so.A04;
                c2Hc.A04 = f;
                int i7 = c2Hc.A07;
                int i8 = i7 | 2;
                if (f == 1.0f) {
                    i8 = i7 & (-3);
                }
                c2Hc.A07 = i8;
            }
            if ((j2 & 1048576) != 0) {
                float f2 = c42051so.A00;
                c2Hc.A00 = f2;
                int i9 = c2Hc.A07;
                int i10 = i9 | 4;
                if (f2 == 1.0f) {
                    i10 = i9 & (-5);
                }
                c2Hc.A07 = i10;
            }
            if ((j2 & 2097152) != 0) {
                float f3 = c42051so.A01;
                c2Hc.A01 = f3;
                int i11 = c2Hc.A07;
                int i12 = i11 | 8;
                if (f3 == 0.0f) {
                    i12 = i11 & (-9);
                }
                c2Hc.A07 = i12;
            }
            if ((j2 & 33554432) != 0) {
                c2Hc.A02 = c42051so.A02;
                c2Hc.A07 |= 16;
            }
            if ((j2 & 67108864) != 0) {
                c2Hc.A03 = c42051so.A03;
                c2Hc.A07 |= 32;
            }
            if ((j2 & 17179869184L) != 0) {
                c2Hc.A0Q = c42051so.A0c;
            }
        }
        if (z || !c2Hc.A0f) {
            c2Hc.A0G = c29g.A0B;
            c2Hc.A0H = c29g.A0C;
        }
        C2GQ c2gq = c29g.A0P;
        c2Hc.A0A = c2gq != null ? c2gq.A00 : c29g.A02();
        c2Hc.A09 = c29g.A04;
        c2Hc.A0F = c29g.A08;
        if ((c29g.A06 & 1073741824) != 0) {
            c2Hc.A0C = c29g.A05;
        } else {
            c2Hc.A0E = c29g.A07;
        }
        c2Hc.A0Y = c29g.A0e;
        return c2Hc;
    }
}
