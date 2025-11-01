package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.media.download.params.SaveMediaParams;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.9Uj */
/* loaded from: classes5.dex */
public final class C197719Uj extends C9Ue {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ CallerContext A02;
    public final /* synthetic */ C137366cA A03;
    public final /* synthetic */ SaveMediaParams A04;
    public final /* synthetic */ SettableFuture A05;

    public C197719Uj(Context context, FbUserSession fbUserSession, CallerContext callerContext, C137366cA c137366cA, SaveMediaParams saveMediaParams, SettableFuture settableFuture) {
        this.A03 = c137366cA;
        this.A01 = fbUserSession;
        this.A05 = settableFuture;
        this.A02 = callerContext;
        this.A00 = context;
        this.A04 = saveMediaParams;
    }
}
