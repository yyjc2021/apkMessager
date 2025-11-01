package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01925;
import com.facebook.user.model.User;

/* renamed from: X.Evu */
/* loaded from: classes7.dex */
public final class C31928Evu extends C1H4 {
    public View.OnClickListener A00;
    public View.OnClickListener A01;
    public FbUserSession A02;
    public MigColorScheme A03;
    public User A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C2H4 c2h4A00 = C1GB.A00(c41681s6A0N);
        String strA03 = this.A04.A0a.A03();
        C24750yX.A0C(strA03);
        String strA09 = AbstractC480029j.A09(c2h4A00, strA03, 2132029462);
        String strA08 = AbstractC480029j.A08(c2h4A00, 2132029185);
        MigColorScheme migColorScheme = this.A03;
        C33291be c33291be = new C33291be();
        c33291be.A01 = Integer.valueOf(C01925.restrict_nux);
        CAV cav = new CAV(AbstractC22362AkN.A03(c33291be, migColorScheme, C01925.restrict_nux_dark), AbstractC22351AkC.A00(627), "NotReadyToBlockRestrictNuxComponent error");
        String strA082 = AbstractC480029j.A08(c2h4A00, 2132029186);
        String strA02 = this.A04.A0a.A02();
        C24750yX.A0C(strA02);
        String strA092 = AbstractC480029j.A09(c2h4A00, strA02, 2132029451);
        return AbstractC165617oR.A0H(new C25014Bp5(null, CJ9.A03, new BW5(new BT7(this.A01, this.A00, strA092, AbstractC480029j.A08(c2h4A00, 2132029187)), cav, strA08, strA082, strA09, null, true, true), null, this.A03, false), c41681s6A0N, c2h4A00);
    }
}
