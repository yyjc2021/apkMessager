package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.IKl, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38414IKl extends C1H4 {
    public IF8 A00;
    public boolean A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        ViewOnAttachStateChangeListenerC54165QxU viewOnAttachStateChangeListenerC54165QxU = (ViewOnAttachStateChangeListenerC54165QxU) C2J4.A00(c479229a, HUP.A00(c479229a, this, 39), new Object[]{this.A00});
        C2JG c2jgA00 = C2JB.A00(c479229a, HUP.A00(viewOnAttachStateChangeListenerC54165QxU, this, 41));
        IF8 if8 = (IF8) C2J4.A00(c479229a, HUP.A00(c2jgA00, this, 40), new Object[0]);
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0S = AbstractC22362AkN.A0S(null, AbstractC165607oQ.A0q(num, 100.0f, 0), 100.0f, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        boolean z = this.A01;
        C29X c29xA00 = AbstractC165627oS.A1Y(c2jgA00) ? C61682qx.A00(null, num, 0, 9221401712017801216L) : null;
        C24750yX.A0H(if8, 1, viewOnAttachStateChangeListenerC54165QxU);
        IRY iry = new IRY();
        iry.A02 = if8;
        iry.A01 = viewOnAttachStateChangeListenerC54165QxU;
        iry.A03 = z;
        iry.A00 = c29xA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(iry);
        if (AbstractC165627oS.A1Y(c2jgA00)) {
            throw AnonymousClass001.A0O();
        }
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0S);
    }
}
