package com.facebook.zero.sdk.fb4a;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.zero.common.ZeroToken;
import java.util.Set;
import p000X.AbstractC10760Rg;
import p000X.AbstractC272018e;
import p000X.AbstractC69103Ei;
import p000X.C02P;
import p000X.C0M4;
import p000X.C1079655a;
import p000X.C1079755c;
import p000X.C110765Hj;
import p000X.C18N;
import p000X.C19p;
import p000X.C1BN;
import p000X.C1CO;
import p000X.C1GO;
import p000X.C1O2;
import p000X.C24750yX;
import p000X.C271818c;
import p000X.C272118f;
import p000X.C30451Nw;
import p000X.C40691qE;
import p000X.C4BJ;
import p000X.C50e;
import p000X.C55Z;
import p000X.C57422hk;
import p000X.C58412TDu;
import p000X.C59350Tmm;
import p000X.C5HK;
import p000X.C5HL;
import p000X.C5Ha;
import p000X.InterfaceC76143eZ;
import p000X.InterfaceC76493fQ;
import p000X.InterfaceC78003jp;
import p000X.InterfaceC879347t;
import p000X.InterfaceC90234Iy;
import p000X.MRW;
import p000X.OEK;
import p000X.SNR;
import p000X.SO3;
import redex.C$StoreFenceHelper;

/* loaded from: classes2.dex */
public final class AppStateListener implements InterfaceC879347t, InterfaceC76143eZ {
    public final C0M4 A00 = new C271818c(16582);

    public AppStateListener() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        C272118f.A01(68604);
        if (C30451Nw.A01(fbUserSessionA06)) {
            Set set = ((C59350Tmm) C272118f.A01(163957)).A06;
            synchronized (set) {
                set.add(this);
            }
        }
    }

    public void A00() {
        C02P c02p;
        C272118f.A01(66011);
        FbUserSession fbUserSessionA02 = ((C19p) C272118f.A01(66011)).A02();
        if (C18N.A1X(C1CO.A08(), 2342168734501722858L)) {
            ZeroSDKServiceProvider zeroSDKServiceProvider = (ZeroSDKServiceProvider) this.A00.get();
            synchronized (zeroSDKServiceProvider) {
                C0M4 c0m4 = zeroSDKServiceProvider.A05;
                String strA02 = ((C57422hk) c0m4.get()).A02();
                C57422hk c57422hk = (C57422hk) c0m4.get();
                String strA0k = AbstractC10760Rg.A0k(c57422hk.A00().toString(), "_", c57422hk.A02());
                C5Ha c5Ha = new C5Ha();
                c5Ha.A01 = strA02;
                c5Ha.A00 = strA0k;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C50e c50e = (C50e) zeroSDKServiceProvider.A03.get();
                if (!c50e.A0H()) {
                    C1079755c c1079755c = (C1079755c) c50e.A03.get();
                    C110765Hj c110765Hj = (C110765Hj) c50e.A01.get();
                    synchronized (c1079755c) {
                        try {
                            if (c1079755c.A00 != null && (((c02p = c1079755c.A02) == C02P.A0D || c02p == C02P.A0Q) && !C18N.A1X(C1CO.A08(), 36314300675006824L) && (!((C4BJ) c1079755c.A04.get()).BYw() || !(!((C40691qE) c1079755c.A05.get()).A05("enable_logged_in_headers"))))) {
                                if (((C1GO) c1079755c.A03.get()).A0I()) {
                                    c1079755c.A01 = true;
                                } else {
                                    c1079755c.A00.A01(fbUserSessionA02, c110765Hj);
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                try {
                    if (zeroSDKServiceProvider.A01) {
                        zeroSDKServiceProvider.A08.add(c5Ha);
                    } else {
                        InterfaceC78003jp interfaceC78003jp = zeroSDKServiceProvider.A00;
                        if (interfaceC78003jp != null) {
                            interfaceC78003jp.AOu(c5Ha);
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // p000X.InterfaceC879347t
    public void C5X(FbUserSession fbUserSession, C1O2 c1o2, String str, Throwable th) {
    }

    @Override // p000X.InterfaceC879347t
    public void C5Y(FbUserSession fbUserSession, ZeroToken zeroToken, C1O2 c1o2, String str, String str2) {
        if (C5HK.A00((String) AbstractC272018e.A05(98317)) == c1o2) {
            ZeroSDKServiceProvider zeroSDKServiceProvider = (ZeroSDKServiceProvider) this.A00.get();
            ZeroSDKServiceProvider.A01(fbUserSession, zeroSDKServiceProvider, true);
            C55Z c55z = (C55Z) zeroSDKServiceProvider.A02.get();
            C24750yX.A0G(fbUserSession, 0);
            if (!C55Z.A00(c55z)) {
                C0M4 c0m4 = c55z.A00.A00;
                if (c0m4.get() != null) {
                    C1079655a c1079655a = (C1079655a) c0m4.get();
                    if (((InterfaceC76493fQ) c1079655a.A08.get()).D7d()) {
                        MRW mrw = (MRW) c1079655a.A02.get();
                        C18N.A14(mrw.A00).execute(new OEK(fbUserSession, c1079655a.A0A, mrw));
                    }
                }
            }
            C5HL c5hl = (C5HL) zeroSDKServiceProvider.A04.get();
            InterfaceC78003jp interfaceC78003jp = ((ZeroSDKServiceProvider) c5hl.A01.get()).A00;
            if (interfaceC78003jp == null || !((C58412TDu) interfaceC78003jp.getState()).A08) {
                c5hl.A00.get();
            } else {
                if (zeroToken.equals(ZeroToken.A0N) || c1o2 != C1O2.NORMAL) {
                    return;
                }
                interfaceC78003jp.AOu(new SO3(AbstractC69103Ei.A00(zeroToken.A06), zeroToken.A0B, zeroToken.A08.contains("check_status_update_content")));
            }
        }
    }

    @Override // p000X.InterfaceC76143eZ
    public void onAfterDialtoneStateChanged(boolean z, Context context) {
        FbUserSession fbUserSessionA04 = C1BN.A04(context);
        ZeroSDKServiceProvider zeroSDKServiceProvider = (ZeroSDKServiceProvider) this.A00.get();
        if (zeroSDKServiceProvider.A00 != null) {
            String str = (String) AbstractC272018e.A05(98317);
            InterfaceC78003jp interfaceC78003jp = zeroSDKServiceProvider.A00;
            C1O2 c1o2A00 = C5HK.A00(str);
            SNR snr = new SNR();
            snr.A00 = c1o2A00;
            snr.A01 = z;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            interfaceC78003jp.AOu(snr);
            ZeroSDKServiceProvider.A01(fbUserSessionA04, zeroSDKServiceProvider, false);
        }
    }

    @Override // p000X.InterfaceC76143eZ
    public void onBeforeDialtoneStateChanged(boolean z) {
    }
}
