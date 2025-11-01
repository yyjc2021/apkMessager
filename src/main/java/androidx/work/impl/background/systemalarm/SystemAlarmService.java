package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import androidx.lifecycle.LifecycleService;
import p000X.AbstractC058102y;
import p000X.AbstractC07770Ce;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C101804pE;
import p000X.C101914pP;
import p000X.C101944pS;
import p000X.C102684qn;
import p000X.C102754qv;
import p000X.C102774qx;
import p000X.C102784qy;
import p000X.C48920NdM;
import p000X.C48921NdN;
import p000X.InterfaceC161307gu;
import p000X.InterfaceC161337gx;
import p000X.InterfaceC163427kR;
import p000X.N03;
import p000X.ORD;
import p000X.OZY;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public class SystemAlarmService extends LifecycleService implements ORD {
    public boolean A00;
    public C48920NdM A01;

    static {
        C101804pE.A00("SystemAlarmService");
    }

    private void A00() {
        C48920NdM c48920NdM = new C48920NdM();
        Context applicationContext = getApplicationContext();
        c48920NdM.A00 = applicationContext;
        c48920NdM.A03 = new C102784qy(new C102774qx());
        C101914pP c101914pPA00 = C101914pP.A00(this);
        c48920NdM.A05 = c101914pPA00;
        C101944pS c101944pS = c101914pPA00.A02;
        InterfaceC161307gu interfaceC161307gu = c101944pS.A01;
        OZY ozy = c48920NdM.A03;
        C48921NdN c48921NdN = new C48921NdN();
        c48921NdN.A00 = applicationContext;
        c48921NdN.A01 = interfaceC161307gu;
        c48921NdN.A02 = ozy;
        c48921NdN.A04 = AnonymousClass001.A0w();
        c48921NdN.A03 = AnonymousClass001.A0S();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c48920NdM.A06 = c48921NdN;
        InterfaceC163427kR interfaceC163427kR = c101944pS.A03;
        N03 n03 = new N03();
        n03.A03 = AnonymousClass001.A0w();
        n03.A02 = AnonymousClass001.A0w();
        n03.A01 = AnonymousClass001.A0S();
        n03.A00 = interfaceC163427kR;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c48920NdM.A08 = n03;
        C102684qn c102684qn = c101914pPA00.A03;
        c48920NdM.A02 = c102684qn;
        InterfaceC161337gx interfaceC161337gx = c101914pPA00.A06;
        c48920NdM.A09 = interfaceC161337gx;
        c48920NdM.A04 = new C102754qv(c102684qn, interfaceC161337gx);
        c102684qn.A01(c48920NdM);
        c48920NdM.A0A = AnonymousClass001.A0t();
        c48920NdM.A01 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = c48920NdM;
        if (c48920NdM.A07 == null) {
            c48920NdM.A07 = this;
        } else {
            C101804pE.A01();
            Log.e(C48920NdM.A0B, "A completion listener for SystemAlarmDispatcher already exists.");
        }
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public void onCreate() {
        int iA00 = AbstractC07770Ce.A00(this, -488916408);
        int iA04 = C0DX.A04(-28763192);
        super.onCreate();
        A00();
        this.A00 = false;
        C0DX.A0A(-207292783, iA04);
        AbstractC07770Ce.A02(-530772595, iA00);
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public void onDestroy() {
        int iA04 = C0DX.A04(-253960804);
        super.onDestroy();
        this.A00 = true;
        C48920NdM c48920NdM = this.A01;
        C101804pE.A01();
        c48920NdM.A02.A02(c48920NdM);
        c48920NdM.A07 = null;
        C0DX.A0A(563478687, iA04);
        AbstractC058102y.A00(this);
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        int iA01 = AbstractC07770Ce.A01(this, 1318340339);
        int iA04 = C0DX.A04(239442611);
        super.onStartCommand(intent, flags, startId);
        if (this.A00) {
            C101804pE.A01();
            C48920NdM c48920NdM = this.A01;
            C101804pE.A01();
            c48920NdM.A02.A02(c48920NdM);
            c48920NdM.A07 = null;
            A00();
            this.A00 = false;
        }
        if (intent != null) {
            this.A01.A02(intent, startId);
        }
        C0DX.A0A(-125523449, iA04);
        AbstractC07770Ce.A03(-2059691444, iA01);
        return 3;
    }
}
