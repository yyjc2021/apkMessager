package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.5DT */
/* loaded from: classes4.dex */
public final class C5DT implements InterfaceC163597ki {
    @Override // p000X.InterfaceC163597ki
    public /* bridge */ /* synthetic */ C1GB AKj(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC162287iU interfaceC162287iU, C5CG c5cg) {
        C5DU c5du = (C5DU) interfaceC162287iU;
        C24750yX.A0G(fbUserSession, 0);
        C18Q.A0W(c41681s6, c5du, c5cg);
        C9J6 c9j6A05 = C197059Py.A05(c41681s6);
        Drawable drawable = c5du.A04;
        C197059Py c197059Py = c9j6A05.A01;
        c197059Py.A04 = drawable;
        c197059Py.A01 = c5du.A01;
        c197059Py.A00 = c5du.A02;
        c197059Py.A02 = ((AbstractC88894Cm) c9j6A05).A02.A01(c5du.A03);
        c9j6A05.A01.A03 = 2;
        C5CR c5crA05 = C5CQ.A05(c41681s6);
        c5crA05.A2P(fbUserSession);
        c5crA05.A2Q(((AbstractC152487Bh) c5du).A00);
        c5crA05.A2R(c5cg);
        c9j6A05.A01.A05 = c5crA05.A2N();
        c9j6A05.A02.set(0);
        c9j6A05.A0F();
        c9j6A05.A01.A06 = c5du.A00;
        AbstractC88894Cm.A01(c9j6A05.A02, c9j6A05.A03);
        c9j6A05.A0D();
        C197059Py c197059Py2 = c9j6A05.A01;
        C24750yX.A0C(c197059Py2);
        return c197059Py2;
    }

    @Override // p000X.InterfaceC163597ki
    public Class BH9() {
        return C5DU.class;
    }
}
