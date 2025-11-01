package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bf8 */
/* loaded from: classes6.dex */
public final class C24397Bf8 extends C1H4 {
    public FbUserSession A00;
    public C57162hE A01;
    public C27501CwE A02;
    public IFB A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        IFB ifb = this.A03;
        C23889BPq c23889BPqA00 = AbstractC26472Ce7.A00(ifb);
        C41681s6 c41681s6 = c479229a.A06;
        MigColorScheme migColorSchemeA0d = AbstractC22360AkL.A0d(c41681s6, 66205);
        C64X c64x = new C64X(AbstractC22358AkJ.A01(c479229a, c23889BPqA00.A06), c23889BPqA00.A00);
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61672qw.A00(AbstractC22362AkN.A0J(AbstractC165637oT.A0V(C0RG.A00, c64x, 2), 4.0d, 0), C0RG.A01, 1.0f, 1);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C57162hE c57162hE = this.A01;
        C24750yX.A0G(ifb, 1);
        C24258Bct c24258Bct = new C24258Bct();
        c24258Bct.A01 = ifb;
        c24258Bct.A00 = c57162hE;
        c24258Bct.A02 = c23889BPqA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c24258Bct);
        FbUserSession fbUserSession = this.A00;
        C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(C22597AoG.A00(this, 37));
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(migColorSchemeA0d, 2);
        C24520Bh7 c24520Bh7 = new C24520Bh7();
        c24520Bh7.A00 = fbUserSession;
        c24520Bh7.A04 = migColorSchemeA0d;
        c24520Bh7.A02 = ifb;
        c24520Bh7.A03 = c23889BPqA00;
        c24520Bh7.A01 = c49332FjA0b;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c24520Bh7);
        C22597AoG c22597AoGA00 = C22597AoG.A00(this, 38);
        C24519Bh6 c24519Bh6 = new C24519Bh6();
        c24519Bh6.A00 = fbUserSession;
        c24519Bh6.A03 = migColorSchemeA0d;
        c24519Bh6.A01 = ifb;
        c24519Bh6.A02 = c23889BPqA00;
        c24519Bh6.A04 = c22597AoGA00;
        return AbstractC22358AkJ.A0S(c24519Bh6, c41681s6, c2h4A0V, c29xA00);
    }
}
