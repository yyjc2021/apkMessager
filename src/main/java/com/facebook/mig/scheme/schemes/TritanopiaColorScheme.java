package com.facebook.mig.scheme.schemes;

import com.facebook.mig.scheme.schemes.delegating.DelegatingMigColorScheme;
import p000X.AbstractC26697Ci5;
import p000X.C3l4;
import p000X.EnumC45781zm;
import p000X.U9Q;

/* loaded from: classes3.dex */
public final class TritanopiaColorScheme extends DelegatingMigColorScheme {
    @Override // com.facebook.mig.scheme.schemes.delegating.DelegatingMigColorScheme, com.facebook.mig.scheme.interfaces.MigColorScheme
    public int CsG(U9Q u9q) {
        if (u9q instanceof C3l4) {
            int iOrdinal = ((C3l4) u9q).ordinal();
            if (iOrdinal == 1) {
                return AbstractC26697Ci5.A00;
            }
            if (iOrdinal == 5) {
                return -4406590;
            }
            if (iOrdinal == 6) {
                return -14888500;
            }
        }
        if ((u9q instanceof EnumC45781zm) && ((EnumC45781zm) u9q).ordinal() == 1) {
            return -12546669;
        }
        return super.CsG(u9q);
    }
}
