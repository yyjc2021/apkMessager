package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Glj, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35169Glj implements InterfaceC36292HMt {
    public final /* synthetic */ C34180GBd A00;

    public C35169Glj(C34180GBd c34180GBd) {
        this.A00 = c34180GBd;
    }

    @Override // p000X.InterfaceC36292HMt
    public final void CCk(ImmutableList immutableList, ImmutableList immutableList2) {
        C34180GBd c34180GBd = this.A00;
        GA6 ga6 = c34180GBd.A09;
        FbUserSession fbUserSession = c34180GBd.A01;
        InterfaceC36293HMu interfaceC36293HMu = c34180GBd.A08;
        MigColorScheme migColorScheme = c34180GBd.A0F;
        C34180GBd.A00(c34180GBd, null, ga6.A01(fbUserSession, interfaceC36293HMu, migColorScheme, immutableList), immutableList2 != null ? ga6.A01(fbUserSession, c34180GBd.A08, migColorScheme, immutableList2) : null);
    }
}
