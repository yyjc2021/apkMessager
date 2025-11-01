package p000X;

import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.AccountAccessor;
import com.google.android.gms.common.internal.IAccountAccessor;
import com.google.android.gms.common.internal.zav;
import com.google.android.gms.signin.internal.zak;
import java.util.concurrent.locks.Lock;

/* loaded from: classes9.dex */
public final class MBY extends HandlerC33701cV {
    public final /* synthetic */ C49886O2n A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MBY(Looper looper, C49886O2n c49886O2n) {
        super(looper);
        this.A00 = c49886O2n;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) throws Throwable {
        C49882O2j c49882O2j;
        ConnectionResult connectionResult;
        int i = message.what;
        if (i != 1) {
            if (i == 2) {
                throw ((Throwable) message.obj);
            }
            Log.w("GACStateManager", AbstractC10760Rg.A0V("Unknown message id: ", i));
            return;
        }
        AbstractC46770MPc abstractC46770MPc = (AbstractC46770MPc) message.obj;
        C49886O2n c49886O2n = this.A00;
        Lock lock = c49886O2n.A0D;
        lock.lock();
        try {
            if (c49886O2n.A0E == abstractC46770MPc.A00) {
                if (abstractC46770MPc instanceof C46486M8a) {
                    C46486M8a c46486M8a = (C46486M8a) abstractC46770MPc;
                    c49882O2j = c46486M8a.A00;
                    zak zakVar = c46486M8a.A01;
                    if (C49882O2j.A07(c49882O2j, 0)) {
                        connectionResult = zakVar.A01;
                        if (connectionResult.A01 == 0) {
                            zav zavVar = zakVar.A02;
                            C1ZW.A02(zavVar);
                            connectionResult = zavVar.A02;
                            if (connectionResult.A01 == 0) {
                                c49882O2j.A0F = true;
                                IBinder iBinder = zavVar.A01;
                                IAccountAccessor iAccountAccessorA00 = iBinder == null ? null : AccountAccessor.A00(iBinder);
                                C1ZW.A02(iAccountAccessorA00);
                                c49882O2j.A07 = iAccountAccessorA00;
                                c49882O2j.A0G = zavVar.A03;
                                c49882O2j.A0H = zavVar.A04;
                                C49882O2j.A04(c49882O2j);
                            } else {
                                Log.wtf("GACConnecting", C18M.A00(846).concat(String.valueOf(String.valueOf(connectionResult))), new Exception());
                                C49882O2j.A02(connectionResult, c49882O2j);
                            }
                        } else {
                            if (c49882O2j.A0D && !connectionResult.A01()) {
                                C49882O2j.A03(c49882O2j);
                                C49882O2j.A04(c49882O2j);
                            }
                            C49882O2j.A02(connectionResult, c49882O2j);
                        }
                    }
                } else if (abstractC46770MPc instanceof M8Y) {
                    ((M8Y) abstractC46770MPc).A00.CPU(new ConnectionResult(16, null));
                } else if (abstractC46770MPc instanceof M8Z) {
                    M8Z m8z = (M8Z) abstractC46770MPc;
                    c49882O2j = m8z.A01.A01;
                    connectionResult = m8z.A00;
                    C49882O2j.A02(connectionResult, c49882O2j);
                } else {
                    ((M8X) abstractC46770MPc).A00.DN3(1);
                }
            }
        } finally {
            lock.unlock();
        }
    }
}
