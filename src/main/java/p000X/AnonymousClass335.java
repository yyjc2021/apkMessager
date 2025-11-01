package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;

/* renamed from: X.335, reason: invalid class name */
/* loaded from: classes2.dex */
public final class AnonymousClass335 extends C1H4 {
    public C53292Zf A00;
    public MigColorScheme A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C138096dR c138096dR = new C138096dR(c479229a.A06, new C138086dQ());
        C53292Zf c53292Zf = this.A00;
        C138086dQ c138086dQ = c138096dR.A01;
        c138086dQ.A00 = c53292Zf;
        BitSet bitSet = c138096dR.A02;
        bitSet.set(1);
        c138086dQ.A01 = this.A01;
        bitSet.set(0);
        return c138096dR.A2N();
    }
}
