package com.google.android.gms.analytics;

import android.app.Service;
import android.app.job.JobParameters;
import android.content.Intent;
import android.os.IBinder;
import p000X.AbstractC058102y;
import p000X.AbstractC07770Ce;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.S2x;
import p000X.TMD;
import p000X.TVA;
import p000X.U8r;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class AnalyticsService extends Service implements U8r {
    public TMD A00;

    private final TMD A00() {
        TMD tmd = this.A00;
        if (tmd != null) {
            return tmd;
        }
        TMD tmd2 = new TMD();
        tmd2.A00 = this;
        tmd2.A01 = new S2x();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = tmd2;
        return tmd2;
    }

    @Override // p000X.U8r
    public final void DNd(JobParameters jobParameters) {
        throw AnonymousClass001.A0p();
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        A00();
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        int iA00 = AbstractC07770Ce.A00(this, 290715201);
        int iA04 = C0DX.A04(1563828197);
        super.onCreate();
        TVA.A0F(TMD.A00(A00()), "Local AnalyticsService is starting up", 2);
        C0DX.A0A(1783207508, iA04);
        AbstractC07770Ce.A02(-1896330238, iA00);
    }

    @Override // android.app.Service
    public final void onDestroy() {
        int iA04 = C0DX.A04(-657970395);
        TVA.A0F(TMD.A00(A00()), "Local AnalyticsService is shutting down", 2);
        super.onDestroy();
        C0DX.A0A(1303338529, iA04);
        AbstractC058102y.A00(this);
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        int iA01 = AbstractC07770Ce.A01(this, -279201795);
        int iA04 = C0DX.A04(-273301568);
        int iA02 = A00().A02(intent, i2);
        C0DX.A0A(168731270, iA04);
        AbstractC07770Ce.A03(1554478188, iA01);
        return iA02;
    }
}
