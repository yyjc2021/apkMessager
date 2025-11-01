package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;

/* loaded from: classes6.dex */
public final class DVO implements C4FA {
    public FbUserSession A00;

    @Override // p000X.C4FA
    /* renamed from: BX5 */
    public boolean isEquivalentTo(C4FA c4fa) {
        return AbstractC22359AkK.A1Z(c4fa, this);
    }

    @Override // p000X.C4FA
    public C2HS Bdb(C2HH c2hh, long j) {
        int iA00;
        AbstractC22356AkH.A1T(c2hh, 0);
        int iA08 = C18N.A08(C1CO.A0B(this.A00, 0), 36602527351511330L);
        if (iA08 > 1) {
            iA00 = C2H6.A00(c2hh.BAl(), AbstractC480029j.A05(c2hh, C01882._name_removed__res_0x7f19003c)) * iA08;
        } else {
            iA00 = C2H6.A00(c2hh.BAl(), AbstractC480029j.A05(c2hh, C01882._name_removed__res_0x7f19003e));
        }
        return new C2HS(C49502Gb.A01(j), iA00, null);
    }

    @Override // p000X.C4BZ
    public /* bridge */ /* synthetic */ boolean isEquivalentTo(Object obj) {
        return AbstractC22359AkK.A1Z(obj, this);
    }
}
