package com.facebook.messaging.msys.advancedcrypto.plugins.threadsettingsrow.messageexpiration;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import p000X.AbstractC113395Tp;
import p000X.AbstractC93734aB;
import p000X.C0M4;
import p000X.C113305Tg;
import p000X.C113365Tm;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1CO;
import p000X.C1DO;
import p000X.C271918d;
import p000X.C273418w;
import p000X.C28061Ce;
import p000X.C28081Cg;
import p000X.C29T;
import p000X.C2N6;
import p000X.C35533Gtw;
import p000X.C48c;
import p000X.EnumC34131dQ;
import p000X.FND;
import p000X.GCZ;
import p000X.GL2;
import p000X.GS9;
import p000X.InterfaceC30127E9n;

/* loaded from: classes7.dex */
public final class ThreadSettingsMessageExpirationRow {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public ThreadKey A03;
    public ThreadSummary A04;
    public InterfaceC30127E9n A05;
    public MigColorScheme A06;

    /* JADX WARN: Removed duplicated region for block: B:20:0x0106  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C35533Gtw A00() {
        GCZ gcz;
        GS9 gs9A00 = GS9.A00();
        Context context = this.A00;
        GS9.A01(context, gs9A00, 2132025804);
        gs9A00.A02 = FND.A1h;
        gs9A00.A00 = 1355088881L;
        ThreadSummary threadSummary = this.A04;
        gs9A00.A0D = C18N.A0t(context, ((int) AbstractC93734aB.A07(threadSummary != null ? threadSummary.A0F : 0L)) == 0 ? 2132032844 : 2132032845);
        C271918d c271918dA00 = C271918d.A00(67734);
        C113365Tm c113365Tm = (C113365Tm) C273418w.A0D(this.A02);
        FbUserSession fbUserSession = this.A01;
        if (c113365Tm.A00(fbUserSession)) {
            c271918dA00.get();
            if (C18N.A1V(C1DO.A07, C1CO.A0B(fbUserSession, 0), 36314927743771749L)) {
                C113305Tg c113305Tg = (C113305Tg) c271918dA00.get();
                long jA0B = C18N.A0B(C1CO.A08(), 36596402721328386L);
                FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(c113305Tg.A01);
                String str = ((FbUserSessionImpl) fbUserSession).A00;
                C28081Cg c28081Cg = C28061Ce.A01;
                C28061Ce c28061Ce = AbstractC113395Tp.A06;
                if (fbSharedPreferencesA0B.Atr(c28081Cg.A03(c28061Ce, str), 0) <= jA0B) {
                    C113305Tg c113305Tg2 = (C113305Tg) c271918dA00.get();
                    C0M4 c0m4 = c113305Tg2.A01.A00;
                    FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m4);
                    C28061Ce c28061Ce2 = AbstractC113395Tp.A07;
                    long jA06 = C18O.A06(fbSharedPreferencesA0R, c28081Cg.A03(c28061Ce2, str));
                    long jA00 = C273418w.A00(c113305Tg2.A00);
                    if (jA00 - jA06 > LocationComponentOptions.STALE_STATE_DELAY_MS) {
                        int iAtr = C18N.A0R(c0m4).Atr(c28081Cg.A03(c28061Ce, str), 0);
                        C48c c48cA0U = C18P.A0U(c0m4);
                        c48cA0U.Ck8(c28081Cg.A03(c28061Ce, str), iAtr + 1);
                        c48cA0U.CkB(c28081Cg.A03(c28061Ce2, str), jA00);
                        c48cA0U.commit();
                    }
                    String string = this.A00.getString(2132032918);
                    C2N6.A07(string, "text");
                    gcz = new GCZ(C29T.A0B, Integer.valueOf(this.A06.B7L()), string);
                } else {
                    gcz = null;
                }
            }
        }
        gs9A00.A06 = gcz;
        gs9A00.A05 = new GL2(null, null, EnumC34131dQ.A2h, null, null);
        return C35533Gtw.A01(gs9A00, this, 101);
    }
}
