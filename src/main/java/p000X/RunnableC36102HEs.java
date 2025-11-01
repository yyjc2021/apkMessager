package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.onetrace.OneTraceInfo;
import com.facebook.push.constants.PushProperty;

/* renamed from: X.HEs, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36102HEs implements Runnable {
    public static final String __redex_internal_original_name = "CacheServiceHandler$1";
    public final /* synthetic */ C32167F3h A00;
    public final /* synthetic */ Message A01;
    public final /* synthetic */ ThreadSummary A02;
    public final /* synthetic */ OneTraceInfo A03;
    public final /* synthetic */ PushProperty A04;

    public RunnableC36102HEs(C32167F3h c32167F3h, Message message, ThreadSummary threadSummary, OneTraceInfo oneTraceInfo, PushProperty pushProperty) {
        this.A00 = c32167F3h;
        this.A02 = threadSummary;
        this.A01 = message;
        this.A04 = pushProperty;
        this.A03 = oneTraceInfo;
    }

    @Override // java.lang.Runnable
    public void run() {
        C32167F3h c32167F3h = this.A00;
        GSF gsf = (GSF) c32167F3h.A0A.get();
        FbUserSession fbUserSession = c32167F3h.A01;
        ThreadSummary threadSummary = this.A02;
        gsf.A04(fbUserSession, this.A01, threadSummary, this.A03, this.A04);
    }
}
