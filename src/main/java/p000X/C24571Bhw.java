package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bhw, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24571Bhw extends C1H4 {
    public View.OnClickListener A00;
    public FbUserSession A01;
    public EnumC94054aj A02;
    public MigColorScheme A03;
    public CharSequence A04;
    public Integer A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        U9Q c2o6;
        C22830AsO c22830AsOA06 = C22830AsO.A06(AbstractC165617oR.A0I(c479229a));
        c22830AsOA06.A2P(this.A01);
        c22830AsOA06.A2U(this.A04);
        View.OnClickListener onClickListener = this.A00;
        C22831AsP c22831AsP = c22830AsOA06.A01;
        c22831AsP.A03 = onClickListener;
        Integer num = this.A05;
        Integer num2 = C0RG.A0C;
        if (num == num2) {
            c2o6 = C29V.A0G;
        } else {
            int iAiN = EnumC65142xE.A05.AiN();
            c2o6 = new C2O6(iAiN, iAiN);
        }
        c22830AsOA06.A2Q(c2o6);
        c22830AsOA06.A2R(num == num2 ? C29V.A04 : C29V.A0G);
        c22830AsOA06.A2S(this.A03);
        c22831AsP.A0C = this.A02;
        c22830AsOA06.A0K();
        return c22830AsOA06.A2N();
    }
}
