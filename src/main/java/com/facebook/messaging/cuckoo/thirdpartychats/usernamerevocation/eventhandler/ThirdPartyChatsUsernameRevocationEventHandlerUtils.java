package com.facebook.messaging.cuckoo.thirdpartychats.usernamerevocation.eventhandler;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.cuckoo.apimanager.CuckooApiManager;
import com.facebook.msys.mca.MailboxFutureImpl;
import p000X.AbstractC165627oS;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC29061Hl;
import p000X.AbstractC62092re;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C18N;
import p000X.C18P;
import p000X.C22463Am3;
import p000X.C28998Dko;
import p000X.C29008Dky;
import p000X.C29054DmG;
import p000X.C2C2;
import p000X.CBS;
import p000X.EnumC25894CIo;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceExecutorC879147r;
import p000X.RunnableC28592DdK;

/* loaded from: classes6.dex */
public final class ThirdPartyChatsUsernameRevocationEventHandlerUtils {
    public static final ThirdPartyChatsUsernameRevocationEventHandlerUtils A00 = new ThirdPartyChatsUsernameRevocationEventHandlerUtils();

    /* JADX WARN: Removed duplicated region for block: B:33:0x00c3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(Context context, FbUserSession fbUserSession, EnumC25894CIo enumC25894CIo, InterfaceC09350Kg interfaceC09350Kg) {
        C29008Dky c29008Dky;
        CuckooApiManager cuckooApiManager;
        ThirdPartyChatsUsernameRevocationEventHandlerUtils thirdPartyChatsUsernameRevocationEventHandlerUtils;
        FragmentActivity fragmentActivity;
        MailboxFutureImpl mailboxFutureImplA04;
        if (C29008Dky.A02(6, interfaceC09350Kg)) {
            c29008Dky = (C29008Dky) interfaceC09350Kg;
            int i = c29008Dky.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29008Dky.A00 = i - Integer.MIN_VALUE;
            } else {
                c29008Dky = new C29008Dky(this, interfaceC09350Kg, 6);
            }
        }
        Object objA03 = c29008Dky.A05;
        C0AY c0ay = C0AY.A02;
        int i2 = c29008Dky.A00;
        if (i2 == 0) {
            C0AX.A01(objA03);
            cuckooApiManager = (CuckooApiManager) AbstractC29061Hl.A04(C18N.A0D(), fbUserSession, 82333);
            c29008Dky.A01 = this;
            C29008Dky.A00(context, enumC25894CIo, cuckooApiManager, c29008Dky, 1);
            objA03 = cuckooApiManager.A03(c29008Dky);
            if (objA03 == c0ay) {
                return c0ay;
            }
            thirdPartyChatsUsernameRevocationEventHandlerUtils = this;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA03);
                    return C0Es.A00;
                }
                cuckooApiManager = (CuckooApiManager) c29008Dky.A02;
                context = (Context) c29008Dky.A01;
                C0AX.A01(objA03);
                if (AnonymousClass001.A1U(objA03) && (context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && !fragmentActivity.BH4().A1S()) {
                    AbstractC165627oS.A0N().A06(new RunnableC28592DdK(fragmentActivity));
                    c29008Dky.A01 = null;
                    c29008Dky.A02 = null;
                    c29008Dky.A00 = 3;
                    CBS cbsA00 = CuckooApiManager.A00(cuckooApiManager);
                    InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(cbsA00, 0);
                    mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                    C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new C22463Am3(cbsA00, mailboxFutureImplA04, 17), false);
                    if (C2C2.A00(mailboxFutureImplA04, c29008Dky) == c0ay) {
                        return c0ay;
                    }
                }
                return C0Es.A00;
            }
            cuckooApiManager = (CuckooApiManager) c29008Dky.A04;
            enumC25894CIo = (EnumC25894CIo) c29008Dky.A03;
            context = (Context) c29008Dky.A02;
            thirdPartyChatsUsernameRevocationEventHandlerUtils = (ThirdPartyChatsUsernameRevocationEventHandlerUtils) c29008Dky.A01;
            C0AX.A01(objA03);
        }
        AbstractC22352AkD.A1P(objA03);
        c29008Dky.A01 = context;
        c29008Dky.A02 = cuckooApiManager;
        c29008Dky.A03 = null;
        c29008Dky.A04 = null;
        c29008Dky.A00 = 2;
        objA03 = thirdPartyChatsUsernameRevocationEventHandlerUtils.A01(cuckooApiManager, enumC25894CIo, c29008Dky);
        if (objA03 == c0ay) {
            return c0ay;
        }
        if (AnonymousClass001.A1U(objA03)) {
            AbstractC165627oS.A0N().A06(new RunnableC28592DdK(fragmentActivity));
            c29008Dky.A01 = null;
            c29008Dky.A02 = null;
            c29008Dky.A00 = 3;
            CBS cbsA002 = CuckooApiManager.A00(cuckooApiManager);
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P2 = C18N.A0P(cbsA002, 0);
            mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P2);
            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P2, new C22463Am3(cbsA002, mailboxFutureImplA04, 17), false);
            if (C2C2.A00(mailboxFutureImplA04, c29008Dky) == c0ay) {
            }
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0035 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0093 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A01(CuckooApiManager cuckooApiManager, EnumC25894CIo enumC25894CIo, InterfaceC09350Kg interfaceC09350Kg) {
        C28998Dko c28998Dko;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        boolean zA1U;
        Object obj5;
        if (C28998Dko.A00(2, interfaceC09350Kg)) {
            c28998Dko = (C28998Dko) interfaceC09350Kg;
            int i = c28998Dko.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28998Dko.A00 = i - Integer.MIN_VALUE;
            } else {
                c28998Dko = new C28998Dko(this, interfaceC09350Kg, 2);
            }
        }
        Object objA03 = c28998Dko.A03;
        Object obj6 = C0AY.A02;
        int i2 = c28998Dko.A00;
        boolean z = false;
        if (i2 == 0) {
            C0AX.A01(objA03);
            c28998Dko.A01 = enumC25894CIo;
            c28998Dko.A02 = cuckooApiManager;
            c28998Dko.A00 = 1;
            objA03 = cuckooApiManager.A03(c28998Dko);
            obj2 = cuckooApiManager;
            obj = enumC25894CIo;
            if (objA03 == obj6) {
                return obj6;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw AnonymousClass001.A0N();
                    }
                    zA1U = c28998Dko.A04;
                    Object obj7 = c28998Dko.A01;
                    C0AX.A01(objA03);
                    obj5 = obj7;
                    boolean zA1U2 = AnonymousClass001.A1U(objA03);
                    if ((obj5 == EnumC25894CIo.A02 && (zA1U || !zA1U2)) || obj5 == EnumC25894CIo.A03) {
                    }
                    return Boolean.valueOf(z);
                }
                Object obj8 = c28998Dko.A02;
                Object obj9 = c28998Dko.A01;
                C0AX.A01(objA03);
                obj4 = obj8;
                obj3 = obj9;
                zA1U = AnonymousClass001.A1U(objA03);
                c28998Dko.A01 = obj3;
                c28998Dko.A02 = null;
                c28998Dko.A04 = zA1U;
                c28998Dko.A00 = 3;
                objA03 = C29054DmG.A01(obj4, c28998Dko, AbstractC22353AkE.A14(), 11);
                obj5 = obj3;
                if (objA03 == obj6) {
                    return obj6;
                }
                boolean zA1U22 = AnonymousClass001.A1U(objA03);
                z = obj5 == EnumC25894CIo.A02 ? true : true;
                return Boolean.valueOf(z);
            }
            Object obj10 = c28998Dko.A02;
            Object obj11 = c28998Dko.A01;
            C0AX.A01(objA03);
            obj2 = obj10;
            obj = obj11;
        }
        if (AnonymousClass001.A01(objA03) == 4) {
            c28998Dko.A01 = obj;
            c28998Dko.A02 = obj2;
            c28998Dko.A00 = 2;
            objA03 = C29054DmG.A01(obj2, c28998Dko, AbstractC22353AkE.A14(), 5);
            obj4 = obj2;
            obj3 = obj;
            if (objA03 == obj6) {
                return obj6;
            }
            zA1U = AnonymousClass001.A1U(objA03);
            c28998Dko.A01 = obj3;
            c28998Dko.A02 = null;
            c28998Dko.A04 = zA1U;
            c28998Dko.A00 = 3;
            objA03 = C29054DmG.A01(obj4, c28998Dko, AbstractC22353AkE.A14(), 11);
            obj5 = obj3;
            if (objA03 == obj6) {
            }
            boolean zA1U222 = AnonymousClass001.A1U(objA03);
            if (obj5 == EnumC25894CIo.A02) {
            }
        }
        return Boolean.valueOf(z);
    }
}
