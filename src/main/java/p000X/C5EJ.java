package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.5EJ */
/* loaded from: classes4.dex */
public final class C5EJ implements InterfaceC163567kf {
    @Override // p000X.InterfaceC163567kf
    public /* bridge */ /* synthetic */ C1GB AJj(FbUserSession fbUserSession, C1GB c1gb, C41681s6 c41681s6, InterfaceC162267iS interfaceC162267iS) {
        C5EK c5ek = (C5EK) interfaceC162267iS;
        C154867Kx c154867Kx = new C154867Kx();
        C7K1 c7k1 = new C7K1(c154867Kx, c41681s6, 0, 0);
        c7k1.A03 = new String[]{"decoration", "wrappedLayout"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c7k1.A02 = bitSetA1D;
        c7k1.A01 = c154867Kx;
        c7k1.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c154867Kx.A00 = c1gb == null ? null : c1gb.makeShallowCopy();
        BitSet bitSet = c7k1.A02;
        bitSet.set(1);
        c7k1.A01.A01 = c5ek;
        bitSet.set(0);
        AbstractC88894Cm.A00(bitSet, c7k1.A03);
        c7k1.A0D();
        return c7k1.A01;
    }

    @Override // p000X.InterfaceC163567kf
    public Class BH9() {
        return C5EK.class;
    }
}
