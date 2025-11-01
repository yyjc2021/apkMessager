package p000X;

import java.security.GeneralSecurityException;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class REQ implements InterfaceC55884Rrf {
    public static final REQ A00 = new REQ();
    public static final QJ8 A01 = new QJ8(new REZ(4), C51930POr.class, InterfaceC55833RqY.class);

    @Override // p000X.InterfaceC55884Rrf
    public Class AtH() {
        return InterfaceC55833RqY.class;
    }

    @Override // p000X.InterfaceC55884Rrf
    public Class B7W() {
        return InterfaceC55833RqY.class;
    }

    @Override // p000X.InterfaceC55884Rrf
    public /* bridge */ /* synthetic */ Object DLy(final C52658Pr6 pset) throws GeneralSecurityException {
        REI rei = new REI();
        rei.A02 = pset;
        if (!pset.A01.A00.isEmpty()) {
            AbstractC53646QUq.A00(pset);
        }
        QAA qaa = AbstractC53646QUq.A00;
        rei.A01 = qaa;
        rei.A00 = qaa;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return rei;
    }
}
