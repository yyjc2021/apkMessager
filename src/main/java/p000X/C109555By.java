package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.5By */
/* loaded from: classes4.dex */
public final class C109555By implements InterfaceC163587kh {
    @Override // p000X.InterfaceC163587kh
    public /* bridge */ /* synthetic */ C1GB AKi(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC162277iT interfaceC162277iT) {
        C109565Bz c109565Bz = (C109565Bz) interfaceC162277iT;
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0H(c41681s6, 1, c109565Bz);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        String str = c109565Bz.A01;
        C29T c29t = C29T.A03;
        C29V c29v = C29V.A0B;
        MigColorScheme migColorScheme = c109565Bz.A00;
        anonymousClass273A01.A2P(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, null, null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, str, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
        return anonymousClass273A01.A00;
    }

    @Override // p000X.InterfaceC163587kh
    public Class BH9() {
        return C109565Bz.class;
    }
}
