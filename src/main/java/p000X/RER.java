package p000X;

import java.security.GeneralSecurityException;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RER implements InterfaceC55884Rrf {
    public static final RER A00 = new RER();
    public static final QJ8 A01 = new QJ8(new REZ(8), C51930POr.class, InterfaceC55834RqZ.class);

    @Override // p000X.InterfaceC55884Rrf
    public Class AtH() {
        return InterfaceC55834RqZ.class;
    }

    @Override // p000X.InterfaceC55884Rrf
    public Class B7W() {
        return InterfaceC55834RqZ.class;
    }

    @Override // p000X.InterfaceC55884Rrf
    public /* bridge */ /* synthetic */ Object DLy(final C52658Pr6 primitives) throws GeneralSecurityException {
        REL rel = new REL();
        rel.A02 = primitives;
        if (!primitives.A01.A00.isEmpty()) {
            AbstractC53646QUq.A00(primitives);
        }
        QAA qaa = AbstractC53646QUq.A00;
        rel.A01 = qaa;
        rel.A00 = qaa;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return rel;
    }
}
