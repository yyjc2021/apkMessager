package p000X;

import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* renamed from: X.Tz5 */
/* loaded from: classes11.dex */
public final class C59874Tz5 implements Function2, Function3, C08Q, C08R, C08S, C08T, C08Z, InterfaceC068108b, C08U, C08W, C08X, InterfaceC068208c, InterfaceC068308d, InterfaceC068508f, InterfaceC068608g, InterfaceC068808i, InterfaceC068908j, C08l, C08V {
    public int A00;
    public U60 A01;
    public Object A02;
    public List A03;
    public boolean A04;

    public static int A00(InterfaceC10960Sg interfaceC10960Sg, C59874Tz5 c59874Tz5) {
        interfaceC10960Sg.DCg(c59874Tz5.A00);
        c59874Tz5.A07(interfaceC10960Sg);
        return interfaceC10960Sg.AEg(c59874Tz5) ? 2 : 1;
    }

    public static Object A01(InterfaceC10960Sg interfaceC10960Sg, C59874Tz5 c59874Tz5, Object obj, int i) {
        int iA00 = (A00(interfaceC10960Sg, c59874Tz5) << 4) | i;
        Object obj2 = c59874Tz5.A02;
        C24750yX.A0K(obj2, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"p1\")] kotlin.Any?, @[ParameterName(name = \"c\")] androidx.compose.runtime.Composer, @[ParameterName(name = \"changed\")] kotlin.Int, kotlin.Any?>");
        C07260Aa.A04(obj2, 3);
        Object objInvoke = ((Function3) obj2).invoke(obj, interfaceC10960Sg, Integer.valueOf(iA00));
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new C59834TyQ(i, 5, c59874Tz5, obj));
        }
        return objInvoke;
    }

    public static Object A02(InterfaceC10960Sg interfaceC10960Sg, C59874Tz5 c59874Tz5, Object obj, Object obj2, int i) {
        int iA00 = (A00(interfaceC10960Sg, c59874Tz5) << 7) | i;
        Object obj3 = c59874Tz5.A02;
        C24750yX.A0K(obj3, "null cannot be cast to non-null type kotlin.Function4<@[ParameterName(name = \"p1\")] kotlin.Any?, @[ParameterName(name = \"p2\")] kotlin.Any?, @[ParameterName(name = \"c\")] androidx.compose.runtime.Composer, @[ParameterName(name = \"changed\")] kotlin.Int, kotlin.Any?>");
        C07260Aa.A04(obj3, 4);
        Object objInvoke = ((C08Q) obj3).invoke(obj, obj2, interfaceC10960Sg, Integer.valueOf(iA00));
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new C59836TyS(i, 2, c59874Tz5, obj, obj2));
        }
        return objInvoke;
    }

    public static Object A03(InterfaceC10960Sg interfaceC10960Sg, final C59874Tz5 c59874Tz5, final Object obj, final Object obj2, final Object obj3, final int i) {
        int iA00 = (A00(interfaceC10960Sg, c59874Tz5) << 10) | i;
        Object obj4 = c59874Tz5.A02;
        C24750yX.A0K(obj4, "null cannot be cast to non-null type kotlin.Function5<@[ParameterName(name = \"p1\")] kotlin.Any?, @[ParameterName(name = \"p2\")] kotlin.Any?, @[ParameterName(name = \"p3\")] kotlin.Any?, @[ParameterName(name = \"c\")] androidx.compose.runtime.Composer, @[ParameterName(name = \"changed\")] kotlin.Int, kotlin.Any?>");
        C07260Aa.A04(obj4, 5);
        Object objInvoke = ((C08R) obj4).invoke(obj, obj2, obj3, interfaceC10960Sg, Integer.valueOf(iA00));
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new Function2() { // from class: X.Tys
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj5, Object obj6) {
                    C59874Tz5.A03((InterfaceC10960Sg) obj5, this.A01, obj, obj2, obj3, AbstractC58458THb.A01(i) | 1);
                    return C0Es.A00;
                }
            });
        }
        return objInvoke;
    }

    public static Object A04(InterfaceC10960Sg interfaceC10960Sg, final C59874Tz5 c59874Tz5, final Object obj, final Object obj2, final Object obj3, final Object obj4, final int i) {
        int iA00 = (A00(interfaceC10960Sg, c59874Tz5) << 13) | i;
        Object obj5 = c59874Tz5.A02;
        C24750yX.A0K(obj5, "null cannot be cast to non-null type kotlin.Function6<@[ParameterName(name = \"p1\")] kotlin.Any?, @[ParameterName(name = \"p2\")] kotlin.Any?, @[ParameterName(name = \"p3\")] kotlin.Any?, @[ParameterName(name = \"p4\")] kotlin.Any?, @[ParameterName(name = \"c\")] androidx.compose.runtime.Composer, @[ParameterName(name = \"changed\")] kotlin.Int, kotlin.Any?>");
        C07260Aa.A04(obj5, 6);
        Object objInvoke = ((C08S) obj5).invoke(obj, obj2, obj3, obj4, interfaceC10960Sg, Integer.valueOf(iA00));
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new Function2() { // from class: X.Tyu
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj6, Object obj7) {
                    C59874Tz5.A04((InterfaceC10960Sg) obj6, this.A01, obj, obj2, obj3, obj4, AbstractC58458THb.A01(i) | 1);
                    return C0Es.A00;
                }
            });
        }
        return objInvoke;
    }

    public static Object A05(InterfaceC10960Sg interfaceC10960Sg, final C59874Tz5 c59874Tz5, final Object obj, final Object obj2, final Object obj3, final Object obj4, final Object obj5, final Object obj6, final Object obj7, final Object obj8, final Object obj9, final Object obj10, final int i, int i2) {
        interfaceC10960Sg.DCg(c59874Tz5.A00);
        c59874Tz5.A07(interfaceC10960Sg);
        int i3 = 1 << 1;
        if (interfaceC10960Sg.AEg(c59874Tz5)) {
            i3 = 2 << 1;
        }
        Object obj11 = c59874Tz5.A02;
        C24750yX.A0K(obj11, "null cannot be cast to non-null type kotlin.Function13<@[ParameterName(name = \"p1\")] kotlin.Any?, @[ParameterName(name = \"p2\")] kotlin.Any?, @[ParameterName(name = \"p3\")] kotlin.Any?, @[ParameterName(name = \"p4\")] kotlin.Any?, @[ParameterName(name = \"p5\")] kotlin.Any?, @[ParameterName(name = \"p6\")] kotlin.Any?, @[ParameterName(name = \"p7\")] kotlin.Any?, @[ParameterName(name = \"p8\")] kotlin.Any?, @[ParameterName(name = \"p9\")] kotlin.Any?, @[ParameterName(name = \"p10\")] kotlin.Any?, @[ParameterName(name = \"c\")] androidx.compose.runtime.Composer, @[ParameterName(name = \"changed\")] kotlin.Int, @[ParameterName(name = \"changed1\")] kotlin.Int, kotlin.Any?>");
        C07260Aa.A04(obj11, 13);
        Object objBUd = ((C08Z) obj11).BUd(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, interfaceC10960Sg, Integer.valueOf(i), Integer.valueOf(i2 | i3));
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new Function2() { // from class: X.Tyx
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj12, Object obj13) {
                    C59874Tz5 c59874Tz52 = this.A01;
                    Object obj14 = obj;
                    Object obj15 = obj2;
                    Object obj16 = obj3;
                    Object obj17 = obj4;
                    Object obj18 = obj5;
                    Object obj19 = obj6;
                    Object obj20 = obj7;
                    Object obj21 = obj8;
                    Object obj22 = obj9;
                    Object obj23 = obj10;
                    int i4 = i;
                    C59874Tz5.A05((InterfaceC10960Sg) obj12, c59874Tz52, obj14, obj15, obj16, obj17, obj18, obj19, obj20, obj21, obj22, obj23, i4 | 1, i4);
                    return C0Es.A00;
                }
            });
        }
        return objBUd;
    }

    public static Object A06(InterfaceC10960Sg interfaceC10960Sg, final C59874Tz5 c59874Tz5, final Object obj, final Object obj2, final Object obj3, final Object obj4, final Object obj5, final Object obj6, final Object obj7, final Object obj8, final Object obj9, final Object obj10, final Object obj11, final int i, final int i2) {
        int iA00 = i2 | (A00(interfaceC10960Sg, c59874Tz5) << 4);
        Object obj12 = c59874Tz5.A02;
        C24750yX.A0K(obj12, "null cannot be cast to non-null type kotlin.Function14<@[ParameterName(name = \"p1\")] kotlin.Any?, @[ParameterName(name = \"p2\")] kotlin.Any?, @[ParameterName(name = \"p3\")] kotlin.Any?, @[ParameterName(name = \"p4\")] kotlin.Any?, @[ParameterName(name = \"p5\")] kotlin.Any?, @[ParameterName(name = \"p6\")] kotlin.Any?, @[ParameterName(name = \"p7\")] kotlin.Any?, @[ParameterName(name = \"p8\")] kotlin.Any?, @[ParameterName(name = \"p9\")] kotlin.Any?, @[ParameterName(name = \"p10\")] kotlin.Any?, @[ParameterName(name = \"p11\")] kotlin.Any?, @[ParameterName(name = \"c\")] androidx.compose.runtime.Composer, @[ParameterName(name = \"changed\")] kotlin.Int, @[ParameterName(name = \"changed1\")] kotlin.Int, kotlin.Any?>");
        C07260Aa.A04(obj12, 14);
        Object objBUe = ((InterfaceC068108b) obj12).BUe(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, interfaceC10960Sg, Integer.valueOf(i), Integer.valueOf(iA00));
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new Function2() { // from class: X.Tyz
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj13, Object obj14) {
                    C59874Tz5.A06((InterfaceC10960Sg) obj13, this.A02, obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, AbstractC58458THb.A01(i) | 1, AbstractC58458THb.A01(i2));
                    return C0Es.A00;
                }
            });
        }
        return objBUe;
    }

    private final void A07(InterfaceC10960Sg interfaceC10960Sg) {
        C58610TZj c58610TZjA0w;
        if (!this.A04 || (c58610TZjA0w = ((C11000Sk) interfaceC10960Sg).A0w()) == null) {
            return;
        }
        c58610TZjA0w.A01 |= 1;
        if (A08(this.A01, c58610TZjA0w)) {
            this.A01 = c58610TZjA0w;
            return;
        }
        List listA0t = this.A03;
        if (listA0t == null) {
            listA0t = AnonymousClass001.A0t();
            this.A03 = listA0t;
        } else {
            int size = listA0t.size();
            for (int i = 0; i < size; i++) {
                if (A08((U60) listA0t.get(i), c58610TZjA0w)) {
                    listA0t.set(i, c58610TZjA0w);
                    return;
                }
            }
        }
        listA0t.add(c58610TZjA0w);
    }

    public static final boolean A08(U60 u60, U60 u602) {
        C57296Skj c57296Skj;
        if (u60 == null) {
            return true;
        }
        if (!(u60 instanceof C58610TZj) || !(u602 instanceof C58610TZj)) {
            return false;
        }
        C58610TZj c58610TZj = (C58610TZj) u60;
        return c58610TZj.A05 == null || (c57296Skj = c58610TZj.A04) == null || !c57296Skj.A01() || u60.equals(u602) || C24750yX.areEqual(c58610TZj.A04, ((C58610TZj) u602).A04);
    }

    public Object A09(InterfaceC10960Sg interfaceC10960Sg, int i) {
        interfaceC10960Sg.DCg(this.A00);
        A07(interfaceC10960Sg);
        int i2 = 1 << 1;
        if (interfaceC10960Sg.AEg(this)) {
            i2 = 2 << 1;
        }
        Object obj = this.A02;
        C24750yX.A0K(obj, "null cannot be cast to non-null type kotlin.Function2<@[ParameterName(name = \"c\")] androidx.compose.runtime.Composer, @[ParameterName(name = \"changed\")] kotlin.Int, kotlin.Any?>");
        C07260Aa.A04(obj, 2);
        Object objInvoke = ((Function2) obj).invoke(interfaceC10960Sg, Integer.valueOf(i | i2));
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new C43343Kdn(this, 1));
        }
        return objInvoke;
    }

    @Override // p000X.C08Z
    public /* bridge */ /* synthetic */ Object BUd(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13) {
        return A05((InterfaceC10960Sg) obj11, this, obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, AnonymousClass001.A01(obj12), AnonymousClass001.A01(obj13));
    }

    @Override // p000X.InterfaceC068108b
    public /* bridge */ /* synthetic */ Object BUe(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14) {
        return A06((InterfaceC10960Sg) obj12, this, obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, AnonymousClass001.A01(obj13), AnonymousClass001.A01(obj14));
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return A01((InterfaceC10960Sg) obj2, this, obj, AnonymousClass001.A01(obj3));
    }

    @Override // p000X.C08T
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C08R
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return A03((InterfaceC10960Sg) obj4, this, obj, obj2, obj3, AnonymousClass001.A01(obj5));
    }

    @Override // p000X.C08U
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8) {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C08S
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        return A04((InterfaceC10960Sg) obj5, this, obj, obj2, obj3, obj4, AnonymousClass001.A01(obj6));
    }

    @Override // p000X.C08Q
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        return A02((InterfaceC10960Sg) obj3, this, obj, obj2, AnonymousClass001.A01(obj4));
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return A09((InterfaceC10960Sg) obj, AnonymousClass001.A01(obj2));
    }
}
