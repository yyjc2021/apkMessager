package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;

/* renamed from: X.BkD */
/* loaded from: classes6.dex */
public final class C24712BkD extends C1H4 {
    public Drawable A00;
    public Drawable A01;
    public FbUserSession A02;
    public ThreadKey A03;
    public CXl A04;
    public ThreadThemeInfo A05;
    public boolean A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C03R[] c03rArrA1R = AbstractC165647oU.A1R();
        D4D d4d = D4D.A01;
        ThreadThemeInfo threadThemeInfo = this.A05;
        int[] iArrA00 = AbstractC69073Ef.A00(threadThemeInfo);
        C41681s6 c41681s6 = c479229a.A06;
        Drawable drawableA00 = d4d.A00(iArrA00, AbstractC165607oQ.A09(c41681s6).getDimensionPixelSize(C01882._name_removed__res_0x7f190092));
        int iA01 = AbstractC22356AkH.A01(c41681s6, AbstractC165617oR.A08(c41681s6, C01882._name_removed__res_0x7f190092));
        boolean z = this.A06;
        Drawable drawable = this.A00;
        Drawable drawable2 = this.A01;
        C29Y c29y = C29X.A02;
        C29X c29xA0P = AbstractC22361AkM.A0P(AbstractC165637oT.A0V(C0RG.A01, "android.widget.Button", 0), new C22405Al5(this, 42));
        int i = z ? 2132034005 : 2132034003;
        String str = threadThemeInfo.A0f;
        C24750yX.A0C(str);
        return AbstractC22352AkD.A0V(new C25030BpL(drawableA00, drawable, drawable2, AbstractC165637oT.A0U(c29xA0P, AbstractC480029j.A09(c479229a, str, i), 0), iA01, z), null, c03rArrA1R);
    }
}
