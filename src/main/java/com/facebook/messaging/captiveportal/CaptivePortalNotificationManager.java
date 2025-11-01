package com.facebook.messaging.captiveportal;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.netchecker.NetChecker;
import com.facebook.inject.FbInjector;
import com.facebook.orca.R$drawable.C01892;
import p000X.AbstractC18500mL;
import p000X.AbstractC272018e;
import p000X.AnonymousClass103;
import p000X.C072409y;
import p000X.C0M4;
import p000X.C100474md;
import p000X.C100484me;
import p000X.C14000cq;
import p000X.C1518078k;
import p000X.C1CI;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27791Ba;
import p000X.C3JH;
import p000X.C5V0;
import p000X.EnumC82853sp;
import p000X.RunnableC35963H9f;
import p000X.RunnableC36019HBn;

/* loaded from: classes4.dex */
public final class CaptivePortalNotificationManager {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final Context A07;
    public final C100474md A08;

    public CaptivePortalNotificationManager() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A07 = contextA00;
        Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA002);
        this.A03 = C27791Ba.A00(contextA002, 65619);
        this.A04 = C273518x.A00(69482);
        this.A01 = C273518x.A00(82431);
        Context contextA003 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA003);
        this.A06 = C27791Ba.A00(contextA003, 98481);
        this.A00 = C273518x.A00(16424);
        this.A02 = C273518x.A00(65727);
        Context contextA004 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA004);
        this.A08 = (C100474md) AbstractC272018e.A07(contextA004, 67056);
        this.A05 = C273518x.A00(65976);
    }

    public static final void A00(FbUserSession fbUserSession, CaptivePortalNotificationManager captivePortalNotificationManager) {
        C1CI c1ciA07;
        Runnable runnableC35963H9f;
        if (((NetChecker) captivePortalNotificationManager.A04.A00.get()).A0C == EnumC82853sp.A02) {
            C072409y c072409y = new C072409y();
            c072409y.A0A = "android.intent.action.VIEW";
            c072409y.A06 = ((C3JH) C273418w.A0D(captivePortalNotificationManager.A01)).A00();
            C14000cq c14000cq = new C14000cq();
            c14000cq.A05("http");
            c14000cq.A02("portal.fb.com");
            c14000cq.A04("/mobile/redirect/");
            AbstractC18500mL abstractC18500mLA00 = c14000cq.A00();
            ((AnonymousClass103) c072409y).A01 = ((AnonymousClass103) c072409y).A01 | 1 | 4;
            c072409y.A07(abstractC18500mLA00);
            c072409y.A0E.add("android.intent.category.BROWSABLE");
            Context context = captivePortalNotificationManager.A07;
            PendingIntent pendingIntentA01 = c072409y.A01(context, 0, 134217728);
            C5V0 c5v0A00 = captivePortalNotificationManager.A08.A00(context, fbUserSession, 10011);
            C273418w.A0G(captivePortalNotificationManager.A05);
            c5v0A00.A08(C01892.orca_notification_icon);
            ((C1518078k) c5v0A00).A03 = 0;
            c5v0A00.A0A(pendingIntentA01);
            c5v0A00.A09(0L);
            c5v0A00.A0K(context.getString(2132020714));
            c5v0A00.A0J(context.getString(2132020712));
            Notification notificationA06 = c5v0A00.A06();
            C24750yX.A0C(notificationA06);
            C0M4 c0m4 = captivePortalNotificationManager.A06.A00;
            try {
                ((C100484me) c0m4.get()).A00.cancel(10011);
                C100484me c100484me = (C100484me) c0m4.get();
                if (c100484me.A01.BZb()) {
                    try {
                        c100484me.A00.notify(10011, notificationA06);
                        return;
                    } catch (NullPointerException unused) {
                        return;
                    }
                }
                return;
            } catch (NullPointerException | SecurityException unused2) {
                c1ciA07 = C273418w.A07(captivePortalNotificationManager.A00);
                runnableC35963H9f = new RunnableC36019HBn(notificationA06, captivePortalNotificationManager);
            }
        } else {
            try {
                ((C100484me) captivePortalNotificationManager.A06.A00.get()).A00.cancel(10011);
                return;
            } catch (NullPointerException | SecurityException unused3) {
                c1ciA07 = C273418w.A07(captivePortalNotificationManager.A00);
                runnableC35963H9f = new RunnableC35963H9f(captivePortalNotificationManager);
            }
        }
        c1ciA07.A08(runnableC35963H9f, 3000L);
    }
}
