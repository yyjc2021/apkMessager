package p000X;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.5n2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C120995n2 extends C1H4 {
    public final C120905mt A00;
    public final C27096Con A01;
    public final C08R A02;
    public final C08R A03;
    public final boolean A04;
    public final boolean A05;
    public final C4FK A06;
    public final C4CK A07;
    public final InterfaceC88834Ce A08;
    public final AbstractC89334Eq A09;
    public final AbstractC52182Sx A0A;
    public final C29X A0B;
    public final InterfaceC118555i8 A0C;
    public final AbstractC36490HVj A0D;
    public final C120855mo A0E;
    public final C2H6 A0F;
    public final C2H6 A0G;
    public final C2H6 A0H;
    public final C2H6 A0I;
    public final C2H6 A0J;
    public final Boolean A0K;
    public final Boolean A0L;
    public final Boolean A0M;
    public final Integer A0N;
    public final Integer A0O;
    public final Integer A0P;
    public final List A0Q;
    public final Function0 A0R;
    public final Function0 A0S;
    public final boolean A0T;
    public final boolean A0U;
    public final boolean A0V;
    public final boolean A0W;
    public final boolean A0X;

    public C120995n2(C4FK c4fk, C4CK c4ck, InterfaceC88834Ce interfaceC88834Ce, AbstractC89334Eq abstractC89334Eq, AbstractC52182Sx abstractC52182Sx, C29X c29x, InterfaceC118555i8 interfaceC118555i8, AbstractC36490HVj abstractC36490HVj, C120905mt c120905mt, C120855mo c120855mo, C27096Con c27096Con, C2H6 c2h6, C2H6 c2h62, C2H6 c2h63, C2H6 c2h64, C2H6 c2h65, Boolean bool, Boolean bool2, Boolean bool3, Integer num, Integer num2, Integer num3, List list, Function0 function0, Function0 function02, C08R c08r, C08R c08r2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        C24750yX.A0G(abstractC36490HVj, 1);
        C24750yX.A0G(c120905mt, 41);
        this.A0D = abstractC36490HVj;
        this.A06 = c4fk;
        this.A07 = c4ck;
        this.A0L = bool;
        this.A0K = bool2;
        this.A0I = c2h6;
        this.A0G = c2h62;
        this.A0J = c2h63;
        this.A0F = c2h64;
        this.A0M = bool3;
        this.A0N = num;
        this.A0O = num2;
        this.A0P = num3;
        this.A0C = interfaceC118555i8;
        this.A08 = interfaceC88834Ce;
        this.A0A = abstractC52182Sx;
        this.A0B = c29x;
        this.A03 = c08r;
        this.A0S = function0;
        this.A01 = c27096Con;
        this.A09 = abstractC89334Eq;
        this.A0Q = list;
        this.A0E = c120855mo;
        this.A02 = c08r2;
        this.A0R = function02;
        this.A04 = z;
        this.A0U = z2;
        this.A0V = z3;
        this.A0W = z4;
        this.A0T = z5;
        this.A0H = c2h65;
        this.A0X = z6;
        this.A05 = z7;
        this.A00 = c120905mt;
    }

    public static int A05(InterfaceC881248q interfaceC881248q, C2H6 c2h6) {
        return C2H6.A00(AbstractC480329m.A01(interfaceC881248q), c2h6.A00);
    }

    public final boolean A06(C120975n0 c120975n0, C120975n0 c120975n02) {
        C24750yX.A0G(c120975n0, 0);
        C24750yX.A0G(c120975n02, 1);
        Object[] objArr = c120975n0.A08;
        Object[] objArr2 = c120975n02.A08;
        if (objArr == null) {
            if (objArr2 == null && c120975n0.A07 == c120975n02.A07) {
                C1GB c1gb = c120975n0.A02;
                C1GB c1gb2 = c120975n02.A02;
                if (c1gb == null && c1gb2 == null) {
                    return true;
                }
                return C82753sd.A05(c1gb, c1gb2, this.A04);
            }
        } else if (C10M.A0M(objArr, objArr2)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009f A[PHI: r38
      0x009f: PHI (r38v4 boolean) = (r38v0 boolean), (r38v5 boolean) binds: [B:38:0x009d, B:36:0x0099] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a5 A[PHI: r38
      0x00a5: PHI (r38v3 boolean) = (r38v0 boolean), (r38v4 boolean) binds: [B:38:0x009d, B:40:0x00a3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0102 A[PHI: r38 r46
      0x0102: PHI (r38v1 boolean) = (r38v3 boolean), (r38v4 boolean) binds: [B:42:0x00a7, B:40:0x00a3] A[DONT_GENERATE, DONT_INLINE]
      0x0102: PHI (r46v0 boolean) = (r46v2 boolean), (r46v3 boolean) binds: [B:42:0x00a7, B:40:0x00a3] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6 = false;
        C24750yX.A0G(c479229a, 0);
        C121015n4 c121015n4 = (C121015n4) C2JB.A00(c479229a, C121005n3.A00).A00();
        C121025n5 c121025n5 = new C121025n5(c479229a, c121015n4, this);
        C121035n6 c121035n6 = new C121035n6(c121015n4, this);
        ArrayList arrayListA0t = null;
        if (!this.A05 && c479229a.A06.A03.A01.A0L) {
            List list = this.A0Q;
            if (list != null || this.A09 != null) {
                arrayListA0t = AnonymousClass001.A0t();
                if (list != null) {
                    AbstractC12100Xa.A13(list, arrayListA0t);
                }
                AbstractC89334Eq abstractC89334Eq = this.A09;
                if (abstractC89334Eq != null) {
                    arrayListA0t.add(abstractC89334Eq);
                }
            }
            C2H6 c2h6 = this.A0H;
            int iA05 = c2h6 != null ? A05(c479229a, c2h6) : 0;
            List listA0m = AbstractC12100Xa.A0m(this.A00.A01);
            AbstractC36490HVj abstractC36490HVj = this.A0D;
            InterfaceC44603KzN interfaceC44603KzN = abstractC36490HVj.A00;
            C4FK c4fk = this.A06;
            C4CK c4ck = this.A07;
            Boolean bool = this.A0L;
            boolean zBooleanValue = bool != null ? bool.booleanValue() : true;
            C2H6 c2h62 = this.A0I;
            int iA052 = c2h62 != null ? A05(c479229a, c2h62) : 0;
            C2H6 c2h63 = this.A0G;
            int iA053 = c2h63 != null ? A05(c479229a, c2h63) : 0;
            C2H6 c2h64 = this.A0J;
            int iA054 = c2h64 != null ? A05(c479229a, c2h64) : 0;
            C2H6 c2h65 = this.A0F;
            int iA055 = c2h65 != null ? A05(c479229a, c2h65) : 0;
            Function0 function0 = this.A0S;
            boolean zA1S = AnonymousClass001.A1S(function0);
            Boolean bool2 = this.A0M;
            boolean zBooleanValue2 = bool2 != null ? bool2.booleanValue() : false;
            Integer num = this.A0N;
            int iIntValue = num != null ? num.intValue() : 0;
            if (iA05 > 0) {
                z = true;
                if (abstractC36490HVj.A01) {
                    z = false;
                    if (iA05 > 0) {
                        z2 = true;
                        if (!abstractC36490HVj.A01) {
                            z2 = false;
                            if (iA05 <= 0) {
                                z3 = false;
                                z4 = false;
                                z5 = false;
                            } else {
                                z6 = this.A0U;
                                z3 = this.A0V;
                                z4 = this.A0W;
                                z5 = this.A0T;
                            }
                        }
                    }
                }
            }
            Integer num2 = this.A0P;
            int iIntValue2 = num2 != null ? num2.intValue() : -16777216;
            InterfaceC118555i8 interfaceC118555i8 = this.A0C;
            return new C38595IRm(c4fk, c4ck, this.A08, this.A0A, this.A0B, interfaceC44603KzN, interfaceC118555i8, this.A0E, this.A01, listA0m, arrayListA0t, this.A0R, function0, C75213cf.A00, new C22602AoL(this, 2), C161007gQ.A00, c121035n6, c121025n5, iA055, iA053, iIntValue, iIntValue2, iA052, iA054, zBooleanValue, zBooleanValue, z, z5, z6, z3, z4, zBooleanValue2, zA1S, this.A0X, z2);
        }
        C41681s6 c41681s6 = c479229a.A06;
        new C44101wk(c41681s6);
        C121045n7 c121045n7 = new C121045n7();
        c121045n7.A02 = new C186608qJ(this, 4);
        Function0 function02 = this.A0R;
        if (function02 != null) {
            c121045n7.A00 = function02;
        }
        c121045n7.A04 = c121025n5;
        Function0 function03 = this.A0S;
        c121045n7.A01 = function03;
        c121045n7.A03 = c121035n6;
        C121055n8 c121055n8 = new C121055n8(c41681s6, new C120885mr());
        C120885mr c120885mr = c121055n8.A01;
        c120885mr.A09 = c121045n7;
        BitSet bitSet = c121055n8.A02;
        bitSet.set(0);
        AbstractC36490HVj abstractC36490HVj2 = this.A0D;
        c120885mr.A0A = abstractC36490HVj2.A00;
        c120885mr.A05 = this.A06;
        c120885mr.A06 = this.A07;
        c120885mr.A0E = this.A0L;
        c120885mr.A0D = this.A0K;
        C2H6 c2h66 = this.A0I;
        c120885mr.A03 = c2h66 != null ? A05(c479229a, c2h66) : 0;
        C2H6 c2h67 = this.A0G;
        c120885mr.A01 = c2h67 != null ? A05(c479229a, c2h67) : 0;
        C2H6 c2h68 = this.A0J;
        c120885mr.A04 = c2h68 != null ? A05(c479229a, c2h68) : 0;
        C2H6 c2h69 = this.A0F;
        c120885mr.A00 = c2h69 != null ? A05(c479229a, c2h69) : 0;
        c120885mr.A0P = function03 != null;
        c120885mr.A0F = this.A0M;
        c120885mr.A0G = this.A0N;
        c120885mr.A0H = this.A0O;
        c120885mr.A0I = this.A0P;
        c120885mr.A0B = this.A0C;
        c120885mr.A07 = this.A08;
        c120885mr.A08 = this.A0A;
        c121055n8.A1m(null);
        AbstractC89334Eq abstractC89334Eq2 = this.A09;
        if (abstractC89334Eq2 != null) {
            List listA0t = c120885mr.A0J;
            if (listA0t == Collections.EMPTY_LIST) {
                listA0t = AnonymousClass001.A0t();
                c120885mr.A0J = listA0t;
            }
            listA0t.add(abstractC89334Eq2);
        }
        List list2 = this.A0Q;
        if (list2 != null) {
            if (c120885mr.A0J.isEmpty()) {
                c120885mr.A0J = list2;
            } else {
                c120885mr.A0J.addAll(list2);
            }
        }
        c120885mr.A0C = this.A0E;
        c120885mr.A0Q = this.A0X;
        C2H6 c2h610 = this.A0H;
        if (c2h610 != null) {
            int iA056 = A05(c479229a, c2h610);
            if (Integer.valueOf(iA056) != null && iA056 > 0) {
                c120885mr.A02 = iA056;
                if (abstractC36490HVj2.A01) {
                    c120885mr.A0R = true;
                } else {
                    c120885mr.A0K = true;
                }
                c120885mr.A0M = this.A0U;
                c120885mr.A0N = this.A0V;
                c120885mr.A0O = this.A0W;
                c120885mr.A0L = this.A0T;
            }
        }
        AbstractC49322Fi.A00(c121055n8, this.A0B);
        AbstractC88894Cm.A05(bitSet, c121055n8.A03, 1);
        if (!AnonymousClass050.isZeroAlphaLoggingEnabled) {
            return c120885mr;
        }
        c121055n8.A0D();
        return c120885mr;
    }
}
