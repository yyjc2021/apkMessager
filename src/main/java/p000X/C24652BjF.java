package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;

/* renamed from: X.BjF */
/* loaded from: classes6.dex */
public final class C24652BjF extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public C27047Cny A02;
    public String A03;
    public String A04;
    public boolean A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        BYM bymA05 = C25424BwO.A05(AbstractC22352AkD.A0N(c479229a));
        FbUserSession fbUserSession = this.A00;
        C25424BwO c25424BwO = bymA05.A01;
        c25424BwO.A00 = fbUserSession;
        BitSet bitSet = bymA05.A02;
        bitSet.set(1);
        c25424BwO.A04 = this.A01;
        bitSet.set(0);
        c25424BwO.A0A = this.A04;
        c25424BwO.A06 = this.A03;
        c25424BwO.A0B = this.A05;
        c25424BwO.A0C = false;
        c25424BwO.A03 = new DSP(this, 11);
        AbstractC88894Cm.A00(bitSet, bymA05.A03);
        bymA05.A0D();
        C25424BwO c25424BwO2 = bymA05.A01;
        C24750yX.A0C(c25424BwO2);
        return c25424BwO2;
    }
}
