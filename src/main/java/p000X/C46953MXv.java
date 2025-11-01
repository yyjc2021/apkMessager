package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.MXv, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46953MXv {
    public C41600JkG A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;

    public final void A00(FbUserSession fbUserSession, MGE mge) {
        C64B c64bA00;
        C28061Ce c28061Ce;
        int iA0D = AbstractC36436HSr.A0D(mge, 1);
        if (iA0D == 1) {
            String string = MGE.A02.toString();
            if (((C6XW) C273418w.A0D(this.A04)).A02()) {
                string = MGE.A05.toString();
            }
            C48160Muu c48160Muu = (C48160Muu) C273418w.A0D(this.A05);
            C41600JkG c41600JkG = this.A00;
            String str = c41600JkG.A00;
            if (str == null) {
                str = c41600JkG.A01;
            }
            String str2 = ((C42028Ju8) C273418w.A0D(this.A02)).A01.A01;
            C24750yX.A0G(string, 0);
            C24750yX.A0H(str, 1, str2);
            c48160Muu.A00 = true;
            ((C64B) C273418w.A0D(((MQN) C273418w.A0D(this.A03)).A01)).A03(fbUserSession, C5U1.A0L, true);
            MQN mqn = (MQN) C273418w.A0D(this.A03);
            ((C64B) C273418w.A0D(mqn.A01)).A04(C5U1.A0I, System.currentTimeMillis() + 1209600000);
            ((N2U) C273418w.A0D(this.A01)).A03 = false;
            C273418w.A0G(this.A05);
            ((C48160Muu) C273418w.A0D(this.A05)).A02.clear();
            ((C6XW) C273418w.A0D(this.A04)).A01(true);
            C6XW c6xw = (C6XW) C273418w.A0D(this.A04);
            C6XW.A00(c6xw).A03(fbUserSession, C5U1.A0G, true);
            C6XW.A00(c6xw).A03(fbUserSession, C5U1.A0H, true);
            C6XW c6xw2 = (C6XW) C273418w.A0D(this.A04);
            C6XW.A00(c6xw2).A03(fbUserSession, C5U1.A07, true);
            C6XW.A00(c6xw2).A03(fbUserSession, C5U1.A0E, true);
            c64bA00 = C6XW.A00(c6xw2);
            c28061Ce = C5U1.A0D;
        } else {
            if (iA0D != 2) {
                ((C42028Ju8) C273418w.A0D(this.A02)).A0E(false);
                return;
            }
            ((C48160Muu) C273418w.A0D(this.A05)).A00 = false;
            ((N2U) C273418w.A0D(this.A01)).A03 = true;
            C273418w.A0G(this.A05);
            ((C48160Muu) C273418w.A0D(this.A05)).A02.clear();
            ((C6XW) C273418w.A0D(this.A04)).A01(false);
            C6XW c6xw3 = (C6XW) C273418w.A0D(this.A04);
            C6XW.A00(c6xw3).A03(fbUserSession, C5U1.A0G, true);
            c64bA00 = C6XW.A00(c6xw3);
            c28061Ce = C5U1.A0H;
        }
        c64bA00.A03(fbUserSession, c28061Ce, true);
        C6XW.A00((C6XW) C273418w.A0D(this.A04)).A03(fbUserSession, C5U1.A06, false);
        ((C42028Ju8) C273418w.A0D(this.A02)).A0E(true);
    }
}
