package p000X;

import kotlin.jvm.functions.Function2;

/* renamed from: X.THa */
/* loaded from: classes11.dex */
public abstract class AbstractC58457THa {
    /* JADX WARN: Removed duplicated region for block: B:83:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00b6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(InterfaceC10960Sg interfaceC10960Sg, TDS tds, Function2 function2, int i) {
        U7W u7w;
        C56373S3s c56373S3s;
        interfaceC10960Sg.DCg(-149765515);
        C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
        UE0 ue0A09 = C11000Sk.A09(c11000Sk);
        C11000Sk.A0o(c11000Sk, AbstractC11020Sm.A02, null, 201, 0);
        Object objA0G = C11000Sk.A0G(c11000Sk);
        if (C24750yX.areEqual(objA0G, C10950Sf.A00)) {
            u7w = null;
        } else {
            C24750yX.A0K(objA0G, "null cannot be cast to non-null type androidx.compose.runtime.ValueHolder<kotlin.Any?>");
            u7w = (U7W) objA0G;
        }
        AbstractC57231SjI abstractC57231SjI = tds.A01;
        C24750yX.A0K(abstractC57231SjI, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
        U7W u7wA01 = abstractC57231SjI.A01(tds, u7w);
        boolean zAreEqual = C24750yX.areEqual(u7wA01, u7w);
        if (!zAreEqual) {
            C11000Sk.A0n(c11000Sk, u7wA01);
        }
        boolean z = true;
        boolean z2 = false;
        if (c11000Sk.A0W) {
            if (tds.A00 || !ue0A09.containsKey(abstractC57231SjI)) {
                ue0A09 = ue0A09.CkI(abstractC57231SjI, u7wA01);
            }
            c11000Sk.A0c = true;
        } else {
            THU thu = c11000Sk.A0G;
            Object objA0J = thu.A0J(thu.A01);
            C24750yX.A0K(objA0J, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            UE0 ue0 = (UE0) objA0J;
            if (!c11000Sk.BEM() || !zAreEqual) {
                if (tds.A00 || !ue0A09.containsKey(abstractC57231SjI)) {
                    ue0A09 = ue0A09.CkI(abstractC57231SjI, u7wA01);
                    if (!c11000Sk.A0a && ue0 == ue0A09) {
                        z = false;
                    }
                    z2 = z;
                    if (z && !c11000Sk.A0W) {
                        c56373S3s = c11000Sk.A04;
                        if (c56373S3s == null) {
                            c56373S3s = new C56373S3s(6);
                            c11000Sk.A04 = c56373S3s;
                        }
                        c56373S3s.A06(c11000Sk.A0G.A01, ue0A09);
                    }
                } else if (zAreEqual) {
                    if (c11000Sk.A0Z) {
                        if (!c11000Sk.A0Z) {
                        }
                        if (!c11000Sk.A0a) {
                        }
                        z2 = z;
                        if (z) {
                        }
                    } else {
                        ue0A09 = ue0;
                        if (!c11000Sk.A0a) {
                            z = false;
                        }
                        z2 = z;
                        if (z) {
                            c56373S3s = c11000Sk.A04;
                            if (c56373S3s == null) {
                            }
                            c56373S3s.A06(c11000Sk.A0G.A01, ue0A09);
                        }
                    }
                }
            }
        }
        c11000Sk.A0D.A04(c11000Sk.A0Z ? 1 : 0);
        c11000Sk.A0Z = z2;
        c11000Sk.A0E = ue0A09;
        C11000Sk.A0o(c11000Sk, AbstractC11020Sm.A00, ue0A09, 202, 0);
        AbstractC56224RyX.A1L(interfaceC10960Sg, function2, (i >> 3) & 14);
        C11000Sk.A0p(c11000Sk, false);
        C11000Sk.A0p(c11000Sk, false);
        c11000Sk.A0Z = c11000Sk.A0D.A02() != 0;
        c11000Sk.A0E = null;
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new C59834TyQ(i, 3, tds, function2));
        }
    }

    public static final void A01(InterfaceC10960Sg interfaceC10960Sg, Function2 function2, TDS[] tdsArr, int i) {
        UE0 ue0A0A;
        interfaceC10960Sg.DCg(415205898);
        C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
        UE0 ue0A09 = C11000Sk.A09(c11000Sk);
        C11000Sk.A0o(c11000Sk, AbstractC11020Sm.A02, null, 201, 0);
        boolean z = true;
        boolean z2 = false;
        if (c11000Sk.A0W) {
            ue0A0A = C11000Sk.A0A(c11000Sk, ue0A09, TUZ.A00(ue0A09, S52.A00, tdsArr));
            c11000Sk.A0c = true;
        } else {
            THU thu = c11000Sk.A0G;
            Object objA0M = thu.A0M(thu.A01, 0);
            C24750yX.A0K(objA0M, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            UE0 ue0 = (UE0) objA0M;
            THU thu2 = c11000Sk.A0G;
            Object objA0M2 = thu2.A0M(thu2.A01, 1);
            C24750yX.A0K(objA0M2, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            UE0 ue02 = (UE0) objA0M2;
            UE0 ue0A00 = TUZ.A00(ue0A09, ue02, tdsArr);
            if (c11000Sk.BEM() && !c11000Sk.A0a && C24750yX.areEqual(ue02, ue0A00)) {
                C11000Sk.A0l(c11000Sk);
                ue0A0A = ue0;
            } else {
                ue0A0A = C11000Sk.A0A(c11000Sk, ue0A09, ue0A00);
                if (!c11000Sk.A0a && C24750yX.areEqual(ue0A0A, ue0)) {
                    z = false;
                }
                z2 = z;
                if (z && !c11000Sk.A0W) {
                    C56373S3s c56373S3s = c11000Sk.A04;
                    if (c56373S3s == null) {
                        c56373S3s = new C56373S3s(6);
                        c11000Sk.A04 = c56373S3s;
                    }
                    c56373S3s.A06(c11000Sk.A0G.A01, ue0A0A);
                }
            }
        }
        c11000Sk.A0D.A04(c11000Sk.A0Z ? 1 : 0);
        c11000Sk.A0Z = z2;
        c11000Sk.A0E = ue0A0A;
        C11000Sk.A0o(c11000Sk, AbstractC11020Sm.A00, ue0A0A, 202, 0);
        AbstractC56224RyX.A1L(interfaceC10960Sg, function2, (i >> 3) & 14);
        C11000Sk.A0p(c11000Sk, false);
        C11000Sk.A0p(c11000Sk, false);
        c11000Sk.A0Z = c11000Sk.A0D.A02() != 0;
        c11000Sk.A0E = null;
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new C59834TyQ(i, 4, tdsArr, function2));
        }
    }
}
