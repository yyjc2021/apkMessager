package p000X;

import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import androidx.work.WorkerParameters;
import com.google.common.util.concurrent.ListenableFuture;
import java.lang.reflect.InvocationTargetException;
import p000X.C24750yX;
import p000X.OHV;
import p000X.RunnableC50169OFd;

/* loaded from: classes9.dex */
public abstract class L7v {
    public AbstractC44838L7w A00(final Context context, final WorkerParameters workerParameters, final String str) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        C45052LMp c45052LMp = (C45052LMp) this;
        workerParameters.hashCode();
        try {
            Object objNewInstance = Class.forName(str).getConstructor(Context.class, WorkerParameters.class).newInstance(context, workerParameters);
            C24750yX.A0K(objNewInstance, "null cannot be cast to non-null type androidx.work.ListenableWorker");
            final AbstractC44838L7w abstractC44838L7w = (AbstractC44838L7w) objNewInstance;
            final C273418w c273418w = c45052LMp.A00;
            return new AbstractC44838L7w(context, workerParameters) { // from class: com.facebook.workmanager.LoggingWorkManagerConfigurationUtil$configuration$4$createWorker$1
                @Override // p000X.AbstractC44838L7w
                public ListenableFuture startWork() {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    ListenableFuture listenableFutureStartWork = abstractC44838L7w.startWork();
                    C24750yX.A0C(listenableFutureStartWork);
                    listenableFutureStartWork.addListener(new RunnableC50169OFd(c273418w, this, listenableFutureStartWork, str, jElapsedRealtime), OHV.A00);
                    return listenableFutureStartWork;
                }
            };
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
            C18960nH.A0I("WM-", "creating worker failed: ", e);
            return null;
        }
    }

    public final AbstractC44838L7w A01(Context context, WorkerParameters workerParameters, String str) throws Throwable {
        String str2;
        StringBuilder sbA0k;
        String str3;
        Class<? extends U> clsAsSubclass;
        AbstractC93764aE.A13(context, str, workerParameters);
        AbstractC44838L7w abstractC44838L7wA00 = A00(context, workerParameters, str);
        if (abstractC44838L7wA00 == null) {
            try {
                clsAsSubclass = Class.forName(str).asSubclass(AbstractC44838L7w.class);
                C24750yX.A0C(clsAsSubclass);
            } catch (Throwable th) {
                th = th;
                C101804pE.A01();
                str2 = AbstractC47470Mif.A00;
                sbA0k = AnonymousClass001.A0k();
                str3 = "Invalid class: ";
            }
            try {
                Object objNewInstance = clsAsSubclass.getDeclaredConstructor(Context.class, WorkerParameters.class).newInstance(context, workerParameters);
                C24750yX.A0C(objNewInstance);
                abstractC44838L7wA00 = (AbstractC44838L7w) objNewInstance;
            } catch (Throwable th2) {
                th = th2;
                C101804pE.A01();
                str2 = AbstractC47470Mif.A00;
                sbA0k = AnonymousClass001.A0k();
                str3 = "Could not instantiate ";
                Log.e(str2, C18P.A0n(str3, str, sbA0k), th);
                throw th;
            }
        }
        if (abstractC44838L7wA00.mUsed) {
            throw AnonymousClass001.A0P(AbstractC10760Rg.A12("WorkerFactory (", AnonymousClass001.A0Y(this), ") returned an instance of a ListenableWorker (", str, ") which has already been invoked. createWorker() must always return a new instance of a ListenableWorker."));
        }
        return abstractC44838L7wA00;
    }
}
