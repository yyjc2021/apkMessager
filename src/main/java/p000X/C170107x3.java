package p000X;

/* renamed from: X.7x3 */
/* loaded from: classes5.dex */
public final class C170107x3 {
    public static final EnumC77263iL A00(C2M9 c2m9) {
        int iOrdinal = c2m9.ordinal();
        return iOrdinal != 12 ? iOrdinal != 13 ? iOrdinal != 0 ? iOrdinal != 1 ? iOrdinal != 23 ? EnumC77263iL.A0L : EnumC77263iL.A0E : EnumC77263iL.A0C : EnumC77263iL.A0G : EnumC77263iL.A02 : EnumC77263iL.A03;
    }

    public void A01(C2M9 c2m9, Integer num, Integer num2) {
        C18O.A1M(num, 2, num2);
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(1861));
        if (c62112rgA0A.isSampled()) {
            EnumC77263iL enumC77263iLA00 = A00(c2m9);
            c62112rgA0A.A6X("thread_id", null);
            c62112rgA0A.A7f("creation_session_id", null);
            AbstractC93734aB.A1K(enumC77263iLA00, c62112rgA0A);
            c62112rgA0A.A5q(null, "view_name");
            c62112rgA0A.A5q(num.intValue() != 2 ? EnumC26025CNz.OPEN_STICKER_STORE : EnumC26025CNz.OPEN_STICKER_TAB, "selected_item");
            C62112rg.A07(c62112rgA0A, AbstractC93724aA.A00(89), 20);
            c62112rgA0A.Beo();
        }
    }

    public void A02(C2M9 c2m9, Integer num, Integer num2) {
        C24750yX.A0J(num, num2);
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(1862));
        if (c62112rgA0A.isSampled()) {
            EnumC77263iL enumC77263iLA00 = A00(c2m9);
            c62112rgA0A.A6X("thread_id", null);
            c62112rgA0A.A7f("creation_session_id", null);
            AbstractC93734aB.A1K(enumC77263iLA00, c62112rgA0A);
            c62112rgA0A.A5q(C9ZX.UNKNOWN, "view_name");
            C62112rg.A07(c62112rgA0A, AbstractC93724aA.A00(89), 20);
            c62112rgA0A.Beo();
        }
    }
}
