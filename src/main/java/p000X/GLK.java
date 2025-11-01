package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.mapbox.mapboxsdk.constants.MapboxConstants;

/* loaded from: classes7.dex */
public final class GLK {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public BTN A0C;
    public C5T7 A0D;
    public F7Z A0E;
    public boolean A0F;

    public static final void A00(BTN btn, GLK glk) {
        C56332fO c56332fOA0I;
        AbstractC09640Lv etz;
        String strA01;
        AbstractC09640Lv ety;
        C31761EsB c31761EsB = (C31761EsB) btn.A00;
        boolean z = btn.A01;
        GSk gSk = (GSk) C273418w.A0D(glk.A02);
        FbUserSession fbUserSession = glk.A01;
        String str = c31761EsB.A05;
        ThreadKey threadKey = c31761EsB.A03;
        long j = c31761EsB.A00;
        FOX fox = c31761EsB.A01;
        FOI foi = c31761EsB.A02;
        Long l = c31761EsB.A04;
        C24750yX.A0I(fbUserSession, str);
        C24750yX.A0G(fox, 4);
        InterfaceC12540aG interfaceC12540aGA01 = AbstractC187008qz.A01();
        if (z) {
            c56332fOA0I = ECF.A0I(C18O.A0A(interfaceC12540aGA01, "messenger_wellbeing_restrict_failed"), 140);
            if (C0JZ.A00(c56332fOA0I)) {
                etz = new ETJ();
                strA01 = GSk.A01(etz, threadKey, l);
                ety = new ETI();
                ECG.A1E(ety, strA01, j);
                ECJ.A0u(c56332fOA0I, GSk.A00(fox, foi, fbUserSession, threadKey, gSk, str), etz, ety);
            }
        } else {
            c56332fOA0I = ECF.A0I(C18O.A0A(interfaceC12540aGA01, "messenger_wellbeing_unrestrict_failed"), 148);
            if (C0JZ.A00(c56332fOA0I)) {
                etz = new ETZ();
                strA01 = GSk.A01(etz, threadKey, l);
                ety = new ETY();
                ECG.A1E(ety, strA01, j);
                ECJ.A0u(c56332fOA0I, GSk.A00(fox, foi, fbUserSession, threadKey, gSk, str), etz, ety);
            }
        }
        A01(glk);
        AbstractC63092tJ abstractC63092tJ = (AbstractC63092tJ) C273418w.A0D(z ? glk.A08 : glk.A09);
        C24750yX.A0G(glk.A01, 0);
        abstractC63092tJ.A0Y((short) 3, AbstractC63092tJ.A04(abstractC63092tJ).currentMonotonicTimestamp());
    }

    public static final void A01(GLK glk) {
        glk.A0C = null;
        if (glk.A0F) {
            ECH.A0k(glk.A06).A01(glk.A0E);
            glk.A0F = false;
        }
    }

    public final void A02(C31761EsB c31761EsB) {
        C24750yX.A0G(c31761EsB, 0);
        GSk gSk = (GSk) C273418w.A0D(this.A02);
        FbUserSession fbUserSession = this.A01;
        String str = c31761EsB.A05;
        ThreadKey threadKey = c31761EsB.A03;
        long j = c31761EsB.A00;
        FOX fox = c31761EsB.A01;
        FOI foi = c31761EsB.A02;
        Long l = c31761EsB.A04;
        C24750yX.A0G(fbUserSession, 0);
        C18O.A1M(str, 1, fox);
        C56332fO c56332fOA0I = ECF.A0I(C18O.A0A(AbstractC187008qz.A01(), C18M.A00(1783)), 147);
        if (C0JZ.A00(c56332fOA0I)) {
            ETX etx = new ETX();
            String strA01 = GSk.A01(etx, threadKey, l);
            ETW etw = new ETW();
            ECG.A1E(etw, strA01, j);
            ECJ.A0u(c56332fOA0I, GSk.A00(fox, foi, fbUserSession, threadKey, gSk, str), etx, etw);
        }
        ECI.A1O((AbstractC63092tJ) C273418w.A0D(this.A08));
        BTN btn = new BTN(c31761EsB, true);
        this.A0C = btn;
        if (!this.A0F) {
            ECH.A0k(this.A06).A00(this.A0E);
            this.A0F = true;
        }
        D3Q.A01(new C35603Gve(btn, this), (D3Q) C273418w.A0D(this.A07), c31761EsB, true);
    }

    public final void A03(C31761EsB c31761EsB) {
        GSk gSk = (GSk) C273418w.A0D(this.A02);
        FbUserSession fbUserSession = this.A01;
        String str = c31761EsB.A05;
        ThreadKey threadKey = c31761EsB.A03;
        long j = c31761EsB.A00;
        FOX fox = c31761EsB.A01;
        FOI foi = c31761EsB.A02;
        Long l = c31761EsB.A04;
        C24750yX.A0G(fbUserSession, 0);
        AbstractC22360AkL.A1N(str, fox);
        C56332fO c56332fOA0I = ECF.A0I(C18O.A0A(AbstractC187008qz.A01(), C18M.A00(1785)), MapboxConstants.ANIMATION_DURATION_SHORT);
        if (C0JZ.A00(c56332fOA0I)) {
            C30576ETd c30576ETd = new C30576ETd();
            String strA01 = GSk.A01(c30576ETd, threadKey, l);
            C30575ETc c30575ETc = new C30575ETc();
            ECG.A1E(c30575ETc, strA01, j);
            ECJ.A0u(c56332fOA0I, GSk.A00(fox, foi, fbUserSession, threadKey, gSk, str), c30576ETd, c30575ETc);
        }
        ECI.A1O((AbstractC63092tJ) C273418w.A0D(this.A09));
        BTN btn = new BTN(c31761EsB, false);
        this.A0C = btn;
        if (!this.A0F) {
            ECH.A0k(this.A06).A00(this.A0E);
            this.A0F = true;
        }
        D3Q.A01(new C35604Gvf(btn, this), (D3Q) C273418w.A0D(this.A07), c31761EsB, false);
    }

    public final boolean A04(long j) {
        C31761EsB c31761EsB;
        BTN btn = this.A0C;
        return (btn == null || (c31761EsB = (C31761EsB) btn.A00) == null || c31761EsB.A00 != j) ? false : true;
    }
}
