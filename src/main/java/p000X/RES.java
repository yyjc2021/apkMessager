package p000X;

import java.security.GeneralSecurityException;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RES implements InterfaceC55884Rrf {
    public static final RES A01 = new RES();
    public static final QJ8 A00 = new QJ8(new REZ(11), C51930POr.class, OVX.class);

    @Override // p000X.InterfaceC55884Rrf
    public Class AtH() {
        return OVX.class;
    }

    @Override // p000X.InterfaceC55884Rrf
    public Class B7W() {
        return OVX.class;
    }

    @Override // p000X.InterfaceC55884Rrf
    public /* bridge */ /* synthetic */ Object DLy(final C52658Pr6 primitives) throws GeneralSecurityException {
        REO reo = new REO();
        reo.A02 = primitives;
        if (!primitives.A01.A00.isEmpty()) {
            AbstractC53646QUq.A00(primitives);
        }
        QAA qaa = AbstractC53646QUq.A00;
        reo.A00 = qaa;
        reo.A01 = qaa;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return reo;
    }
}
