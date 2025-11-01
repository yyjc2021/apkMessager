package p000X;

import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0Sk */
/* loaded from: classes.dex */
public final class C11000Sk implements InterfaceC10960Sg {
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public C56373S3s A04;
    public C57296Skj A05;
    public U5y A06;
    public C10990Sj A07;
    public THR A08;
    public C58604TZc A09;
    public C57093Sdk A0A;
    public TH6 A0B;
    public TH6 A0C;
    public TH6 A0D;
    public UE0 A0E;
    public UE0 A0F;
    public THU A0G;
    public TsZ A0H;
    public TsZ A0I;
    public TWI A0J;
    public C56397S4r A0K;
    public C56397S4r A0L;
    public C56397S4r A0M;
    public TUs A0N;
    public C56398S4s A0O;
    public C59844Tyb A0P;
    public ArrayList A0Q;
    public ArrayList A0R;
    public List A0S;
    public Set A0T;
    public InterfaceC09530Lf A0U;
    public boolean A0V;
    public boolean A0W;
    public boolean A0X;
    public boolean A0Y;
    public boolean A0Z;
    public boolean A0a;
    public boolean A0b;
    public boolean A0c;
    public int A0d;
    public int A0e;
    public int A0f;
    public C56371S3q A0g;
    public THQ A0h;
    public U63 A0i;
    public int[] A0j;

    public static final Integer A0D(THR thr, THU thu, int i, int i2) {
        Integer numA0D;
        C10970Sh c10970Sh;
        while (i < i2) {
            int[] iArr = thu.A09;
            int i3 = iArr[(i * 5) + 3] + i;
            if (thu.A0e(i) && iArr[i * 5] == 206 && C24750yX.areEqual(thu.A0K(i), AbstractC11020Sm.A04)) {
                Object objA0M = thu.A0M(i, 0);
                if ((objA0M instanceof C10970Sh) && (c10970Sh = (C10970Sh) objA0M) != null && C24750yX.areEqual(c10970Sh.A00, thr)) {
                    return Integer.valueOf(i);
                }
            }
            if (thu.A0d(i) && (numA0D = A0D(thr, thu, i + 1, i3)) != null) {
                return numA0D;
            }
            i = i3;
        }
        return null;
    }

    public static /* synthetic */ List A0N(TWI twi) {
        return AbstractC57381SmL.A00(twi, null, twi.A00);
    }

    private final void A0R() {
        this.A0j = null;
        this.A0g = null;
    }

    private final void A0T() {
        A0p(this, false);
        this.A08.A0C();
        A0p(this, false);
        this.A0N.A0A();
        A0V();
        this.A0G.A0P();
        this.A0Z = this.A0D.A02() != 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A0a() {
        this.A0f = 0;
        this.A0G = this.A0I.A00();
        A0o(this, null, null, 100, 0);
        THR thr = this.A08;
        thr.A0D();
        UE0 ue0A0A = thr.A0A();
        this.A0D.A04(this.A0Z ? 1 : 0);
        this.A0Z = AEg(ue0A0A);
        this.A0E = null;
        if (!this.A0V) {
            this.A0V = thr.A0M();
        }
        if (!this.A0b) {
            boolean zA0N = thr.A0N();
            this.A0b = zA0N;
            if (zA0N) {
                AbstractC57231SjI abstractC57231SjIA00 = AbstractC58479TIj.A00();
                C24750yX.A0K(abstractC57231SjIA00, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
                ue0A0A = ue0A0A.CkI(abstractC57231SjIA00, new C58624TZx(A0x()));
            }
        }
        this.A0F = ue0A0A;
        Set set = (Set) TUZ.A05(AbstractC58480TIk.A00(), ue0A0A);
        if (set != null) {
            set.add(Afd());
            thr.A0K(set);
        }
        long jA08 = thr.A08();
        A0o(this, null, null, (int) (jA08 ^ (jA08 >>> 32)), 0);
    }

    public static final void A0k(C11000Sk c11000Sk) {
        c11000Sk.A0h = null;
        c11000Sk.A0e = 0;
        c11000Sk.A01 = 0;
        c11000Sk.A03 = 0L;
        c11000Sk.A0Y = false;
        c11000Sk.A0N.A0F();
        c11000Sk.A0Q.clear();
        c11000Sk.A0R();
    }

    @Override // p000X.InterfaceC10960Sg
    public void ARK() {
        A0p(this, false);
        C58610TZj c58610TZjA0w = A0w();
        if (c58610TZjA0w == null || !c58610TZjA0w.A0P()) {
            return;
        }
        c58610TZjA0w.A06();
    }

    @Override // p000X.InterfaceC10960Sg
    public void ARP() {
        A0p(this, true);
    }

    @Override // p000X.InterfaceC10960Sg
    public void ARQ() {
        A0p(this, false);
    }

    @Override // p000X.InterfaceC10960Sg
    public boolean D7k(int i, boolean z) {
        return ((i & 1) == 0 && (this.A0W || this.A0a)) || z || !BEM();
    }

    @Override // p000X.InterfaceC10960Sg
    public void DBz() {
        A0o(this, null, null, -127, 0);
    }

    @Override // p000X.InterfaceC10960Sg
    public void DCi() {
        A0o(this, null, null, AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS, 2);
        this.A0Y = true;
    }

    private final int A00(int i) {
        THU thu = this.A0G;
        int i2 = 0;
        for (int iA0E = thu.A0E(i) + 1; iA0E < i; iA0E += thu.A0C(iA0E)) {
            if (!thu.A0f(iA0E)) {
                i2++;
            }
        }
        return i2;
    }

    private final int A01(int i) {
        int i2;
        if (i >= 0) {
            int[] iArr = this.A0j;
            return (iArr == null || (i2 = iArr[i]) < 0) ? this.A0G.A0D(i) : i2;
        }
        C56371S3q c56371S3q = this.A0g;
        if (c56371S3q == null || !c56371S3q.A05(i)) {
            return 0;
        }
        return c56371S3q.A04(i);
    }

    private final int A02(int i, int i2, int i3, int i4) {
        THU thu = this.A0G;
        int iA0E = thu.A0E(i2);
        while (iA0E != i3 && !thu.A0g(iA0E)) {
            iA0E = thu.A0E(iA0E);
        }
        if (thu.A0g(iA0E)) {
            i4 = 0;
        }
        if (iA0E != i2) {
            int iA01 = (A01(iA0E) - this.A0G.A0D(i2)) + i4;
            loop1: while (i4 < iA01 && iA0E != i) {
                iA0E++;
                while (iA0E < i) {
                    THU thu2 = this.A0G;
                    int iA0C = thu2.A0C(iA0E) + iA0E;
                    if (i >= iA0C) {
                        i4 += thu2.A0g(iA0E) ? 1 : A01(iA0E);
                        iA0E = iA0C;
                    }
                }
                break loop1;
            }
        }
        return i4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:85:0x0098, code lost:
    
        if (r5.A0g(r9) != false) goto L89;
     */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0079 A[PHI: r1
      0x0079: PHI (r1v2 boolean) = (r1v0 boolean), (r1v3 boolean) binds: [B:82:0x0091, B:75:0x0077] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x008a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int A03(C11000Sk c11000Sk, int i, int i2, int i3, boolean z) {
        boolean z2;
        int i4;
        C10970Sh c10970Sh;
        THU thu = c11000Sk.A0G;
        if (thu.A0e(i2)) {
            int iA0B = thu.A0B(i2);
            Object objA0K = thu.A0K(i2);
            if (iA0B != 126665345 && iA0B == 206 && C24750yX.areEqual(objA0K, AbstractC11020Sm.A04)) {
                Object objA0M = thu.A0M(i2, 0);
                if ((objA0M instanceof C10970Sh) && (c10970Sh = (C10970Sh) objA0M) != null) {
                    for (C11000Sk c11000Sk2 : c10970Sh.A00().A0O()) {
                        c11000Sk2.A0Z();
                        c11000Sk.A08.A0H(c11000Sk2.A0v());
                    }
                }
            }
            return thu.A0D(i2);
        }
        if (thu.A0d(i2)) {
            int iA0C = thu.A0C(i2) + i2;
            int iA03 = 0;
            for (int iA0C2 = i2 + 1; iA0C2 < iA0C; iA0C2 += thu.A0C(iA0C2)) {
                boolean zA0g = thu.A0g(iA0C2);
                if (zA0g) {
                    TUs tUs = c11000Sk.A0N;
                    tUs.A09();
                    tUs.A0U(thu.A0L(iA0C2));
                } else {
                    z2 = false;
                    if (!z) {
                        i4 = i3 + iA03;
                    }
                    iA03 += A03(c11000Sk, i, iA0C2, i4, z2);
                    if (!zA0g) {
                        TUs tUs2 = c11000Sk.A0N;
                        tUs2.A09();
                        tUs2.A0C();
                    }
                }
                z2 = true;
                i4 = 0;
                if (!zA0g) {
                }
                iA03 += A03(c11000Sk, i, iA0C2, i4, z2);
                if (!zA0g) {
                }
            }
            if (!thu.A0g(i2)) {
                return iA03;
            }
        }
        return 1;
    }

    private final long A05(int i, long j, int i2) {
        long jRotateLeft = 0;
        int i3 = 3;
        int i4 = 0;
        while (i >= 0) {
            if (i != i2) {
                int iA04 = A04(this.A0G, i);
                if (iA04 == 126665345) {
                    j = 126665345;
                } else {
                    jRotateLeft = (jRotateLeft ^ Long.rotateLeft(iA04, i3)) ^ Long.rotateLeft(this.A0G.A0f(i) ? 0 : A00(i), i4);
                    i3 = (i3 + 6) % 64;
                    i4 = (i4 + 6) % 64;
                    i = this.A0G.A0E(i);
                }
            }
            return Long.rotateLeft(j, i4) ^ jRotateLeft;
        }
        return jRotateLeft;
    }

    private final C57296Skj A06() {
        int i;
        int i2;
        if (this.A0W) {
            TWI twi = this.A0J;
            if (!AbstractC11020Sm.A0L(twi)) {
                return null;
            }
            int iA0L = twi.A0L() - 1;
            int iA0O = twi.A0O(iA0L);
            while (true) {
                i2 = iA0L;
                iA0L = iA0O;
                if (iA0O == twi.A0M() || iA0O < 0) {
                    break;
                }
                iA0O = twi.A0O(iA0O);
            }
            return twi.A0P(i2);
        }
        THU thu = this.A0G;
        if (!AbstractC11020Sm.A0K(thu)) {
            return null;
        }
        int iA02 = thu.A02() - 1;
        int iA0E = thu.A0E(iA02);
        while (true) {
            i = iA02;
            iA02 = iA0E;
            if (iA0E == thu.A06() || iA0E < 0) {
                break;
            }
            iA0E = thu.A0E(iA0E);
        }
        return thu.A0F(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0043 A[ADDED_TO_REGION, LOOP:1: B:58:0x0043->B:68:0x006a, LOOP_START, PHI: r1 r6
      0x0043: PHI (r1v1 X.THU) = (r1v0 X.THU), (r1v2 X.THU) binds: [B:57:0x0041, B:68:0x006a] A[DONT_GENERATE, DONT_INLINE]
      0x0043: PHI (r6v1 int) = (r6v0 int), (r6v2 int) binds: [B:57:0x0041, B:68:0x006a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final UE0 A08(int i) {
        THU thu;
        UE0 ue0;
        Object objA0J;
        if (this.A0W && this.A0c) {
            TWI twi = this.A0J;
            int iA0M = twi.A0M();
            while (iA0M > 0) {
                if (twi.A0N(iA0M) == 202 && C24750yX.areEqual(twi.A0S(iA0M), AbstractC11020Sm.A00)) {
                    objA0J = this.A0J.A0R(iA0M);
                    break;
                }
                twi = this.A0J;
                iA0M = twi.A0O(iA0M);
            }
            thu = this.A0G;
            if (thu.A09() <= 0) {
            }
        } else {
            thu = this.A0G;
            if (thu.A09() <= 0) {
                while (i > 0) {
                    if (thu.A0B(i) == 202 && C24750yX.areEqual(thu.A0K(i), AbstractC11020Sm.A00)) {
                        C56373S3s c56373S3s = this.A04;
                        if (c56373S3s == null || (ue0 = (UE0) c56373S3s.A02(i)) == null) {
                            objA0J = this.A0G.A0J(i);
                            C24750yX.A0K(objA0J, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
                            ue0 = (UE0) objA0J;
                        }
                    } else {
                        thu = this.A0G;
                        i = thu.A0E(i);
                    }
                }
                ue0 = this.A0F;
            } else {
                ue0 = this.A0F;
            }
        }
        this.A0E = ue0;
        return ue0;
    }

    public static final UE0 A09(C11000Sk c11000Sk) {
        UE0 ue0 = c11000Sk.A0E;
        return ue0 == null ? c11000Sk.A08(c11000Sk.A0G.A06()) : ue0;
    }

    private final Object A0F() {
        if (!this.A0W) {
            Object objA0I = this.A0G.A0I();
            if (!this.A0a || (objA0I instanceof InterfaceC60168UBy)) {
                return objA0I;
            }
        } else if (this.A0Y) {
            AbstractC11020Sm.A0H("A call to createNode(), emitNode() or useNode() expected");
            throw C0RU.createAndThrow();
        }
        return C10950Sf.A00;
    }

    public static final Object A0G(C11000Sk c11000Sk) {
        if (!c11000Sk.A0W) {
            Object objA0I = c11000Sk.A0G.A0I();
            if (!c11000Sk.A0a || (objA0I instanceof InterfaceC60168UBy)) {
                return objA0I instanceof TEg ? ((TEg) objA0I).A00() : objA0I;
            }
        } else if (c11000Sk.A0Y) {
            AbstractC11020Sm.A0H("A call to createNode(), emitNode() or useNode() expected");
            throw C0RU.createAndThrow();
        }
        return C10950Sf.A00;
    }

    public static final List A0K(C11000Sk c11000Sk) {
        if (!c11000Sk.A0b) {
            return C17700kr.A00;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.addAll(A0N(c11000Sk.A0J));
        arrayListA0t.addAll(A0M(c11000Sk.A0G));
        arrayListA0t.addAll(c11000Sk.A0y());
        return arrayListA0t;
    }

    public static final List A0L(C11000Sk c11000Sk, int i) {
        if (!c11000Sk.A0b) {
            return C17700kr.A00;
        }
        THU thuA00 = c11000Sk.A0I.A00();
        try {
            return A0J(thuA00, i);
        } finally {
            thuA00.A0P();
        }
    }

    public static final List A0M(THU thu) {
        if (thu.A08 || thu.A03 == 0) {
            return C17700kr.A00;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int i = thu.A04;
        while (i >= 0) {
            thu.A07.A04(i);
            thu.A0F(i);
            i = thu.A09[(i * 5) + 2];
        }
        return arrayListA0t;
    }

    private final Function1 A0O(C58610TZj c58610TZj) {
        return c58610TZj.A02(this.A0d);
    }

    private void A0P() {
        long jRotateLeft;
        long j;
        int iOrdinal;
        long j2;
        long jRotateRight;
        long jRotateRight2;
        long jRotateLeft2;
        long j3;
        if (this.A0S.isEmpty()) {
            A0l(this);
            return;
        }
        THU thu = this.A0G;
        int iA04 = thu.A04();
        Object objA0H = thu.A0H();
        Object objA0G = thu.A0G();
        int i = this.A0f;
        if (objA0H == null) {
            if (objA0G == null || iA04 != 207 || objA0G.equals(C10950Sf.A00)) {
                jRotateLeft2 = Long.rotateLeft(this.A03, 3);
                j3 = iA04;
            } else {
                int iHashCode = objA0G.hashCode();
                jRotateLeft2 = Long.rotateLeft(this.A03, 3);
                j3 = iHashCode;
            }
            jRotateLeft = Long.rotateLeft(jRotateLeft2 ^ j3, 3);
            j = i;
        } else {
            jRotateLeft = Long.rotateLeft(Long.rotateLeft(this.A03, 3) ^ (objA0H instanceof Enum ? ((Enum) objA0H).ordinal() : objA0H.hashCode()), 3);
            j = 0;
        }
        this.A03 = jRotateLeft ^ j;
        A0t(thu.A0c(), null);
        A0X();
        thu.A0R();
        if (objA0H != null) {
            iOrdinal = objA0H instanceof Enum ? ((Enum) objA0H).ordinal() : objA0H.hashCode();
            j2 = this.A03;
        } else {
            if (objA0G == null || iA04 != 207 || objA0G.equals(C10950Sf.A00)) {
                jRotateRight2 = Long.rotateRight(this.A03 ^ i, 3);
                jRotateRight = iA04;
                this.A03 = Long.rotateRight(jRotateRight ^ jRotateRight2, 3);
            }
            iOrdinal = objA0G.hashCode();
            j2 = this.A03 ^ i;
        }
        jRotateRight = Long.rotateRight(j2, 3);
        jRotateRight2 = iOrdinal;
        this.A03 = Long.rotateRight(jRotateRight ^ jRotateRight2, 3);
    }

    private final void A0Q() {
        C58610TZj c58610TZj;
        boolean z;
        if (this.A0W) {
            C58604TZc c58604TZcA0v = A0v();
            C24750yX.A0K(c58604TZcA0v, "null cannot be cast to non-null type androidx.compose.runtime.CompositionImpl");
            C58610TZj c58610TZj2 = new C58610TZj(c58604TZcA0v);
            this.A0Q.add(c58610TZj2);
            A0s(c58610TZj2);
            A0r(c58610TZj2);
            return;
        }
        THK thkA06 = AbstractC11020Sm.A06(this.A0S, this.A0G.A06());
        Object objA0I = this.A0G.A0I();
        if (C24750yX.areEqual(objA0I, C10950Sf.A00)) {
            C58604TZc c58604TZcA0v2 = A0v();
            C24750yX.A0K(c58604TZcA0v2, "null cannot be cast to non-null type androidx.compose.runtime.CompositionImpl");
            c58610TZj = new C58610TZj(c58604TZcA0v2);
            A0s(c58610TZj);
        } else {
            C24750yX.A0K(objA0I, "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl");
            c58610TZj = (C58610TZj) objA0I;
        }
        if (thkA06 != null) {
            z = true;
        } else if (c58610TZj.A0I()) {
            c58610TZj.A07();
            z = true;
        } else {
            z = false;
        }
        c58610TZj.A0E(z);
        this.A0Q.add(c58610TZj);
        A0r(c58610TZj);
        if (c58610TZj.A0J()) {
            c58610TZj.A08();
            c58610TZj.A0G(true);
            this.A0N.A0R(c58610TZj);
            if (this.A0a || !c58610TZj.A0N()) {
                return;
            }
            this.A0a = true;
            c58610TZj.A0F(true);
        }
    }

    private final void A0S() {
        if (this.A0J.A0j()) {
            A0W();
        } else {
            AbstractC11020Sm.A0H("Check failed");
            throw C0RU.createAndThrow();
        }
    }

    private final void A0U() {
        if (this.A0J.A0j()) {
            TWI twiA01 = this.A0H.A01();
            this.A0J = twiA01;
            twiA01.A0Y();
            this.A0c = false;
            this.A0E = null;
        }
    }

    private final void A0V() {
        this.A0N.A0B();
        if (this.A0R.isEmpty()) {
            A0k(this);
        } else {
            AbstractC11020Sm.A0H("Start/end imbalance");
            throw C0RU.createAndThrow();
        }
    }

    private final void A0W() {
        TsZ tsZ = new TsZ();
        if (this.A0b) {
            tsZ.A03();
        }
        if (this.A08.A0L()) {
            tsZ.A02();
        }
        this.A0H = tsZ;
        TWI twiA01 = tsZ.A01();
        twiA01.A0i(true);
        this.A0J = twiA01;
    }

    private final void A0X() {
        boolean z = this.A0X;
        this.A0X = true;
        THU thu = this.A0G;
        int iA06 = thu.A06();
        int iA0C = thu.A0C(iA06) + iA06;
        int i = this.A0e;
        long j = this.A03;
        int i2 = this.A01;
        int i3 = this.A0f;
        List list = this.A0S;
        THK thkA08 = AbstractC11020Sm.A08(list, thu.A02(), iA0C);
        boolean z2 = false;
        int i4 = iA06;
        while (thkA08 != null) {
            int iA00 = thkA08.A00();
            C58610TZj c58610TZjA01 = thkA08.A01();
            AbstractC11020Sm.A06(list, iA00);
            if (thkA08.A05()) {
                THU thu2 = this.A0G;
                thu2.A0V(iA00);
                int iA02 = thu2.A02();
                A0f(i4, iA02, iA06);
                this.A0e = A02(iA00, iA02, iA06, i);
                this.A0f = A00(iA02);
                this.A03 = A05(this.A0G.A0E(iA02), j, iA06);
                this.A0E = null;
                c58610TZjA01.A0C(this);
                this.A0E = null;
                this.A0G.A0W(iA06);
                i4 = iA02;
                z2 = true;
            } else {
                ArrayList arrayList = this.A0Q;
                arrayList.add(c58610TZjA01);
                c58610TZjA01.A04();
                arrayList.remove(arrayList.size() - 1);
            }
            thkA08 = AbstractC11020Sm.A08(list, this.A0G.A02(), iA0C);
        }
        if (z2) {
            A0f(i4, iA06, iA06);
            this.A0G.A0S();
            int iA01 = A01(iA06);
            this.A0e = i + iA01;
            this.A01 = i2 + iA01;
            this.A0f = i3;
        } else {
            A0m(this);
        }
        this.A03 = j;
        this.A0X = z;
    }

    private final void A0Y() {
        A0b(this.A0G.A02());
        this.A0N.A0E();
    }

    private final void A0Z() {
        TsZ tsZ = this.A0I;
        if (tsZ.A06()) {
            A0v().A09();
            C56397S4r c56397S4r = new C56397S4r();
            this.A0L = c56397S4r;
            THU thuA00 = tsZ.A00();
            try {
                this.A0G = thuA00;
                TUs tUs = this.A0N;
                C56397S4r c56397S4rA06 = tUs.A06();
                try {
                    tUs.A0T(c56397S4r);
                    A0b(0);
                    tUs.A0D();
                    tUs.A0T(c56397S4rA06);
                } catch (Throwable th) {
                    tUs.A0T(c56397S4rA06);
                    throw th;
                }
            } finally {
                thuA00.A0P();
            }
        }
    }

    private final void A0b(int i) {
        boolean zA0g = this.A0G.A0g(i);
        if (zA0g) {
            TUs tUs = this.A0N;
            tUs.A09();
            tUs.A0U(this.A0G.A0L(i));
        }
        A03(this, i, i, 0, zA0g);
        TUs tUs2 = this.A0N;
        tUs2.A09();
        if (zA0g) {
            tUs2.A0C();
        }
    }

    private final void A0c(int i, int i2) {
        if (i <= 0 || i == i2) {
            return;
        }
        A0c(this.A0G.A0E(i), i2);
        THU thu = this.A0G;
        if (thu.A0g(i)) {
            this.A0N.A0U(A0I(thu, i));
        }
    }

    private final void A0f(int i, int i2, int i3) {
        THU thu = this.A0G;
        int iA03 = AbstractC11020Sm.A03(thu, i, i2, i3);
        while (i > 0 && i != iA03) {
            if (thu.A0g(i)) {
                this.A0N.A0C();
            }
            i = thu.A0E(i);
        }
        A0c(i2, iA03);
    }

    private final void A0g(int i, boolean z) {
        THQ thq = (THQ) this.A0R.remove(r1.size() - 1);
        if (thq != null && !z) {
            thq.A08(thq.A00() + 1);
        }
        this.A0h = thq;
        TH6 th6 = this.A0C;
        this.A0e = th6.A02() + i;
        this.A0f = th6.A02();
        this.A01 = th6.A02() + i;
    }

    public static final void A0h(C42121sv c42121sv, C11000Sk c11000Sk, Function2 function2) {
        if (c11000Sk.A0X) {
            AbstractC11020Sm.A0H("Reentrant composition is not supported");
            throw C0RU.createAndThrow();
        }
        C0T6.A01("Compose:recompose", 782949260);
        try {
            long jA04 = TWG.A00().A04();
            c11000Sk.A0d = (int) (jA04 ^ (jA04 >>> 32));
            c11000Sk.A04 = null;
            c11000Sk.A0z(c42121sv);
            c11000Sk.A0e = 0;
            c11000Sk.A0X = true;
            try {
                c11000Sk.A0a();
                Object objA0F = c11000Sk.A0F();
                if (objA0F != function2 && function2 != null) {
                    c11000Sk.A0s(function2);
                }
                C10990Sj c10990Sj = c11000Sk.A07;
                C59779TxW c59779TxWA0C = A0C();
                try {
                    c59779TxWA0C.A0E(c10990Sj);
                    if (function2 != null) {
                        A0o(c11000Sk, AbstractC11020Sm.A01, null, 200, 0);
                        C07260Aa.A04(function2, 2);
                        function2.invoke(c11000Sk, 1);
                    } else {
                        if (!c11000Sk.A0Z || objA0F == null || objA0F.equals(C10950Sf.A00)) {
                            c11000Sk.A0P();
                            c59779TxWA0C.A06(c59779TxWA0C.A05() - 1);
                            c11000Sk.A0T();
                            c11000Sk.A0X = false;
                            c11000Sk.A0S.clear();
                            c11000Sk.A0S();
                        }
                        A0o(c11000Sk, AbstractC11020Sm.A01, null, 200, 0);
                        C07260Aa.A04(objA0F, 2);
                        Function2 function22 = (Function2) objA0F;
                        C24750yX.A0K(function22, "null cannot be cast to non-null type kotlin.Function2<androidx.compose.runtime.Composer, kotlin.Int, kotlin.Unit>");
                        C07260Aa.A04(function22, 2);
                        function22.invoke(c11000Sk, 1);
                    }
                    A0p(c11000Sk, false);
                    c59779TxWA0C.A06(c59779TxWA0C.A05() - 1);
                    c11000Sk.A0T();
                    c11000Sk.A0X = false;
                    c11000Sk.A0S.clear();
                    c11000Sk.A0S();
                } catch (Throwable th) {
                    c59779TxWA0C.A06(c59779TxWA0C.A05() - 1);
                    throw th;
                }
            } finally {
            }
        } finally {
            C0T6.A00(-2031735698);
        }
    }

    private final void A0i(C57296Skj c57296Skj) {
        C56398S4s c56398S4s = this.A0O;
        boolean zA04 = c56398S4s.A04();
        TUs tUs = this.A0N;
        TsZ tsZ = this.A0H;
        if (zA04) {
            tUs.A0L(c57296Skj, tsZ);
        } else {
            tUs.A0M(c57296Skj, tsZ, c56398S4s);
            this.A0O = new C56398S4s();
        }
    }

    public static final void A0l(C11000Sk c11000Sk) {
        c11000Sk.A01 += c11000Sk.A0G.A0A();
    }

    public static final void A0m(C11000Sk c11000Sk) {
        THU thu = c11000Sk.A0G;
        c11000Sk.A01 = thu.A07();
        thu.A0S();
    }

    public static final void A0n(C11000Sk c11000Sk, Object obj) {
        if (obj instanceof UA7) {
            TEg tEg = new TEg(c11000Sk.A06(), (UA7) obj);
            if (c11000Sk.A0W) {
                c11000Sk.A0N.A0S(tEg);
            }
            c11000Sk.A0T.add(obj);
            obj = tEg;
        }
        c11000Sk.A0s(obj);
    }

    public static final void A0o(C11000Sk c11000Sk, Object obj, Object obj2, int i, int i2) {
        long jRotateLeft;
        long jRotateLeft2;
        long j;
        if (c11000Sk.A0Y) {
            AbstractC11020Sm.A0H("A call to createNode(), emitNode() or useNode() expected");
            throw C0RU.createAndThrow();
        }
        int i3 = c11000Sk.A0f;
        if (obj == null) {
            if (obj2 == null || i != 207 || obj2.equals(C10950Sf.A00)) {
                jRotateLeft2 = Long.rotateLeft(c11000Sk.A03, 3);
                j = i;
            } else {
                int iHashCode = obj2.hashCode();
                jRotateLeft2 = Long.rotateLeft(c11000Sk.A03, 3);
                j = iHashCode;
            }
            jRotateLeft = i3 ^ Long.rotateLeft(jRotateLeft2 ^ j, 3);
        } else {
            jRotateLeft = Long.rotateLeft(Long.rotateLeft(c11000Sk.A03, 3) ^ (obj instanceof Enum ? ((Enum) obj).ordinal() : obj.hashCode()), 3);
        }
        c11000Sk.A03 = jRotateLeft;
        if (obj == null) {
            c11000Sk.A0f++;
        }
        boolean z = i2 != 0;
        THQ thq = null;
        if (c11000Sk.A0W) {
            c11000Sk.A0G.A0O();
            TWI twi = c11000Sk.A0J;
            int iA0L = twi.A0L();
            if (z) {
                twi.A0d(i, C10950Sf.A00);
            } else if (obj2 != null) {
                if (obj == null) {
                    obj = C10950Sf.A00;
                }
                twi.A0e(i, obj, obj2);
            } else {
                if (obj == null) {
                    obj = C10950Sf.A00;
                }
                twi.A0c(i, obj);
            }
            THQ thq2 = c11000Sk.A0h;
            if (thq2 != null) {
                TFp tFp = new TFp(-1, i, (-2) - iA0L, -1);
                thq2.A0C(tFp, c11000Sk.A0e - thq2.A01());
                thq2.A0B(tFp);
            }
        } else {
            if (c11000Sk.A0h == null) {
                THU thu = c11000Sk.A0G;
                if (thu.A04() == i && C24750yX.areEqual(obj, thu.A0H())) {
                    c11000Sk.A0t(z, obj2);
                } else {
                    c11000Sk.A0h = new THQ(c11000Sk.A0G.A0N(), c11000Sk.A0e);
                }
            }
            THQ thq3 = c11000Sk.A0h;
            if (thq3 != null) {
                TFp tFpA05 = thq3.A05(obj, i);
                if (tFpA05 != null) {
                    thq3.A0B(tFpA05);
                    int iA00 = tFpA05.A00();
                    c11000Sk.A0e = thq3.A02(tFpA05) + thq3.A01();
                    int iA03 = thq3.A03(tFpA05);
                    int iA002 = thq3.A00();
                    int i4 = iA03 - iA002;
                    thq3.A09(iA03, iA002);
                    TUs tUs = c11000Sk.A0N;
                    tUs.A0H(iA00);
                    c11000Sk.A0G.A0V(iA00);
                    if (i4 > 0) {
                        tUs.A0G(i4);
                    }
                    c11000Sk.A0t(z, obj2);
                } else {
                    c11000Sk.A0G.A0O();
                    c11000Sk.A0W = true;
                    c11000Sk.A0E = null;
                    c11000Sk.A0U();
                    c11000Sk.A0J.A0U();
                    TWI twi2 = c11000Sk.A0J;
                    int iA0L2 = twi2.A0L();
                    if (z) {
                        twi2.A0d(i, C10950Sf.A00);
                    } else if (obj2 != null) {
                        if (obj == null) {
                            obj = C10950Sf.A00;
                        }
                        twi2.A0e(i, obj, obj2);
                    } else {
                        if (obj == null) {
                            obj = C10950Sf.A00;
                        }
                        twi2.A0c(i, obj);
                    }
                    c11000Sk.A05 = c11000Sk.A0J.A0P(iA0L2);
                    TFp tFp2 = new TFp(-1, i, (-2) - iA0L2, -1);
                    thq3.A0C(tFp2, c11000Sk.A0e - thq3.A01());
                    thq3.A0B(tFp2);
                    thq = new THQ(AnonymousClass001.A0t(), z ? 0 : c11000Sk.A0e);
                }
            }
        }
        c11000Sk.A0q(thq, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x006d A[LOOP:0: B:101:0x006b->B:102:0x006d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x016b A[LOOP:2: B:138:0x0163->B:140:0x016b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0189 A[EDGE_INSN: B:169:0x0189->B:141:0x0189 BREAK  A[LOOP:2: B:138:0x0163->B:140:0x016b], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A0p(C11000Sk c11000Sk, boolean z) {
        int iA0B;
        Object objA0K;
        Object objA0J;
        long j;
        long jRotateRight;
        long jRotateRight2;
        THQ thq;
        boolean z2;
        int i;
        THU thu;
        int iA08;
        List listA06;
        int size;
        int i2;
        int size2;
        int i3;
        int iA01 = c11000Sk.A0C.A01() - 1;
        if (c11000Sk.A0W) {
            TWI twi = c11000Sk.A0J;
            int iA0M = twi.A0M();
            iA0B = twi.A0N(iA0M);
            objA0K = twi.A0S(iA0M);
            objA0J = twi.A0R(iA0M);
        } else {
            THU thu2 = c11000Sk.A0G;
            int iA06 = thu2.A06();
            iA0B = thu2.A0B(iA06);
            objA0K = thu2.A0K(iA06);
            objA0J = thu2.A0J(iA06);
        }
        if (objA0K != null) {
            iA0B = objA0K instanceof Enum ? ((Enum) objA0K).ordinal() : objA0K.hashCode();
            j = c11000Sk.A03;
        } else {
            if (objA0J != null && iA0B == 207 && !objA0J.equals(C10950Sf.A00)) {
                int iHashCode = objA0J.hashCode();
                jRotateRight2 = Long.rotateRight(c11000Sk.A03 ^ iA01, 3);
                jRotateRight = iHashCode;
                c11000Sk.A03 = Long.rotateRight(jRotateRight ^ jRotateRight2, 3);
                int i4 = c11000Sk.A01;
                thq = c11000Sk.A0h;
                if (thq != null && thq.A06().size() > 0) {
                    listA06 = thq.A06();
                    List listA07 = thq.A07();
                    HashSet hashSet = new HashSet(listA07.size());
                    size = listA07.size();
                    for (i2 = 0; i2 < size; i2++) {
                        hashSet.add(listA07.get(i2));
                    }
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    int size3 = listA07.size();
                    size2 = listA06.size();
                    i3 = 0;
                    int i5 = 0;
                    int iA04 = 0;
                    while (i3 < size2) {
                        TFp tFp = (TFp) listA06.get(i3);
                        if (!hashSet.contains(tFp)) {
                            int iA02 = thq.A02(tFp);
                            TUs tUs = c11000Sk.A0N;
                            tUs.A0J(iA02 + thq.A01(), tFp.A01());
                            int iA00 = tFp.A00();
                            thq.A0D(iA00, 0);
                            tUs.A0H(iA00);
                            c11000Sk.A0G.A0V(iA00);
                            c11000Sk.A0Y();
                            THU thu3 = c11000Sk.A0G;
                            thu3.A0A();
                            AbstractC11020Sm.A0J(c11000Sk.A0S, iA00, thu3.A0C(iA00) + iA00);
                        } else if (!linkedHashSet.contains(tFp)) {
                            if (i5 < size3) {
                                TFp tFp2 = (TFp) listA07.get(i5);
                                if (tFp2 != tFp) {
                                    int iA022 = thq.A02(tFp2);
                                    linkedHashSet.add(tFp2);
                                    if (iA022 != iA04) {
                                        int iA042 = thq.A04(tFp2);
                                        TUs tUs2 = c11000Sk.A0N;
                                        int iA012 = thq.A01();
                                        tUs2.A0K(iA012 + iA022, iA012 + iA04, iA042);
                                        thq.A0A(iA022, iA04, iA042);
                                    }
                                } else {
                                    i3++;
                                }
                                i5++;
                                iA04 += thq.A04(tFp2);
                            }
                        }
                        i3++;
                    }
                    TUs tUs3 = c11000Sk.A0N;
                    tUs3.A09();
                    if (listA06.size() > 0) {
                        THU thu4 = c11000Sk.A0G;
                        tUs3.A0H(thu4.A03());
                        thu4.A0S();
                    }
                }
                z2 = c11000Sk.A0W;
                if (!z2 && (iA08 = c11000Sk.A0G.A08()) > 0) {
                    c11000Sk.A0N.A0I(iA08);
                }
                i = c11000Sk.A0e;
                while (true) {
                    thu = c11000Sk.A0G;
                    if (!thu.A0b()) {
                        break;
                    }
                    int iA023 = thu.A02();
                    c11000Sk.A0Y();
                    c11000Sk.A0N.A0J(i, c11000Sk.A0G.A0A());
                    AbstractC11020Sm.A0J(c11000Sk.A0S, iA023, c11000Sk.A0G.A02());
                }
                if (z2) {
                    if (z) {
                        c11000Sk.A0N.A0C();
                    }
                    TUs tUs4 = c11000Sk.A0N;
                    tUs4.A08();
                    int iA062 = c11000Sk.A0G.A06();
                    if (i4 != c11000Sk.A01(iA062)) {
                        c11000Sk.A0e(iA062, i4);
                    }
                    if (z) {
                        i4 = 1;
                    }
                    c11000Sk.A0G.A0R();
                    tUs4.A09();
                } else {
                    if (z) {
                        c11000Sk.A0O.A01();
                        i4 = 1;
                    }
                    c11000Sk.A0G.A0Q();
                    TWI twi2 = c11000Sk.A0J;
                    int iA0M2 = twi2.A0M();
                    twi2.A0V();
                    if (!c11000Sk.A0G.A0a()) {
                        int i6 = (-2) - iA0M2;
                        TWI twi3 = c11000Sk.A0J;
                        twi3.A0W();
                        twi3.A0i(true);
                        c11000Sk.A0i(c11000Sk.A05);
                        c11000Sk.A0W = false;
                        if (!c11000Sk.A0I.A05()) {
                            c11000Sk.A0d(i6, 0);
                            c11000Sk.A0e(i6, i4);
                        }
                    }
                }
                c11000Sk.A0g(i4, z2);
            }
            j = c11000Sk.A03 ^ iA01;
        }
        jRotateRight = Long.rotateRight(j, 3);
        jRotateRight2 = iA0B;
        c11000Sk.A03 = Long.rotateRight(jRotateRight ^ jRotateRight2, 3);
        int i42 = c11000Sk.A01;
        thq = c11000Sk.A0h;
        if (thq != null) {
            listA06 = thq.A06();
            List listA072 = thq.A07();
            HashSet hashSet2 = new HashSet(listA072.size());
            size = listA072.size();
            while (i2 < size) {
            }
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            int size32 = listA072.size();
            size2 = listA06.size();
            i3 = 0;
            int i52 = 0;
            int iA043 = 0;
            while (i3 < size2) {
            }
            TUs tUs32 = c11000Sk.A0N;
            tUs32.A09();
            if (listA06.size() > 0) {
            }
        }
        z2 = c11000Sk.A0W;
        if (!z2) {
            c11000Sk.A0N.A0I(iA08);
        }
        i = c11000Sk.A0e;
        while (true) {
            thu = c11000Sk.A0G;
            if (!thu.A0b()) {
            }
            int iA0232 = thu.A02();
            c11000Sk.A0Y();
            c11000Sk.A0N.A0J(i, c11000Sk.A0G.A0A());
            AbstractC11020Sm.A0J(c11000Sk.A0S, iA0232, c11000Sk.A0G.A02());
        }
        if (z2) {
        }
        c11000Sk.A0g(i42, z2);
    }

    private final void A0q(THQ thq, boolean z) {
        this.A0R.add(this.A0h);
        this.A0h = thq;
        TH6 th6 = this.A0C;
        th6.A04(this.A01);
        th6.A04(this.A0f);
        th6.A04(this.A0e);
        if (z) {
            this.A0e = 0;
        }
        this.A01 = 0;
        this.A0f = 0;
    }

    private final void A0r(C58610TZj c58610TZj) {
        c58610TZj.A0A(this.A0d);
    }

    private final void A0s(Object obj) {
        if (this.A0W) {
            this.A0J.A0f(obj);
            return;
        }
        THU thu = this.A0G;
        if (!thu.A0Y()) {
            this.A0N.A0N(thu.A0F(thu.A06()), obj);
            return;
        }
        int iA05 = thu.A05() - 1;
        TUs tUs = this.A0N;
        if (tUs.A0a()) {
            tUs.A0O(thu.A0F(thu.A06()), obj, iA05);
        } else {
            tUs.A0X(obj, iA05);
        }
    }

    private final void A0t(boolean z, Object obj) {
        if (z) {
            this.A0G.A0U();
            return;
        }
        if (obj != null && this.A0G.A0G() != obj) {
            this.A0N.A0V(obj);
        }
        this.A0G.A0T();
    }

    public static final boolean A0u(Object obj, Object obj2) {
        TEg tEg;
        if (obj2 == obj) {
            return true;
        }
        UA7 ua7A00 = null;
        if ((obj2 instanceof TEg) && (tEg = (TEg) obj2) != null) {
            ua7A00 = tEg.A00();
        }
        return ua7A00 == obj;
    }

    public C58604TZc A0v() {
        return this.A09;
    }

    public final C58610TZj A0w() {
        ArrayList arrayList = this.A0Q;
        if (this.A00 == 0 && (!arrayList.isEmpty())) {
            return (C58610TZj) arrayList.get(arrayList.size() - 1);
        }
        return null;
    }

    public final C59844Tyb A0x() {
        if (this.A0b) {
            return this.A0P;
        }
        return null;
    }

    public final List A0y() {
        TsZ tsZA08;
        Integer numA0E;
        THR thr = this.A08;
        U96 u96A09 = thr.A09();
        C58604TZc c58604TZc = u96A09 instanceof C58604TZc ? (C58604TZc) u96A09 : null;
        if (c58604TZc == null || (numA0E = A0E(thr, (tsZA08 = c58604TZc.A08()))) == null) {
            return C17700kr.A00;
        }
        THU thuA00 = tsZA08.A00();
        try {
            return A0J(thuA00, numA0E.intValue());
        } finally {
            thuA00.A0P();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0z(C42121sv c42121sv) {
        List list = this.A0S;
        for (int iA02 = C24750yX.A02(list); -1 < iA02; iA02--) {
            THK thk = (THK) list.get(iA02);
            C57296Skj c57296SkjA01 = thk.A01().A01();
            if (c57296SkjA01 == null || !c57296SkjA01.A01()) {
                list.remove(iA02);
            } else if (thk.A00() != c57296SkjA01.A00()) {
                thk.A03(c57296SkjA01.A00());
            }
        }
        Object[] objArr = c42121sv.A03;
        Object[] objArr2 = c42121sv.A04;
        long[] jArr = c42121sv.A02;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if (((((-1) ^ j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - (((i - length) ^ (-1)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            int i4 = (i << 3) + i3;
                            Object obj = objArr[i4];
                            Object obj2 = objArr2[i4];
                            C24750yX.A0K(obj, "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl");
                            C58610TZj c58610TZj = (C58610TZj) obj;
                            C57296Skj c57296SkjA012 = c58610TZj.A01();
                            if (c57296SkjA012 != null) {
                                int iA00 = c57296SkjA012.A00();
                                if (obj2 == C58477TIh.A00) {
                                    obj2 = null;
                                }
                                list.add(new THK(c58610TZj, obj2, iA00));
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
        C0VB.A02(list, AbstractC11020Sm.A05);
    }

    @Override // p000X.InterfaceC10960Sg
    public void A8r(Object obj, Function2 function2) {
        if (this.A0W) {
            this.A0O.A03(obj, function2);
        } else {
            this.A0N.A0Y(obj, function2);
        }
    }

    @Override // p000X.InterfaceC10960Sg
    public C10980Si ACa() {
        C10970Sh c10970Sh;
        A0o(this, AbstractC11020Sm.A04, null, 206, 0);
        if (this.A0W) {
            TWI.A0A(this.A0J);
        }
        Object objA0F = A0F();
        if (!(objA0F instanceof C10970Sh) || (c10970Sh = (C10970Sh) objA0F) == null) {
            long j = this.A03;
            boolean z = this.A0V;
            boolean z2 = this.A0b;
            C58604TZc c58604TZcA0v = A0v();
            c10970Sh = new C10970Sh(new C10980Si(this, c58604TZcA0v != null ? c58604TZcA0v.A07() : null, j, z, z2));
            A0s(c10970Sh);
        }
        C10980Si c10980SiA00 = c10970Sh.A00();
        c10980SiA00.A0Q(A09(this));
        A0p(this, false);
        return c10980SiA00;
    }

    @Override // p000X.InterfaceC10960Sg
    public void ALC(Function0 function0) {
        String str;
        if (this.A0Y) {
            this.A0Y = false;
            if (this.A0W) {
                int iA00 = this.A0C.A00();
                TWI twi = this.A0J;
                C57296Skj c57296SkjA0P = twi.A0P(twi.A0M());
                this.A01++;
                this.A0O.A02(c57296SkjA0P, function0, iA00);
                return;
            }
            str = "createNode() can only be called when inserting";
        } else {
            str = "A call to createNode(), emitNode() or useNode() expected was not expected";
        }
        AbstractC11020Sm.A0H(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC10960Sg
    public U61 ARR() {
        C57296Skj c57296SkjA0F;
        ArrayList arrayList = this.A0Q;
        C58610TZj c58610TZj = null;
        C58610TZj c58610TZj2 = arrayList.isEmpty() ^ true ? (C58610TZj) arrayList.remove(arrayList.size() - 1) : null;
        if (c58610TZj2 != null) {
            c58610TZj2.A0E(false);
            Function1 function1A0O = A0O(c58610TZj2);
            if (function1A0O != null) {
                this.A0N.A0P(A0v(), function1A0O);
            }
            if (c58610TZj2.A0M()) {
                c58610TZj2.A0G(false);
                this.A0N.A0Q(c58610TZj2);
                c58610TZj2.A09();
                if (c58610TZj2.A0L()) {
                    c58610TZj2.A0F(false);
                    this.A0a = false;
                }
            }
            if (!c58610TZj2.A0O() && (c58610TZj2.A0P() || this.A0V)) {
                if (c58610TZj2.A01() == null) {
                    if (this.A0W) {
                        TWI twi = this.A0J;
                        c57296SkjA0F = twi.A0P(twi.A0M());
                    } else {
                        THU thu = this.A0G;
                        c57296SkjA0F = thu.A0F(thu.A06());
                    }
                    c58610TZj2.A0B(c57296SkjA0F);
                }
                c58610TZj2.A0D(false);
                c58610TZj = c58610TZj2;
            }
        }
        A0p(this, false);
        return c58610TZj;
    }

    @Override // p000X.InterfaceC10960Sg
    public void ARS() {
        if (this.A0a && this.A0G.A06() == this.A02) {
            this.A02 = -1;
            this.A0a = false;
        }
        A0p(this, false);
    }

    @Override // p000X.InterfaceC10960Sg
    public U63 Afd() {
        U63 u63 = this.A0i;
        if (u63 != null) {
            return u63;
        }
        C58635Ta8 c58635Ta8 = new C58635Ta8(A0v());
        this.A0i = c58635Ta8;
        return c58635Ta8;
    }

    @Override // p000X.InterfaceC10960Sg
    public boolean BEM() {
        C58610TZj c58610TZjA0w;
        return (this.A0W || this.A0a || this.A0Z || (c58610TZjA0w = A0w()) == null || c58610TZjA0w.A0K()) ? false : true;
    }

    @Override // p000X.InterfaceC10960Sg
    public void DB8() {
        if (this.A01 != 0) {
            AbstractC11020Sm.A0H("No nodes can be emitted before calling skipAndEndGroup");
            throw C0RU.createAndThrow();
        }
        if (this.A0W) {
            return;
        }
        C58610TZj c58610TZjA0w = A0w();
        if (c58610TZjA0w != null) {
            c58610TZjA0w.A05();
        }
        if (this.A0S.isEmpty()) {
            A0m(this);
        } else {
            A0X();
        }
    }

    @Override // p000X.InterfaceC10960Sg
    public void DCf(int i) {
        if (this.A0h != null) {
            A0o(this, null, null, i, 0);
            return;
        }
        if (this.A0Y) {
            AbstractC11020Sm.A0H("A call to createNode(), emitNode() or useNode() expected");
            throw C0RU.createAndThrow();
        }
        this.A03 = Long.rotateLeft(Long.rotateLeft(this.A03, 3) ^ i, 3) ^ this.A0f;
        this.A0f++;
        THU thu = this.A0G;
        if (this.A0W) {
            thu.A0O();
            this.A0J.A0c(i, C10950Sf.A00);
            A0q(null, false);
            return;
        }
        if (thu.A04() == i && !thu.A0Z()) {
            thu.A0T();
            A0q(null, false);
            return;
        }
        if (!thu.A0b()) {
            int i2 = this.A0e;
            int iA02 = thu.A02();
            A0Y();
            this.A0N.A0J(i2, thu.A0A());
            AbstractC11020Sm.A0J(this.A0S, iA02, thu.A02());
        }
        thu.A0O();
        this.A0W = true;
        this.A0E = null;
        A0U();
        TWI twi = this.A0J;
        twi.A0U();
        int iA0L = twi.A0L();
        twi.A0c(i, C10950Sf.A00);
        this.A05 = twi.A0P(iA0L);
        A0q(null, false);
    }

    @Override // p000X.InterfaceC10960Sg
    public void DCh(Object obj) {
        if (!this.A0W) {
            THU thu = this.A0G;
            if (thu.A04() == 207 && !C24750yX.areEqual(thu.A0G(), obj) && this.A02 < 0) {
                this.A02 = this.A0G.A02();
                this.A0a = true;
            }
        }
        A0o(this, null, obj, 207, 0);
    }

    @Override // p000X.InterfaceC10960Sg
    public void DK3() {
        String str;
        if (this.A0Y) {
            this.A0Y = false;
            if (!this.A0W) {
                Object objA0H = A0H(this.A0G);
                TUs tUs = this.A0N;
                tUs.A0U(objA0H);
                if (this.A0a && (objA0H instanceof U95)) {
                    tUs.A0W(objA0H);
                    return;
                }
                return;
            }
            str = "useNode() called while inserting";
        } else {
            str = "A call to createNode(), emitNode() or useNode() expected was not expected";
        }
        AbstractC11020Sm.A0H(str);
        throw C0RU.createAndThrow();
    }

    public static final int A04(THU thu, int i) {
        Object objA0J;
        if (thu.A0f(i)) {
            objA0J = thu.A0K(i);
            if (objA0J == null) {
                return 0;
            }
            if (objA0J instanceof Enum) {
                return ((Enum) objA0J).ordinal();
            }
        } else {
            int iA0B = thu.A0B(i);
            if (iA0B != 207 || (objA0J = thu.A0J(i)) == null || objA0J.equals(C10950Sf.A00)) {
                return iA0B;
            }
        }
        return objA0J.hashCode();
    }

    public static final UE0 A0A(C11000Sk c11000Sk, UE0 ue0, UE0 ue02) {
        S57 s57ACp = ue0.ACp();
        s57ACp.putAll(ue02);
        S52 s52A05 = s57ACp.A05();
        A0o(c11000Sk, AbstractC11020Sm.A03, null, 204, 0);
        c11000Sk.A0F();
        c11000Sk.A0s(s52A05);
        c11000Sk.A0F();
        c11000Sk.A0s(ue02);
        A0p(c11000Sk, false);
        return s52A05;
    }

    public static final C59779TxW A0C() {
        return TKN.A00();
    }

    public static final Integer A0E(THR thr, TsZ tsZ) {
        THU thuA00 = tsZ.A00();
        try {
            return A0D(thr, thuA00, 0, thuA00.A03);
        } finally {
            thuA00.A0P();
        }
    }

    public static final Object A0H(THU thu) {
        return thu.A0L(thu.A06());
    }

    public static final Object A0I(THU thu, int i) {
        return thu.A0L(i);
    }

    public static final ArrayList A0J(THU thu, int i) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int i2 = thu.A09[(i * 5) + 2];
        int i3 = i2;
        thu.A0F(i);
        if (i >= 0) {
            while (true) {
                thu.A07.A04(i);
                if (i2 < 0) {
                    break;
                }
                thu.A0F(i2);
                i2 = thu.A09[(i2 * 5) + 2];
                i = i3;
                i3 = i2;
            }
        }
        return arrayListA0t;
    }

    private final void A0d(int i, int i2) {
        if (A01(i) != i2) {
            if (i < 0) {
                C56371S3q c56371S3q = this.A0g;
                if (c56371S3q == null) {
                    c56371S3q = new C56371S3q(null, 0, 1);
                    this.A0g = c56371S3q;
                }
                c56371S3q.A07(i, i2);
                return;
            }
            int[] iArr = this.A0j;
            if (iArr == null) {
                int iA09 = this.A0G.A09();
                iArr = new int[iA09];
                Arrays.fill(iArr, 0, iA09, -1);
                this.A0j = iArr;
            }
            iArr[i] = i2;
        }
    }

    private final void A0e(int i, int i2) {
        int iA01 = A01(i);
        if (iA01 != i2) {
            int i3 = i2 - iA01;
            ArrayList arrayList = this.A0R;
            int size = arrayList.size() - 1;
            while (i != -1) {
                int iA012 = A01(i) + i3;
                A0d(i, iA012);
                int i4 = size;
                while (true) {
                    if (-1 < i4) {
                        THQ thq = (THQ) arrayList.get(i4);
                        if (thq != null && thq.A0D(i, iA012)) {
                            size = i4 - 1;
                            break;
                        }
                        i4--;
                    } else {
                        break;
                    }
                }
                if (i < 0) {
                    i = this.A0G.A06();
                } else {
                    THU thu = this.A0G;
                    if (thu.A0g(i)) {
                        return;
                    } else {
                        i = thu.A0E(i);
                    }
                }
            }
        }
    }

    public static final void A0j(C11000Sk c11000Sk) {
        A0k(c11000Sk);
        c11000Sk.A0R.clear();
        c11000Sk.A0C.A03();
        c11000Sk.A0B.A03();
        c11000Sk.A0D.A03();
        c11000Sk.A04 = null;
        c11000Sk.A0O.A00();
        c11000Sk.A03 = 0L;
        c11000Sk.A00 = 0;
        c11000Sk.A0Y = false;
        c11000Sk.A0W = false;
        c11000Sk.A0a = false;
        c11000Sk.A0X = false;
        c11000Sk.A02 = -1;
        THU thu = c11000Sk.A0G;
        if (!thu.A0X()) {
            thu.A0P();
        }
        if (c11000Sk.A0J.A0j()) {
            return;
        }
        c11000Sk.A0W();
    }

    @Override // p000X.InterfaceC10960Sg
    public boolean AEd(float f) {
        Object objA0F = A0F();
        if ((objA0F instanceof Float) && f == ((Number) objA0F).floatValue()) {
            return false;
        }
        A0s(Float.valueOf(f));
        return true;
    }

    @Override // p000X.InterfaceC10960Sg
    public boolean AEe(int i) {
        Object objA0F = A0F();
        if ((objA0F instanceof Integer) && i == AnonymousClass001.A01(objA0F)) {
            return false;
        }
        A0s(Integer.valueOf(i));
        return true;
    }

    @Override // p000X.InterfaceC10960Sg
    public boolean AEf(long j) {
        Object objA0F = A0F();
        if ((objA0F instanceof Long) && j == AnonymousClass001.A07(objA0F)) {
            return false;
        }
        A0s(Long.valueOf(j));
        return true;
    }

    @Override // p000X.InterfaceC10960Sg
    public boolean AEg(Object obj) {
        if (C24750yX.areEqual(A0F(), obj)) {
            return false;
        }
        A0s(obj);
        return true;
    }

    @Override // p000X.InterfaceC10960Sg
    public boolean AEh(boolean z) {
        Object objA0F = A0F();
        if ((objA0F instanceof Boolean) && z == AnonymousClass001.A1U(objA0F)) {
            return false;
        }
        A0s(Boolean.valueOf(z));
        return true;
    }

    @Override // p000X.InterfaceC10960Sg
    public boolean AEi(Object obj) {
        if (A0F() == obj) {
            return false;
        }
        A0s(obj);
        return true;
    }

    @Override // p000X.InterfaceC10960Sg
    public Object AHs(AbstractC57231SjI abstractC57231SjI) {
        return TUZ.A05(abstractC57231SjI, A09(this));
    }

    @Override // p000X.InterfaceC10960Sg
    public boolean AjO() {
        C58610TZj c58610TZjA0w;
        return !BEM() || this.A0Z || ((c58610TZjA0w = A0w()) != null && c58610TZjA0w.A0H());
    }

    @Override // p000X.InterfaceC10960Sg
    public void DCg(int i) {
        DCf(i);
        A0Q();
    }
}
