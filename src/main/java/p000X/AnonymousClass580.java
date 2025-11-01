package p000X;

import java.lang.reflect.Member;
import java.util.HashMap;

/* renamed from: X.580, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass580 {
    public static final String[] A09 = {"default", "from-String", "from-int", "from-long", "from-big-integer", "from-double", "from-big-decimal", "from-boolean", "delegate", "property-based", "array-delegate"};
    public AnonymousClass581[] A02;
    public AnonymousClass581[] A03;
    public AnonymousClass581[] A04;
    public final C38421lP A05;
    public final boolean A06;
    public final boolean A07;
    public final AbstractC65052x4[] A08 = new AbstractC65052x4[11];
    public int A00 = 0;
    public boolean A01 = false;

    public AnonymousClass580(AbstractC63372to abstractC63372to, C38421lP c38421lP) {
        this.A05 = c38421lP;
        this.A06 = abstractC63372to.A07();
        this.A07 = abstractC63372to.A09(EnumC38841m5.A0L);
    }

    public static AbstractC38111ku A00(C4MV c4mv, AnonymousClass580 anonymousClass580, AbstractC65052x4 abstractC65052x4, AnonymousClass581[] anonymousClass581Arr) {
        if (!anonymousClass580.A01 || abstractC65052x4 == null) {
            return null;
        }
        int i = 0;
        if (anonymousClass581Arr != null) {
            int length = anonymousClass581Arr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                if (anonymousClass581Arr[i2] == null) {
                    i = i2;
                    break;
                }
                i2++;
            }
        }
        AbstractC63372to abstractC63372to = c4mv._config;
        AbstractC38111ku abstractC38111kuA0G = abstractC65052x4.A0G(i);
        AbstractC72713Vx abstractC72713VxA02 = abstractC63372to.A02();
        if (abstractC72713VxA02 == null) {
            return abstractC38111kuA0G;
        }
        C1085257t c1085257tA0H = abstractC65052x4.A0H(i);
        Object objA0e = abstractC72713VxA02.A0e(c1085257tA0H);
        return objA0e != null ? abstractC38111kuA0G.A0O(c4mv.A0K(objA0e)) : abstractC72713VxA02.A0F(abstractC38111kuA0G, abstractC63372to, c1085257tA0H);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x007a, code lost:
    
        if ("valueOf".equals(r4.A06()) != false) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A01(AnonymousClass580 anonymousClass580, AbstractC65052x4 abstractC65052x4, int i, boolean z) {
        int i2 = 1 << i;
        anonymousClass580.A01 = true;
        AbstractC65052x4[] abstractC65052x4Arr = anonymousClass580.A08;
        AbstractC65052x4 abstractC65052x42 = abstractC65052x4Arr[i];
        if (abstractC65052x42 != null) {
            if ((anonymousClass580.A00 & i2) != 0) {
                if (z) {
                }
                return false;
            }
            if (!z) {
            }
            if (abstractC65052x42.getClass() == abstractC65052x4.getClass()) {
                Class clsA0I = abstractC65052x42.A0I(0);
                Class<?> clsA0I2 = abstractC65052x4.A0I(0);
                if (clsA0I == clsA0I2) {
                    Class clsA0A = abstractC65052x4.A0A();
                    C39001mO[] c39001mOArr = C38991mN.A01;
                    if (Enum.class.isAssignableFrom(clsA0A) && "valueOf".equals(abstractC65052x4.A06())) {
                        return false;
                    }
                    if (Enum.class.isAssignableFrom(abstractC65052x42.A0A())) {
                    }
                    throw C18O.A0T("Conflicting %s creators: already had %s creator %s, encountered another: %s", new Object[]{A09[i], !z ? "explicitly marked" : "implicitly discovered", abstractC65052x42, abstractC65052x4});
                }
                if (!clsA0I2.isAssignableFrom(clsA0I)) {
                    if (!clsA0I.isAssignableFrom(clsA0I2)) {
                        if (clsA0I.isPrimitive() != clsA0I2.isPrimitive()) {
                            if (clsA0I.isPrimitive()) {
                                return false;
                            }
                        }
                        throw C18O.A0T("Conflicting %s creators: already had %s creator %s, encountered another: %s", new Object[]{A09[i], !z ? "explicitly marked" : "implicitly discovered", abstractC65052x42, abstractC65052x4});
                    }
                }
                return false;
            }
        }
        if (z) {
            anonymousClass580.A00 |= i2;
        }
        if (abstractC65052x4 != null && anonymousClass580.A06) {
            C38991mN.A0J((Member) abstractC65052x4.A08(), anonymousClass580.A07);
        }
        abstractC65052x4Arr[i] = abstractC65052x4;
        return true;
    }

    public void A02(AbstractC65052x4 abstractC65052x4, AnonymousClass581[] anonymousClass581Arr) {
        Integer numValueOf;
        Object objPut;
        if (A01(this, abstractC65052x4, 9, true)) {
            int length = anonymousClass581Arr.length;
            if (length > 1) {
                HashMap mapA0w = AnonymousClass001.A0w();
                int i = 0;
                do {
                    String str = anonymousClass581Arr[i]._propName._simpleName;
                    if ((!str.isEmpty() || anonymousClass581Arr[i].A0E() == null) && (objPut = mapA0w.put(str, (numValueOf = Integer.valueOf(i)))) != null) {
                        throw C18O.A0T("Duplicate creator property \"%s\" (index %s vs %d) for type %s ", new Object[]{str, objPut, numValueOf, C38991mN.A06(this.A05.A05._class)});
                    }
                    i++;
                } while (i < length);
            }
            this.A04 = anonymousClass581Arr;
        }
    }

    public void A03(AbstractC65052x4 abstractC65052x4, AnonymousClass581[] anonymousClass581Arr, int i, boolean z) {
        if (abstractC65052x4.A0G(i).A0X()) {
            if (A01(this, abstractC65052x4, 10, z)) {
                this.A02 = anonymousClass581Arr;
            }
        } else if (A01(this, abstractC65052x4, 8, z)) {
            this.A03 = anonymousClass581Arr;
        }
    }
}
