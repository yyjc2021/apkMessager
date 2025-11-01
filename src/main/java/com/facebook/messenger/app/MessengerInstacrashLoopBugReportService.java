package com.facebook.messenger.app;

import android.app.Service;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.IBinder;
import com.google.common.base.Preconditions;
import p000X.AbstractC07770Ce;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C271818c;
import p000X.C272118f;
import p000X.C28291Dn;
import p000X.C49624Nrk;
import p000X.C52W;
import p000X.C63012tB;
import p000X.FN1;
import p000X.LAW;
import p000X.LHc;
import p000X.N3P;
import p000X.NE8;
import p000X.OU0;

/* loaded from: classes9.dex */
public class MessengerInstacrashLoopBugReportService extends Service {
    public C28291Dn A00;
    public OU0 A01;
    public final C63012tB A02;
    public final C0M4 A03;
    public final IBinder A04;
    public final OU0 A05;

    public MessengerInstacrashLoopBugReportService() {
        C49624Nrk c49624Nrk = new C49624Nrk(this);
        this.A05 = c49624Nrk;
        this.A04 = new LHc(this);
        this.A01 = c49624Nrk;
        this.A02 = new C63012tB(new LAW(this, 7), "com.facebook.bugreporter.BUG_REPORT_FLOW_FINISHED_ACTION");
        this.A03 = C271818c.A00(131190);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.A04;
    }

    @Override // android.app.Service
    public void onCreate() {
        int iA00 = AbstractC07770Ce.A00(this, -1203572749);
        int iA04 = C0DX.A04(-970069212);
        super.onCreate();
        this.A00 = (C28291Dn) C272118f.A01(131200);
        IntentFilter intentFilter = new IntentFilter("com.facebook.bugreporter.BUG_REPORT_FLOW_FINISHED_ACTION");
        C28291Dn c28291Dn = this.A00;
        Preconditions.checkNotNull(c28291Dn);
        c28291Dn.A01.A01(this.A02, intentFilter);
        C52W c52w = (C52W) this.A03.get();
        N3P n3p = new N3P();
        n3p.A00(getApplicationContext());
        n3p.A01(FN1.A0M);
        n3p.A02(true);
        n3p.A0W = true;
        c52w.A0C(new NE8(n3p));
        C0DX.A0A(158304491, iA04);
        AbstractC07770Ce.A02(-1004735458, iA00);
    }
}
