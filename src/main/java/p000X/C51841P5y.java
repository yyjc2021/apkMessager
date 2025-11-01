package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import redex.C$StoreFenceHelper;

/* renamed from: X.P5y, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51841P5y extends AbstractC54528R9p {
    public FbUserSession A00;
    public C273418w A01;
    public PlayerOrigin A02;
    public C0K4 A03;
    public C0K4 A04;
    public C0K4 A05;
    public C0K4 A06;
    public C0K4 A07;
    public C0K4 A08;
    public C0K4 A09;

    @Override // p000X.InterfaceC44617Kzb
    public boolean AOO() {
        return false;
    }

    @Override // p000X.InterfaceC44617Kzb
    public boolean AOW() {
        QXR qxr = (QXR) C273418w.A0D(this.A01);
        if (qxr.A03) {
            return qxr.A02;
        }
        boolean zA1V = C18N.A1V(C1DO.A09, qxr.A0C, 72339313873781627L);
        qxr.A02 = zA1V;
        qxr.A03 = true;
        return zA1V;
    }

    @Override // p000X.InterfaceC44617Kzb
    public boolean AQR() {
        QXR qxr = (QXR) C273418w.A0D(this.A01);
        if (qxr.A05) {
            return qxr.A04;
        }
        boolean zA1V = C18N.A1V(C1DO.A09, qxr.A0C, 72339313877910425L);
        qxr.A04 = zA1V;
        qxr.A05 = true;
        return zA1V;
    }

    @Override // p000X.InterfaceC44617Kzb
    public boolean AQZ() {
        return true;
    }

    @Override // p000X.InterfaceC44617Kzb
    public boolean AQa() {
        QXR qxr = (QXR) C273418w.A0D(this.A01);
        if (qxr.A07) {
            return qxr.A06;
        }
        boolean zA1V = C18N.A1V(C1DO.A09, qxr.A0C, 72339313833411181L);
        qxr.A06 = zA1V;
        qxr.A07 = true;
        return zA1V;
    }

    @Override // p000X.InterfaceC44617Kzb
    public boolean AQc() {
        QXR qxr = (QXR) C273418w.A0D(this.A01);
        if (qxr.A09) {
            return qxr.A08;
        }
        boolean zA1V = C18N.A1V(C1DO.A09, qxr.A0C, 72339313872798576L);
        qxr.A08 = zA1V;
        qxr.A09 = true;
        return zA1V;
    }

    @Override // p000X.InterfaceC44617Kzb
    public InterfaceC44538KyK B6M() {
        FbUserSession fbUserSession = this.A00;
        QXR qxr = (QXR) C273418w.A0D(this.A01);
        C18P.A1I(fbUserSession, qxr);
        C54533R9u c54533R9u = new C54533R9u();
        c54533R9u.A00 = fbUserSession;
        c54533R9u.A01 = qxr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c54533R9u;
    }

    @Override // p000X.InterfaceC44617Kzb
    public boolean D7V() {
        return true;
    }
}
