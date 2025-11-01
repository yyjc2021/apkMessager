package com.facebook.messaging.stella.calling;

import android.content.Intent;
import android.os.IBinder;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableMap;
import p000X.AbstractC07770Ce;
import p000X.AbstractC165597oP;
import p000X.AbstractC33532FrB;
import p000X.C061604x;
import p000X.C061704y;
import p000X.C16U;
import p000X.C18N;
import p000X.C18P;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C28471Ev;
import p000X.C32868Fdg;
import p000X.C4e7;
import p000X.ECF;
import p000X.ECG;
import p000X.ECJ;
import p000X.FLG;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class StellaCallingService extends C16U {
    public static boolean A07;
    public FbUserSession A00;
    public C32868Fdg A01;
    public final C273418w A02 = C273518x.A00(66069);
    public final C273418w A03 = ECG.A0K();
    public final C273418w A04;
    public final C061704y A05;
    public final StellaCallingService$binder$1 A06;

    public StellaCallingService() {
        C061604x c061604x = new C061604x();
        c061604x.A05("com.facebook.orca.fbpermission.MANAGE_CALLING");
        this.A05 = c061604x.A00();
        this.A04 = C273318u.A00(100747);
        this.A06 = new StellaCallingService$binder$1(this);
    }

    @Override // p000X.AbstractServiceC267716m
    public IBinder A01() {
        return this.A06;
    }

    @Override // p000X.AbstractServiceC267716m
    public void A02() {
        super.A02();
        A07 = true;
        this.A00 = C18P.A0K();
        ImmutableMap.Builder builderA15 = ECF.A15();
        ECJ.A1D(builderA15, FLG.A03, 99897);
        ECJ.A1D(builderA15, FLG.A02, 99889);
        ECJ.A1D(builderA15, FLG.A08, 99892);
        ECJ.A1D(builderA15, FLG.A07, 99891);
        ECJ.A1D(builderA15, FLG.A0G, 99893);
        ECJ.A1D(builderA15, FLG.A05, 99895);
        ECJ.A1D(builderA15, FLG.A0Q, 99895);
        ECJ.A1D(builderA15, FLG.A0L, 99896);
        ECJ.A1D(builderA15, FLG.A06, 99890);
        if (C18N.A1X(C4e7.A00(), 2342163958499394537L)) {
            builderA15.put(FLG.A04, C272118f.A01(148441));
            ECJ.A1D(builderA15, FLG.A0J, 99894);
        }
        C28471Ev c28471Ev = AbstractC33532FrB.A00;
        ImmutableMap immutableMapBuild = builderA15.build();
        C32868Fdg c32868Fdg = new C32868Fdg();
        c32868Fdg.A00 = c28471Ev;
        c32868Fdg.A01 = immutableMapBuild;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = c32868Fdg;
    }

    @Override // p000X.AbstractServiceC267716m
    public void A03() {
        A07 = false;
        super.A03();
    }

    @Override // p000X.C16U
    public String A05() {
        return "com.facebook.orca.fbpermission.MANAGE_CALLING";
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public void onStart(Intent intent, int i) {
        super.onStart(intent, i);
        if (intent == null || !intent.hasExtra(AbstractC165597oP.A00(734))) {
            return;
        }
        AbstractC07770Ce.A05(this);
        stopSelf();
    }
}
