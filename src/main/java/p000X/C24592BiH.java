package p000X;

import android.text.InputFilter;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.BiH, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24592BiH extends C1H4 {
    public int A00;
    public FbUserSession A01;
    public C41681s6 A02;
    public C89744Gn A03;
    public MigColorScheme A04;
    public String A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29284Dq9.A00);
        C24072BZt c24072BZtA05 = C25503Bxf.A05(this.A02);
        EnumC25925CJx enumC25925CJx = EnumC25925CJx.A02;
        C25503Bxf c25503Bxf = c24072BZtA05.A01;
        c25503Bxf.A0I = enumC25925CJx;
        c24072BZtA05.A2S(this.A04);
        c25503Bxf.A04 = 16385;
        c24072BZtA05.A2Q(new InputFilter.LengthFilter(75));
        c24072BZtA05.A01.A05 = 75;
        c24072BZtA05.A2M(true);
        c24072BZtA05.A1L(C01882._name_removed__res_0x7f19000e);
        c24072BZtA05.A01.A0U = true;
        c24072BZtA05.A2P(this.A00);
        c24072BZtA05.A2R(this.A03);
        c24072BZtA05.A1m((C57162hE) c2jgA00.A00());
        c24072BZtA05.A01.A0M = this.A05;
        return C24072BZt.A06(c24072BZtA05);
    }
}
