package p000X;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.5DW */
/* loaded from: classes4.dex */
public final class C5DW implements InterfaceC163607kj {
    @Override // p000X.InterfaceC163607kj
    public /* bridge */ /* synthetic */ C1GB AKk(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC162297iV interfaceC162297iV, C5CH c5ch) {
        AnonymousClass571 anonymousClass571 = (AnonymousClass571) interfaceC162297iV;
        C24750yX.A0G(c41681s6, 1);
        C24750yX.A0G(anonymousClass571, 2);
        C24750yX.A0G(c5ch, 3);
        C2IJ c2ijA05 = C2II.A05(c41681s6, 0);
        C2II c2ii = c2ijA05.A00;
        c2ii.A0a = false;
        c2ijA05.A2W(anonymousClass571.A00);
        c2ijA05.A2Q(c5ch.A01);
        Integer num = anonymousClass571.A01;
        c2ii.A0L = num != null ? num.intValue() : c5ch.A00;
        c2ijA05.A2U(c5ch.A02);
        c2ii.A0e = c5ch.A04;
        c2ii.A0b = true;
        c2ijA05.A2V(TextUtils.TruncateAt.END);
        Context context = c41681s6.A0C;
        C24750yX.A0C(context);
        c2ii.A0S = AbstractC109225Ar.A00(context);
        return c2ijA05.A2N();
    }

    @Override // p000X.InterfaceC163607kj
    public Class BH9() {
        return AnonymousClass571.class;
    }
}
