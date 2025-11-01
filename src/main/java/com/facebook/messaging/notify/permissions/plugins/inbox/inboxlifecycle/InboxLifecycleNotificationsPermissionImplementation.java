package com.facebook.messaging.notify.permissions.plugins.inbox.inboxlifecycle;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.neue.nux.NeueNuxActivity;
import com.facebook.messaging.notify.backgroundaccount.manager.BackgroundAccountNotificationManager;
import com.facebook.messaging.notify.permissions.plugins.inbox.inboxlifecycle.InboxLifecycleNotificationsPermissionImplementation;
import com.facebook.messaging.notify.permissions.plugins.postprompt.inboxnux.BackgroundAccountNotificationNuxActivity;
import com.facebook.messaging.notify.permissions.plugins.postprompt.inboxnux.BackgroundAccountNotificationNuxBottomSheet;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.concurrent.ScheduledFuture;
import kotlinx.coroutines.CoroutineExceptionHandler;
import p000X.AbstractC119845kv;
import p000X.AbstractC29061Hl;
import p000X.AbstractC42681u7;
import p000X.AbstractC93754aD;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C0X0;
import p000X.C18N;
import p000X.C1CO;
import p000X.C1DM;
import p000X.C22589Ao8;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C40331pT;
import p000X.InterfaceC36412HRm;

/* loaded from: classes4.dex */
public final class InboxLifecycleNotificationsPermissionImplementation {
    public ScheduledFuture A00;
    public final Context A01;
    public final Handler A02;
    public final Fragment A03;
    public final C0X0 A04;
    public final FbUserSession A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final Runnable A0A;

    public InboxLifecycleNotificationsPermissionImplementation(Context context, Fragment fragment, C0X0 c0x0, FbUserSession fbUserSession) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fragment, 2);
        C24750yX.A0G(c0x0, 3);
        this.A01 = context;
        this.A03 = fragment;
        this.A04 = c0x0;
        this.A05 = fbUserSession;
        this.A09 = C273518x.A00(66066);
        this.A06 = C273318u.A00(68100);
        this.A08 = C273518x.A00(16427);
        this.A07 = AbstractC29061Hl.A02(fbUserSession, 100220);
        this.A02 = new Handler(Looper.getMainLooper());
        this.A0A = new Runnable() { // from class: X.5ks
            public static final String __redex_internal_original_name = "InboxLifecycleNotificationsPermissionImplementation$runnable$1";

            @Override // java.lang.Runnable
            public final void run() {
                InboxLifecycleNotificationsPermissionImplementation inboxLifecycleNotificationsPermissionImplementation = this.A00;
                C273418w.A0G(inboxLifecycleNotificationsPermissionImplementation.A07);
                if (NeueNuxActivity.A0H) {
                    inboxLifecycleNotificationsPermissionImplementation.A02.postDelayed(inboxLifecycleNotificationsPermissionImplementation.A0A, 2000L);
                    return;
                }
                if (!C18N.A1X(C1CO.A08(), 36322864840134085L)) {
                    Context context2 = inboxLifecycleNotificationsPermissionImplementation.A01;
                    ((C06I) C272118f.A01(3)).A06().A0B(context2, C18N.A0E(context2, BackgroundAccountNotificationNuxActivity.class));
                } else {
                    C0X0 c0x02 = inboxLifecycleNotificationsPermissionImplementation.A04;
                    BackgroundAccountNotificationNuxBottomSheet backgroundAccountNotificationNuxBottomSheet = new BackgroundAccountNotificationNuxBottomSheet();
                    C0A7 c0a7 = new C0A7(c0x02);
                    c0a7.A0R(backgroundAccountNotificationNuxBottomSheet, "BackgroundAccountNotificationNuxBottomSheet");
                    c0a7.A07();
                }
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(InboxLifecycleNotificationsPermissionImplementation inboxLifecycleNotificationsPermissionImplementation) {
        Integer num;
        BackgroundAccountNotificationManager backgroundAccountNotificationManager = (BackgroundAccountNotificationManager) inboxLifecycleNotificationsPermissionImplementation.A07.A00.get();
        C0M4 c0m4 = backgroundAccountNotificationManager.A03.A00;
        if (((FbSharedPreferences) c0m4.get()).Ac7(backgroundAccountNotificationManager.A07, false)) {
            num = C0RG.A01;
        } else {
            FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) backgroundAccountNotificationManager.A00;
            if (!C24750yX.areEqual(fbUserSessionImpl.A00, fbUserSessionImpl.A01)) {
                num = C0RG.A0Y;
            } else {
                if (((C40331pT) C273418w.A0D(backgroundAccountNotificationManager.A06)).A03()) {
                    if (!C18N.A0R(c0m4).Ac7(C1DM.A2C, false) && ((InterfaceC36412HRm) C273418w.A0D(backgroundAccountNotificationManager.A01)).AX6().size() <= 1) {
                        num = C0RG.A0N;
                    }
                    if (!C18N.A1X(C1CO.A08(), 2342165874053500355L)) {
                        if (!C18N.A1X(C1CO.A03(), 72343041859593673L)) {
                            inboxLifecycleNotificationsPermissionImplementation.A02.postDelayed(inboxLifecycleNotificationsPermissionImplementation.A0A, 2000L);
                            return;
                        }
                        AbstractC42681u7.A02(null, new C0167x8eeeb19a(CoroutineExceptionHandler.Key), new C22589Ao8(inboxLifecycleNotificationsPermissionImplementation, null, 31), AbstractC93754aD.A10(), 2);
                        return;
                    }
                    num = C0RG.A0j;
                } else {
                    num = C0RG.A0C;
                }
                if (C18N.A1X(C1CO.A03(), 72343041859397064L)) {
                    if (!C18N.A1X(C1CO.A08(), 2342165874053500355L)) {
                    }
                }
            }
        }
        AbstractC119845kv.A00(num);
    }
}
