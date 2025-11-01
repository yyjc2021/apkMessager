package p000X;

import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import com.facebook.fbservice.service.IBlueService;
import com.facebook.fbservice.service.OperationResult;
import com.google.common.base.Preconditions;
import java.util.concurrent.TimeUnit;

/* renamed from: X.1EZ */
/* loaded from: classes2.dex */
public final class C1EZ extends C47g {
    public final /* synthetic */ C1ER A00;

    public C1EZ(C1ER c1er) {
        this.A00 = c1er;
    }

    private void A00() {
        if (isDone()) {
            return;
        }
        boolean z = true;
        Preconditions.checkState(Looper.myLooper() != Looper.getMainLooper(), "Cannot call get on main thread for unfinished operation");
        Handler handler = this.A00.A00;
        if (handler != null && handler.getLooper() == Looper.myLooper()) {
            z = false;
        }
        Preconditions.checkState(z, "Cannot call get on the operation's handler thread for unfinished operation");
    }

    @Override // p000X.C47g
    public boolean A01() {
        boolean z = false;
        if (!isDone()) {
            try {
                C1ER c1er = this.A00;
                IBlueService iBlueService = c1er.A06;
                String str = c1er.A07;
                if (iBlueService != null && str != null && iBlueService.ADw(str)) {
                    super.cancel(false);
                    z = true;
                    return true;
                }
            } catch (RemoteException e) {
                C18960nH.A0I("DefaultBlueServiceOperation", "Could not cancel operation", e);
                return z;
            }
        }
        return false;
    }

    public void A02(OperationResult operationResult) {
        super.set(operationResult);
    }

    @Override // p000X.AbstractC62992t9, java.util.concurrent.Future
    public /* bridge */ /* synthetic */ Object get(long j, TimeUnit timeUnit) {
        A00();
        return super.get(j, timeUnit);
    }

    @Override // p000X.AbstractC62992t9
    public void interruptTask() {
        if (isDone()) {
            return;
        }
        try {
            C1ER c1er = this.A00;
            IBlueService iBlueService = c1er.A06;
            String str = c1er.A07;
            if (iBlueService == null || str == null) {
                return;
            }
            iBlueService.ADw(str);
        } catch (RemoteException e) {
            C18960nH.A0I("DefaultBlueServiceOperation", "Could not cancel operation", e);
        }
    }

    @Override // p000X.AbstractC62992t9
    public /* bridge */ /* synthetic */ boolean set(Object obj) {
        return super.set(obj);
    }

    @Override // p000X.AbstractC62992t9, java.util.concurrent.Future
    public /* bridge */ /* synthetic */ Object get() {
        A00();
        return super.get();
    }
}
