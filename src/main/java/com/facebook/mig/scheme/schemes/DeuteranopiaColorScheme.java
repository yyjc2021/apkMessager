package com.facebook.mig.scheme.schemes;

import com.facebook.mig.scheme.schemes.delegating.DelegatingMigColorScheme;
import com.facebook.orca.R$style.C01942;
import p000X.AbstractC26697Ci5;
import p000X.C3l4;
import p000X.EnumC45781zm;
import p000X.U9Q;

/* loaded from: classes6.dex */
public final class DeuteranopiaColorScheme extends DelegatingMigColorScheme {
    @Override // com.facebook.mig.scheme.schemes.delegating.DelegatingMigColorScheme, com.facebook.mig.scheme.interfaces.MigColorScheme
    public int AXM() {
        return AbstractC26697Ci5.A01;
    }

    @Override // com.facebook.mig.scheme.schemes.delegating.DelegatingMigColorScheme, com.facebook.mig.scheme.interfaces.MigColorScheme
    public int AXN() {
        return -8226920;
    }

    @Override // com.facebook.mig.scheme.schemes.delegating.DelegatingMigColorScheme, com.facebook.mig.scheme.interfaces.MigColorScheme
    public int BB9() {
        return -4408107;
    }

    @Override // com.facebook.mig.scheme.schemes.delegating.DelegatingMigColorScheme, com.facebook.mig.scheme.interfaces.MigColorScheme
    public int BBA() {
        return -11710987;
    }

    @Override // com.facebook.mig.scheme.schemes.delegating.DelegatingMigColorScheme, com.facebook.mig.scheme.interfaces.MigColorScheme
    public int BMV() {
        return C01942._name_removed__res_0x7f1f021b;
    }

    @Override // com.facebook.mig.scheme.schemes.delegating.DelegatingMigColorScheme, com.facebook.mig.scheme.interfaces.MigColorScheme
    public int CsG(U9Q u9q) {
        if (u9q instanceof C3l4) {
            int iOrdinal = ((C3l4) u9q).ordinal();
            if (iOrdinal == 1) {
                return AbstractC26697Ci5.A01;
            }
            if (iOrdinal == 5) {
                return -4408107;
            }
            if (iOrdinal == 6) {
                return -11710987;
            }
        }
        if ((u9q instanceof EnumC45781zm) && ((EnumC45781zm) u9q).ordinal() == 1) {
            return -8226920;
        }
        return super.CsG(u9q);
    }
}
