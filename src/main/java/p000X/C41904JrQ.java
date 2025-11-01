package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.JrQ */
/* loaded from: classes8.dex */
public final class C41904JrQ {
    public EnumC39956Ixd A00;
    public C41908JrX A01;
    public InterfaceC56208RyC A02;

    public /* synthetic */ C41904JrQ(EnumC39956Ixd enumC39956Ixd, C41908JrX c41908JrX, int i) {
        enumC39956Ixd = (i & 1) != 0 ? EnumC39956Ixd.A03 : enumC39956Ixd;
        C59921Tzu c59921Tzu = C59921Tzu.A03;
        C24750yX.A0K(c59921Tzu, "null cannot be cast to non-null type kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMap<K of kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMap.Companion.emptyOf, V of kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMap.Companion.emptyOf>");
        c41908JrX = (i & 4) != 0 ? C41908JrX.A00() : c41908JrX;
        C18P.A1J(enumC39956Ixd, c41908JrX);
        this.A00 = enumC39956Ixd;
        this.A02 = c59921Tzu;
        this.A01 = c41908JrX;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static final C41904JrQ A00(EnumC39956Ixd enumC39956Ixd, C41908JrX c41908JrX, InterfaceC56208RyC interfaceC56208RyC) {
        C24750yX.A0G(interfaceC56208RyC, 1);
        C18P.A1J(enumC39956Ixd, c41908JrX);
        C41904JrQ c41904JrQ = new C41904JrQ();
        c41904JrQ.A00 = enumC39956Ixd;
        c41904JrQ.A02 = interfaceC56208RyC;
        c41904JrQ.A01 = c41908JrX;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c41904JrQ;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C41904JrQ) {
                C41904JrQ c41904JrQ = (C41904JrQ) obj;
                if (this.A00 != c41904JrQ.A00 || !C24750yX.areEqual(this.A02, c41904JrQ.A02) || !C24750yX.areEqual(this.A01, c41904JrQ.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, AnonymousClass002.A03(this.A02, C18N.A06(this.A00)));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("HomeData(loadingState=");
        sbA0k.append(this.A00);
        sbA0k.append(", allSections=");
        sbA0k.append(this.A02);
        sbA0k.append(", pageInfo=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }

    public C41904JrQ() {
        this(null, null, 7);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
