package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class Go1 implements InterfaceC36418HRy {
    public C4G2 A00;
    public C0M4 A01;
    public C0M4 A02;
    public InterfaceC76673fl A03;
    public C36051h5 A04;
    public C36021h2 A05;
    public Function A06;

    @Override // p000X.C4EX
    public void AEA() {
        C36051h5 c36051h5 = this.A04;
        if (c36051h5 != null) {
            c36051h5.AEA();
        }
    }

    @Override // p000X.C4EX
    public void Cwp(C4G2 c4g2) {
        C06D.A02(c4g2);
        this.A00 = c4g2;
    }

    @Override // p000X.C4EX
    public /* bridge */ /* synthetic */ void DCN(Object obj) {
        C36051h5 c36051h5A03;
        C32797Fc5 c32797Fc5 = (C32797Fc5) obj;
        if (C0DB.A01(c32797Fc5.A04)) {
            return;
        }
        FbUserSession fbUserSessionA0F = ECI.A0F(this.A03);
        ImmutableList immutableList = c32797Fc5.A04;
        if (immutableList == null) {
            c36051h5A03 = null;
        } else {
            C36021h2 c36021h2 = this.A05;
            C24750yX.A0G(fbUserSessionA0F, 0);
            c36051h5A03 = c36021h2.A03(fbUserSessionA0F, immutableList, -1);
        }
        this.A04 = c36051h5A03;
        if (c36051h5A03 != null) {
            c36051h5A03.A01 = new EGY(c32797Fc5, this, 2);
            c36051h5A03.A0A();
        }
    }
}
