package p000X;

import com.facebook.messaging.montage.forked.model.viewer.PollVoteResults;
import com.facebook.messaging.montage.forked.model.viewer.StoryFeedbackDiskCacheModel;
import com.facebook.messaging.montage.forked.model.viewer.ViewerPollVoteInfo;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.io.IOException;
import java.util.HashMap;

/* loaded from: classes11.dex */
public final class TtK implements Runnable {
    public static final String __redex_internal_original_name = "StoryFeedbackStore$1";
    public final /* synthetic */ C58540TMl A00;

    public TtK(C58540TMl c58540TMl) {
        this.A00 = c58540TMl;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C58540TMl c58540TMl = this.A00;
        C0M4 c0m4 = c58540TMl.A04.A00;
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c0m4.get();
        C0M4 c0m42 = c58540TMl.A06.A00;
        String strBGH = fbSharedPreferences.BGH(((GI1) c0m42.get()).A00);
        if (strBGH != null) {
            try {
                StoryFeedbackDiskCacheModel storyFeedbackDiskCacheModel = (StoryFeedbackDiskCacheModel) ((C47P) C273418w.A0D(c58540TMl.A05)).A0R(StoryFeedbackDiskCacheModel.class, AbstractC44812L6r.A1Z(strBGH));
                if (storyFeedbackDiskCacheModel != null) {
                    HashMap mapA0w = AnonymousClass001.A0w();
                    HashMap mapA0w2 = AnonymousClass001.A0w();
                    HashMap mapA0w3 = AnonymousClass001.A0w();
                    HashMap mapA0w4 = AnonymousClass001.A0w();
                    C4GG c4ggA0e = C18N.A0e(storyFeedbackDiskCacheModel.A03);
                    if (c4ggA0e.hasNext()) {
                        c4ggA0e.next();
                        throw AnonymousClass001.A0R("getQuizId");
                    }
                    C4GG c4ggA0e2 = C18N.A0e(storyFeedbackDiskCacheModel.A02);
                    while (c4ggA0e2.hasNext()) {
                        ViewerPollVoteInfo viewerPollVoteInfo = (ViewerPollVoteInfo) c4ggA0e2.next();
                        InterfaceC17960lN interfaceC17960lN = (InterfaceC17960lN) C273418w.A0D(c58540TMl.A02);
                        long j = viewerPollVoteInfo.A02;
                        C24750yX.A0G(interfaceC17960lN, 0);
                        if (interfaceC17960lN.now() <= j * 1000) {
                            mapA0w2.put(viewerPollVoteInfo.A03, viewerPollVoteInfo);
                        }
                    }
                    C4GG c4ggA0e3 = C18N.A0e(storyFeedbackDiskCacheModel.A01);
                    while (c4ggA0e3.hasNext()) {
                        PollVoteResults pollVoteResults = (PollVoteResults) c4ggA0e3.next();
                        InterfaceC17960lN interfaceC17960lN2 = (InterfaceC17960lN) C273418w.A0D(c58540TMl.A02);
                        long j2 = pollVoteResults.A00;
                        C24750yX.A0G(interfaceC17960lN2, 0);
                        if (interfaceC17960lN2.now() <= j2 * 1000) {
                            mapA0w3.put(pollVoteResults.A02, pollVoteResults);
                        }
                    }
                    C4GG c4ggA0e4 = C18N.A0e(storyFeedbackDiskCacheModel.A00);
                    if (c4ggA0e4.hasNext()) {
                        c4ggA0e4.next();
                        C273418w.A0G(c58540TMl.A02);
                        throw AnonymousClass001.A0R("getExpirationTime");
                    }
                    c58540TMl.A0A.putAll(mapA0w);
                    c58540TMl.A09.putAll(mapA0w2);
                    c58540TMl.A08.putAll(mapA0w3);
                    c58540TMl.A07.putAll(mapA0w4);
                }
            } catch (IOException e) {
                C48c c48cEdit = ((FbSharedPreferences) c0m4.get()).edit();
                c48cEdit.CkF(((GI1) c0m42.get()).A00, null);
                c48cEdit.commit();
                C273418w.A06(c58540TMl.A03).DBT("StoryFeedbackStore", e);
            }
        }
    }
}
