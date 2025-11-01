package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.Fd4, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC32837Fd4 {
    /* JADX WARN: Removed duplicated region for block: B:25:0x00db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A01(FbUserSession fbUserSession, C31762EsC c31762EsC, InterfaceC36349HPa interfaceC36349HPa) {
        C56332fO c56332fOA0I;
        AbstractC09640Lv er6;
        String strA02;
        AbstractC09640Lv er5;
        C24750yX.A0G(fbUserSession, 0);
        GvS gvS = new GvS(fbUserSession, c31762EsC, interfaceC36349HPa, this);
        C32231F6k c32231F6k = (C32231F6k) this;
        ThreadKey threadKey = c31762EsC.A01;
        String str = c31762EsC.A06;
        if (threadKey == null || str == null || !threadKey.A15()) {
            C32231F6k.A00(c31762EsC, gvS, c32231F6k);
        } else {
            C273418w.A0G(c32231F6k.A0A);
            if (!C30341Nf.A08()) {
                ((C34136G8n) C273418w.A0D(c32231F6k.A02)).A00(c32231F6k.A01, new EDN(37, c31762EsC, gvS, c32231F6k), str, Long.parseLong(c31762EsC.A07));
            }
        }
        if (ECK.A1a((C180958fI) C273418w.A0D(c32231F6k.A09))) {
            return;
        }
        EnumC32502FMu enumC32502FMu = c31762EsC.A03;
        if (enumC32502FMu != null) {
            ((C34447GSv) c32231F6k.A0B.getValue()).A00 = enumC32502FMu.A00();
        }
        boolean z = c31762EsC.A08;
        C34447GSv c34447GSv = (C34447GSv) c32231F6k.A0B.getValue();
        long j = Long.parseLong(c31762EsC.A07);
        FOX foxA01 = c31762EsC.A02.A01();
        String str2 = c31762EsC.A05;
        EnumC32520FNw enumC32520FNw = c31762EsC.A00;
        Long l = c31762EsC.A04;
        AbstractC93764aE.A0k(2, foxA01, str2, enumC32520FNw);
        InterfaceC12540aG interfaceC12540aGA03 = C273418w.A03(c34447GSv.A01);
        if (z) {
            c56332fOA0I = ECF.A0I(C18O.A0A(interfaceC12540aGA03, C18M.A00(1503)), 75);
            if (!C0JZ.A00(c56332fOA0I)) {
                return;
            }
            er6 = new C30519EQy();
            strA02 = C34447GSv.A02(er6, threadKey, l);
            er5 = new C30518EQx();
        } else {
            c56332fOA0I = ECF.A0I(C18O.A0A(interfaceC12540aGA03, C18M.A00(1506)), 79);
            if (!C0JZ.A00(c56332fOA0I)) {
                return;
            }
            er6 = new ER6();
            strA02 = C34447GSv.A02(er6, threadKey, l);
            er5 = new ER5();
        }
        ECG.A1E(er5, strA02, j);
        ECJ.A0u(c56332fOA0I, C34447GSv.A01(foxA01, enumC32520FNw, threadKey, c34447GSv, str2), er6, er5);
    }
}
