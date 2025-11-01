package p000X;

import android.content.Context;
import java.util.Set;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.1b2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final /* synthetic */ class C32951b2 implements InterfaceC89484Fk {
    public static final C32951b2 A00 = new C32951b2();

    @Override // p000X.InterfaceC89484Fk
    public Object AJE(C49Z c49z) {
        final Context context = (Context) c49z.A02(Context.class);
        Set setA03 = c49z.A03(InterfaceC32941b1.class);
        C33041bD c33041bD = new C33041bD(new C4LU(context) { // from class: X.REp
            public final Context A00;

            {
                this.A00 = context;
            }

            @Override // p000X.C4LU
            public Object get() {
                QIT qit;
                Context context2 = this.A00;
                synchronized (QIT.class) {
                    qit = QIT.A02;
                    if (qit == null) {
                        qit = new QIT();
                        qit.A01 = context2.getSharedPreferences("FirebaseAppHeartBeat", 0);
                        qit.A00 = context2.getSharedPreferences("FirebaseAppHeartBeatStorage", 0);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        QIT.A02 = qit;
                    }
                }
                return qit;
            }
        });
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), C32931b0.A03);
        C32931b0 c32931b0 = new C32931b0();
        c32931b0.A00 = c33041bD;
        c32931b0.A01 = setA03;
        c32931b0.A02 = threadPoolExecutor;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c32931b0;
    }
}
