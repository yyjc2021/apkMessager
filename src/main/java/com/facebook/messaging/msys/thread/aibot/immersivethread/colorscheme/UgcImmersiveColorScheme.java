package com.facebook.messaging.msys.thread.aibot.immersivethread.colorscheme;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.delegating.DelegatingMigColorScheme;
import p000X.C0RG;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C29V;
import p000X.C41051qp;
import p000X.C4EY;
import p000X.EnumC41031qn;
import p000X.U9Q;

/* loaded from: classes2.dex */
public final class UgcImmersiveColorScheme extends DelegatingMigColorScheme {
    public final C4EY A00;

    public UgcImmersiveColorScheme() {
        super((MigColorScheme) C272118f.A01(16650));
        this.A00 = C41051qp.A00(C0RG.A00);
    }

    @Override // com.facebook.mig.scheme.schemes.delegating.DelegatingMigColorScheme, com.facebook.mig.scheme.interfaces.MigColorScheme
    public int CsG(U9Q u9q) {
        C4EY c4ey;
        EnumC41031qn enumC41031qn;
        C24750yX.A0G(u9q, 0);
        if (u9q == C29V.A09) {
            c4ey = this.A00;
            enumC41031qn = EnumC41031qn.A2Q;
        } else {
            if (u9q != C29V.A08) {
                return super.A00.CsG(u9q);
            }
            c4ey = this.A00;
            enumC41031qn = EnumC41031qn.A2P;
        }
        return c4ey.AGq(enumC41031qn).A00;
    }
}
