package p000X;

/* renamed from: X.MdC, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47149MdC {
    public static final EnumC44931LCz A00(String str) {
        for (EnumC44931LCz enumC44931LCz : (EnumC44931LCz[]) EnumC44931LCz.A00.toArray(new EnumC44931LCz[0])) {
            if (C24750yX.areEqual(enumC44931LCz.uriPathElement, str)) {
                return enumC44931LCz;
            }
        }
        return EnumC44931LCz.A0R;
    }
}
