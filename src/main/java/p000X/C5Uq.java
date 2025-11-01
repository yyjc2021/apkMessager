package p000X;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.facebook.inject.FbInjector;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.5Uq */
/* loaded from: classes4.dex */
public final class C5Uq {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;

    public C5Uq() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A00 = C273318u.A01(contextA00, 98777);
        this.A01 = C273518x.A00(115532);
        this.A03 = C273518x.A00(3);
        this.A02 = C273518x.A00(65777);
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x006c, code lost:
    
        if (r2.importance == 125) goto L49;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00(Context context, Intent intent) {
        if (Build.VERSION.SDK_INT < 31 || ((L77) this.A02.A00.get()).A0B()) {
            if (context != null) {
                C113635Ur c113635Ur = (C113635Ur) this.A00.A00.get();
                if (context.getApplicationInfo().targetSdkVersion >= 26) {
                    String packageName = context.getPackageName();
                    List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) c113635Ur.A00.A00.get()).getRunningAppProcesses();
                    if (runningAppProcesses != null && !runningAppProcesses.isEmpty()) {
                        Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            ActivityManager.RunningAppProcessInfo next = it.next();
                            String[] strArr = next.pkgList;
                            if (AbstractC16250gj.A1H(Arrays.copyOf(strArr, strArr.length)).contains(packageName)) {
                            }
                        }
                    }
                    ((C78873lZ) this.A01.A00.get()).A00(intent, context);
                    return;
                }
            }
            AbstractC93754aD.A0c(this.A03).A0E(context, intent);
        }
    }
}
