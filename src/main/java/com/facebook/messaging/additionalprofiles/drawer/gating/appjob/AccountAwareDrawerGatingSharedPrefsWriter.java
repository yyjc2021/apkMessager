package com.facebook.messaging.additionalprofiles.drawer.gating.appjob;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.additionalprofiles.drawer.gating.appjob.AccountAwareDrawerGatingSharedPrefsWriter;
import p000X.AbstractC272018e;
import p000X.C18O;
import p000X.C1BN;
import p000X.C1CO;
import p000X.C1DO;
import p000X.C1I7;
import p000X.C1IT;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C28051Cd;
import p000X.C28471Ev;
import p000X.C46a;
import p000X.C48c;

/* loaded from: classes4.dex */
public final class AccountAwareDrawerGatingSharedPrefsWriter implements C46a {
    public final C273418w A02 = C273518x.A00(66011);
    public final C273418w A01 = C273518x.A00(65663);
    public final C273418w A00 = C273518x.A00(67028);

    public static final void A00(final FbUserSession fbUserSession, final AccountAwareDrawerGatingSharedPrefsWriter accountAwareDrawerGatingSharedPrefsWriter) {
        C1I7 c1i7 = (C1I7) AbstractC272018e.A05(67032);
        Runnable runnable = new Runnable() { // from class: X.5a4
            public static final String __redex_internal_original_name = "AccountAwareDrawerGatingSharedPrefsWriter$scheduleWriteToSharedPrefStorage$writeToSharedPrefRunnable$1";

            @Override // java.lang.Runnable
            public final void run() {
                AccountAwareDrawerGatingSharedPrefsWriter accountAwareDrawerGatingSharedPrefsWriter2 = accountAwareDrawerGatingSharedPrefsWriter;
                C24750yX.A0G(fbUserSession, 0);
                if (!((Boolean) AbstractC272018e.A05(98344)).booleanValue()) {
                    FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) ((C19p) accountAwareDrawerGatingSharedPrefsWriter2.A02.A00.get()).A02();
                    if (fbUserSessionImpl.A04) {
                        return;
                    }
                    String str = fbUserSessionImpl.A00;
                    if (AbstractC272018e.A05(66266) == null || !(!C24750yX.areEqual(str, r0))) {
                        return;
                    }
                }
                String str2 = (String) AbstractC272018e.A05(66266);
                if (str2 != null) {
                    C28061Ce c28061Ce = new C28061Ce(new C28051Cd("account_aware_drawer_gating_store"), str2, false);
                    boolean zA1X = C18N.A1X(C1CO.A08(), 2342162631354170858L);
                    C48c c48cA0A = C273418w.A0A(accountAwareDrawerGatingSharedPrefsWriter2.A01);
                    if (zA1X) {
                        AccountAwareDrawerGatingSharedPrefsWriter.A01(C7XF.A00, c48cA0A, c28061Ce, "enable_all_chats_drawer");
                        AccountAwareDrawerGatingSharedPrefsWriter.A01(C7XF.A03, c48cA0A, c28061Ce, "move_marketplace_to_all_chats_drawer");
                        AccountAwareDrawerGatingSharedPrefsWriter.A01(C7XF.A02, c48cA0A, c28061Ce, "move_archived_chats_to_all_chats_drawer");
                        AccountAwareDrawerGatingSharedPrefsWriter.A01(C7XF.A04, c48cA0A, c28061Ce, "move_message_requests_to_all_chats_drawer");
                        AccountAwareDrawerGatingSharedPrefsWriter.A01(C7XF.A01, c48cA0A, c28061Ce, "enable_drawer_swipe");
                        AccountAwareDrawerGatingSharedPrefsWriter.A01(C7XF.A05, c48cA0A, c28061Ce, "should_show_marketplace_folder_for_drawer_users");
                    } else {
                        c48cA0A.Cph(c28061Ce);
                    }
                    c48cA0A.commitImmediately();
                }
            }
        };
        C1IT c1it = (C1IT) accountAwareDrawerGatingSharedPrefsWriter.A00.A00.get();
        c1i7.A01 = runnable;
        c1i7.A03("AdditionalProfileWriteDrawerGatingConfig");
        c1i7.A02("ForNonUiThread");
        c1i7.A04 = "AccountAwareDrawerGatingSharedPrefsWriter";
        c1it.A03(c1i7.A01(), "ReplaceExisting");
    }

    public static final void A01(C28471Ev c28471Ev, C48c c48c, C28051Cd c28051Cd, String str) {
        c48c.putBoolean(C18O.A0K(c28051Cd, str), C1CO.A08().AcC(c28471Ev, C1DO.A07));
    }

    @Override // p000X.C46a
    public int Afn() {
        return 53695;
    }

    @Override // p000X.C46a
    public void Bwy(int i) {
        A00(C1BN.A02(), this);
    }
}
