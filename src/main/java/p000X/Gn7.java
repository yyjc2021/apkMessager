package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class Gn7 implements HNC {
    public final /* synthetic */ BTN A00;
    public final /* synthetic */ ThreadKey A01;
    public final /* synthetic */ GLK A02;
    public final /* synthetic */ boolean A03;

    public Gn7(BTN btn, ThreadKey threadKey, GLK glk, boolean z) {
        this.A03 = z;
        this.A02 = glk;
        this.A01 = threadKey;
        this.A00 = btn;
    }

    @Override // p000X.HNC
    public final void Bwj(ImmutableList immutableList) {
        C56332fO c56332fOA0I;
        AbstractC09640Lv c30574ETb;
        String strA01;
        AbstractC09640Lv c30573ETa;
        C24750yX.A0G(immutableList, 0);
        boolean z = !immutableList.isEmpty() && ((C5S5.A00((User) AbstractC12100Xa.A0U(immutableList)) && this.A03) || !(C5S5.A00((User) AbstractC12100Xa.A0U(immutableList)) || this.A03));
        GLK glk = this.A02;
        glk.A0D.A00(this.A01);
        FTU ftu = (FTU) C273418w.A0D(glk.A05);
        BTN btn = this.A00;
        C31761EsB c31761EsB = (C31761EsB) btn.A00;
        long j = c31761EsB.A00;
        boolean z2 = btn.A01;
        C49Y c49y = (C49Y) AbstractC93744aC.A0c((Context) AbstractC93744aC.A0f(ftu.A00, 66026), 1, 65619);
        Intent intentA08 = AnonymousClass001.A08(AbstractC22351AkC.A00(55));
        intentA08.putExtra("status_user_id", j);
        intentA08.putExtra(AbstractC22351AkC.A00(192), z2);
        intentA08.putExtra("status_in_progress", false);
        intentA08.putExtra("status_success", z);
        c49y.Cur(intentA08);
        if (z) {
            C273418w.A07(glk.A03).A06(new HDH(glk, AbstractC22359AkK.A11(AbstractC93744aC.A06(glk.A0B), c31761EsB.A06, z2 ? 2132033220 : 2132033223)));
            GSk gSk = (GSk) C273418w.A0D(glk.A02);
            FbUserSession fbUserSession = glk.A01;
            String str = c31761EsB.A05;
            ThreadKey threadKey = c31761EsB.A03;
            FOX fox = c31761EsB.A01;
            FOI foi = c31761EsB.A02;
            Long l = c31761EsB.A04;
            C24750yX.A0G(fbUserSession, 0);
            C18O.A1M(str, 1, fox);
            InterfaceC12540aG interfaceC12540aGA01 = AbstractC187008qz.A01();
            if (z2) {
                c56332fOA0I = ECF.A0I(C18O.A0A(interfaceC12540aGA01, C18M.A00(1782)), 146);
                if (C0JZ.A00(c56332fOA0I)) {
                    c30574ETb = new ETV();
                    strA01 = GSk.A01(c30574ETb, threadKey, l);
                    c30573ETa = new ETU();
                    ECG.A1E(c30573ETa, strA01, j);
                    ECJ.A0u(c56332fOA0I, GSk.A00(fox, foi, fbUserSession, threadKey, gSk, str), c30574ETb, c30573ETa);
                }
            } else {
                c56332fOA0I = ECF.A0I(C18O.A0A(interfaceC12540aGA01, C18M.A00(1784)), 149);
                if (C0JZ.A00(c56332fOA0I)) {
                    c30574ETb = new C30574ETb();
                    strA01 = GSk.A01(c30574ETb, threadKey, l);
                    c30573ETa = new C30573ETa();
                    ECG.A1E(c30573ETa, strA01, j);
                    ECJ.A0u(c56332fOA0I, GSk.A00(fox, foi, fbUserSession, threadKey, gSk, str), c30574ETb, c30573ETa);
                }
            }
            GLK.A01(glk);
            AbstractC63092tJ abstractC63092tJ = (AbstractC63092tJ) C273418w.A0D(z2 ? glk.A08 : glk.A09);
            C24750yX.A0G(glk.A01, 0);
            abstractC63092tJ.A0Y((short) 2, AbstractC63092tJ.A04(abstractC63092tJ).currentMonotonicTimestamp());
        }
    }
}
