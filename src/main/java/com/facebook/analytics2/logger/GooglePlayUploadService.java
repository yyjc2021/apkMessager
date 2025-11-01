package com.facebook.analytics2.logger;

import android.app.AlarmManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import com.facebook.common.gcmcompat.OneoffTask;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import p000X.AbstractC07770Ce;
import p000X.AbstractC10760Rg;
import p000X.AbstractC36437HSs;
import p000X.AbstractC47125Mcl;
import p000X.AbstractC93744aC;
import p000X.AbstractServiceC44860L8y;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.C072409y;
import p000X.C0DX;
import p000X.C157057Xu;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C80383oE;
import p000X.MLR;
import p000X.NNC;

/* loaded from: classes9.dex */
public class GooglePlayUploadService extends AbstractServiceC44860L8y {
    public static boolean A01;
    public static boolean A02;
    public static final long A03;
    public static final long A04;
    public static final AtomicInteger A05;
    public C80383oE A00;

    static {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        A03 = timeUnit.toMillis(2L);
        A04 = timeUnit.toMillis(5L);
        A05 = AbstractC36437HSs.A16();
    }

    public static synchronized void A01(Context context) {
        if (!A02) {
            context.getPackageManager().setComponentEnabledSetting(new ComponentName(context, (Class<?>) GooglePlayUploadService.class), 1, 1);
            A02 = true;
        }
    }

    public static void A03(Context context, OneoffTask oneoffTask, int i) {
        int iA00 = AbstractC93744aC.A00(context);
        if (iA00 == 0) {
            try {
                NNC.A01(context).A03(oneoffTask);
            } catch (IllegalArgumentException e) {
                AbstractC47125Mcl.A00(new ComponentName(context, oneoffTask.A04), context, e);
            }
            A05.set(0);
            return;
        }
        int iIncrementAndGet = A05.incrementAndGet();
        AtomicBoolean atomicBoolean = GooglePlayServicesUtil.A02;
        if (iIncrementAndGet == 3) {
            C18960nH.A0P("GooglePlayUploadService", "Google Play Services became consistently unavailable after initial check: %s", ConnectionResult.A00(iA00));
            return;
        }
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        C072409y c072409y = new C072409y();
        Intent action = C18N.A0E(context, GooglePlayUploadService.class).setAction(AbstractC10760Rg.A0V("com.facebook.analytics2.logger.gms.TRY_SCHEDULE-", i));
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putInt("job_id", i);
        bundleA0G.putParcelable("task", oneoffTask);
        action.putExtras(bundleA0G);
        c072409y.A0D(action, context.getClassLoader());
        alarmManager.set(2, SystemClock.elapsedRealtime() + A04, c072409y.A03(context, 0, 134217728));
    }

    @Override // p000X.AbstractServiceC44860L8y, android.app.Service
    public void onCreate() {
        int iA00 = AbstractC07770Ce.A00(this, -1030730689);
        int iA04 = C0DX.A04(56126258);
        super.onCreate();
        this.A00 = C80383oE.A00(this);
        C0DX.A0A(-2029516456, iA04);
        AbstractC07770Ce.A02(-1794153451, iA00);
    }

    @Override // p000X.AbstractServiceC44860L8y, android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) throws MLR, RemoteException {
        int iOnStartCommand;
        int i3;
        int iA01 = AbstractC07770Ce.A01(this, 906668551);
        int iA04 = C0DX.A04(-1634905976);
        try {
            if (intent == null) {
                MLR mlr = new MLR("Received a null intent, did you ever return START_STICKY?");
                C0DX.A0A(-477882720, iA04);
                AbstractC07770Ce.A03(456369191, iA01);
                throw mlr;
            }
            String action = intent.getAction();
            if (!action.startsWith("com.facebook.analytics2.logger.gms.TRY_SCHEDULE")) {
                if (action.startsWith(AnonymousClass000.A00(216))) {
                    iOnStartCommand = this.A00.A03(intent, new C157057Xu(this, i2), 1);
                    C0DX.A0A(-557809962, iA04);
                    i3 = -2136983241;
                } else {
                    iOnStartCommand = super.onStartCommand(intent, i, i2);
                    C0DX.A0A(370297991, iA04);
                    i3 = 509528996;
                }
                AbstractC07770Ce.A03(i3, iA01);
                return iOnStartCommand;
            }
            Bundle extras = intent.getExtras();
            int i4 = extras.getInt("job_id", -1);
            if (i4 == -1) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Invalid job_id: ");
                throw new MLR(AnonymousClass001.A0b(extras.get("job_id"), sbA0k));
            }
            OneoffTask oneoffTask = (OneoffTask) extras.getParcelable("task");
            if (oneoffTask == null) {
                throw new MLR("Missing task");
            }
            A03(this, oneoffTask, i4);
            C0DX.A0A(-229868435, iA04);
            AbstractC07770Ce.A03(-758250566, iA01);
            return 2;
        } catch (MLR e) {
            C18960nH.A0O("GooglePlayUploadService", "Unexpected service start parameters: %s", e.getMessage());
            stopSelf(i2);
            C0DX.A0A(-1309388429, iA04);
            AbstractC07770Ce.A03(1723483272, iA01);
            return 2;
        }
    }
}
