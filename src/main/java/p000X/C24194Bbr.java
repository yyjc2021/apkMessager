package p000X;

import android.text.SpannableString;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bbr, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24194Bbr extends C1H4 {
    public FbUserSession A00;
    public BTM A01;
    public MigColorScheme A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C271918d c271918dA00 = C271918d.A00(82246);
        BTM btm = this.A01;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        String str = btm.A03;
        MigColorScheme migColorScheme = this.A02;
        Object obj = btm.A00;
        AbstractC22364AkP.A13(c2h4A0V, migColorScheme, C28261DSh.A00(obj, 78), str);
        DBB dbbA00 = ((C27464CvY) c271918dA00.get()).A00(c41681s62, migColorScheme);
        Object objA01 = C272118f.A01(100027);
        FbUserSession fbUserSession = this.A00;
        String str2 = btm.A01;
        SpannableString spannableStringA0G = AbstractC22360AkL.A0G(AbstractC22361AkM.A0D(c41681s62.A0C, str2), new C22897AtV(2, fbUserSession, c41681s62, objA01, migColorScheme), c41681s62.A0P(2132021779));
        String str3 = btm.A02;
        C29687Dwg c29687DwgA01 = C29687Dwg.A01(obj, 3);
        C27858DAo c27858DAoA00 = C27858DAo.A00();
        c27858DAoA00.A09(str3);
        c27858DAoA00.A05 = spannableStringA0G;
        C27858DAo.A02(dbbA00, c27858DAoA00, c29687DwgA01, 54);
        dbbA00.A0A();
        return AbstractC165617oR.A0H(dbbA00.A0A(), c41681s6, c2h4A0V);
    }
}
