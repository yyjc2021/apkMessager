package p000X;

import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.9KS, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9KS extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public List A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        List<C209469xc> list = this.A02;
        if (list.isEmpty()) {
            return new C479929i();
        }
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        for (C209469xc c209469xc : list) {
            FbUserSession fbUserSession = this.A00;
            EnumC34141dR enumC34141dR = c209469xc.A04;
            C24750yX.A0C(enumC34141dR);
            Uri uri = c209469xc.A02;
            int i = c209469xc.A01;
            MigColorScheme migColorScheme = this.A01;
            int i2 = c209469xc.A00;
            View.OnClickListener onClickListener = c209469xc.A03;
            C24750yX.A0C(onClickListener);
            boolean z = c209469xc.A06;
            boolean z2 = c209469xc.A07;
            boolean z3 = c209469xc.A05;
            C18O.A1N(fbUserSession, 1, migColorScheme);
            C196449Nn c196449Nn = new C196449Nn();
            c196449Nn.A04 = fbUserSession;
            c196449Nn.A05 = enumC34141dR;
            c196449Nn.A02 = uri;
            c196449Nn.A01 = i;
            c196449Nn.A06 = migColorScheme;
            c196449Nn.A00 = i2;
            c196449Nn.A03 = onClickListener;
            c196449Nn.A08 = z;
            c196449Nn.A09 = z2;
            c196449Nn.A07 = z3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA1R.add(c196449Nn);
        }
        float fA02 = AbstractC165607oQ.A02(EnumC45451zD.A03);
        C9K9 c9k9 = new C9K9();
        c9k9.A01 = arrayListA1R;
        c9k9.A00 = fA02;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9k9;
    }
}
