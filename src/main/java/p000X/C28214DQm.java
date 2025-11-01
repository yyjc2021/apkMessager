package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.DQm, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28214DQm implements InterfaceC36322HNx {
    public final /* synthetic */ View A00;
    public final /* synthetic */ EnumC131656Hr A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ CV3 A03;
    public final /* synthetic */ C122265pH A04;
    public final /* synthetic */ MigColorScheme A05;

    public C28214DQm(View view, EnumC131656Hr enumC131656Hr, FbUserSession fbUserSession, CV3 cv3, C122265pH c122265pH, MigColorScheme migColorScheme) {
        this.A00 = view;
        this.A05 = migColorScheme;
        this.A04 = c122265pH;
        this.A03 = cv3;
        this.A01 = enumC131656Hr;
        this.A02 = fbUserSession;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00c4  */
    @Override // p000X.InterfaceC36322HNx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void CIh(InterfaceC36411HRl interfaceC36411HRl) {
        C24750yX.A0G(interfaceC36411HRl, 0);
        View view = this.A00;
        Context contextA0B = AbstractC93734aB.A0B(view);
        C93834aM c93834aM = (C93834aM) AbstractC272018e.A07(contextA0B, 67082);
        int iAs9 = interfaceC36411HRl.As9();
        if (iAs9 == 61) {
            if (view.getParent() != null) {
                AbstractC22359AkK.A17(contextA0B, view, this.A05, c93834aM, 2132022895);
            }
            C122265pH c122265pH = this.A04;
            String str = c122265pH.A06;
            C122265pH c122265pH2 = new C122265pH(C0RG.A01, str, c122265pH.A03, c122265pH.A04, c122265pH.A05, c122265pH.A07, c122265pH.A08, c122265pH.A00, c122265pH.A01, c122265pH.A09);
            CV3 cv3 = this.A03;
            C477828k c477828k = cv3.A04;
            c477828k.A07(c122265pH, c122265pH2);
            EnumC131656Hr enumC131656Hr = this.A01;
            String str2 = enumC131656Hr == EnumC131656Hr.A08 ? "NOTIF_FRIEND_REQUEST_PUSH_MESSENGER" : null;
            FbUserSession fbUserSession = this.A02;
            AbstractC22359AkK.A0V().A05(EnumC81693qi.A05, enumC131656Hr, C2KN.A07, C2KO.A0i);
            Context context = cv3.A00;
            if (AbstractC33223Flz.A00(fbUserSession)) {
                C273418w.A0G(cv3.A03);
                if (C2Yz.A00(fbUserSession)) {
                    DDI ddi = new DDI(fbUserSession, cv3, c122265pH, str2);
                    C273418w.A0G(cv3.A03);
                    if (!C18N.A1X(C1CO.A03(), 72341349642804033L)) {
                        C477828k.A00(context, c477828k, str, "PYMK_MESSENGER_FRIEND_REQUESTS_LEFT_NAV", str2, null);
                    }
                    new GBW(context, ddi, C39E.LEFT_NAV, fbUserSession, this.A05, str).A00();
                } else {
                    C477828k.A00(context, c477828k, str, "PYMK_MESSENGER_FRIEND_REQUESTS_LEFT_NAV", str2, null);
                }
            }
        } else if (iAs9 == 62) {
            if (view.getParent() != null) {
                AbstractC22359AkK.A17(contextA0B, view, this.A05, c93834aM, 2132022903);
            }
            C122265pH c122265pH3 = this.A04;
            String str3 = c122265pH3.A06;
            C122265pH c122265pH4 = new C122265pH(C0RG.A0C, str3, c122265pH3.A03, c122265pH3.A04, c122265pH3.A05, c122265pH3.A07, c122265pH3.A08, c122265pH3.A00, c122265pH3.A01, c122265pH3.A09);
            CV3 cv32 = this.A03;
            cv32.A04.A07(c122265pH3, c122265pH4);
            C273418w.A0G(cv32.A02);
            DAB.A02(this.A02, null, 8, Long.parseLong(str3));
            AbstractC22359AkK.A0V().A05(EnumC81693qi.A0d, this.A01, C2KN.A07, C2KO.A0i);
        }
        CV3 cv33 = this.A03;
        D5Q d5q = cv33.A05;
        if (d5q != null) {
            d5q.A01();
        }
        cv33.A05 = null;
    }
}
