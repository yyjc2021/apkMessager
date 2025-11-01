package p000X;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import com.google.firebase.iid.FirebaseInstanceIdReceiver;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.L8s, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractServiceC44856L8s extends Service {
    public int A00;
    public int A01;
    public Binder A02;
    public final ExecutorService A03;
    public final Object A04;

    public AbstractServiceC44856L8s() {
        String strValueOf = String.valueOf(AnonymousClass001.A0X(this));
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new AnonymousClass410(AbstractC44812L6r.A10(strValueOf.length(), "Firebase-", strValueOf)));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.A03 = Executors.unconfigurableExecutorService(threadPoolExecutor);
        this.A04 = AnonymousClass001.A0S();
        this.A01 = 0;
    }

    public static final void A02(Intent intent, AbstractServiceC44856L8s abstractServiceC44856L8s) {
        if (intent != null) {
            FirebaseInstanceIdReceiver.A02(intent);
        }
        synchronized (abstractServiceC44856L8s.A04) {
            int i = abstractServiceC44856L8s.A01 - 1;
            abstractServiceC44856L8s.A01 = i;
            if (i == 0) {
                abstractServiceC44856L8s.stopSelfResult(abstractServiceC44856L8s.A00);
            }
        }
    }

    public abstract void A03(Intent intent);

    public abstract boolean A04(Intent intent);

    @Override // android.app.Service
    public final synchronized IBinder onBind(Intent intent) {
        Binder binder;
        Binder binder2 = this.A02;
        binder = binder2;
        if (binder2 == null) {
            LHa lHa = new LHa();
            lHa.A00 = this;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A02 = lHa;
            binder = lHa;
        }
        return binder;
    }

    @Override // android.app.Service
    public final int onStartCommand(final Intent intent, int i, int i2) {
        int i3;
        int iA01 = AbstractC07770Ce.A01(this, 1517681828);
        int iA04 = C0DX.A04(738615142);
        synchronized (this.A04) {
            try {
                this.A00 = i2;
                this.A01++;
            } catch (Throwable th) {
                C0DX.A0A(1602681485, iA04);
                AbstractC07770Ce.A03(1320837126, iA01);
                throw th;
            }
        }
        final Intent intent2 = (Intent) C865140y.A00().A03.poll();
        if (intent2 == null) {
            A02(intent, this);
            C0DX.A0A(-2060694170, iA04);
            i3 = 91601060;
        } else {
            if (!A04(intent2)) {
                this.A03.execute(new Runnable() { // from class: X.5Hx
                    public static final String __redex_internal_original_name = "zzb";

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractServiceC44856L8s abstractServiceC44856L8s = this;
                        abstractServiceC44856L8s.A03(intent2);
                        AbstractServiceC44856L8s.A02(intent, abstractServiceC44856L8s);
                    }
                });
                C0DX.A0A(-327106842, iA04);
                AbstractC07770Ce.A03(-368383253, iA01);
                return 3;
            }
            A02(intent, this);
            C0DX.A0A(787172333, iA04);
            i3 = -1187603945;
        }
        AbstractC07770Ce.A03(i3, iA01);
        return 2;
    }
}
