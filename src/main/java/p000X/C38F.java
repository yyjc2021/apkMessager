package p000X;

import android.os.FileObserver;
import android.os.SystemClock;
import java.io.File;
import java.util.concurrent.CountDownLatch;

/* renamed from: X.38F, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C38F extends File {
    public CountDownLatch mFileCreatedCondition;
    public volatile FileObserver mFileObserver;
    public volatile boolean mIsClosed;
    public volatile boolean mIsTailing;
    public volatile InterfaceC75603dK mListener;
    public volatile FileObserver mParentFolderObserver;

    public void A00() {
        this.mIsClosed = true;
        synchronized (this) {
            if (this.mFileObserver != null) {
                this.mFileObserver.stopWatching();
                this.mFileObserver = null;
            }
        }
        synchronized (this) {
            if (this.mParentFolderObserver != null) {
                this.mParentFolderObserver.stopWatching();
                this.mParentFolderObserver = null;
            }
        }
        if (this.mListener != null) {
            this.mListener.Bvl();
        }
    }

    public void A01() {
        if (this.mListener != null) {
            C70913Oa c70913Oa = (C70913Oa) this.mListener;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            c70913Oa.A00 = (int) (c70913Oa.A00 + (jElapsedRealtime - c70913Oa.A01));
            c70913Oa.A01 = jElapsedRealtime;
            c70913Oa.A03.flush();
        }
    }
}
