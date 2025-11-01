package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes7.dex */
public final class GvS implements InterfaceC36349HPa {
    public final FbUserSession A00;
    public final C31762EsC A01;
    public final InterfaceC36349HPa A02;
    public final /* synthetic */ AbstractC32837Fd4 A03;

    public GvS(FbUserSession fbUserSession, C31762EsC c31762EsC, InterfaceC36349HPa interfaceC36349HPa, AbstractC32837Fd4 abstractC32837Fd4) {
        this.A03 = abstractC32837Fd4;
        this.A01 = c31762EsC;
        this.A00 = fbUserSession;
        this.A02 = interfaceC36349HPa;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0073  */
    @Override // p000X.InterfaceC36349HPa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onFailure(Throwable th) throws NumberFormatException {
        FOI foiA00;
        EnumC32520FNw enumC32520FNwA00;
        C56332fO c56332fOA0I;
        AbstractC09640Lv et1;
        String strA02;
        AbstractC09640Lv et0;
        AbstractC32837Fd4 abstractC32837Fd4 = this.A03;
        C31762EsC c31762EsC = this.A01;
        FbUserSession fbUserSession = this.A00;
        C32231F6k c32231F6k = (C32231F6k) abstractC32837Fd4;
        boolean zA1a = ECK.A1a((C180958fI) C273418w.A0D(c32231F6k.A09));
        boolean z = c31762EsC.A08;
        if (zA1a) {
            GSU gsu = (GSU) C273418w.A0D(c32231F6k.A03);
            String str = c31762EsC.A05;
            ThreadKey threadKey = c31762EsC.A01;
            long j = Long.parseLong(c31762EsC.A07);
            FOX foxA01 = c31762EsC.A02.A01();
            EnumC32502FMu enumC32502FMu = c31762EsC.A03;
            if (z) {
                foiA00 = enumC32502FMu != null ? enumC32502FMu.A00() : null;
                enumC32520FNwA00 = c31762EsC.A00;
                AbstractC22360AkL.A1N(str, foxA01);
                c56332fOA0I = ECF.A0I(C18O.A0A(AbstractC187008qz.A01(), "messenger_wellbeing_full_block_failed"), 123);
                if (C0JZ.A00(c56332fOA0I)) {
                    et1 = new C30568ESv();
                    strA02 = GSU.A02(et1, threadKey);
                    et0 = new C30567ESu();
                    ECG.A1E(et0, strA02, j);
                    if (foiA00 == null) {
                        foiA00 = GSU.A00(gsu).A00(fbUserSession, threadKey);
                    }
                    if (enumC32520FNwA00 == null) {
                        GSU.A04(gsu);
                        enumC32520FNwA00 = GR6.A00(threadKey);
                    }
                    ECJ.A0u(c56332fOA0I, ((C34135G8m) C273418w.A0D(gsu.A00)).A00(foxA01, foiA00, enumC32520FNwA00, fbUserSession, threadKey, str), et1, et0);
                }
            } else {
                foiA00 = enumC32502FMu != null ? enumC32502FMu.A00() : null;
                enumC32520FNwA00 = c31762EsC.A00;
                AbstractC22360AkL.A1N(str, foxA01);
                c56332fOA0I = ECF.A0I(C18O.A0A(AbstractC187008qz.A01(), "messenger_wellbeing_full_unblock_failed"), 129);
                if (C0JZ.A00(c56332fOA0I)) {
                    et1 = new ET1();
                    strA02 = GSU.A02(et1, threadKey);
                    et0 = new ET0();
                    ECG.A1E(et0, strA02, j);
                    if (foiA00 == null) {
                    }
                    if (enumC32520FNwA00 == null) {
                    }
                    ECJ.A0u(c56332fOA0I, ((C34135G8m) C273418w.A0D(gsu.A00)).A00(foxA01, foiA00, enumC32520FNwA00, fbUserSession, threadKey, str), et1, et0);
                }
            }
        } else {
            Object value = c32231F6k.A0B.getValue();
            if (z) {
                ((C34447GSv) value).A07(c31762EsC.A02.A01(), c31762EsC.A00, c31762EsC.A01, c31762EsC.A04, c31762EsC.A05, Long.parseLong(c31762EsC.A07));
            } else {
                ((C34447GSv) value).A09(c31762EsC.A02.A01(), c31762EsC.A00, c31762EsC.A01, c31762EsC.A04, c31762EsC.A05, Long.parseLong(c31762EsC.A07));
            }
        }
        InterfaceC36349HPa interfaceC36349HPa = this.A02;
        if (interfaceC36349HPa != null) {
            interfaceC36349HPa.onFailure(th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009c  */
    @Override // p000X.InterfaceC36349HPa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onSuccess() throws NumberFormatException {
        FOI foiA00;
        EnumC32520FNw enumC32520FNwA00;
        C56332fO c56332fOA0I;
        AbstractC09640Lv et3;
        String strA02;
        AbstractC09640Lv et2;
        C31762EsC c31762EsC = this.A01;
        C32231F6k c32231F6k = (C32231F6k) this.A03;
        C32966FgA c32966FgA = (C32966FgA) C273418w.A0D(c32231F6k.A04);
        ThreadKey threadKey = c31762EsC.A01;
        if (c32966FgA.A01(threadKey)) {
            ((C32966FgA) C273418w.A0D(c32231F6k.A04)).A00(c31762EsC.A08 ? C0RG.A00 : C0RG.A01, C0RG.A01, c31762EsC.A07);
        }
        FbUserSession fbUserSession = this.A00;
        boolean zA1a = ECK.A1a((C180958fI) C273418w.A0D(c32231F6k.A09));
        boolean z = c31762EsC.A08;
        if (zA1a) {
            GSU gsu = (GSU) C273418w.A0D(c32231F6k.A03);
            String str = c31762EsC.A05;
            long j = Long.parseLong(c31762EsC.A07);
            FOX foxA01 = c31762EsC.A02.A01();
            EnumC32502FMu enumC32502FMu = c31762EsC.A03;
            if (z) {
                foiA00 = enumC32502FMu != null ? enumC32502FMu.A00() : null;
                enumC32520FNwA00 = c31762EsC.A00;
                AbstractC22360AkL.A1N(str, foxA01);
                c56332fOA0I = ECF.A0I(C18O.A0A(AbstractC187008qz.A01(), C18M.A00(1767)), StringTreeSet.OFFSET_BASE_ENCODING);
                if (C0JZ.A00(c56332fOA0I)) {
                    et3 = new C30570ESx();
                    strA02 = GSU.A02(et3, threadKey);
                    et2 = new C30569ESw();
                    ECG.A1E(et2, strA02, j);
                    if (foiA00 == null) {
                        foiA00 = GSU.A00(gsu).A00(fbUserSession, threadKey);
                    }
                    if (enumC32520FNwA00 == null) {
                        GSU.A04(gsu);
                        enumC32520FNwA00 = GR6.A00(threadKey);
                    }
                    ECJ.A0u(c56332fOA0I, ((C34135G8m) C273418w.A0D(gsu.A00)).A00(foxA01, foiA00, enumC32520FNwA00, fbUserSession, threadKey, str), et3, et2);
                }
            } else {
                foiA00 = enumC32502FMu != null ? enumC32502FMu.A00() : null;
                enumC32520FNwA00 = c31762EsC.A00;
                AbstractC22360AkL.A1N(str, foxA01);
                c56332fOA0I = ECF.A0I(C18O.A0A(AbstractC187008qz.A01(), C18M.A00(1769)), 130);
                if (C0JZ.A00(c56332fOA0I)) {
                    et3 = new ET3();
                    strA02 = GSU.A02(et3, threadKey);
                    et2 = new ET2();
                    ECG.A1E(et2, strA02, j);
                    if (foiA00 == null) {
                    }
                    if (enumC32520FNwA00 == null) {
                    }
                    ECJ.A0u(c56332fOA0I, ((C34135G8m) C273418w.A0D(gsu.A00)).A00(foxA01, foiA00, enumC32520FNwA00, fbUserSession, threadKey, str), et3, et2);
                }
            }
        } else {
            C34447GSv c34447GSv = (C34447GSv) c32231F6k.A0B.getValue();
            long j2 = Long.parseLong(c31762EsC.A07);
            FOX foxA012 = c31762EsC.A02.A01();
            String str2 = c31762EsC.A05;
            EnumC32520FNw enumC32520FNw = c31762EsC.A00;
            Long l = c31762EsC.A04;
            if (z) {
                c34447GSv.A08(foxA012, enumC32520FNw, threadKey, l, str2, j2);
            } else {
                c34447GSv.A0A(foxA012, enumC32520FNw, threadKey, l, str2, j2);
            }
        }
        InterfaceC36349HPa interfaceC36349HPa = this.A02;
        if (interfaceC36349HPa != null) {
            interfaceC36349HPa.onSuccess();
        }
    }
}
