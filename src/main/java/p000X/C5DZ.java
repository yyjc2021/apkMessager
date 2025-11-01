package p000X;

import android.graphics.Color;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;

/* renamed from: X.5DZ */
/* loaded from: classes4.dex */
public final class C5DZ implements InterfaceC163607kj {
    @Override // p000X.InterfaceC163607kj
    public /* bridge */ /* synthetic */ C1GB AKk(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC162297iV interfaceC162297iV, C5CH c5ch) {
        C56832gd c56832gdA2N;
        C109835Da c109835Da = (C109835Da) interfaceC162297iV;
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, c41681s6);
        C18O.A1L(c109835Da, 2, c5ch);
        MigColorScheme migColorSchemeA0Z = AbstractC93754aD.A0Z(c41681s6.A0C, 66203);
        CharSequence charSequence = c109835Da.A00;
        C29T c29t = C29T.A04;
        C29V c29v = C29V.A0B;
        C2H1 c2h1 = new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, null, null, EnumC49722Gy.A04, c29v, null, c29t, migColorSchemeA0Z, null, charSequence, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, zA0Q, false, zA0Q, false, false, false, false);
        List list = c109835Da.A01;
        if (list.isEmpty()) {
            c56832gdA2N = null;
        } else {
            C56812gb c56812gbA01 = AbstractC186978qw.A01(list);
            C56842ge c56842geA05 = C56832gd.A05(c41681s6);
            c56842geA05.A2T(fbUserSession);
            c56842geA05.A0L();
            c56842geA05.A2V(c56812gbA01);
            c56842geA05.A2U(migColorSchemeA0Z);
            c56842geA05.A2S(2);
            c56842geA05.A2R(16.0f);
            C18O.A13(c56842geA05, EnumC45451zD.A07, AnonymousClass277.END);
            c56842geA05.A0G();
            c56842geA05.A2W(false);
            c56842geA05.A2H(false);
            C56832gd c56832gd = c56842geA05.A01;
            c56832gd.A0B = false;
            c56832gd.A01 = Color.argb(zA0Q ? 1 : 0, 0, 0, 0);
            c56832gdA2N = c56842geA05.A2N();
        }
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A2U();
        anonymousClass273A01.A2P(c56832gdA2N);
        anonymousClass273A01.A2P(c2h1);
        return anonymousClass273A01.A00;
    }

    @Override // p000X.InterfaceC163607kj
    public Class BH9() {
        return C109835Da.class;
    }
}
