package p000X;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import androidx.work.multiprocess.ListenableWorkerImpl;
import redex.C$StoreFenceHelper;

/* renamed from: X.LGt, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractServiceC44988LGt extends Service {
    public IBinder A00;

    static {
        C101804pE.A00("RemoteWorkerService");
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        C101804pE.A01();
        return this.A00;
    }

    @Override // android.app.Service
    public void onCreate() {
        C101914pP c101914pP;
        C101944pS c101944pS;
        InterfaceC161337gx c102044pc;
        int iA00 = AbstractC07770Ce.A00(this, -1919617175);
        int iA04 = C0DX.A04(-144078479);
        super.onCreate();
        ListenableWorkerImpl listenableWorkerImpl = new ListenableWorkerImpl();
        int iA03 = C0DX.A03(982258764);
        listenableWorkerImpl.A00 = getApplicationContext();
        if (C48124MuC.A05 == null) {
            synchronized (C48124MuC.A04) {
                if (C48124MuC.A05 == null) {
                    C48124MuC c48124MuC = new C48124MuC();
                    synchronized (C101914pP.A0E) {
                        c101914pP = C101914pP.A0D;
                        if (c101914pP == null) {
                            c101914pP = C101914pP.A0C;
                        }
                    }
                    if (c101914pP != null) {
                        c48124MuC.A00 = c101914pP.A02;
                        c102044pc = c101914pP.A06;
                    } else {
                        Context applicationContext = getApplicationContext();
                        if (applicationContext instanceof C0Z1) {
                            c101944pS = AbstractC101924pQ.A00();
                        } else {
                            C101934pR c101934pR = new C101934pR();
                            String packageName = applicationContext.getPackageName();
                            C24750yX.A0G(packageName, 0);
                            c101934pR.A05 = packageName;
                            c101944pS = new C101944pS(c101934pR);
                        }
                        c48124MuC.A00 = c101944pS;
                        c102044pc = new C102044pc(c101944pS.A08);
                    }
                    c48124MuC.A03 = c102044pc;
                    c48124MuC.A02 = new C48919NdL();
                    c48124MuC.A01 = new C48918NdK();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C48124MuC.A05 = c48124MuC;
                }
            }
        }
        C48124MuC c48124MuC2 = C48124MuC.A05;
        listenableWorkerImpl.A01 = c48124MuC2.A00;
        listenableWorkerImpl.A04 = c48124MuC2.A03;
        listenableWorkerImpl.A03 = c48124MuC2.A02;
        listenableWorkerImpl.A02 = c48124MuC2.A01;
        listenableWorkerImpl.A05 = AnonymousClass001.A0w();
        C0DX.A09(-2121848464, iA03);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = listenableWorkerImpl;
        C0DX.A0A(2141221615, iA04);
        AbstractC07770Ce.A02(1122902696, iA00);
    }
}
