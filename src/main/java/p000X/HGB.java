package p000X;

import android.os.RemoteException;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.dextricks.OdexSchemeArtXdex;
import com.facebook.messaging.accountswitch.SwitchAccountActivity;
import com.facebook.mqtt.service.ipc.IMqttXplatService;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.Callable;

/* loaded from: classes7.dex */
public final class HGB implements Callable {

    /* renamed from: $t */
    public final int f2059$t;
    public final Object A00;

    @NeverInline
    public HGB(Object obj, int i) {
        this.f2059$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00c0 A[SYNTHETIC] */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object call() {
        C0M4 c0m4;
        long jNow;
        boolean zIsConnected;
        C273418w c273418w;
        switch (this.f2059$t) {
            case 0:
                SwitchAccountActivity switchAccountActivity = (SwitchAccountActivity) this.A00;
                C28051Cd c28051Cd = SwitchAccountActivity.A0G;
                c273418w = switchAccountActivity.A03;
                break;
            case 1:
                C34681GdZ c34681GdZ = (C34681GdZ) this.A00;
                CallerContext callerContext = C34681GdZ.A0G;
                c273418w = c34681GdZ.A03;
                break;
            case 2:
                C475527g c475527g = (C475527g) AbstractC29061Hl.A06((AnonymousClass473) this.A00, 16751);
                return C475527g.A00(new C477928l(null, null, null, null, AbstractC22354AkF.A0r(), 0, null, Long.valueOf(OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED), "NAME", AnonymousClass001.A0x(), false, false, false, true, false, false, false), c475527g, (InterfaceC90764Lk) c475527g.A06.get(), null);
            case 3:
                C125165uq c125165uq = (C125165uq) this.A00;
                C81243pv c81243pvCfH = ((HOL) C273418w.A0D(c125165uq.A09)).CfH();
                boolean z = false;
                try {
                    c0m4 = c125165uq.A07.A00;
                    jNow = ((C0Js) c0m4.get()).now() + 10000;
                } catch (RemoteException e) {
                    C18960nH.A0H(AbstractC93724aA.A00(914), "Exception waiting for mqtt to connect", e);
                } finally {
                    c81243pvCfH.A07();
                }
                do {
                    IMqttXplatService iMqttXplatService = c81243pvCfH.A00;
                    if (iMqttXplatService != null) {
                        try {
                            zIsConnected = iMqttXplatService.isConnected();
                        } catch (RuntimeException e2) {
                            C81243pv.A02(e2);
                        }
                        if (zIsConnected) {
                            try {
                                Thread.sleep(50L);
                            } catch (InterruptedException unused) {
                            }
                        } else {
                            c81243pvCfH.A07();
                            z = true;
                        }
                    } else {
                        zIsConnected = false;
                        if (zIsConnected) {
                        }
                    }
                    return Boolean.valueOf(z);
                } while (((C0Js) c0m4.get()).now() <= jNow);
                return false;
            default:
                return this.A00;
        }
        N24 n24 = (N24) C273418w.A0D(c273418w);
        return ((C48311Mz4) C273418w.A0D(n24.A01)).A00(C56Y.A07);
    }
}
