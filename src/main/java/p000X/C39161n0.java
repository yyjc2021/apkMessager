package p000X;

/* renamed from: X.1n0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C39161n0 extends C4MW {
    public C39161n0(int i) {
    }

    @Override // p000X.C4MW
    public C39171n1 A00() {
        return C39171n1.A00;
    }

    @Override // p000X.C4MW
    public String A02() {
        return "GuavaModule";
    }

    @Override // p000X.C4MW
    public void A03(C4IJ c4ij) {
        AbstractC78083jy[] abstractC78083jyArr;
        C39191n3 c39191n3 = new C39191n3();
        c39191n3._defaultBoundType = null;
        c4ij.A5f(c39191n3);
        c4ij.A7Y(new C1n5());
        C39211n6 c39211n6 = new C39211n6();
        C47P c47p = ((C39181n2) c4ij).A00;
        C38101kt c38101kt = c47p._typeFactory;
        C49I c49i = c38101kt._typeCache;
        AbstractC78083jy[] abstractC78083jyArr2 = c38101kt._modifiers;
        if (abstractC78083jyArr2 == null) {
            abstractC78083jyArr = new AbstractC78083jy[]{c39211n6};
            c49i = null;
        } else {
            abstractC78083jyArr = (AbstractC78083jy[]) C39201n4.A01(c39211n6, abstractC78083jyArr2);
        }
        C38101kt c38101kt2 = new C38101kt(c38101kt._parser, c49i, c38101kt._classLoader, abstractC78083jyArr);
        c47p._typeFactory = c38101kt2;
        c47p._deserializationConfig = (C38921mD) c47p._deserializationConfig.A0D(c38101kt2);
        c47p._serializationConfig = (C38791m0) c47p._serializationConfig.A0D(c38101kt2);
        c4ij.A5M(new C39221n7());
    }

    public boolean equals(Object obj) {
        return this == obj;
    }

    public int hashCode() {
        return -1784411382;
    }

    public C39161n0() {
    }
}
