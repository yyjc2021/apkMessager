package p000X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import androidx.work.multiprocess.RemoteExecuteKt;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* loaded from: classes9.dex */
public final class N0P {
    public static final String A04 = C101804pE.A00("ListenableWorkerImplClient");
    public Context A00;
    public NRD A01;
    public Object A02;
    public Executor A03;

    /* JADX WARN: Removed duplicated region for block: B:35:0x0051 A[Catch: all -> 0x005d, TryCatch #0 {, blocks: (B:27:0x0003, B:29:0x0007, B:34:0x0040, B:35:0x0051, B:36:0x0055, B:30:0x0017, B:32:0x0029), top: B:42:0x0003, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ListenableFuture A00(ComponentName componentName, InterfaceC50430OSj interfaceC50430OSj) {
        C45055LMw c45055LMw;
        Intent intentA03;
        synchronized (this.A02) {
            if (this.A01 == null) {
                C101804pE.A01();
                componentName.getPackageName();
                componentName.getClassName();
                this.A01 = new NRD();
                try {
                    intentA03 = AbstractC76803hP.A03();
                    intentA03.setComponent(componentName);
                } catch (Throwable th) {
                    NRD nrd = this.A01;
                    C101804pE.A01();
                    Log.e(A04, "Unable to bind to service", th);
                    nrd.A00.A04(th);
                }
                if (this.A00.bindService(intentA03, this.A01, 1)) {
                    c45055LMw = this.A01.A00;
                } else {
                    NRD nrd2 = this.A01;
                    RuntimeException runtimeExceptionA0T = AnonymousClass001.A0T("Unable to bind to service");
                    C101804pE.A01();
                    Log.e(A04, "Unable to bind to service", runtimeExceptionA0T);
                    nrd2.A00.A04(runtimeExceptionA0T);
                    c45055LMw = this.A01.A00;
                }
            }
        }
        return RemoteExecuteKt.A00(interfaceC50430OSj, c45055LMw, this.A03);
    }
}
