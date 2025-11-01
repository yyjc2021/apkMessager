package p000X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import androidx.work.impl.WorkerWrapper;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;

/* renamed from: X.OHv, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C50235OHv implements C0RO, Function0 {

    /* renamed from: $t */
    public final int f3030$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public C50235OHv(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f3030$t = i;
        this.A00 = obj3;
        this.A01 = obj4;
        this.A02 = obj2;
        this.A03 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke() {
        boolean z;
        if (this.f3030$t != 0) {
            C6TE c6te = (C6TE) this.A00;
            C113205Sr c113205Sr = (C113205Sr) this.A01;
            FbUserSession fbUserSession = (FbUserSession) this.A02;
            Capabilities capabilities = (Capabilities) this.A03;
            if (c113205Sr.A01()) {
                z = ((C6CC) c6te.A05.get()).A03(fbUserSession, capabilities);
            }
            return Boolean.valueOf(z);
        }
        C5KY c5ky = (C5KY) this.A00;
        Object obj = this.A01;
        C48402N2u c48402N2u = (C48402N2u) this.A02;
        Context context = (Context) this.A03;
        String string = obj.toString();
        C101824pG c101824pGBP0 = c5ky.A01.BP0(string);
        if (c101824pGBP0 == null || c101824pGBP0.A0E.A00()) {
            throw AnonymousClass001.A0P("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
        }
        C102684qn c102684qn = (C102684qn) c5ky.A00;
        synchronized (c102684qn.A09) {
            C101804pE.A01();
            WorkerWrapper workerWrapper = (WorkerWrapper) c102684qn.A04.remove(string);
            if (workerWrapper != null) {
                if (c102684qn.A01 == null) {
                    PowerManager.WakeLock wakeLockA00 = AbstractC48474N6r.A00(c102684qn.A00, "ProcessorForegroundLck");
                    c102684qn.A01 = wakeLockA00;
                    C0HT.A00(wakeLockA00);
                }
                c102684qn.A05.put(string, workerWrapper);
                Context context2 = c102684qn.A00;
                C103674t1 c103674t1A00 = AbstractC103664t0.A00(workerWrapper.A04);
                Intent intentA0E = C18N.A0E(context2, ServiceC45032LLa.class);
                intentA0E.setAction("ACTION_START_FOREGROUND");
                intentA0E.putExtra("KEY_WORKSPEC_ID", c103674t1A00.A01);
                intentA0E.putExtra("KEY_GENERATION", c103674t1A00.A00);
                intentA0E.putExtra("KEY_NOTIFICATION_ID", c48402N2u.A01);
                intentA0E.putExtra("KEY_FOREGROUND_SERVICE_TYPE", c48402N2u.A00);
                intentA0E.putExtra("KEY_NOTIFICATION", c48402N2u.A02);
                C24750yX.A0G(context2, 0);
                ComponentName componentNameStartForegroundService = context2.startForegroundService(intentA0E);
                Iterator it = AbstractC058102y.A00.iterator();
                while (it.hasNext()) {
                    ((InterfaceC09750Ml) it.next()).DCD(componentNameStartForegroundService, intentA0E);
                }
            }
        }
        C103674t1 c103674t1A002 = AbstractC103664t0.A00(c101824pGBP0);
        Intent intentA0E2 = C18N.A0E(context, ServiceC45032LLa.class);
        intentA0E2.setAction("ACTION_NOTIFY");
        intentA0E2.putExtra("KEY_NOTIFICATION_ID", c48402N2u.A01);
        intentA0E2.putExtra("KEY_FOREGROUND_SERVICE_TYPE", c48402N2u.A00);
        intentA0E2.putExtra("KEY_NOTIFICATION", c48402N2u.A02);
        intentA0E2.putExtra("KEY_WORKSPEC_ID", c103674t1A002.A01);
        intentA0E2.putExtra("KEY_GENERATION", c103674t1A002.A00);
        context.startService(intentA0E2);
        return null;
    }
}
