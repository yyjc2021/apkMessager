package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.8Ad, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C173928Ad extends C1H4 {
    public final FbUserSession A00;
    public final C1GB A01;
    public final ThreadKey A02;
    public final C6BA A03;
    public final C167107rj A04;
    public final InterfaceC21908AcS A05;

    public C173928Ad(FbUserSession fbUserSession, C1GB c1gb, ThreadKey threadKey, C6BA c6ba, C167107rj c167107rj, InterfaceC21908AcS interfaceC21908AcS) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(c167107rj, 3);
        this.A00 = fbUserSession;
        this.A01 = c1gb;
        this.A04 = c167107rj;
        this.A05 = interfaceC21908AcS;
        this.A03 = c6ba;
        this.A02 = threadKey;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        Object objA00 = C2J4.A00(c479229a, C173938Ae.A00, new Object[0]);
        C03R[] c03rArr = {new C03R(C2Y9.A00(C53582a8.class), new C53582a8(195771409088126L))};
        C170557xn c170557xn = new C170557xn(c479229a.A06, new C170547xm());
        c170557xn.A2P(this.A01);
        c170557xn.A01.A02 = new C49332Fj(new C186728qW(9, this, c479229a, objA00));
        return new C2YA(c170557xn.A2N(), null, c03rArr);
    }
}
