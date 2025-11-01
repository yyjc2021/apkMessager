package p000X;

import com.facebook.privacy.e2ee.KeyPairVersion;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DVP implements C4FA {
    public Function1 A00;

    @Override // p000X.C4FA
    public boolean BX5(C4FA c4fa) {
        return AbstractC22359AkK.A1Z(c4fa, this);
    }

    @Override // p000X.C4FA
    public C2HS Bdb(C2HH c2hh, long j) {
        long jA02 = C2HI.A02(0, j, 0);
        Function1 function1 = this.A00;
        long jA00 = JF1.A00(C2HK.A00(jA02), (int) (jA02 & KeyPairVersion.UINT32MAX));
        C41735Jmg c41735Jmg = new C41735Jmg();
        c41735Jmg.A00 = jA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C2HS(function1.invoke(c41735Jmg), jA02);
    }

    @Override // p000X.C4BZ
    public /* bridge */ /* synthetic */ boolean isEquivalentTo(Object obj) {
        return AbstractC22359AkK.A1Z(obj, this);
    }
}
