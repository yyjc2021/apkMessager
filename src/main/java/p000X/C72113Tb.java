package p000X;

import android.graphics.Rect;
import com.facebook.privacy.e2ee.KeyPairVersion;

/* renamed from: X.3Tb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C72113Tb implements C4FA {
    @Override // p000X.C4FA
    public boolean BX5(C4FA c4fa) {
        C24750yX.A0G(c4fa, 1);
        return C2HV.A03(this, c4fa);
    }

    @Override // p000X.C4FA
    public C2HS Bdb(C2HH c2hh, long j) {
        long jA02 = C2HI.A02(AbstractC49512Gc.A01(j), j, AbstractC49512Gc.A00(j));
        return new C2HS(new Rect(0, 0, C2HK.A00(jA02), (int) (jA02 & KeyPairVersion.UINT32MAX)), jA02);
    }

    @Override // p000X.C4BZ
    public /* bridge */ /* synthetic */ boolean isEquivalentTo(Object obj) {
        C24750yX.A0G(obj, 1);
        return C2HV.A03(this, obj);
    }
}
