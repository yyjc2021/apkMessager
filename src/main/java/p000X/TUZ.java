package p000X;

/* loaded from: classes11.dex */
public abstract class TUZ {
    /* JADX WARN: Removed duplicated region for block: B:23:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final UE0 A00(UE0 ue0, UE0 ue02, TDS[] tdsArr) {
        S52 s52 = S52.A00;
        S57 s57 = new S57();
        s57.A02 = s52;
        s57.A04 = new C57378SmI();
        s57.A03 = s52.A00;
        s57.A01 = s52.size();
        s57.A00 = s52;
        for (TDS tds : tdsArr) {
            AbstractC57231SjI abstractC57231SjI = tds.A01;
            C24750yX.A0K(abstractC57231SjI, "null cannot be cast to non-null type androidx.compose.runtime.ProvidableCompositionLocal<kotlin.Any?>");
            if (!tds.A00) {
                C24750yX.A0K(abstractC57231SjI, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
                if (!ue0.containsKey(abstractC57231SjI)) {
                    s57.put(abstractC57231SjI, abstractC57231SjI.A01(tds, (U7W) ue02.get(abstractC57231SjI)));
                }
            }
        }
        return s57.A05();
    }

    public static CWC A01(InterfaceC10960Sg interfaceC10960Sg, C11000Sk c11000Sk, int i) {
        interfaceC10960Sg.DCf(i);
        return (CWC) A05(AbstractC57789SvB.A00, C11000Sk.A09(c11000Sk));
    }

    public static CWC A02(C11000Sk c11000Sk, AbstractC57231SjI abstractC57231SjI) {
        return (CWC) A05(abstractC57231SjI, C11000Sk.A09(c11000Sk));
    }

    public static C57220Sj5 A03(C11000Sk c11000Sk, AbstractC57231SjI abstractC57231SjI) {
        return (C57220Sj5) A05(abstractC57231SjI, C11000Sk.A09(c11000Sk));
    }

    public static Object A04(C11000Sk c11000Sk, AbstractC57231SjI abstractC57231SjI) {
        return A05(abstractC57231SjI, C11000Sk.A09(c11000Sk));
    }

    public static final Object A05(AbstractC57231SjI abstractC57231SjI, UE0 ue0) {
        C24750yX.A0K(abstractC57231SjI, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
        Object obj = ue0.get(abstractC57231SjI);
        if (obj == null) {
            obj = abstractC57231SjI instanceof S4K ? ((S4K) abstractC57231SjI).A00 : abstractC57231SjI.A00;
        }
        return ((U7W) obj).Cl7(ue0);
    }
}
