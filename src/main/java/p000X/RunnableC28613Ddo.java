package p000X;

import com.facebook.messaging.mentions.xma.MentionXMACTAFragment;

/* renamed from: X.Ddo, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28613Ddo implements Runnable {
    public static final String __redex_internal_original_name = "MentionXMACTAFragment$dismissWithDelay$1";
    public final /* synthetic */ MentionXMACTAFragment A00;

    public RunnableC28613Ddo(MentionXMACTAFragment mentionXMACTAFragment) {
        this.A00 = mentionXMACTAFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MentionXMACTAFragment mentionXMACTAFragment = this.A00;
        AbstractC22354AkF.A14(AbstractC071909t.A00(AbstractC93754aD.A1b("dismiss_reason", "story_load_failed")), mentionXMACTAFragment, AbstractC165597oP.A00(607));
        mentionXMACTAFragment.A0z();
    }
}
