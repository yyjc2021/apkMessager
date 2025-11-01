package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.publicchats.plugins.threadview.threadpreviewhintcard.PublicChannelsThreadPreviewHintCardImplementation;

/* renamed from: X.APi, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21506APi implements Runnable {
    public static final String __redex_internal_original_name = "PublicChannelsThreadPreviewHintCardImplementation$sendJoinRequest$1$1";
    public final /* synthetic */ PublicChannelsThreadPreviewHintCardImplementation A00;

    public RunnableC21506APi(PublicChannelsThreadPreviewHintCardImplementation publicChannelsThreadPreviewHintCardImplementation) {
        this.A00 = publicChannelsThreadPreviewHintCardImplementation;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C25U c25u;
        FbUserSession fbUserSession;
        ThreadKey threadKeyA07;
        PublicChannelsThreadPreviewHintCardImplementation publicChannelsThreadPreviewHintCardImplementation = this.A00;
        ThreadSummary threadSummary = publicChannelsThreadPreviewHintCardImplementation.A09;
        long j = threadSummary.A0i.A04;
        boolean zA08 = C2TH.A08(threadSummary);
        Boolean boolA0g = C18N.A0g();
        Boolean boolA0K = AnonymousClass001.A0K();
        if (zA08) {
            c25u = (C25U) C273418w.A0D(publicChannelsThreadPreviewHintCardImplementation.A05);
            fbUserSession = publicChannelsThreadPreviewHintCardImplementation.A01;
            threadKeyA07 = ThreadKey.A08(j);
        } else {
            if (!C2TH.A07(threadSummary)) {
                return;
            }
            c25u = (C25U) C273418w.A0D(publicChannelsThreadPreviewHintCardImplementation.A05);
            fbUserSession = publicChannelsThreadPreviewHintCardImplementation.A01;
            threadKeyA07 = ThreadKey.A07(j);
        }
        c25u.A00(fbUserSession, threadKeyA07, boolA0K, boolA0g);
    }
}
