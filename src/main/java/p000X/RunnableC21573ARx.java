package p000X;

import com.facebook.messaging.presence.plugins.core.communitythreadsubtitledata.CommunityPresenceThreadSubtitleData;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.ARx, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21573ARx implements Runnable {
    public static final String __redex_internal_original_name = "CommunityPresenceThreadSubtitleData$getAggregatedActiveCountFromChannelTable$1$1";
    public final /* synthetic */ CommunityPresenceThreadSubtitleData A00;
    public final /* synthetic */ C9TD A01;

    @NeverInline
    public RunnableC21573ARx(CommunityPresenceThreadSubtitleData communityPresenceThreadSubtitleData, C9TD c9td) {
        this.A00 = communityPresenceThreadSubtitleData;
        this.A01 = c9td;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CommunityPresenceThreadSubtitleData communityPresenceThreadSubtitleData = this.A00;
        C9TD c9td = this.A01;
        synchronized (communityPresenceThreadSubtitleData) {
            if (communityPresenceThreadSubtitleData.A00) {
                if (C273418w.A00(communityPresenceThreadSubtitleData.A03) >= c9td.mResultSet.getLong(0, 1)) {
                    communityPresenceThreadSubtitleData.A08.A03(null, "communityPresence");
                } else {
                    communityPresenceThreadSubtitleData.A08.A03(Long.valueOf(c9td.mResultSet.getLong(0, 0)), "communityPresence");
                }
            }
        }
    }
}
