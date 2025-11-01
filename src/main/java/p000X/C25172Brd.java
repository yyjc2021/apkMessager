package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Brd */
/* loaded from: classes6.dex */
public final class C25172Brd extends C1H4 {
    public static final U9Q A06;
    public final MigColorScheme A00;
    public final View.OnClickListener A01;
    public final CharSequence A02;
    public final CharSequence A03;
    public final boolean A04;
    public final boolean A05;

    static {
        EnumC44601xd enumC44601xd = EnumC44601xd.A06;
        A06 = new C2O6(C0DG.A01(-1711276033, enumC44601xd.Aw8()), C0DG.A01(1711276032, enumC44601xd.AiN()));
    }

    public C25172Brd(View.OnClickListener onClickListener, MigColorScheme migColorScheme, CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
        AbstractC22360AkL.A1N(migColorScheme, charSequence);
        this.A00 = migColorScheme;
        this.A05 = z;
        this.A04 = z2;
        this.A03 = charSequence;
        this.A02 = charSequence2;
        this.A01 = onClickListener;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C22877At9 c22877At9A2N;
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(c41681s6.A0C);
        C22830AsO c22830AsOA06 = C22830AsO.A06(c41681s6);
        CharSequence charSequence = this.A02;
        if (charSequence == null || AbstractC18130li.A0Q(charSequence)) {
            charSequence = this.A03;
        }
        c22830AsOA06.A2L(charSequence);
        c22830AsOA06.A2P(fbUserSessionA0G);
        boolean z = this.A05;
        c22830AsOA06.A2U(z ? "" : this.A03);
        View.OnClickListener onClickListener = this.A01;
        C22831AsP c22831AsP = c22830AsOA06.A01;
        c22831AsP.A03 = onClickListener;
        c22830AsOA06.A2M(this.A04);
        c22830AsOA06.A2Q(z ? A06 : EnumC44601xd.A06);
        if (z) {
            C22876At8 c22876At8A05 = C22877At9.A05(c41681s6);
            c22876At8A05.A2Q(this.A00);
            c22876At8A05.A01.A01 = EnumC45781zm.A04;
            c22876At8A05.A2P(24.0f);
            c22877At9A2N = c22876At8A05.A2N();
        } else {
            c22877At9A2N = null;
        }
        c22831AsP.A05 = AbstractC165627oS.A0U(c22877At9A2N);
        c22830AsOA06.A2R(C29V.A0G);
        c22830AsOA06.A2S(this.A00);
        c22830AsOA06.A0K();
        return c22830AsOA06.A2N();
    }
}
