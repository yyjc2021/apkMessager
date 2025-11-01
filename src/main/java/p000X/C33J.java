package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.33J, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C33J extends C1H4 {
    public View.OnClickListener A00;
    public FbUserSession A01;
    public EnumC34131dQ A02;
    public MigColorScheme A03;
    public String A04;
    public String A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C29Y c29y = C29X.A02;
        C29X c29x = new C29X(null, new C61672qw(C0RG.A00, 100.0f, 0));
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        C29X c29xA00 = C61682qx.A00(C61682qx.A00(c29x, C0RG.A06, 0, C18O.A05(enumC45451zD)), C0RG.A07, 0, C18O.A05(enumC45451zD));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        FbUserSession fbUserSession = this.A01;
        C45761zk c45761zk = (C45761zk) C272118f.A01(16710);
        C41681s6 c41681s62 = c2h4A00.A00;
        C2H4 c2h4A002 = C1GB.A00(c41681s62);
        EnumC34131dQ enumC34131dQ = this.A02;
        if (enumC34131dQ != null) {
            C2GB c2gb = new C2GB(c2h4A002.A00, new C2G9());
            c2gb.A2R(fbUserSession);
            c2gb.A2S(Integer.valueOf(c2h4A002.toString().hashCode()));
            c2gb.A0p(32.0f);
            c2gb.A0a(32.0f);
            c2gb.A0F();
            c2gb.A2P(0);
            MigColorScheme migColorScheme = this.A03;
            c2gb.A2Q(migColorScheme.BCk());
            int iB7P = migColorScheme.B7P();
            C2G9 c2g9 = c2gb.A01;
            c2g9.A00 = iB7P;
            c2g9.A03 = c45761zk.A0A(enumC34131dQ, migColorScheme.B7P());
            c2g9.A06 = this.A04;
            View.OnClickListener onClickListener = this.A00;
            if (onClickListener != null) {
                c2gb.A1a(new C49332Fj(new C22439Ald(onClickListener, 11)));
            }
            c2h4A002.A00(c2gb.A2N());
        }
        String str = this.A05;
        if (str != null) {
            C2HE c2heA05 = C2H9.A05(c2h4A002.A00, 0);
            c2heA05.A0G();
            c2heA05.A0R();
            c2heA05.A0f(70.0f);
            c2heA05.A2p(this.A03);
            c2heA05.A2q(str);
            c2heA05.A2Y();
            c2heA05.A2U();
            c2heA05.A2g(1);
            c2h4A002.A00(c2heA05.A2N());
        }
        c2h4A00.A00(C2H5.A03(c41681s62, c2h4A002));
        return C2H5.A0F(c41681s6, c2h4A00, c29xA00);
    }
}
