package com.facebook.messaging.navigation.home.drawer.events.handlers.interop;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.cuckoo.thirdpartychats.mvvm.model.ThirdPartyAppsSettingsRepository;
import p000X.AbstractC22360AkL;
import p000X.AbstractC42681u7;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0K4;
import p000X.C18O;
import p000X.C18P;
import p000X.C273418w;
import p000X.C29007Dkx;
import p000X.C29040Dm2;
import p000X.CJN;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC30047E6k;
import p000X.InterfaceC30531Og;
import p000X.InterfaceC872644c;

/* loaded from: classes6.dex */
public final class ThirdPartyChatsOptInStateEventHandler implements InterfaceC30531Og {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public InterfaceC30047E6k A03;
    public C0K4 A04;
    public CJN A05;
    public Boolean A06;

    /* JADX WARN: Removed duplicated region for block: B:31:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(ThirdPartyChatsOptInStateEventHandler thirdPartyChatsOptInStateEventHandler, InterfaceC09350Kg interfaceC09350Kg) {
        C29007Dkx c29007Dkx;
        Object obj;
        if (C29007Dkx.A03(34, interfaceC09350Kg)) {
            c29007Dkx = (C29007Dkx) interfaceC09350Kg;
            int i = c29007Dkx.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29007Dkx.A00 = i - Integer.MIN_VALUE;
            } else {
                c29007Dkx = new C29007Dkx(thirdPartyChatsOptInStateEventHandler, interfaceC09350Kg, 34);
            }
        }
        Object objA04 = c29007Dkx.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c29007Dkx.A00;
        boolean z = true;
        if (i2 == 0) {
            C0AX.A01(objA04);
            ThirdPartyAppsSettingsRepository thirdPartyAppsSettingsRepository = (ThirdPartyAppsSettingsRepository) thirdPartyChatsOptInStateEventHandler.A04.getValue();
            c29007Dkx.A01 = thirdPartyChatsOptInStateEventHandler;
            c29007Dkx.A00 = 1;
            objA04 = thirdPartyAppsSettingsRepository.A04(c29007Dkx);
            if (objA04 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                obj = c29007Dkx.A02;
                thirdPartyChatsOptInStateEventHandler = (ThirdPartyChatsOptInStateEventHandler) c29007Dkx.A01;
                C0AX.A01(objA04);
                CJN cjn = (CJN) objA04;
                CJN cjn2 = thirdPartyChatsOptInStateEventHandler.A05;
                thirdPartyChatsOptInStateEventHandler.A05 = cjn;
                boolean zA1W = C18O.A1W(cjn, CJN.A04);
                if (C18O.A1Y(obj, false) ? !zA1W || cjn2 != CJN.A02 : !zA1W) {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
            thirdPartyChatsOptInStateEventHandler = (ThirdPartyChatsOptInStateEventHandler) c29007Dkx.A01;
            C0AX.A01(objA04);
        }
        Boolean bool = (Boolean) objA04;
        boolean zBooleanValue = bool.booleanValue();
        obj = thirdPartyChatsOptInStateEventHandler.A06;
        thirdPartyChatsOptInStateEventHandler.A06 = bool;
        if (zBooleanValue) {
            ThirdPartyAppsSettingsRepository thirdPartyAppsSettingsRepository2 = (ThirdPartyAppsSettingsRepository) thirdPartyChatsOptInStateEventHandler.A04.getValue();
            C29007Dkx.A00(thirdPartyChatsOptInStateEventHandler, obj, c29007Dkx, 2);
            objA04 = thirdPartyAppsSettingsRepository2.A00(c29007Dkx);
            if (objA04 == c0ay) {
                return c0ay;
            }
            CJN cjn3 = (CJN) objA04;
            CJN cjn22 = thirdPartyChatsOptInStateEventHandler.A05;
            thirdPartyChatsOptInStateEventHandler.A05 = cjn3;
            boolean zA1W2 = C18O.A1W(cjn3, CJN.A04);
            if (C18O.A1Y(obj, false)) {
            }
            return Boolean.valueOf(z);
        }
        z = false;
        return Boolean.valueOf(z);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        if (!AbstractC22360AkL.A1b(str)) {
            throw C18P.A0c(str);
        }
        AbstractC42681u7.A02(null, null, new C29040Dm2(this, null), AbstractC93754aD.A10(), 3);
    }
}
