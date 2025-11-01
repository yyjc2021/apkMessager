package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.D5y, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC27822D5y {
    public static C1083656w A00(EnumC34131dQ enumC34131dQ, MigColorScheme migColorScheme, CharSequence charSequence) {
        C24750yX.A0G(migColorScheme, 0);
        C57C c57cA01 = A01(enumC34131dQ, migColorScheme, charSequence);
        C1083656w c1083656w = new C1083656w();
        c1083656w.A03 = c57cA01;
        return c1083656w;
    }

    public static C57C A01(EnumC34131dQ enumC34131dQ, MigColorScheme migColorScheme, CharSequence charSequence) {
        return new C57C(enumC34131dQ, EnumC45771zl.SIZE_32, EnumC45781zm.A0J, migColorScheme, charSequence, 0);
    }

    public static C57C A02(EnumC34131dQ enumC34131dQ, MigColorScheme migColorScheme, CharSequence charSequence, int i) {
        C24750yX.A0G(migColorScheme, i);
        return A01(enumC34131dQ, migColorScheme, charSequence);
    }
}
