package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.JYk */
/* loaded from: classes8.dex */
public final class C40930JYk {
    public EnumC39956Ixd A00;
    public InterfaceC60216UDy A01;

    public C40930JYk() {
        EnumC39956Ixd enumC39956Ixd = EnumC39956Ixd.A03;
        U5H u5h = U5H.A01;
        C24750yX.A0G(u5h, 2);
        this.A00 = enumC39956Ixd;
        this.A01 = u5h;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40930JYk) {
                C40930JYk c40930JYk = (C40930JYk) obj;
                if (this.A00 != c40930JYk.A00 || !C24750yX.areEqual(this.A01, c40930JYk.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36435HSq.A0C(AnonymousClass002.A03(this.A01, C18N.A06(this.A00)), AbstractC56782gY.A00()) * 31 * 31;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("UiState(loadingState=");
        sbA0k.append(this.A00);
        sbA0k.append(", listItems=");
        sbA0k.append(this.A01);
        boolean zA1b = AbstractC36440HSv.A1b(", hasNextPage=", sbA0k);
        AbstractC36440HSv.A1S(sbA0k, ", afterCursor=");
        sbA0k.append(", listScrollIndex=");
        sbA0k.append(zA1b ? 1 : 0);
        sbA0k.append(", listScrollOffset=");
        sbA0k.append(zA1b ? 1 : 0);
        sbA0k.append(", paginationError=");
        return AbstractC22360AkL.A0t(null, sbA0k);
    }
}
