package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.attachments.VideoAttachmentData;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.9Ul */
/* loaded from: classes5.dex */
public final class C197739Ul extends C9Ue {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ CallerContext A02;
    public final /* synthetic */ VideoAttachmentData A03;
    public final /* synthetic */ C137366cA A04;
    public final /* synthetic */ SettableFuture A05;
    public final /* synthetic */ boolean A06;

    public C197739Ul(Context context, FbUserSession fbUserSession, CallerContext callerContext, VideoAttachmentData videoAttachmentData, C137366cA c137366cA, SettableFuture settableFuture, boolean z) {
        this.A05 = settableFuture;
        this.A04 = c137366cA;
        this.A01 = fbUserSession;
        this.A03 = videoAttachmentData;
        this.A02 = callerContext;
        this.A06 = z;
        this.A00 = context;
    }
}
