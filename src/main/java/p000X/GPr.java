package p000X;

import android.content.Context;
import android.os.CountDownTimer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.callcontext.gen.CallContext;
import com.facebook.rsys.roomtypecalling.gen.CallingAppContextUtils;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GPr {
    public Context A00;
    public DialogInterfaceC37358Hog A01;
    public FbUserSession A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C4JB A09;
    public Map A0A;

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:64:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(Context context, FbUserSession fbUserSession, InterfaceC36419HRz interfaceC36419HRz, GPr gPr) {
        long j;
        Integer num;
        if (!(interfaceC36419HRz instanceof EYC)) {
            throw C18N.A0k();
        }
        if (((C40531pn) ((C49W) AbstractC29061Hl.A04(context, fbUserSession, 65713))).A00 == 0) {
            C78343kV.A03.A06("ScrimContactsActionHandler", "Using the scrim when not in call. Scrim cannot start new calls", C18N.A1Z());
            return;
        }
        C273418w.A0G(gPr.A04);
        String strA0g = C18O.A0g(GFZ.A00(fbUserSession, interfaceC36419HRz));
        Map map = gPr.A0A;
        FXq fXq = (FXq) map.get(strA0g);
        if (fXq != null) {
            CountDownTimer countDownTimer = fXq.A01;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
            fXq.A01 = null;
        }
        C4MP c4mp = (C4MP) AbstractC272018e.A05(730);
        Context context2 = (Context) C273318u.A05(gPr.A00, 66026);
        C40766JRl c40766JRl = new C40766JRl(fbUserSession, interfaceC36419HRz, gPr);
        AbstractC272018e.A0F(c4mp);
        try {
            C24750yX.A0G(context2, 1);
            FXq fXq2 = new FXq();
            fXq2.A00 = context2;
            fXq2.A02 = c40766JRl;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            map.put(strA0g, fXq2);
            C24750yX.A0G(fbUserSession, 0);
            if (fXq2.A01 == null) {
                CallModel callModelA01 = AbstractC186988qx.A01(((C40561pr) C1C7.A05(fbUserSession, 68177)).A01());
                boolean zA0G = C8R2.A0G(callModelA01);
                C271918d c271918dA00 = C271918d.A00(68437);
                if (callModelA01 != null) {
                    c271918dA00.get();
                    CallContext callContext = callModelA01.callContext;
                    C24750yX.A0B(callContext);
                    if (CallingAppContextUtils.CProxy.isGroupCall(callContext)) {
                        j = 0;
                        CountDownTimerC37144HjO countDownTimerC37144HjO = new CountDownTimerC37144HjO(fXq2, j, 1);
                        fXq2.A01 = countDownTimerC37144HjO;
                        countDownTimerC37144HjO.start();
                        if (j != 0) {
                            num = C0RG.A00;
                        }
                    } else {
                        if (zA0G) {
                            j = 3000;
                        }
                        CountDownTimerC37144HjO countDownTimerC37144HjO2 = new CountDownTimerC37144HjO(fXq2, j, 1);
                        fXq2.A01 = countDownTimerC37144HjO2;
                        countDownTimerC37144HjO2.start();
                        if (j != 0) {
                        }
                    }
                }
                if (num != C0RG.A01) {
                    A02(fbUserSession, interfaceC36419HRz, gPr, 2);
                    return;
                }
                return;
            }
            C78343kV.A03.A05("ScrimContactsRingFutureExecutor", "Countdown already running.", new Object[0]);
            num = C0RG.A01;
            if (num != C0RG.A01) {
            }
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    public static final void A01(FbUserSession fbUserSession, InterfaceC36419HRz interfaceC36419HRz, GPr gPr) {
        HRY hry = (HRY) AbstractC29061Hl.A04(gPr.A00, fbUserSession, 98474);
        C273418w.A0G(gPr.A04);
        C35281GpO c35281GpO = (C35281GpO) hry;
        c35281GpO.A08.remove(C18O.A0g(GFZ.A00(fbUserSession, interfaceC36419HRz)));
        C35281GpO.A00(c35281GpO);
    }

    public static final void A02(FbUserSession fbUserSession, InterfaceC36419HRz interfaceC36419HRz, GPr gPr, int i) {
        HRY hry = (HRY) AbstractC29061Hl.A04(gPr.A00, fbUserSession, 98474);
        C273418w.A0G(gPr.A04);
        hry.Cxd(GFZ.A00(fbUserSession, interfaceC36419HRz), i);
    }
}
