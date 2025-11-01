package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.AoK, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC22601AoK {
    public static C1083556v A00(EnumC34131dQ enumC34131dQ, EnumC45771zl enumC45771zl, EnumC45781zm enumC45781zm, MigColorScheme migColorScheme, String str) {
        C1083556v c1083556v = new C1083556v();
        c1083556v.A01 = enumC34131dQ;
        c1083556v.A02 = enumC45771zl;
        c1083556v.A03 = enumC45781zm;
        c1083556v.A05 = str;
        c1083556v.A00 = 0;
        c1083556v.A04 = migColorScheme;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c1083556v;
    }

    public static C1083556v A01(EnumC45771zl enumC45771zl, MigColorScheme migColorScheme, String str) {
        return A00(EnumC34131dQ.A1u, enumC45771zl, EnumC45781zm.A0K, migColorScheme, str);
    }

    public static void A02(C58H c58h, C1083656w c1083656w, MigColorScheme migColorScheme, ImmutableList.Builder builder, String str) {
        builder.add((Object) A01(EnumC45771zl.SIZE_24, migColorScheme, str));
        ImmutableList immutableListBuild = builder.build();
        C24750yX.A0C(immutableListBuild);
        c1083656w.A06(immutableListBuild);
        Integer numValueOf = Integer.valueOf(EnumC45451zD.A07.A00());
        Preconditions.checkNotNull(numValueOf);
        c1083656w.A0B = numValueOf;
        c58h.A2P(c1083656w.A00());
    }
}
