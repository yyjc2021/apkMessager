package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.base.Preconditions;

/* loaded from: classes11.dex */
public final class TXq implements View.OnClickListener {
    public final /* synthetic */ int A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C0M4 A02;
    public final /* synthetic */ TVv A03;
    public final /* synthetic */ String A04;

    public TXq(FbUserSession fbUserSession, C0M4 c0m4, TVv tVv, String str, int i) {
        this.A03 = tVv;
        this.A02 = c0m4;
        this.A04 = str;
        this.A00 = i;
        this.A01 = fbUserSession;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i;
        int iA05 = C0DX.A05(-1130003166);
        TVv tVv = this.A03;
        int[] iArr = TVv.A0U;
        if (AbstractC56224RyX.A0X(tVv) == null) {
            i = 1645452010;
        } else {
            C58540TMl c58540TMl = (C58540TMl) this.A02.get();
            String str = this.A04;
            InterfaceC36408HRi interfaceC36408HRi = tVv.A0J;
            Preconditions.checkNotNull(interfaceC36408HRi);
            long jA07 = AbstractC93734aB.A07(((EIG) interfaceC36408HRi).A01.A05 + 86400000);
            C58462jc c58462jcA0X = AbstractC56224RyX.A0X(tVv);
            int i2 = this.A00;
            c58540TMl.A02(AbstractC34428GQz.A02(c58462jcA0X, i2, false), str, jA07);
            InterfaceC36408HRi interfaceC36408HRi2 = tVv.A0J;
            Preconditions.checkNotNull(interfaceC36408HRi2);
            FbUserSession fbUserSession = this.A01;
            TVv.A04(fbUserSession, tVv, interfaceC36408HRi2, str, i2);
            InterfaceC36408HRi interfaceC36408HRi3 = tVv.A0J;
            Preconditions.checkNotNull(interfaceC36408HRi3);
            TVv.A07(tVv, interfaceC36408HRi3, str, i2);
            TVv.A03(fbUserSession, tVv);
            C0M4 c0m4 = tVv.A09;
            FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(c0m4);
            C28061Ce c28061Ce = GI1.A0S;
            if (!fbSharedPreferencesA0Q.Ac7(c28061Ce, false)) {
                C18N.A1I(C18P.A0V(c0m4), c28061Ce, true);
            }
            i = 1028345464;
        }
        C0DX.A0B(i, iA05);
    }
}
