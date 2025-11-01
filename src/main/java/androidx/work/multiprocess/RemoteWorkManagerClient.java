package androidx.work.multiprocess;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import java.util.concurrent.Executor;
import p000X.AnonymousClass001;
import p000X.C0L8;
import p000X.C101804pE;
import p000X.C101914pP;
import p000X.C102044pc;
import p000X.C18N;
import p000X.C45055LMw;
import p000X.C48857NcE;
import p000X.InterfaceC163427kR;
import p000X.NR9;
import p000X.RunnableC49978O6y;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public class RemoteWorkManagerClient {
    public NR9 A00;
    public final long A01;
    public final Context A02;
    public final InterfaceC163427kR A03;
    public final C101914pP A04;
    public final RunnableC49978O6y A05;
    public final Object A06;
    public final Executor A07;
    public volatile long A08;
    public static final String A0A = C101804pE.A00("RemoteWorkManagerClient");
    public static final C0L8 A09 = new C48857NcE(0);

    public RemoteWorkManagerClient(Context context, C101914pP c101914pP) {
        this(context, c101914pP, 6000000L);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005b A[Catch: all -> 0x0068, TryCatch #0 {, blocks: (B:4:0x000b, B:6:0x0016, B:8:0x002a, B:13:0x004a, B:14:0x005b, B:15:0x0066, B:9:0x002c, B:11:0x0033), top: B:20:0x000b, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C45055LMw A00(RemoteWorkManagerClient remoteWorkManagerClient) {
        C45055LMw c45055LMw;
        Context context = remoteWorkManagerClient.A02;
        Intent intentA0E = C18N.A0E(context, RemoteWorkManagerService.class);
        synchronized (remoteWorkManagerClient.A06) {
            remoteWorkManagerClient.A08++;
            if (remoteWorkManagerClient.A00 == null) {
                C101804pE.A01();
                NR9 nr9 = new NR9();
                nr9.A01 = remoteWorkManagerClient;
                nr9.A00 = new C45055LMw();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                remoteWorkManagerClient.A00 = nr9;
                try {
                } catch (Throwable th) {
                    NR9 nr92 = remoteWorkManagerClient.A00;
                    C101804pE.A01();
                    Log.e(A0A, "Unable to bind to service", th);
                    nr92.A00.A04(th);
                }
                if (context.bindService(intentA0E, nr9, 1)) {
                    remoteWorkManagerClient.A03.ADt(remoteWorkManagerClient.A05);
                    c45055LMw = remoteWorkManagerClient.A00.A00;
                } else {
                    NR9 nr93 = remoteWorkManagerClient.A00;
                    RuntimeException runtimeExceptionA0T = AnonymousClass001.A0T("Unable to bind to service");
                    C101804pE.A01();
                    Log.e(A0A, "Unable to bind to service", runtimeExceptionA0T);
                    nr93.A00.A04(runtimeExceptionA0T);
                    remoteWorkManagerClient.A03.ADt(remoteWorkManagerClient.A05);
                    c45055LMw = remoteWorkManagerClient.A00.A00;
                }
            }
        }
        return c45055LMw;
    }

    public static RemoteWorkManagerClient A01(Context context) {
        C101914pP c101914pPA00 = C101914pP.A00(context);
        if (c101914pPA00.A0B == null) {
            synchronized (C101914pP.A0E) {
                if (c101914pPA00.A0B == null) {
                    try {
                        c101914pPA00.A0B = (RemoteWorkManagerClient) Class.forName("androidx.work.multiprocess.RemoteWorkManagerClient").getConstructor(Context.class, C101914pP.class).newInstance(c101914pPA00.A01, c101914pPA00);
                    } catch (Throwable unused) {
                        C101804pE.A01();
                    }
                    if (c101914pPA00.A0B == null && !TextUtils.isEmpty(c101914pPA00.A02.A06)) {
                        throw AnonymousClass001.A0P("Invalid multiprocess configuration. Define an `implementation` dependency on :work:work-multiprocess library");
                    }
                }
            }
        }
        RemoteWorkManagerClient remoteWorkManagerClient = c101914pPA00.A0B;
        if (remoteWorkManagerClient != null) {
            return remoteWorkManagerClient;
        }
        throw AnonymousClass001.A0P("Unable to initialize RemoteWorkManager");
    }

    public void A02() {
        synchronized (this.A06) {
            C101804pE.A01();
            this.A00 = null;
        }
    }

    public RemoteWorkManagerClient(Context context, C101914pP c101914pP, long j) {
        this.A02 = context.getApplicationContext();
        this.A04 = c101914pP;
        this.A07 = ((C102044pc) c101914pP.A06).A01;
        this.A06 = AnonymousClass001.A0S();
        this.A00 = null;
        RunnableC49978O6y runnableC49978O6y = new RunnableC49978O6y();
        runnableC49978O6y.A00 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A05 = runnableC49978O6y;
        this.A01 = j;
        this.A03 = c101914pP.A02.A03;
    }

    public RemoteWorkManagerClient() {
    }
}
