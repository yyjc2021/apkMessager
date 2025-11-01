package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Bcy, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24263Bcy extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public BQR A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C165807ok c165807ok = (C165807ok) AbstractC272018e.A05(68580);
        Object objA05 = AbstractC272018e.A05(32913);
        C8XM c8xm = (C8XM) C2J4.A00(c479229a, new C22590Ao9(objA05, 45), new Object[]{objA05});
        C28462DbD c28462DbD = (C28462DbD) C2J4.A00(c479229a, new C22590Ao9(this, 44), new Object[0]);
        FbUserSession fbUserSession = this.A00;
        BQR bqr = this.A02;
        C22775ArS c22775ArS = bqr.A02;
        boolean zA1S = AnonymousClass001.A1S(c22775ArS.A02);
        return new C196419Nk(fbUserSession, C94L.A00, c28462DbD, c8xm, c165807ok, (ImmutableList) c22775ArS.A01, bqr.A04, c22775ArS.A00, zA1S);
    }
}
