package com.facebook.downloadservice;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.jniexecutors.AndroidAsyncExecutorFactory;
import com.facebook.jni.HybridData;
import com.facebook.storage.cask.fbapps.FBCask;
import com.facebook.tigon.iface.TigonServiceHolder;
import p000X.C09D;
import p000X.C09E;
import p000X.C0M4;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C20050pB;

/* loaded from: classes9.dex */
public class DownloadServiceFactory {
    public static final String CASK_FEATURE_NAME = "downloadservice_cache";
    public DownloadService lastDownloadService;
    public String lastPath;
    public final FBCask mCask;
    public final AndroidAsyncExecutorFactory mDefaultExecutorFactory;
    public final C0M4 mFbErrorReporter;
    public final HybridData mHybridData = initHybrid();
    public boolean mRetryOnTimeout;
    public final TigonServiceHolder mTigonServiceHolder;
    public long mTransientErrorRetryLimit;

    static {
        C20050pB.loadLibrary("downloadservice-jni");
    }

    public DownloadServiceFactory(TigonServiceHolder tigonServiceHolder, FBCask fBCask, AndroidAsyncExecutorFactory androidAsyncExecutorFactory, C0M4 c0m4, long j, boolean z) {
        this.mTigonServiceHolder = tigonServiceHolder;
        this.mCask = fBCask;
        this.mFbErrorReporter = c0m4;
        this.mTransientErrorRetryLimit = j;
        this.mRetryOnTimeout = z;
        this.mDefaultExecutorFactory = androidAsyncExecutorFactory;
    }

    private native HybridData initHybrid();

    private native DownloadService newDownloadService(TigonServiceHolder tigonServiceHolder, String str, int i, boolean z, AndroidAsyncExecutorFactory androidAsyncExecutorFactory);

    public void initDownloadService(FbUserSession fbUserSession) throws Exception {
        try {
            provideDownloadService(fbUserSession);
        } catch (RuntimeException e) {
            C18960nH.A0J("download_service", "failed to init download service", e);
        }
    }

    public DownloadService provideDownloadService(FbUserSession fbUserSession) throws Exception {
        String absolutePath = this.mCask.A01(fbUserSession, 260613155).getAbsolutePath();
        DownloadService downloadServiceNewDownloadService = this.lastDownloadService;
        if (downloadServiceNewDownloadService == null || !absolutePath.equals(this.lastPath)) {
            try {
                downloadServiceNewDownloadService = newDownloadService(this.mTigonServiceHolder, absolutePath, (int) this.mTransientErrorRetryLimit, this.mRetryOnTimeout, this.mDefaultExecutorFactory);
                this.lastDownloadService = downloadServiceNewDownloadService;
                this.lastPath = absolutePath;
            } catch (Exception e) {
                C09E c09eA01 = C09D.A01("download_service", e.getLocalizedMessage());
                c09eA01.A04 = e;
                c09eA01.A05 = false;
                c09eA01.A00 = 1;
                C18N.A0I(this.mFbErrorReporter).DBH(new C09D(c09eA01));
                throw e;
            }
        }
        return downloadServiceNewDownloadService;
    }

    public void setTransientErrorRetryLimit(long j) {
        this.mTransientErrorRetryLimit = j;
    }
}
