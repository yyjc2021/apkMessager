package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.xma.template.plugins.core.cta.rtc.endedvideo.EndedVideoRtcCtaHandler;
import com.facebook.messaging.xma.template.plugins.core.cta.rtc.missedaudio.MissedAudioRtcCtaHandler;
import com.facebook.messaging.xma.template.plugins.core.cta.rtc.missedvideo.MissedVideoRtcCtaHandler;
import com.facebook.messaging.xma.template.plugins.core.cta.rtc.rtccallhours.RtcCallHoursCtaHandler;
import com.facebook.user.model.UserKey;

/* renamed from: X.AVb */
/* loaded from: classes5.dex */
public final class RunnableC21655AVb implements Runnable {
    public static final String __redex_internal_original_name = "AbstractRtcCtaHandler$startCall$1$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ View A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ C125315v5 A03;
    public final /* synthetic */ Message A04;
    public final /* synthetic */ ThreadKey A05;
    public final /* synthetic */ AbstractC200849fx A06;
    public final /* synthetic */ AnonymousClass463 A07;

    public RunnableC21655AVb(View view, FbUserSession fbUserSession, C125315v5 c125315v5, Message message, ThreadKey threadKey, AbstractC200849fx abstractC200849fx, AnonymousClass463 anonymousClass463, long j) {
        this.A07 = anonymousClass463;
        this.A02 = fbUserSession;
        this.A01 = view;
        this.A06 = abstractC200849fx;
        this.A03 = c125315v5;
        this.A05 = threadKey;
        this.A00 = j;
        this.A04 = message;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x006f  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        String str;
        ParticipantInfo participantInfo;
        UserKey userKey;
        AnonymousClass463 anonymousClass463 = this.A07;
        FbUserSession fbUserSession = this.A02;
        Context contextA0B = AbstractC93734aB.A0B(this.A01);
        AbstractC200849fx abstractC200849fx = this.A06;
        boolean z2 = abstractC200849fx instanceof MissedVideoRtcCtaHandler;
        if (z2 || (!(abstractC200849fx instanceof RtcCallHoursCtaHandler) && !(abstractC200849fx instanceof MissedAudioRtcCtaHandler) && (abstractC200849fx instanceof EndedVideoRtcCtaHandler))) {
            z = this.A03.A01(fbUserSession, this.A05) ? false : true;
        }
        ThreadKey threadKey = this.A05;
        long j = this.A00;
        Message message = this.A04;
        boolean zAreEqual = C24750yX.areEqual((message == null || (participantInfo = message.A0L) == null || (userKey = participantInfo.A0G) == null) ? null : userKey.f3830id, String.valueOf(j));
        if (z2) {
            str = !zAreEqual ? "outgoing_missed_admin_message" : "incoming_missed_admin_message";
        } else if (!(abstractC200849fx instanceof RtcCallHoursCtaHandler)) {
            if (!(abstractC200849fx instanceof MissedAudioRtcCtaHandler)) {
                str = "admin_message";
            }
        }
        anonymousClass463.A0F(contextA0B, fbUserSession, new C9UY(threadKey, null, C18O.A0e(), str, null, "admin_message", null, j, z, true, false, false));
    }
}
