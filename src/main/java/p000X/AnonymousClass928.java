package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.928 */
/* loaded from: classes5.dex */
public final class AnonymousClass928 extends AbstractC189488wF {
    public InterfaceC880948m A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C0K4 A04;
    public final C203699lH A05;

    public AnonymousClass928(C79993na c79993na, C80113nm c80113nm) {
        FbUserSession fbUserSessionA04;
        super(c79993na, c80113nm);
        this.A04 = AnonymousClass016.A00(C0RG.A0C, C191488zs.A00);
        this.A05 = (C203699lH) AbstractC272018e.A05(69397);
        Context contextA0H = C18P.A0H();
        C24750yX.A0C(contextA0H);
        this.A02 = C273318u.A01(contextA0H, 99300);
        Context contextA0H2 = C18P.A0H();
        C24750yX.A0C(contextA0H2);
        C273418w c273418wA01 = C273318u.A01(contextA0H2, 65552);
        this.A03 = c273418wA01;
        try {
            AnonymousClass473 anonymousClass473 = c80113nm.A03;
            fbUserSessionA04 = (FbUserSession) (anonymousClass473 == null ? c80113nm.A00() : anonymousClass473);
        } catch (Exception unused) {
            FbUserSession fbUserSession = C19p.A07;
            fbUserSessionA04 = C273418w.A04(c273418wA01);
        }
        this.A01 = fbUserSessionA04;
    }
}
