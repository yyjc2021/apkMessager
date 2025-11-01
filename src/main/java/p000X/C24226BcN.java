package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BcN, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24226BcN extends C1H4 {
    public FbUserSession A00;
    public C26880Cl4 A01;
    public MigColorScheme A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        AbstractC22353AkE.A1U(c479229a);
        C29X c29xA0F = AbstractC22362AkN.A0F(AbstractC22355AkG.A0L(AbstractC22362AkN.A0m(this.A02)));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        DBB dbbA00 = AbstractC22358AkJ.A0k().A00(c2h4A0V.A00, this.A02);
        dbbA00.A0M("SDK debug options");
        C27858DAo c27858DAoA00 = C27858DAo.A00();
        c27858DAoA00.A09("Register with PIN");
        C27858DAo.A02(dbbA00, c27858DAoA00, this, 83);
        C27858DAo c27858DAoA002 = C27858DAo.A00();
        c27858DAoA002.A09("Create Offline Virtual Device");
        C27858DAo.A02(dbbA00, c27858DAoA002, this, 84);
        C27858DAo c27858DAoA003 = C27858DAo.A00();
        c27858DAoA003.A09("Opt Out of Backup");
        C27858DAo.A02(dbbA00, c27858DAoA003, this, 85);
        C27858DAo c27858DAoA004 = C27858DAo.A00();
        c27858DAoA004.A09("Login with PIN");
        C27858DAo.A02(dbbA00, c27858DAoA004, this, 86);
        C27858DAo c27858DAoA005 = C27858DAo.A00();
        c27858DAoA005.A09("Reset PIN");
        C27858DAo.A02(dbbA00, c27858DAoA005, this, 87);
        C27858DAo c27858DAoA006 = C27858DAo.A00();
        c27858DAoA006.A09("Read Client State");
        C27858DAo.A02(dbbA00, c27858DAoA006, this, 88);
        C27858DAo c27858DAoA007 = C27858DAo.A00();
        c27858DAoA007.A09("Fetch Backup Status");
        C27858DAo.A02(dbbA00, c27858DAoA007, this, 89);
        C27858DAo c27858DAoA008 = C27858DAo.A00();
        c27858DAoA008.A09("Remove Device");
        C27858DAo.A02(dbbA00, c27858DAoA008, this, 90);
        C27858DAo c27858DAoA009 = C27858DAo.A00();
        c27858DAoA009.A09("Delete Backup");
        C27858DAo.A02(dbbA00, c27858DAoA009, this, 91);
        return DBB.A00(c41681s6, c2h4A0V, c29xA0F, dbbA00);
    }
}
