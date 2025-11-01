package p000X;

import com.google.common.base.Preconditions;

/* renamed from: X.GFa, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC34256GFa {
    public static final C34181GBe A00(C2MG c2mg, EnumC32503FMv enumC32503FMv, C1CS c1cs, String str, String str2, String str3, String str4, String str5, long j) {
        C24750yX.A0G(str, 0);
        Preconditions.checkArgument(AbstractC34391GLo.A02(enumC32503FMv), "%s is not a valid user item type", enumC32503FMv);
        return new C34181GBe(null, c2mg, enumC32503FMv, c1cs, null, str, null, str2, str3, str4, str5, null, null, null, null, j, 0L, 0L, 0L, 0L, false, false, false, false, false, false, false, false);
    }

    public static final C34181GBe A01(String str, String str2, String str3, long j) {
        C24750yX.A0G(str, 0);
        return new C34181GBe(null, C2MG.A04, EnumC32503FMv.A0D, C1CS.A04, null, str, null, str2, null, null, str3, null, null, null, null, j, 0L, 0L, 0L, 0L, false, false, false, false, false, false, false, false);
    }
}
