package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.SmA, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57370SmA {
    public static final C57267Sk0 A00(C57267Sk0 c57267Sk0, TNE tne, U6H u6h, InterfaceC60178UCi interfaceC60178UCi, EnumC56738STv enumC56738STv) {
        if (c57267Sk0 != null && enumC56738STv == c57267Sk0.A06 && C24750yX.areEqual(AbstractC57421Smz.A00(tne, enumC56738STv), c57267Sk0.A02) && interfaceC60178UCi.AjX() == c57267Sk0.A05.AjX() && u6h == c57267Sk0.A04) {
            return c57267Sk0;
        }
        C57267Sk0 c57267Sk02 = C57267Sk0.A07;
        if (c57267Sk02 != null && enumC56738STv == c57267Sk02.A06 && C24750yX.areEqual(AbstractC57421Smz.A00(tne, enumC56738STv), c57267Sk02.A02) && interfaceC60178UCi.AjX() == c57267Sk02.A05.AjX() && u6h == c57267Sk02.A04) {
            return c57267Sk02;
        }
        TNE tneA00 = AbstractC57421Smz.A00(tne, enumC56738STv);
        C58757Tc9 c58757Tc9 = new C58757Tc9(interfaceC60178UCi.AjX(), interfaceC60178UCi.ApI());
        C57267Sk0 c57267Sk03 = new C57267Sk0();
        c57267Sk03.A06 = enumC56738STv;
        c57267Sk03.A02 = tneA00;
        c57267Sk03.A05 = c58757Tc9;
        c57267Sk03.A04 = u6h;
        c57267Sk03.A03 = AbstractC57421Smz.A00(tneA00, enumC56738STv);
        c57267Sk03.A00 = Float.NaN;
        c57267Sk03.A01 = Float.NaN;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C57267Sk0.A07 = c57267Sk03;
        return c57267Sk03;
    }
}
