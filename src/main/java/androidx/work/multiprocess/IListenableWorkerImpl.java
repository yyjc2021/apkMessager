package androidx.work.multiprocess;

import android.os.IInterface;

/* loaded from: classes9.dex */
public interface IListenableWorkerImpl extends IInterface {
    public static final String A00 = "androidx$work$multiprocess$IListenableWorkerImpl".replace('$', '.');

    void ApQ();

    void BUT(IWorkManagerImplCallback request, byte[] callback);

    void DD2(IWorkManagerImplCallback request, byte[] callback);
}
