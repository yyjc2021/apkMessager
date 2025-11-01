package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.media.download.params.DownloadPhotosParams;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.9Uk */
/* loaded from: classes5.dex */
public final class C197729Uk extends C9Ue {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ ViewerContext A02;
    public final /* synthetic */ CallerContext A03;
    public final /* synthetic */ C137366cA A04;
    public final /* synthetic */ DownloadPhotosParams A05;
    public final /* synthetic */ SettableFuture A06;

    public C197729Uk(Context context, FbUserSession fbUserSession, ViewerContext viewerContext, CallerContext callerContext, C137366cA c137366cA, DownloadPhotosParams downloadPhotosParams, SettableFuture settableFuture) {
        this.A05 = downloadPhotosParams;
        this.A02 = viewerContext;
        this.A01 = fbUserSession;
        this.A06 = settableFuture;
        this.A04 = c137366cA;
        this.A03 = callerContext;
        this.A00 = context;
    }
}
