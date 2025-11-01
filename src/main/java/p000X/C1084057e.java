package p000X;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

/* renamed from: X.57e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1084057e extends AbstractC65082x7 implements Comparable {
    public static final C57f A0B = new C57f(C0RG.A00, "");
    public C1084157g A00;
    public C1084157g A01;
    public C1084157g A02;
    public C1084157g A03;
    public final AbstractC72713Vx A04;
    public final C38981mM A05;
    public final C38981mM A06;
    public final AbstractC63372to A07;
    public final boolean A08;
    public transient C57f A09;
    public transient C57z A0A;

    public C1084057e(C38981mM c38981mM, C1084057e c1084057e) {
        this.A07 = c1084057e.A07;
        this.A04 = c1084057e.A04;
        this.A05 = c1084057e.A05;
        this.A06 = c38981mM;
        this.A01 = c1084057e.A01;
        this.A00 = c1084057e.A00;
        this.A02 = c1084057e.A02;
        this.A03 = c1084057e.A03;
        this.A08 = c1084057e.A08;
    }

    public static int A00(C1084557k c1084557k) {
        String name = c1084557k.A00.getName();
        if (!name.startsWith("get") || name.length() <= 3) {
            return (!name.startsWith("is") || name.length() <= 2) ? 3 : 2;
        }
        return 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private C1084557k A01(C1084557k c1084557k, C1084557k c1084557k2) {
        char c;
        String name;
        char c2;
        Method method = c1084557k.A00;
        Class<?> declaringClass = method.getDeclaringClass();
        Method method2 = c1084557k2.A00;
        Class<?> declaringClass2 = method2.getDeclaringClass();
        if (declaringClass != declaringClass2) {
            if (!declaringClass.isAssignableFrom(declaringClass2)) {
                if (!declaringClass2.isAssignableFrom(declaringClass)) {
                }
            }
        }
        String name2 = method2.getName();
        if (name2.startsWith("set")) {
            c = 1;
            if (name2.length() <= 3) {
            }
            name = method.getName();
            if (name.startsWith("set")) {
                c2 = 1;
                if (name.length() <= 3) {
                }
                if (c != c2) {
                    return c < c2 ? c1084557k2 : c1084557k;
                }
                AbstractC72713Vx abstractC72713Vx = this.A04;
                if (abstractC72713Vx == null) {
                    return null;
                }
                return abstractC72713Vx.A0L(c1084557k, c1084557k2);
            }
            c2 = 2;
            if (c != c2) {
            }
        }
        c = 2;
        name = method.getName();
        if (name.startsWith("set")) {
        }
        c2 = 2;
        if (c != c2) {
        }
    }

    private C57T A02(C1084157g c1084157g) {
        C57T c57t = ((AbstractC65042x3) c1084157g.A02).A00;
        C1084157g c1084157g2 = c1084157g.A01;
        return c1084157g2 != null ? C57T.A00(c57t, A02(c1084157g2)) : c57t;
    }

    public static C57T A03(C1084057e c1084057e, C1084157g[] c1084157gArr, int i) {
        C57T c57tA02 = c1084057e.A02(c1084157gArr[i]);
        do {
            i++;
            if (i >= c1084157gArr.length) {
                return c57tA02;
            }
        } while (c1084157gArr[i] == null);
        return C57T.A00(c57tA02, A03(c1084057e, c1084157gArr, i));
    }

    public static C1084157g A04(C57T c57t, C1084157g c1084157g, C1084057e c1084057e) {
        C3K1 c3k1A09 = ((AbstractC65042x3) c1084157g.A02).A09(c57t);
        C1084157g c1084157g2 = c1084157g.A01;
        if (c1084157g2 != null) {
            c1084157g = c1084157g.A05(A04(c57t, c1084157g2, c1084057e));
        }
        if (c3k1A09 == c1084157g.A02) {
            return c1084157g;
        }
        return new C1084157g(c1084157g.A00, c1084157g.A01, c3k1A09, c1084157g.A04, c1084157g.A05, c1084157g.A03);
    }

    public static Set A05(C1084157g c1084157g, Set set) {
        while (c1084157g != null) {
            if (c1084157g.A04 && c1084157g.A00 != null) {
                if (set == null) {
                    set = AnonymousClass001.A0x();
                }
                set.add(c1084157g.A00);
            }
            c1084157g = c1084157g.A01;
        }
        return set;
    }

    public static void A06(C1084157g c1084157g, C1084057e c1084057e, Collection collection, Map map) {
        for (C1084157g c1084157g2 = c1084157g; c1084157g2 != null; c1084157g2 = c1084157g2.A01) {
            C38981mM c38981mM = c1084157g2.A00;
            if (c1084157g2.A04 && c38981mM != null) {
                C1084057e c1084057e2 = (C1084057e) map.get(c38981mM);
                if (c1084057e2 == null) {
                    c1084057e2 = new C1084057e(c1084057e.A04, c1084057e.A05, c38981mM, c1084057e.A07, c1084057e.A08);
                    map.put(c38981mM, c1084057e2);
                }
                if (c1084157g == c1084057e.A01) {
                    c1084057e2.A01 = c1084157g2.A05(c1084057e2.A01);
                } else if (c1084157g == c1084057e.A02) {
                    c1084057e2.A02 = c1084157g2.A05(c1084057e2.A02);
                } else if (c1084157g == c1084057e.A03) {
                    c1084057e2.A03 = c1084157g2.A05(c1084057e2.A03);
                } else {
                    if (c1084157g != c1084057e.A00) {
                        throw C18P.A0d(c1084057e, "Internal error: mismatched accessors, property: ", AnonymousClass001.A0k());
                    }
                    c1084057e2.A00 = c1084157g2.A05(c1084057e2.A00);
                }
            } else if (c1084157g2.A05) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Conflicting/ambiguous property name definitions (implicit name ");
                C38981mM c38981mM2 = c1084057e.A06;
                C39001mO[] c39001mOArr = C38991mN.A01;
                sbA0k.append(c38981mM2 == null ? "[null]" : C38991mN.A09(c38981mM2._simpleName));
                sbA0k.append("): found multiple explicit names: ");
                sbA0k.append(collection);
                throw C18P.A0d(c1084157g2, ", but also implicit accessor: ", sbA0k);
            }
        }
    }

    public static boolean A07(C1084157g c1084157g) {
        while (c1084157g != null) {
            if (c1084157g.A00 != null && c1084157g.A04) {
                return true;
            }
            c1084157g = c1084157g.A01;
        }
        return false;
    }

    public static boolean A08(C1084157g c1084157g) {
        while (c1084157g != null) {
            if (!c1084157g.A03 && c1084157g.A00 != null && (!c1084157g.A00._simpleName.isEmpty())) {
                return true;
            }
            c1084157g = c1084157g.A01;
        }
        return false;
    }

    public static boolean A09(C1084157g c1084157g) {
        while (c1084157g != null) {
            if (c1084157g.A00 != null && (!c1084157g.A00._simpleName.isEmpty())) {
                return true;
            }
            c1084157g = c1084157g.A01;
        }
        return false;
    }

    @Override // p000X.AbstractC65082x7
    public C38661ln A0A() {
        C3K1 c3k1A0H = A0H();
        if (c3k1A0H == null) {
            c3k1A0H = A0G();
        }
        AbstractC72713Vx abstractC72713Vx = this.A04;
        return abstractC72713Vx == null ? C38661ln.A00 : abstractC72713Vx.A09(c3k1A0H);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0044 A[PHI: r1
      0x0044: PHI (r1v2 X.57f) = (r1v1 X.57f), (r1v6 X.57f) binds: [B:9:0x000d, B:19:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.AbstractC65082x7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C57f A0B() {
        C57f c57f;
        C1084157g c1084157g;
        C1084157g c1084157g2;
        C57f c57f2 = this.A09;
        if (c57f2 != null) {
            if (c57f2 == A0B) {
                return null;
            }
            return c57f2;
        }
        AbstractC72713Vx abstractC72713Vx = this.A04;
        C57f c57fA0E = null;
        if (abstractC72713Vx == null) {
            c57f = A0B;
        } else {
            if (this.A08) {
                c1084157g = this.A02;
            } else {
                C1084157g c1084157g3 = this.A00;
                if (c1084157g3 == null || (c57fA0E = abstractC72713Vx.A0E((AbstractC65042x3) c1084157g3.A02)) == null) {
                    c1084157g = this.A03;
                }
                if (c57fA0E == null) {
                    c57f = c57fA0E;
                }
            }
            if ((c1084157g == null || (c57fA0E = abstractC72713Vx.A0E((AbstractC65042x3) c1084157g.A02)) == null) && (c1084157g2 = this.A01) != null) {
                c57fA0E = abstractC72713Vx.A0E((AbstractC65042x3) c1084157g2.A02);
            }
            if (c57fA0E == null) {
            }
        }
        this.A09 = c57f;
        return c57fA0E;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0010  */
    @Override // p000X.AbstractC65082x7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractC38111ku A0C() {
        C3K1 c3k1A0J;
        C1084557k c1084557kA0I;
        if (this.A08) {
            c3k1A0J = A0H();
            if (c3k1A0J == null) {
                c3k1A0J = A0G();
                if (c3k1A0J == null) {
                    return C38101kt.A05;
                }
            }
        } else {
            c3k1A0J = A0J();
            if (c3k1A0J == null) {
                if (this.A03 != null && (c1084557kA0I = A0I()) != null) {
                    return c1084557kA0I.A0G(0);
                }
                c3k1A0J = A0G();
                if (c3k1A0J == null) {
                    c3k1A0J = A0H();
                    if (c3k1A0J == null) {
                    }
                }
            }
        }
        return c3k1A0J.A04();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f8 A[PHI: r4 r5 r9
      0x00f8: PHI (r4v9 X.1lq) = (r4v3 X.1lq), (r4v4 X.1lq), (r4v4 X.1lq), (r4v2 X.1lq) binds: [B:65:0x00c8, B:80:0x00f4, B:81:0x00f6, B:40:0x0081] A[DONT_GENERATE, DONT_INLINE]
      0x00f8: PHI (r5v10 X.1lq) = (r5v3 X.1lq), (r5v4 X.1lq), (r5v4 X.1lq), (r5v2 X.1lq) binds: [B:65:0x00c8, B:80:0x00f4, B:81:0x00f6, B:40:0x0081] A[DONT_GENERATE, DONT_INLINE]
      0x00f8: PHI (r9v11 X.57z) = (r9v5 X.57z), (r9v7 X.57z), (r9v7 X.57z), (r9v4 X.57z) binds: [B:65:0x00c8, B:80:0x00f4, B:81:0x00f6, B:40:0x0081] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x010a  */
    @Override // p000X.AbstractC65082x7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C57z A0D() {
        C1084157g c1084157g;
        AbstractC65042x3 abstractC65042x3;
        Boolean bool;
        Boolean boolA0T;
        C57z c57zA00 = this.A0A;
        if (c57zA00 == null) {
            boolean z = this.A08;
            if (z) {
                c1084157g = this.A02;
                if (c1084157g == null) {
                    c1084157g = this.A01;
                    if (c1084157g != null) {
                        c57zA00 = C57z.A03;
                        this.A0A = c57zA00;
                    }
                }
                abstractC65042x3 = (AbstractC65042x3) c1084157g.A02;
                if (abstractC65042x3 == null) {
                    AbstractC72713Vx abstractC72713Vx = this.A04;
                    Boolean boolA0W = abstractC72713Vx.A0W(abstractC65042x3);
                    String strA0p = abstractC72713Vx.A0p(abstractC65042x3);
                    Integer numA0a = abstractC72713Vx.A0a(abstractC65042x3);
                    String strA0o = abstractC72713Vx.A0o(abstractC65042x3);
                    if (boolA0W == null && numA0a == null && strA0o == null) {
                        c57zA00 = C57z.A03;
                        if (strA0p != null) {
                            c57zA00 = new C57z(c57zA00._valueNulls, c57zA00._contentNulls, c57zA00.A00, c57zA00._required, c57zA00._index, strA0p, c57zA00._defaultValue);
                        }
                    } else {
                        c57zA00 = C57z.A00(boolA0W, numA0a, strA0p, strA0o);
                    }
                    this.A0A = c57zA00;
                    if (!z) {
                        AbstractC65042x3 abstractC65042x3A0H = A0H();
                        if (abstractC65042x3A0H == null) {
                            abstractC65042x3A0H = A0G();
                        }
                        boolean z2 = true;
                        if (abstractC65042x3A0H != null && (boolA0T = abstractC72713Vx.A0T(abstractC65042x3)) != null) {
                            if (boolA0T.booleanValue()) {
                                c57zA00 = c57zA00.A02(C53856QhQ.A01(abstractC65042x3A0H));
                            }
                            z2 = false;
                        }
                        C38681lp c38681lpA0C = abstractC72713Vx.A0C(abstractC65042x3);
                        EnumC38691lq enumC38691lq = c38681lpA0C._nulls;
                        EnumC38691lq enumC38691lq2 = EnumC38691lq.DEFAULT;
                        if (enumC38691lq == enumC38691lq2) {
                            enumC38691lq = null;
                        }
                        EnumC38691lq enumC38691lq3 = c38681lpA0C._contentNulls;
                        if (enumC38691lq3 == enumC38691lq2) {
                            enumC38691lq3 = null;
                        }
                        if (z2 || enumC38691lq == null || enumC38691lq3 == null) {
                            if (abstractC65042x3 instanceof C1084557k) {
                                AbstractC65052x4 abstractC65052x4 = (AbstractC65052x4) abstractC65042x3;
                                AbstractC38111ku abstractC38111kuA0G = abstractC65052x4.A0F() > 0 ? abstractC65052x4.A0G(0) : abstractC65042x3.A04();
                                Class cls = abstractC38111kuA0G._class;
                                AbstractC63372to abstractC63372to = this.A07;
                                C4UN c4unA03 = abstractC63372to.A03(cls);
                                C38681lp c38681lp = c4unA03._setterInfo;
                                if (c38681lp != null) {
                                    if (enumC38691lq == null && (enumC38691lq = c38681lp._nulls) == enumC38691lq2) {
                                        enumC38691lq = null;
                                    }
                                    if (enumC38691lq3 == null && (enumC38691lq3 = c38681lp._contentNulls) == enumC38691lq2) {
                                        enumC38691lq3 = null;
                                    }
                                }
                                if (z2) {
                                    if (abstractC65042x3A0H != null && (bool = c4unA03._mergeable) != null) {
                                        if (bool.booleanValue()) {
                                            c57zA00 = c57zA00.A02(C53856QhQ.A02(abstractC65042x3A0H));
                                        }
                                        z2 = false;
                                        if (enumC38691lq != null) {
                                        }
                                    }
                                    C38651lm c38651lm = ((C48W) abstractC63372to)._configOverrides;
                                    C38681lp c38681lp2 = c38651lm._defaultSetterInfo;
                                    if (enumC38691lq == null) {
                                        enumC38691lq = null;
                                    }
                                    if (enumC38691lq3 == null) {
                                        enumC38691lq3 = null;
                                    }
                                    if (z2) {
                                    }
                                    if (enumC38691lq == null) {
                                        c57zA00 = c57zA00.A01(enumC38691lq, enumC38691lq3);
                                    }
                                } else if (enumC38691lq != null || enumC38691lq3 == null) {
                                    C38651lm c38651lm2 = ((C48W) abstractC63372to)._configOverrides;
                                    C38681lp c38681lp22 = c38651lm2._defaultSetterInfo;
                                    if (enumC38691lq == null && (enumC38691lq = c38681lp22._nulls) == enumC38691lq2) {
                                        enumC38691lq = null;
                                    }
                                    if (enumC38691lq3 == null && (enumC38691lq3 = c38681lp22._contentNulls) == enumC38691lq2) {
                                        enumC38691lq3 = null;
                                    }
                                    if (z2) {
                                        if (Boolean.TRUE.equals(c38651lm2._defaultMergeable) && abstractC65042x3A0H != null) {
                                            c57zA00 = c57zA00.A02(C53856QhQ.A00(abstractC65042x3A0H));
                                        }
                                    }
                                    if (enumC38691lq == null || enumC38691lq3 != null) {
                                        c57zA00 = c57zA00.A01(enumC38691lq, enumC38691lq3);
                                    }
                                }
                            }
                        }
                    }
                }
                this.A0A = c57zA00;
            } else {
                c1084157g = this.A00;
                if (c1084157g == null && (c1084157g = this.A03) == null && (c1084157g = this.A01) == null) {
                    c1084157g = this.A02;
                    if (c1084157g != null) {
                    }
                }
                abstractC65042x3 = (AbstractC65042x3) c1084157g.A02;
                if (abstractC65042x3 == null) {
                }
                this.A0A = c57zA00;
            }
        }
        return c57zA00;
    }

    @Override // p000X.AbstractC65082x7
    public C38981mM A0E() {
        return this.A06;
    }

    @Override // p000X.AbstractC65082x7
    public C38981mM A0F() {
        A0V();
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0043  */
    @Override // p000X.AbstractC65082x7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C57W A0G() {
        C1084157g c1084157g = this.A01;
        if (c1084157g == null) {
            return null;
        }
        C57W c57w = (C57W) c1084157g.A02;
        for (C1084157g c1084157g2 = c1084157g.A01; c1084157g2 != null; c1084157g2 = c1084157g2.A01) {
            C57W c57w2 = (C57W) c1084157g2.A02;
            Class<?> declaringClass = c57w.A00.getDeclaringClass();
            Class<?> declaringClass2 = c57w2.A00.getDeclaringClass();
            if (declaringClass == declaringClass2) {
                boolean zIsStatic = Modifier.isStatic(c57w.A03());
                if (zIsStatic == Modifier.isStatic(c57w2.A03())) {
                    throw AnonymousClass001.A0L(AbstractC10760Rg.A13("Multiple fields representing property \"", A0M(), "\": ", c57w.A0C(), " vs ", c57w2.A0C()));
                }
                if (zIsStatic) {
                    c57w = c57w2;
                }
            } else if (!declaringClass.isAssignableFrom(declaringClass2)) {
                if (declaringClass2.isAssignableFrom(declaringClass)) {
                    continue;
                }
            }
        }
        return c57w;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004c  */
    @Override // p000X.AbstractC65082x7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1084557k A0H() {
        C1084157g c1084157g = this.A02;
        if (c1084157g == null) {
            return null;
        }
        C1084157g c1084157g2 = c1084157g.A01;
        if (c1084157g2 != null) {
            do {
                Class<?> declaringClass = ((C1084557k) c1084157g.A02).A00.getDeclaringClass();
                C1084557k c1084557k = (C1084557k) c1084157g2.A02;
                Class<?> declaringClass2 = c1084557k.A00.getDeclaringClass();
                if (declaringClass == declaringClass2) {
                    int iA00 = A00(c1084557k);
                    C1084557k c1084557k2 = (C1084557k) c1084157g.A02;
                    int iA002 = A00(c1084557k2);
                    if (iA00 == iA002) {
                        throw AnonymousClass001.A0L(AbstractC10760Rg.A13("Conflicting getter definitions for property \"", A0M(), "\": ", c1084557k2.A0C(), " vs ", c1084557k.A0C()));
                    }
                    if (iA00 < iA002) {
                        c1084157g = c1084157g2;
                    }
                    c1084157g2 = c1084157g2.A01;
                } else {
                    if (!declaringClass.isAssignableFrom(declaringClass2)) {
                        if (!declaringClass2.isAssignableFrom(declaringClass)) {
                        }
                    }
                    c1084157g2 = c1084157g2.A01;
                }
            } while (c1084157g2 != null);
            this.A02 = c1084157g.A02();
        }
        return (C1084557k) c1084157g.A02;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x007e A[EDGE_INSN: B:31:0x007e->B:30:0x007e BREAK  A[LOOP:0: B:11:0x0011->B:33:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[LOOP:0: B:11:0x0011->B:33:?, LOOP_END, SYNTHETIC] */
    @Override // p000X.AbstractC65082x7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1084557k A0I() {
        C1084157g c1084157g = this.A03;
        if (c1084157g == null) {
            return null;
        }
        C1084157g c1084157g2 = c1084157g.A01;
        if (c1084157g2 != null) {
            while (true) {
                Object obj = c1084157g.A02;
                C1084557k c1084557kA01 = A01((C1084557k) obj, (C1084557k) c1084157g2.A02);
                if (c1084557kA01 == obj) {
                    c1084157g2 = c1084157g2.A01;
                    if (c1084157g2 != null) {
                        break;
                    }
                } else if (c1084557kA01 == c1084157g2.A02) {
                    c1084157g = c1084157g2;
                    c1084157g2 = c1084157g2.A01;
                    if (c1084157g2 != null) {
                    }
                } else {
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    arrayListA0t.add(c1084157g.A02);
                    loop1: while (true) {
                        arrayListA0t.add(c1084157g2.A02);
                        while (true) {
                            c1084157g2 = c1084157g2.A01;
                            if (c1084157g2 == null) {
                                break loop1;
                            }
                            Object obj2 = c1084157g.A02;
                            C1084557k c1084557kA012 = A01((C1084557k) obj2, (C1084557k) c1084157g2.A02);
                            if (c1084557kA012 != obj2) {
                                if (c1084557kA012 == c1084157g2.A02) {
                                    arrayListA0t.clear();
                                    c1084157g = c1084157g2;
                                }
                            }
                        }
                    }
                    if (!arrayListA0t.isEmpty()) {
                        throw C18O.A0T("Conflicting setter definitions for property \"%s\": %s", new Object[]{A0M(), arrayListA0t.stream().map(new Function() { // from class: X.7eo
                            @Override // java.util.function.Function
                            public final Object apply(Object obj3) {
                                return ((AbstractC65042x3) obj3).A0C();
                            }
                        }).collect(Collectors.joining(" vs "))});
                    }
                }
            }
            this.A03 = c1084157g.A02();
        }
        return (C1084557k) c1084157g.A02;
    }

    @Override // p000X.AbstractC65082x7
    public C1085257t A0J() {
        C1084157g c1084157g = this.A00;
        if (c1084157g == null) {
            return null;
        }
        do {
            C1085257t c1085257t = (C1085257t) c1084157g.A02;
            if (c1085257t._owner instanceof C1084857o) {
                return c1085257t;
            }
            c1084157g = c1084157g.A01;
        } while (c1084157g != null);
        return (C1085257t) c1084157g.A02;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0042, code lost:
    
        if (r1 == null) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x001d A[PHI: r1
      0x001d: PHI (r1v7 X.3LL) = (r1v6 X.3LL), (r1v11 X.3LL) binds: [B:7:0x000b, B:11:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.AbstractC65082x7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C3LL A0K() {
        C1084157g c1084157g;
        AbstractC72713Vx abstractC72713Vx = this.A04;
        C3LL c3llA0M = null;
        if (abstractC72713Vx != null) {
            if (this.A08) {
                c1084157g = this.A02;
            } else {
                C1084157g c1084157g2 = this.A00;
                if (c1084157g2 != null) {
                    C3K1 c3k1 = (C3K1) c1084157g2.A02;
                    c3llA0M = abstractC72713Vx.A0M(c3k1);
                    if (c3llA0M != null) {
                        c3llA0M = abstractC72713Vx.A0N(c3k1, c3llA0M);
                    }
                }
                c1084157g = this.A03;
            }
            if (c1084157g == null) {
                C1084157g c1084157g3 = this.A01;
                if (c1084157g3 != null) {
                    C3K1 c3k12 = (C3K1) c1084157g3.A02;
                    C3LL c3llA0M2 = abstractC72713Vx.A0M(c3k12);
                    return c3llA0M2 != null ? abstractC72713Vx.A0N(c3k12, c3llA0M2) : c3llA0M2;
                }
            } else {
                C3K1 c3k13 = (C3K1) c1084157g.A02;
                c3llA0M = abstractC72713Vx.A0M(c3k13);
                if (c3llA0M != null) {
                    c3llA0M = abstractC72713Vx.A0N(c3k13, c3llA0M);
                }
                if (c3llA0M == null) {
                }
            }
        }
        return c3llA0M;
    }

    @Override // p000X.AbstractC65082x7
    public Class A0L() {
        return A0C()._class;
    }

    @Override // p000X.AbstractC65082x7
    public String A0M() {
        C38981mM c38981mM = this.A06;
        if (c38981mM == null) {
            return null;
        }
        return c38981mM._simpleName;
    }

    @Override // p000X.AbstractC65082x7
    public List A0N() {
        List listA0r;
        AbstractC65042x3 abstractC65042x3A0V = A0V();
        return (abstractC65042x3A0V == null || (listA0r = this.A04.A0r(abstractC65042x3A0V)) == null) ? Collections.emptyList() : listA0r;
    }

    @Override // p000X.AbstractC65082x7
    public boolean A0O() {
        if (this.A00 != null || this.A03 != null) {
            return true;
        }
        for (C1084157g c1084157g = this.A01; c1084157g != null; c1084157g = c1084157g.A01) {
            if (c1084157g.A05) {
                return true;
            }
        }
        return false;
    }

    @Override // p000X.AbstractC65082x7
    public boolean A0P() {
        return this.A00 != null;
    }

    @Override // p000X.AbstractC65082x7
    public boolean A0Q() {
        return this.A01 != null;
    }

    @Override // p000X.AbstractC65082x7
    public boolean A0R() {
        return this.A03 != null;
    }

    @Override // p000X.AbstractC65082x7
    public boolean A0S() {
        return A09(this.A01) || A09(this.A02) || A09(this.A03) || A07(this.A00);
    }

    @Override // p000X.AbstractC65082x7
    public boolean A0T() {
        C1084157g c1084157g;
        C1084157g c1084157g2;
        AbstractC72713Vx abstractC72713Vx = this.A04;
        Boolean boolA0X = null;
        if (abstractC72713Vx == null) {
            return false;
        }
        if (!this.A08) {
            C1084157g c1084157g3 = this.A00;
            if (c1084157g3 == null || (boolA0X = abstractC72713Vx.A0X((AbstractC65042x3) c1084157g3.A02)) == null) {
                c1084157g = this.A03;
            }
            return boolA0X != null && boolA0X.booleanValue();
        }
        c1084157g = this.A02;
        if ((c1084157g == null || (boolA0X = abstractC72713Vx.A0X((AbstractC65042x3) c1084157g.A02)) == null) && (c1084157g2 = this.A01) != null) {
            boolA0X = abstractC72713Vx.A0X((AbstractC65042x3) c1084157g2.A02);
        }
        if (boolA0X != null) {
            return false;
        }
    }

    @Override // p000X.AbstractC65082x7
    public Class[] A0U() {
        C1084157g c1084157g;
        C1084157g c1084157g2;
        AbstractC72713Vx abstractC72713Vx = this.A04;
        Class[] clsArrA0y = null;
        if (abstractC72713Vx != null) {
            if (this.A08) {
                c1084157g = this.A02;
            } else {
                C1084157g c1084157g3 = this.A00;
                if (c1084157g3 == null || (clsArrA0y = abstractC72713Vx.A0y((C3K1) c1084157g3.A02)) == null) {
                    c1084157g = this.A03;
                }
            }
            if ((c1084157g == null || (clsArrA0y = abstractC72713Vx.A0y((C3K1) c1084157g.A02)) == null) && (c1084157g2 = this.A01) != null) {
                return abstractC72713Vx.A0y((C3K1) c1084157g2.A02);
            }
        }
        return clsArrA0y;
    }

    public AbstractC65042x3 A0V() {
        if (!this.A08) {
            C1085257t c1085257tA0J = A0J();
            if (c1085257tA0J != null) {
                return c1085257tA0J;
            }
            C1084557k c1084557kA0I = A0I();
            if (c1084557kA0I != null) {
                return c1084557kA0I;
            }
            C57W c57wA0G = A0G();
            if (c57wA0G != null) {
                return c57wA0G;
            }
        }
        C1084557k c1084557kA0H = A0H();
        return c1084557kA0H == null ? A0G() : c1084557kA0H;
    }

    public Set A0W() {
        Set setA05 = null;
        C1084157g c1084157g = this.A01;
        C1084157g c1084157g2 = c1084157g;
        while (true) {
            if (c1084157g2 == null) {
                break;
            }
            if (c1084157g2.A04) {
                setA05 = A05(c1084157g, null);
                break;
            }
            c1084157g2 = c1084157g2.A01;
        }
        C1084157g c1084157g3 = this.A02;
        C1084157g c1084157g4 = c1084157g3;
        while (true) {
            if (c1084157g4 == null) {
                break;
            }
            if (c1084157g4.A04) {
                setA05 = A05(c1084157g3, setA05);
                break;
            }
            c1084157g4 = c1084157g4.A01;
        }
        C1084157g c1084157g5 = this.A03;
        C1084157g c1084157g6 = c1084157g5;
        while (true) {
            if (c1084157g6 == null) {
                break;
            }
            if (c1084157g6.A04) {
                setA05 = A05(c1084157g5, setA05);
                break;
            }
            c1084157g6 = c1084157g6.A01;
        }
        C1084157g c1084157g7 = this.A00;
        C1084157g c1084157g8 = c1084157g7;
        while (true) {
            if (c1084157g8 == null) {
                break;
            }
            if (c1084157g8.A04) {
                setA05 = A05(c1084157g7, setA05);
                break;
            }
            c1084157g8 = c1084157g8.A01;
        }
        return setA05 == null ? Collections.emptySet() : setA05;
    }

    public void A0X() {
        C1084157g c1084157gA01 = this.A01;
        if (c1084157gA01 != null) {
            c1084157gA01 = c1084157gA01.A01();
        }
        this.A01 = c1084157gA01;
        C1084157g c1084157gA012 = this.A02;
        if (c1084157gA012 != null) {
            c1084157gA012 = c1084157gA012.A01();
        }
        this.A02 = c1084157gA012;
        C1084157g c1084157gA013 = this.A03;
        if (c1084157gA013 != null) {
            c1084157gA013 = c1084157gA013.A01();
        }
        this.A03 = c1084157gA013;
        C1084157g c1084157gA014 = this.A00;
        if (c1084157gA014 != null) {
            c1084157gA014 = c1084157gA014.A01();
        }
        this.A00 = c1084157gA014;
    }

    public void A0Y(C1084057e c1084057e) {
        C1084157g c1084157gA04 = this.A01;
        C1084157g c1084157g = c1084057e.A01;
        if (c1084157gA04 != null) {
            if (c1084157g != null) {
                c1084157gA04 = c1084157gA04.A04(c1084157g);
            }
            c1084157g = c1084157gA04;
        }
        this.A01 = c1084157g;
        C1084157g c1084157gA042 = this.A00;
        C1084157g c1084157g2 = c1084057e.A00;
        if (c1084157gA042 != null) {
            if (c1084157g2 != null) {
                c1084157gA042 = c1084157gA042.A04(c1084157g2);
            }
            c1084157g2 = c1084157gA042;
        }
        this.A00 = c1084157g2;
        C1084157g c1084157gA043 = this.A02;
        C1084157g c1084157g3 = c1084057e.A02;
        if (c1084157gA043 != null) {
            if (c1084157g3 != null) {
                c1084157gA043 = c1084157gA043.A04(c1084157g3);
            }
            c1084157g3 = c1084157gA043;
        }
        this.A02 = c1084157g3;
        C1084157g c1084157gA044 = this.A03;
        C1084157g c1084157g4 = c1084057e.A03;
        if (c1084157gA044 != null) {
            if (c1084157g4 != null) {
                c1084157gA044 = c1084157gA044.A04(c1084157g4);
            }
            c1084157g4 = c1084157gA044;
        }
        this.A03 = c1084157g4;
    }

    public boolean A0Z() {
        for (C1084157g c1084157g = this.A01; c1084157g != null; c1084157g = c1084157g.A01) {
            if (c1084157g.A03) {
                return true;
            }
        }
        for (C1084157g c1084157g2 = this.A02; c1084157g2 != null; c1084157g2 = c1084157g2.A01) {
            if (c1084157g2.A03) {
                return true;
            }
        }
        for (C1084157g c1084157g3 = this.A03; c1084157g3 != null; c1084157g3 = c1084157g3.A01) {
            if (c1084157g3.A03) {
                return true;
            }
        }
        for (C1084157g c1084157g4 = this.A00; c1084157g4 != null; c1084157g4 = c1084157g4.A01) {
            if (c1084157g4.A03) {
                return true;
            }
        }
        return false;
    }

    public boolean A0a() {
        for (C1084157g c1084157g = this.A01; c1084157g != null; c1084157g = c1084157g.A01) {
            if (c1084157g.A05) {
                return true;
            }
        }
        for (C1084157g c1084157g2 = this.A02; c1084157g2 != null; c1084157g2 = c1084157g2.A01) {
            if (c1084157g2.A05) {
                return true;
            }
        }
        for (C1084157g c1084157g3 = this.A03; c1084157g3 != null; c1084157g3 = c1084157g3.A01) {
            if (c1084157g3.A05) {
                return true;
            }
        }
        for (C1084157g c1084157g4 = this.A00; c1084157g4 != null; c1084157g4 = c1084157g4.A01) {
            if (c1084157g4.A05) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        C1084057e c1084057e = (C1084057e) obj;
        C1084157g c1084157g = this.A00;
        C1084157g c1084157g2 = c1084057e.A00;
        if (c1084157g != null) {
            if (c1084157g2 == null) {
                return -1;
            }
        } else if (c1084157g2 != null) {
            return 1;
        }
        return A0M().compareTo(c1084057e.A0M());
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("[Property '");
        sbA0k.append(this.A06);
        sbA0k.append("'; ctors: ");
        sbA0k.append(this.A00);
        sbA0k.append(", field(s): ");
        sbA0k.append(this.A01);
        sbA0k.append(", getter(s): ");
        sbA0k.append(this.A02);
        sbA0k.append(", setter(s): ");
        sbA0k.append(this.A03);
        return AnonymousClass001.A0e("]", sbA0k);
    }

    public C1084057e(AbstractC72713Vx abstractC72713Vx, C38981mM c38981mM, C38981mM c38981mM2, AbstractC63372to abstractC63372to, boolean z) {
        this.A07 = abstractC63372to;
        this.A04 = abstractC72713Vx;
        this.A05 = c38981mM;
        this.A06 = c38981mM2;
        this.A08 = z;
    }
}
