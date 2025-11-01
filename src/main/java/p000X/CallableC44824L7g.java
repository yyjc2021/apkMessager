package p000X;

import androidx.room.util.DBUtil__DBUtil_androidKt;
import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import androidx.work.impl.WorkerWrapper;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Callable;

/* renamed from: X.L7g, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class CallableC44824L7g implements Callable {

    /* renamed from: $t */
    public final int f2643$t;
    public final Object A00;

    public CallableC44824L7g(Object obj, int i) {
        this.f2643$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.facebook.common.util.TriState] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        int i;
        ?? arrayList;
        OWP owp;
        TriState triState;
        boolean z;
        switch (this.f2643$t) {
            case 0:
                arrayList = new ArrayList();
                Iterator it = ((ShortcutInfoCompatSaverImpl) this.A00).A04.values().iterator();
                while (it.hasNext()) {
                    arrayList.add(new C122095oz(((C122105p0) it.next()).A00).A00());
                }
                return arrayList;
            case 1:
                C101824pG c101824pG = ((WorkerWrapper) this.A00).A04;
                if (c101824pG.A0E == EnumC101844pI.ENQUEUED) {
                    if ((!(c101824pG.A06 != 0) && c101824pG.A02 <= 0) || System.currentTimeMillis() >= c101824pG.A00()) {
                        return false;
                    }
                }
                C101804pE.A01();
                return true;
            case 2:
                WorkerWrapper workerWrapper = (WorkerWrapper) this.A00;
                InterfaceC102504qV interfaceC102504qV = workerWrapper.A05;
                String str = workerWrapper.A07;
                if (interfaceC102504qV.BFL(str) == EnumC101844pI.ENQUEUED) {
                    interfaceC102504qV.D4t(EnumC101844pI.RUNNING, str);
                    DBUtil__DBUtil_androidKt.A02(((C102894rF) interfaceC102504qV).A02, new C44820L7b(str, 8), false, true);
                    interfaceC102504qV.D4v(str, -256);
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 3:
                C117785gJ c117785gJ = (C117785gJ) this.A00;
                synchronized (c117785gJ) {
                    i = c117785gJ.A00;
                }
                arrayList = TriState.NO;
                Iterator it2 = c117785gJ.A08.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        owp = (OWP) it2.next();
                        if (Thread.interrupted()) {
                            break;
                        } else {
                            FbUserSession fbUserSession = C19p.A07;
                            TriState triStateCwd = owp.Cwd(C1BN.A06((InterfaceC90234Iy) c117785gJ.A06.A00.get()), i);
                            TriState triState2 = TriState.YES;
                            if (triStateCwd == triState2) {
                                triState = triState2;
                                C48c c48cEdit = ((FbSharedPreferences) C272118f.A01(65663)).edit();
                                c48cEdit.CkF(AbstractC83223tV.A02, owp.AYw());
                                c48cEdit.commit();
                            } else if (triStateCwd == TriState.UNSET && arrayList == TriState.NO) {
                                arrayList = triStateCwd;
                            }
                        }
                    } else {
                        owp = null;
                        triState = arrayList;
                    }
                }
                c117785gJ.A0B = triState;
                C117795gK c117795gK = c117785gJ.A07;
                C117805gL c117805gL = c117795gK.A00;
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
                FbUserSession fbUserSession2 = C19p.A07;
                C1BN.A06(interfaceC90234Iy);
                InterfaceC50444OSx interfaceC50444OSx = c117805gL.A01;
                if (!interfaceC50444OSx.BXG()) {
                    interfaceC50444OSx = c117805gL.A00;
                }
                if (interfaceC50444OSx.BXG()) {
                    c117795gK.A01.A00.get();
                }
                C127475zV c127475zV = (C127475zV) c117785gJ.A05.A00.get();
                c127475zV.A01 = ((InterfaceC17960lN) c117785gJ.A04.A00.get()).now();
                c127475zV.A00 = i;
                c127475zV.A02 = triState;
                c127475zV.A03 = owp;
                synchronized (c117785gJ) {
                }
                return triState;
            case 4:
                try {
                    return AdvertisingIdClient.A00(((C136166Zx) this.A00).A00);
                } catch (C46470M7i | MMB | IOException unused) {
                    return null;
                }
            default:
                C20050pB.loadLibrary("dynamic_pytorch_impl", 16);
                C20050pB.loadLibrary("torch-code-gen", 16);
                C20050pB.loadLibrary("pytorch_jni_lite", 16);
                C20050pB.loadLibrary("sparsenn-m-ops-xplat", 16);
                C20050pB.loadLibrary("sparsenn-unsqueeze_n_times-xplat", 16);
                return null;
        }
    }
}
