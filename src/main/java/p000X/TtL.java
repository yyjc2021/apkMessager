package p000X;

import com.facebook.messaging.montage.forked.model.viewer.StoryFeedbackDiskCacheModel;
import com.google.common.collect.ImmutableList;

/* loaded from: classes11.dex */
public final class TtL implements Runnable {
    public static final String __redex_internal_original_name = "StoryFeedbackStore$serializeRunnable$1";
    public final /* synthetic */ C58540TMl A00;

    public TtL(C58540TMl c58540TMl) {
        this.A00 = c58540TMl;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C58540TMl c58540TMl = this.A00;
        synchronized (c58540TMl) {
            if (c58540TMl.A00) {
                c58540TMl.A00 = false;
                try {
                    ImmutableList.m410of();
                    ImmutableList.m410of();
                    ImmutableList.m410of();
                    ImmutableList immutableListM410of = ImmutableList.m410of();
                    ImmutableList immutableListCopyOf = ImmutableList.copyOf(c58540TMl.A09.values());
                    C2N6.A07(immutableListCopyOf, "viewerPollVoteInfoList");
                    ImmutableList immutableListCopyOf2 = ImmutableList.copyOf(c58540TMl.A08.values());
                    C2N6.A07(immutableListCopyOf2, "pollVoteResultsList");
                    ImmutableList immutableListCopyOf3 = ImmutableList.copyOf(c58540TMl.A07.values());
                    C2N6.A07(immutableListCopyOf3, "lightWeightReactionModels");
                    byte[] bArrA0Z = ((C47P) C273418w.A0D(c58540TMl.A05)).A0Z(new StoryFeedbackDiskCacheModel(immutableListCopyOf3, immutableListCopyOf2, immutableListCopyOf, immutableListM410of));
                    if (bArrA0Z.length != 0) {
                        C48c c48cA0A = C273418w.A0A(c58540TMl.A04);
                        c48cA0A.CkF(((GI1) C273418w.A0D(c58540TMl.A06)).A00, new String(bArrA0Z, AnonymousClass062.A05));
                        c48cA0A.commit();
                    }
                } catch (AbstractC79203mA e) {
                    C273418w.A06(c58540TMl.A03).DBT("StoryFeedbackStore", e);
                }
            }
        }
    }
}
