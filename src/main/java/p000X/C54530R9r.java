package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.video.common.playerorigin.PlayerOrigin;

/* renamed from: X.R9r, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54530R9r implements InterfaceC44617Kzb {
    public FbUserSession A00;
    public PlayerOrigin A01;
    public C52541PpA A02;
    public QXY A03;
    public C53677QWj A04;
    public C52468Pns A05;
    public String A06;

    @Override // p000X.InterfaceC44617Kzb
    public /* synthetic */ boolean AIl() {
        return false;
    }

    @Override // p000X.InterfaceC44617Kzb
    public /* synthetic */ boolean AOO() {
        return false;
    }

    @Override // p000X.InterfaceC44617Kzb
    public /* synthetic */ boolean AOW() {
        return false;
    }

    @Override // p000X.InterfaceC44617Kzb
    public boolean AQO(float f, boolean z, boolean z2) {
        boolean zA1V;
        C52541PpA c52541PpA = this.A02;
        boolean zAQV = AQV(f, z, z2);
        QXY qxy = this.A03;
        if (qxy.A03) {
            zA1V = qxy.A02;
        } else {
            zA1V = C18N.A1V(C1DO.A09, qxy.A0K, 36316160404302427L);
            qxy.A02 = zA1V;
            qxy.A03 = true;
        }
        return c52541PpA.A01 && zAQV && zA1V;
    }

    @Override // p000X.InterfaceC44617Kzb
    public /* synthetic */ boolean AQR() {
        return false;
    }

    @Override // p000X.InterfaceC44617Kzb
    public boolean AQV(float f, boolean z, boolean z2) {
        boolean zA1V;
        if (z) {
            return false;
        }
        C52541PpA c52541PpA = this.A02;
        QXY qxy = this.A03;
        if (qxy.A05) {
            zA1V = qxy.A04;
        } else {
            zA1V = C18N.A1V(C1DO.A09, qxy.A0K, 36316160409348718L);
            qxy.A04 = zA1V;
            qxy.A05 = true;
        }
        return c52541PpA.A01 && z2 && zA1V;
    }

    @Override // p000X.InterfaceC44617Kzb
    public /* synthetic */ boolean AQZ() {
        return false;
    }

    @Override // p000X.InterfaceC44617Kzb
    public /* synthetic */ boolean AQa() {
        return false;
    }

    @Override // p000X.InterfaceC44617Kzb
    public /* synthetic */ boolean AQc() {
        return false;
    }

    @Override // p000X.InterfaceC44617Kzb
    public boolean AVL() {
        QXY qxy = this.A03;
        if (qxy.A01) {
            return qxy.A00;
        }
        boolean zA1V = C18N.A1V(C1DO.A09, qxy.A0K, 36312376541451343L);
        qxy.A00 = zA1V;
        qxy.A01 = true;
        return zA1V;
    }

    @Override // p000X.InterfaceC44617Kzb
    public /* synthetic */ InterfaceC44538KyK B6M() {
        return new C54535R9w();
    }

    @Override // p000X.InterfaceC44617Kzb
    public /* synthetic */ boolean BSL() {
        return false;
    }

    @Override // p000X.InterfaceC44617Kzb
    public /* synthetic */ boolean BSM() {
        return false;
    }

    @Override // p000X.InterfaceC44617Kzb
    public /* synthetic */ boolean BSN() {
        return false;
    }

    @Override // p000X.InterfaceC44617Kzb
    public boolean CsT() {
        QXY qxy = this.A03;
        if (qxy.A0J) {
            return qxy.A0I;
        }
        boolean zA1V = C18N.A1V(C1DO.A09, qxy.A0K, 36312376540402761L);
        qxy.A0I = zA1V;
        qxy.A0J = true;
        return zA1V;
    }

    @Override // p000X.InterfaceC44617Kzb
    public boolean D7V() {
        PlayerOrigin playerOrigin = this.A01;
        return C24750yX.areEqual(playerOrigin, PlayerOrigin.A0n) || C24750yX.areEqual(playerOrigin, PlayerOrigin.A08);
    }
}
