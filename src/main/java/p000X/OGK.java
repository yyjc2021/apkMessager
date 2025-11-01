package p000X;

import android.os.RemoteException;
import android.util.Log;
import androidx.work.multiprocess.IWorkManagerImplCallback;
import androidx.work.multiprocess.RemoteWorkManagerImpl;
import androidx.work.multiprocess.parcelable.ParcelableWorkInfos;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class OGK implements Runnable {
    public static final String A01 = C101804pE.A00("ListenableCallbackRbl");
    public static final String __redex_internal_original_name = "ListenableCallback$ListenableCallbackRunnable";
    public MX6 A00;

    public static void A00(IWorkManagerImplCallback iWorkManagerImplCallback, Throwable th) {
        try {
            iWorkManagerImplCallback.C4b(th.getMessage());
        } catch (RemoteException e) {
            C101804pE.A01();
            Log.e(A01, "Unable to notify failures in operation", e);
        }
    }

    public static void A01(IWorkManagerImplCallback iWorkManagerImplCallback, byte[] bArr) {
        try {
            iWorkManagerImplCallback.CYF(bArr);
        } catch (RemoteException e) {
            C101804pE.A01();
            Log.e(A01, "Unable to notify successful operation", e);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        byte[] bArrA01;
        try {
            MX6 mx6 = this.A00;
            Object obj = mx6.A01.get();
            IWorkManagerImplCallback iWorkManagerImplCallback = mx6.A00;
            if (7 - ((C45056LMx) mx6).f2719$t != 0) {
                bArrA01 = RemoteWorkManagerImpl.A01;
            } else {
                ParcelableWorkInfos parcelableWorkInfos = new ParcelableWorkInfos();
                parcelableWorkInfos.A00 = (List) obj;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                bArrA01 = N4E.A01(parcelableWorkInfos);
            }
            A01(iWorkManagerImplCallback, bArrA01);
        } catch (Throwable th) {
            A00(this.A00.A00, th);
        }
    }
}
