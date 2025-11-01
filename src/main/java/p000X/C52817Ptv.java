package p000X;

import java.util.Map;

/* renamed from: X.Ptv, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52817Ptv {
    public C96224f2 A00;
    public C52832PuB A01;

    public final String A00(C96224f2 c96224f2, EnumC96304fB enumC96304fB) {
        Map mapA12 = C18N.A12(AbstractC10760Rg.A0o(enumC96304fB.name(), QAU.A00(c96224f2.A00), c96224f2.A01, ':', ':'), (Map) this.A01.A07.get());
        if (mapA12 != null) {
            return (String) mapA12.get("data");
        }
        return null;
    }

    public final void A01(EnumC96304fB enumC96304fB, String str) {
        C24750yX.A0I(enumC96304fB, str);
        this.A01.A00(this.A00, enumC96304fB, str);
    }
}
