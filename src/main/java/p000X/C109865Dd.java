package p000X;

import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.5Dd */
/* loaded from: classes4.dex */
public final class C109865Dd implements InterfaceC163607kj {
    @Override // p000X.InterfaceC163607kj
    public /* bridge */ /* synthetic */ C1GB AKk(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC162297iV interfaceC162297iV, C5CH c5ch) {
        C109875De c109875De = (C109875De) interfaceC162297iV;
        C18Q.A0W(c41681s6, c109875De, c5ch);
        C2IJ c2ijA05 = C2II.A05(c41681s6, 0);
        c2ijA05.A2W(c109875De.A01);
        c2ijA05.A2Q(c5ch.A01);
        int i = c5ch.A00;
        C2II c2ii = c2ijA05.A00;
        c2ii.A0L = i;
        c2ijA05.A2U(c5ch.A02);
        c2ii.A0e = c5ch.A04;
        c2ijA05.A2R(c109875De.A00);
        c2ijA05.A2V(TextUtils.TruncateAt.END);
        c2ii.A0Z = c5ch.A03;
        c2ii.A0S = AbstractC109225Ar.A00(C41681s6.A00(c41681s6));
        return c2ijA05.A2N();
    }

    @Override // p000X.InterfaceC163607kj
    public Class BH9() {
        return C109875De.class;
    }
}
