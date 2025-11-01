package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.video.common.playerorigin.PlayerOrigin;

/* loaded from: classes10.dex */
public final class P61 extends AbstractC54531R9s {
    public FbUserSession A00;
    public FbUserSession A01;
    public C104984wD A02;
    public C273418w A03;
    public C273418w A04;
    public C4A5 A05;
    public InterfaceC90164Io A06;
    public PlayerOrigin A07;
    public C52463Pnn A08;
    public QXE A09;
    public C53690QWy A0A;
    public C52391PmX A0B;
    public C52466Pnq A0C;
    public C52392PmY A0D;
    public C52467Pnr A0E;
    public C52393PmZ A0F;
    public C52394Pma A0G;

    @Override // p000X.InterfaceC44617Kzb
    public boolean AIl() {
        boolean zA1V;
        QXS qxs = (QXS) C273418w.A0D(this.A04);
        if (qxs.A01) {
            zA1V = qxs.A00;
        } else {
            zA1V = C18N.A1V(C1DO.A09, qxs.A0C, 36321829760026834L);
            qxs.A00 = zA1V;
            qxs.A01 = true;
        }
        return !zA1V;
    }

    @Override // p000X.InterfaceC44617Kzb
    public boolean AOO() {
        C53677QWj c53677QWj = (C53677QWj) C273418w.A0D(this.A03);
        if (c53677QWj.A01) {
            return c53677QWj.A00;
        }
        boolean zA1V = C18N.A1V(C1DO.A09, c53677QWj.A02, 72339494232458807L);
        c53677QWj.A00 = zA1V;
        c53677QWj.A01 = true;
        return zA1V;
    }

    @Override // p000X.InterfaceC44617Kzb
    public boolean AQO(float f, boolean z, boolean z2) {
        return false;
    }

    @Override // p000X.InterfaceC44617Kzb
    public boolean AQV(float f, boolean z, boolean z2) {
        return true;
    }

    @Override // p000X.InterfaceC44617Kzb
    public boolean AQZ() {
        boolean zA1V;
        QXS qxs = (QXS) C273418w.A0D(this.A04);
        if (qxs.A03) {
            zA1V = qxs.A02;
        } else {
            zA1V = C18N.A1V(C1DO.A09, qxs.A0C, 36321829762058480L);
            qxs.A02 = zA1V;
            qxs.A03 = true;
        }
        return !zA1V;
    }

    @Override // p000X.InterfaceC44617Kzb
    public boolean AQa() {
        return true;
    }

    @Override // p000X.InterfaceC44617Kzb
    public boolean AVL() {
        return false;
    }

    @Override // p000X.InterfaceC44617Kzb
    public boolean BSL() {
        QXS qxs = (QXS) C273418w.A0D(this.A04);
        if (qxs.A07) {
            return qxs.A06;
        }
        boolean zA1V = C18N.A1V(C1DO.A09, qxs.A0C, 36321829771430223L);
        qxs.A06 = zA1V;
        qxs.A07 = true;
        return zA1V;
    }

    @Override // p000X.InterfaceC44617Kzb
    public boolean BSM() {
        QXS qxs = (QXS) C273418w.A0D(this.A04);
        if (qxs.A09) {
            return qxs.A08;
        }
        boolean zA1V = C18N.A1V(C1DO.A09, qxs.A0C, 36321829781522819L);
        qxs.A08 = zA1V;
        qxs.A09 = true;
        return zA1V;
    }

    @Override // p000X.InterfaceC44617Kzb
    public boolean BSN() {
        QXS qxs = (QXS) C273418w.A0D(this.A04);
        if (qxs.A0B) {
            return qxs.A0A;
        }
        boolean zA1V = C18N.A1V(C1DO.A09, qxs.A0C, 36321829772282195L);
        qxs.A0A = zA1V;
        qxs.A0B = true;
        return zA1V;
    }

    @Override // p000X.InterfaceC44617Kzb
    public boolean CsT() {
        boolean zA1V;
        QXS qxs = (QXS) C273418w.A0D(this.A04);
        if (qxs.A05) {
            zA1V = qxs.A04;
        } else {
            zA1V = C18N.A1V(C1DO.A09, qxs.A0C, 36321829765269787L);
            qxs.A04 = zA1V;
            qxs.A05 = true;
        }
        return !zA1V;
    }

    @Override // p000X.InterfaceC44617Kzb
    public boolean D7V() {
        return true;
    }
}
