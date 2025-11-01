package com.facebook.messaging.advancedcrypto.plugins.core.privacysettings.unseencount;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.advancedcrypto.plugins.core.privacysettings.unseencount.SecurityAlertsUnseenCountProvider;
import com.facebook.messaging.messengerprefs.advancedcrypto.securityalerts.SecurityAlertsActivity;
import java.util.Map;
import p000X.AbstractC069208n;
import p000X.AbstractC29061Hl;
import p000X.C08O;
import p000X.C0RU;
import p000X.C119785km;
import p000X.C187388rh;
import p000X.C18N;
import p000X.C18O;
import p000X.C1XP;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C66D;
import p000X.InterfaceC162487io;
import p000X.InterfaceC76223ei;

/* loaded from: classes4.dex */
public final class SecurityAlertsUnseenCountProvider {
    public int A00;
    public boolean A01;
    public final Observer A02;
    public final FbUserSession A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final InterfaceC162487io A08;
    public final InterfaceC76223ei A09;

    public SecurityAlertsUnseenCountProvider(FbUserSession fbUserSession, InterfaceC162487io interfaceC162487io) {
        C24750yX.A0G(interfaceC162487io, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A08 = interfaceC162487io;
        this.A03 = fbUserSession;
        Class<?> cls = getClass();
        Map map = C08O.A03;
        C24750yX.A0G(cls, 1);
        AbstractC069208n.A01(cls);
        this.A07 = C273318u.A00(68005);
        this.A06 = AbstractC29061Hl.A02(fbUserSession, 82959);
        this.A04 = C273318u.A00(82964);
        this.A02 = new Observer() { // from class: X.5tG
            @Override // androidx.lifecycle.Observer
            public /* bridge */ /* synthetic */ void onChanged(Object obj) {
                ((Number) obj).intValue();
                SecurityAlertsUnseenCountProvider securityAlertsUnseenCountProvider = this.A00;
                int iA00 = SecurityAlertsUnseenCountProvider.A00(securityAlertsUnseenCountProvider);
                if (securityAlertsUnseenCountProvider.A00 != iA00) {
                    securityAlertsUnseenCountProvider.A00 = iA00;
                    securityAlertsUnseenCountProvider.A08.CcA();
                }
            }
        };
        this.A05 = C273318u.A00(67974);
        this.A09 = new C187388rh(this, 2);
    }

    public static final int A00(SecurityAlertsUnseenCountProvider securityAlertsUnseenCountProvider) {
        securityAlertsUnseenCountProvider.A07.A00.get();
        int iIntValue = 0;
        if (C1XP.A01() && securityAlertsUnseenCountProvider.A01) {
            LiveData liveData = (LiveData) ((C119785km) securityAlertsUnseenCountProvider.A06.A00.get()).A05.getValue();
            if (liveData == null) {
                C24750yX.A0K(liveData, "null cannot be cast to non-null type androidx.lifecycle.LiveData<kotlin.Int>");
                throw C0RU.createAndThrow();
            }
            Number number = (Number) liveData.getValue();
            if (number != null) {
                iIntValue = number.intValue();
                if (iIntValue > 100) {
                    return 100;
                }
                if (iIntValue > 0) {
                    C66D.A00(SecurityAlertsActivity.A02, C18N.A0l(iIntValue), C18O.A0e(), 5L);
                }
            }
        }
        return iIntValue;
    }
}
