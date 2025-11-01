package p000X;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import com.facebook.account.login.helper.credentialmanager.SignInWithGoogleFetchHelper;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.413 */
/* loaded from: classes3.dex */
public final class AnonymousClass413 implements ServiceConnection {
    public C5II A01;
    public final /* synthetic */ AnonymousClass412 A05;
    public int A00 = 0;
    public final Messenger A02 = new Messenger(new HandlerC65892yd(Looper.getMainLooper(), new Handler.Callback(this) { // from class: X.414
        public final AnonymousClass413 A00;

        {
            this.A00 = this;
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            AnonymousClass413 anonymousClass413 = this.A00;
            int i = message.arg1;
            synchronized (anonymousClass413) {
                SparseArray sparseArray = anonymousClass413.A03;
                C4NE c4ne = (C4NE) sparseArray.get(i);
                if (c4ne == null) {
                    StringBuilder sbA0l = AnonymousClass001.A0l(50);
                    sbA0l.append("Received response for unknown request: ");
                    sbA0l.append(i);
                    Log.w("MessengerIpcClient", sbA0l.toString());
                    return true;
                }
                sparseArray.remove(i);
                anonymousClass413.A00();
                Bundle data = message.getData();
                if (data.getBoolean("unsupported", false)) {
                    c4ne.A01(new C4SS("Not supported by GmsCore"));
                    return true;
                }
                c4ne.A00(data);
                return true;
            }
        }
    }));
    public final Queue A04 = new ArrayDeque();
    public final SparseArray A03 = new SparseArray();

    public AnonymousClass413(AnonymousClass412 anonymousClass412) {
        this.A05 = anonymousClass412;
    }

    public final synchronized void A00() {
        if (this.A00 == 2 && this.A04.isEmpty() && this.A03.size() == 0) {
            this.A00 = 3;
            C35021fC.A00().A02(this.A05.A02, this);
        }
    }

    public final synchronized void A01(int i, String str) {
        SparseArray sparseArray;
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            String.valueOf(str);
        }
        int i2 = this.A00;
        if (i2 == 0) {
            throw new IllegalStateException();
        }
        if (i2 == 1 || i2 == 2) {
            this.A00 = 4;
            C35021fC.A00().A02(this.A05.A02, this);
            C4SS c4ss = new C4SS(str);
            c4ss.errorCode = i;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            Queue queue = this.A04;
            Iterator it = queue.iterator();
            while (it.hasNext()) {
                ((C4NE) it.next()).A01(c4ss);
            }
            queue.clear();
            int i3 = 0;
            while (true) {
                sparseArray = this.A03;
                if (i3 >= sparseArray.size()) {
                    break;
                }
                ((C4NE) sparseArray.valueAt(i3)).A01(c4ss);
                i3++;
            }
            sparseArray.clear();
        } else if (i2 == 3) {
            this.A00 = 4;
        }
    }

    public final synchronized boolean A02(C4NE c4ne) {
        int i = this.A00;
        if (i == 0) {
            this.A04.add(c4ne);
            if (this.A00 != 0) {
                throw new IllegalStateException();
            }
            this.A00 = 1;
            Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
            intent.setPackage(SignInWithGoogleFetchHelper.PROVIDER_PACKAGE);
            C35021fC c35021fCA00 = C35021fC.A00();
            AnonymousClass412 anonymousClass412 = this.A05;
            if (c35021fCA00.A03(anonymousClass412.A02, intent, this, 1)) {
                anonymousClass412.A03.schedule(new Runnable(this) { // from class: X.418
                    public static final String __redex_internal_original_name = "zzag";
                    public final AnonymousClass413 A00;

                    {
                        this.A00 = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AnonymousClass413 anonymousClass413 = this.A00;
                        synchronized (anonymousClass413) {
                            if (anonymousClass413.A00 == 1) {
                                anonymousClass413.A01(1, "Timed out while binding");
                            }
                        }
                    }
                }, 30L, TimeUnit.SECONDS);
            } else {
                A01(0, AbstractC44809L6o.A00(280));
            }
        } else if (i == 1) {
            this.A04.add(c4ne);
        } else {
            if (i != 2) {
                return false;
            }
            this.A04.add(c4ne);
            this.A05.A03.execute(new C5IS(this));
        }
        return true;
    }

    @Override // android.content.ServiceConnection
    public final synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        String message;
        if (iBinder == null) {
            message = "Null service connection";
        } else {
            try {
                this.A01 = new C5II(iBinder);
                this.A00 = 2;
                this.A05.A03.execute(new C5IS(this));
            } catch (RemoteException e) {
                message = e.getMessage();
            }
        }
        A01(0, message);
    }

    @Override // android.content.ServiceConnection
    public final synchronized void onServiceDisconnected(ComponentName componentName) {
        A01(2, AbstractC44809L6o.A00(36));
    }
}
