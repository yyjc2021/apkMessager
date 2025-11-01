package p000X;

import android.util.Pair;
import java.lang.ref.WeakReference;

/* renamed from: X.4Ip */
/* loaded from: classes3.dex */
public abstract class AbstractC90174Ip implements C44F, C4BA {
    public static C89744Gn A05(C1GE c1ge, C44101wk c44101wk, Class cls, String str, Object[] objArr, int i) {
        AbstractC874845h abstractC874845hA0V;
        if (c44101wk == null || (abstractC874845hA0V = c44101wk.A0V()) == null) {
            C2Nt.A00(C0RG.A0C, "SectionContext:NoScopeEventHandler", "Creating event handler without scope.");
            C38397IJu c38397IJu = C38397IJu.A00;
            C24750yX.A0K(c38397IJu, C18M.A00(514));
            return c38397IJu;
        }
        if (cls != abstractC874845hA0V.getClass()) {
            Integer num = C0RG.A01;
            String str2 = abstractC874845hA0V.A0D;
            C2Nt.A00(num, AbstractC10760Rg.A0Z("SectionLifecycle:WrongContextForEventHandler:", str2), String.format("A Event handler from %s was created using a context from %s. Event Handlers must be created using a SectionContext from its Section.", str, str2));
        }
        C89744Gn c89744Gn = new C89744Gn(new C1GF(c44101wk, abstractC874845hA0V), c1ge, objArr, i);
        C45081yT c45081yT = c44101wk.A01;
        if (c45081yT != null && c45081yT.A00 != null && c1ge == C1GE.A03) {
            String strA0O = c44101wk.A0O();
            C45091yU c45091yU = c45081yT.A00;
            if (c45091yU == null) {
                throw AnonymousClass001.A0T(C18M.A00(859));
            }
            c45091yU.A00.add(new Pair(strA0O, c89744Gn));
        }
        return c89744Gn;
    }

    public static C89744Gn A06(C44101wk c44101wk, Class cls, String str) {
        return A05(C1GE.A02, c44101wk, cls, str, null, 1935729872);
    }

    public static C89744Gn A07(C44101wk c44101wk, Class cls, String str) {
        return A05(C1GE.A02, c44101wk, cls, str, null, 1463818325);
    }

    public static C89744Gn A08(C44101wk c44101wk, Class cls, String str) {
        return A05(C1GE.A02, c44101wk, cls, str, null, 1171108835);
    }

    public static C89744Gn A09(C44101wk c44101wk, Class cls, String str) {
        return A05(C1GE.A02, c44101wk, cls, str, null, -680621655);
    }

    public static C89744Gn A0A(C44101wk c44101wk, Class cls, String str) {
        return A05(C1GE.A02, c44101wk, cls, str, null, 947264300);
    }

    public static C89744Gn A0B(C44101wk c44101wk, Class cls, String str) {
        return A05(C1GE.A02, c44101wk, cls, str, null, 851046848);
    }

    public static C89744Gn A0C(C44101wk c44101wk, Class cls, String str) {
        return A05(C1GE.A02, c44101wk, cls, str, null, 239257522);
    }

    public static C89744Gn A0D(C44101wk c44101wk, Class cls, String str, int i) {
        return A05(C1GE.A03, c44101wk, cls, str, null, i);
    }

    public static C89744Gn A0E(C44101wk c44101wk, Class cls, String str, int i) {
        return A05(C1GE.A02, c44101wk, cls, str, null, i);
    }

    public static C89744Gn A0F(C44101wk c44101wk, Class cls, String str, Object[] objArr, int i) {
        return A05(C1GE.A03, c44101wk, cls, str, objArr, i);
    }

    public static C52052Sj A0G(C57162hE c57162hE, C44101wk c44101wk, int i) {
        C52052Sj c52052SjA00;
        if (c44101wk.A0V() != null) {
            C44481xR c44481xR = c44101wk.A02;
            synchronized (c44481xR) {
                c52052SjA00 = c44481xR.A08.A00(c57162hE, i);
            }
            if (c52052SjA00 != null) {
                return c52052SjA00;
            }
        }
        return null;
    }

    public static C52052Sj A0H(AbstractC874845h abstractC874845h, C44101wk c44101wk, int i) {
        String str;
        AbstractC874845h abstractC874845h2;
        String str2 = abstractC874845h.A07;
        C57162hE c57162hE = abstractC874845h.A02;
        C24750yX.A0G(str2, 1);
        WeakReference weakReference = c44101wk.A03;
        if (weakReference == null || (abstractC874845h2 = (AbstractC874845h) weakReference.get()) == null || (str = abstractC874845h2.A06) == null) {
            str = "";
        }
        return new C52052Sj(c57162hE, str, str2, i);
    }

    public static void A0I(C44101wk c44101wk, int i) {
        AbstractC874845h abstractC874845hA0V = c44101wk.A0V();
        C44481xR c44481xR = c44101wk.A02;
        if (abstractC874845hA0V == null || c44481xR == null) {
            return;
        }
        String str = abstractC874845hA0V.A06;
        C44481xR.A05();
        C5RX c5rxA01 = C44481xR.A01(c44481xR, str);
        if (C44481xR.A0L(c5rxA01, i)) {
            C44551xY c44551xY = c44481xR.A0A;
            int i2 = c5rxA01.A00 + i;
            if (C44551xY.A01(c44551xY)) {
                c44551xY.A03.CrK(i2, 0);
            } else {
                C44551xY.A00(c44551xY, i2, 0);
            }
        }
    }

    public static void A0J(C44101wk c44101wk, int i, int i2) {
        AbstractC874845h abstractC874845hA0V = c44101wk.A0V();
        C44481xR c44481xR = c44101wk.A02;
        if (abstractC874845hA0V == null || c44481xR == null) {
            return;
        }
        c44481xR.A0U(abstractC874845hA0V.A06, i, i2);
    }

    public static void A0K(C44101wk c44101wk, Integer num, String str, int i) {
        AbstractC874845h abstractC874845hA0V = c44101wk.A0V();
        C44481xR c44481xR = c44101wk.A02;
        if (abstractC874845hA0V == null || c44481xR == null) {
            return;
        }
        c44481xR.A0T(num, AbstractC10760Rg.A0Z(abstractC874845hA0V.A06, str), i, 0);
    }

    public static void A0L(C44101wk c44101wk, Integer num, Throwable th, boolean z) {
        C89744Gn c89744Gn;
        AbstractC874845h abstractC874845hA0V = c44101wk.A0V();
        if (abstractC874845hA0V == null) {
            return;
        }
        while (true) {
            if (abstractC874845hA0V.A04 != null) {
                c89744Gn = abstractC874845hA0V.A01;
                if (c89744Gn != null) {
                    break;
                } else {
                    abstractC874845hA0V = abstractC874845hA0V.A04;
                }
            } else {
                c89744Gn = c44101wk.A00;
                if (c89744Gn == null) {
                    return;
                }
            }
        }
        C1289465r c1289465r = new C1289465r();
        c1289465r.A02 = z;
        c1289465r.A00 = num;
        c1289465r.A01 = th;
        c89744Gn.A00(c1289465r);
    }

    public static void A0M(C44101wk c44101wk, String str, int i, int i2) {
        AbstractC874845h abstractC874845hA0V = c44101wk.A0V();
        C44481xR c44481xR = c44101wk.A02;
        if (abstractC874845hA0V == null || c44481xR == null) {
            return;
        }
        c44481xR.A0U(AbstractC10760Rg.A0Z(abstractC874845hA0V.A06, str), i, i2);
    }

    public C45111yW A0P(C45111yW c45111yW) {
        return c45111yW;
    }

    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        return null;
    }

    public Object A0R(C52052Sj c52052Sj) {
        return null;
    }

    public Object A0S(AbstractC874845h abstractC874845h) {
        return null;
    }

    public String A0T(C44101wk c44101wk) {
        return null;
    }

    public void A0U(AbstractC64162vT abstractC64162vT, AbstractC64162vT abstractC64162vT2) {
    }

    public void A0V(C45111yW c45111yW) {
    }

    public void A0W(C45181ye c45181ye, AbstractC874845h abstractC874845h, AbstractC874845h abstractC874845h2, C44101wk c44101wk) {
    }

    public void A0X(C45201yg c45201yg, C44101wk c44101wk, int i, int i2, int i3, long j, boolean z, boolean z2) {
    }

    public void A0Y(AbstractC874845h abstractC874845h, AbstractC874845h abstractC874845h2) {
    }

    public void A0Z(C44101wk c44101wk) {
    }

    public void A0a(C44101wk c44101wk) {
    }

    public void A0b(C44101wk c44101wk) {
    }

    public void A0c(C44101wk c44101wk) {
    }

    public void A0d(C44101wk c44101wk) {
    }

    public void A0e(C44101wk c44101wk) {
    }

    public void A0f(C44101wk c44101wk, int i, int i2, int i3, int i4, int i5) {
    }

    public boolean A0g() {
        return false;
    }

    public boolean A0h(AbstractC874845h abstractC874845h, AbstractC874845h abstractC874845h2) {
        if (abstractC874845h != abstractC874845h2) {
            if (abstractC874845h != null) {
                AbstractC64162vT abstractC64162vT = abstractC874845h.A03;
                AbstractC64162vT abstractC64162vT2 = abstractC874845h2 != null ? abstractC874845h2.A03 : null;
                if (!abstractC874845h.A0m(abstractC874845h2, abstractC874845h.A0B) || (abstractC64162vT != null ? abstractC64162vT2 == null || !C82753sd.A06(abstractC64162vT, abstractC64162vT2) : abstractC64162vT2 != null)) {
                }
            }
            return true;
        }
        return false;
    }

    public C45141yZ A0i(C44101wk c44101wk) {
        return null;
    }

    @Override // p000X.C4BA
    public final Object A3h(C52052Sj c52052Sj, Object obj, Object[] objArr) throws Exception {
        try {
            return A0R(c52052Sj);
        } catch (Exception e) {
            C41681s6 c41681s6 = c52052Sj.A00;
            if (c41681s6 != null) {
                throw C82753sd.A00(c41681s6, e);
            }
            throw e;
        }
    }

    @Override // p000X.C44F
    public final Object AOy(C89744Gn c89744Gn, Object obj) throws Exception {
        try {
            return A0Q(c89744Gn, obj);
        } catch (Exception e) {
            C41681s6 c41681s6 = c89744Gn.A00.A00;
            if (c41681s6 != null) {
                throw C82753sd.A00(c41681s6, e);
            }
            throw e;
        }
    }
}
