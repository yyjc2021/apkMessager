package p000X;

/* loaded from: classes6.dex */
public abstract class Ca9 {
    public static final U9Q A00(EnumC25883CId enumC25883CId, Integer num, boolean z) {
        U9Q u9q;
        C24750yX.A0G(enumC25883CId, 0);
        if (z) {
            u9q = C29V.A0C;
        } else {
            int iIntValue = num.intValue();
            u9q = (iIntValue == 0 || iIntValue == 1 || iIntValue == 3) ? enumC25883CId == EnumC25883CId.A03 ? C29V.A0G : C29V.A04 : enumC25883CId == EnumC25883CId.A03 ? EnumC84673wg.A0D : EnumC84673wg.A04;
        }
        return u9q;
    }
}
