package p000X;

/* renamed from: X.6dn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C138296dn {
    public final C2CD A00(C6J9 c6j9) {
        Object objA02 = c6j9.A02("CoverImageParamsKey");
        if (objA02 == null) {
            return null;
        }
        if (objA02 instanceof C2CD) {
            C2CD c2cd = (C2CD) objA02;
            C56522SCd c56522SCdA01 = HVB.A01(c6j9);
            if (c2cd.A09 != null || c56522SCdA01 == null) {
                return c2cd;
            }
            C2F8 c2f8A02 = C2F8.A02(c2cd);
            c2f8A02.A06 = C8AF.A01(c56522SCdA01.A0F(113126854), c56522SCdA01.A0F(-1221029593));
            return c2f8A02.A04();
        }
        if (!(objA02 instanceof Object[])) {
            return null;
        }
        Object[] objArr = (Object[]) objA02;
        C24750yX.A0G(objArr, 0);
        Object obj = objArr.length == 0 ? null : objArr[0];
        if (obj instanceof C2CD) {
            return (C2CD) obj;
        }
        return null;
    }
}
