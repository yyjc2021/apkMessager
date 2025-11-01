package p000X;

import androidx.lifecycle.LiveData;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.HBw */
/* loaded from: classes7.dex */
public final class RunnableC36028HBw implements Runnable {
    public static final String __redex_internal_original_name = "SuggestedCommunityChatClickActionHelper$logInboxTabDataAndViewChannel$1";
    public final /* synthetic */ C31737Erc A00;
    public final /* synthetic */ GKG A01;

    public RunnableC36028HBw(C31737Erc c31737Erc, GKG gkg) {
        this.A01 = gkg;
        this.A00 = c31737Erc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        GKG gkg = this.A01;
        C31737Erc c31737Erc = this.A00;
        LiveData liveDataAU7 = AbstractC22359AkK.A0Z().AU7(ThreadKey.A05(c31737Erc.A05));
        liveDataAU7.observeForever(new C34560GbX(0, liveDataAU7, c31737Erc, gkg));
    }
}
