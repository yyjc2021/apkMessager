package p000X;

import android.view.View;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Be3, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24330Be3 extends C1H4 {
    public FbUserSession A00;
    public InterfaceC22212Ahp A01;
    public MigColorScheme A02;
    public C142566lf A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C49302Fg c49302FgA2N;
        C24750yX.A0G(c479229a, 0);
        C142566lf c142566lf = this.A03;
        boolean z = false;
        InterfaceC22212Ahp interfaceC22212Ahp = this.A01;
        ImmutableList immutableList = (ImmutableList) C2J4.A00(c479229a, new C22445All(this, 49), new Object[]{c142566lf, interfaceC22212Ahp});
        E8S e8s = (E8S) C2J4.A00(c479229a, C29673DwS.A00(this, 1), new Object[]{interfaceC22212Ahp, c142566lf});
        View.OnClickListener onClickListener = (View.OnClickListener) C2J4.A00(c479229a, C29673DwS.A00(this, 0), new Object[]{interfaceC22212Ahp, c142566lf});
        C41681s6 c41681s6 = c479229a.A06;
        BZQ bzqA06 = C25494BxW.A06(c41681s6);
        bzqA06.A2P(this.A00);
        bzqA06.A2R(immutableList);
        bzqA06.A2Q(this.A02);
        bzqA06.A01.A07 = c142566lf.A0S;
        int i = c142566lf.A05;
        if (i == 0) {
            c49302FgA2N = null;
        } else {
            C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
            c49312FhA05.A2T(ImageView.ScaleType.CENTER_INSIDE);
            c49312FhA05.A0a(38.0f);
            c49312FhA05.A0p(38.0f);
            AbstractC165617oR.A1J(c49312FhA05, EnumC45451zD.A04, AnonymousClass277.RIGHT);
            c49312FhA05.A2R(i);
            c49302FgA2N = c49312FhA05.A2N();
        }
        bzqA06.A01.A02 = AbstractC165627oS.A0U(c49302FgA2N);
        CharSequence charSequenceA01 = c142566lf.A01();
        C25494BxW c25494BxW = bzqA06.A01;
        c25494BxW.A08 = charSequenceA01;
        c25494BxW.A06 = c142566lf.A0B;
        if (c142566lf.A0Y && e8s != null) {
            z = true;
        }
        c25494BxW.A0A = z;
        AbstractC22355AkG.A1H(bzqA06, new C29971E3m(3, c479229a, this));
        C25494BxW c25494BxW2 = bzqA06.A01;
        c25494BxW2.A03 = e8s;
        c25494BxW2.A00 = onClickListener;
        c25494BxW2.A0D = c142566lf.A0Z;
        C25494BxW c25494BxWA2N = bzqA06.A2N();
        C24750yX.A0C(c25494BxWA2N);
        if (!C18N.A1X(C1CO.A08(), 2342169206948125680L)) {
            return c25494BxWA2N;
        }
        C29Y c29y = C29X.A02;
        return AbstractC165647oU.A0O(c25494BxWA2N, c41681s6, null, AbstractC165607oQ.A0t(C0RG.A04, C29793Dya.A00, 2));
    }
}
