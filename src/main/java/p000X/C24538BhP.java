package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.BhP, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24538BhP extends C1H4 {
    public FbUserSession A00;
    public C26995Cmx A01;
    public CSj A02;
    public MigColorScheme A03;
    public List A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C273418w c273418wA00 = C273518x.A00(82753);
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA00 = C61672qw.A00(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, AbstractC165607oQ.A0f(-16777216), 2)), num, 100.0f, 0);
        Integer num2 = C0RG.A01;
        C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC165627oS.A0Y(C61672qw.A00(c29xA00, num2, 100.0f, 0), num2, new C29707Dx0(13, c273418wA00, this)), num, new C29707Dx0(14, c273418wA00, this));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A03;
        List list = this.A04;
        CSj cSj = this.A02;
        C26995Cmx c26995Cmx = this.A01;
        C24750yX.A0G(fbUserSession, 1);
        AbstractC93764aE.A0k(2, migColorScheme, list, cSj);
        C24750yX.A0G(c26995Cmx, 5);
        C24537BhO c24537BhO = new C24537BhO();
        c24537BhO.A00 = fbUserSession;
        c24537BhO.A03 = migColorScheme;
        c24537BhO.A04 = list;
        c24537BhO.A02 = cSj;
        c24537BhO.A01 = c26995Cmx;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c24537BhO);
        C29X c29xA01 = C61692qy.A01(null, C0RG.A0Y, C2GD.ABSOLUTE, 1);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        FbUserSession fbUserSession2 = this.A00;
        MigColorScheme migColorScheme2 = this.A03;
        C24750yX.A0G(fbUserSession2, 1);
        C24750yX.A0G(migColorScheme2, 2);
        C24126Bal c24126Bal = new C24126Bal();
        c24126Bal.A00 = fbUserSession2;
        c24126Bal.A01 = migColorScheme2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC165627oS.A1H(c24126Bal, c41681s62, c2h4A0V2, c2h4A0V, c29xA01);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0Y);
    }
}
