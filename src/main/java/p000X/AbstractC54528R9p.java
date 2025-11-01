package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.video.common.playerorigin.PlayerOrigin;

/* renamed from: X.R9p, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC54528R9p implements InterfaceC44617Kzb {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public PlayerOrigin A04;
    public C0K4 A05;
    public C0K4 A06;
    public C0K4 A07;
    public C0K4 A08;
    public C0K4 A09;

    @Override // p000X.InterfaceC44617Kzb
    public boolean AIl() {
        return true;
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
    public boolean AVL() {
        QXW qxw = (QXW) C273418w.A0D(this.A01);
        if (qxw.A03) {
            return qxw.A02;
        }
        boolean zA1V = C18N.A1V(C1DO.A09, qxw.A0G, 36318745976060155L);
        qxw.A02 = zA1V;
        qxw.A03 = true;
        return zA1V;
    }

    @Override // p000X.InterfaceC44617Kzb
    public boolean BSL() {
        C42411tf c42411tf = (C42411tf) C273418w.A0D(this.A03);
        if (c42411tf.A02) {
            return c42411tf.A01;
        }
        boolean zA1V = C18N.A1V(C1DO.A09, c42411tf.A08, 72339885058624800L);
        c42411tf.A01 = zA1V;
        c42411tf.A02 = true;
        return zA1V;
    }

    @Override // p000X.InterfaceC44617Kzb
    public boolean BSM() {
        QXW qxw = (QXW) C273418w.A0D(this.A01);
        if (qxw.A09) {
            return qxw.A08;
        }
        boolean zA1V = C18N.A1V(C1DO.A09, qxw.A0G, 36318746008435113L);
        qxw.A08 = zA1V;
        qxw.A09 = true;
        return zA1V;
    }

    @Override // p000X.InterfaceC44617Kzb
    public boolean BSN() {
        QXW qxw = (QXW) C273418w.A0D(this.A01);
        if (qxw.A0B) {
            return qxw.A0A;
        }
        boolean zA1V = C18N.A1V(C1DO.A09, qxw.A0G, 36318745997883749L);
        qxw.A0A = zA1V;
        qxw.A0B = true;
        return zA1V;
    }

    @Override // p000X.InterfaceC44617Kzb
    public boolean CsT() {
        QXW qxw = (QXW) C273418w.A0D(this.A01);
        if (qxw.A0D) {
            return qxw.A0C;
        }
        boolean zA1V = C18N.A1V(C1DO.A09, qxw.A0G, 2342161755187919088L);
        qxw.A0C = zA1V;
        qxw.A0D = true;
        return zA1V;
    }
}
