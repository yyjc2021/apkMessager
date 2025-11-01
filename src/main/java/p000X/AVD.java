package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.xma.template.plugins.core.cta.rtc.groupaudio.GroupAudioRtcCtaHandler;

/* loaded from: classes5.dex */
public final class AVD implements Runnable {
    public static final String __redex_internal_original_name = "GroupAudioRtcCtaHandler$startMarketplaceCall$1$1";
    public final /* synthetic */ View A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ ThreadKey A02;
    public final /* synthetic */ GroupAudioRtcCtaHandler A03;
    public final /* synthetic */ String A04;

    public AVD(View view, FbUserSession fbUserSession, ThreadKey threadKey, GroupAudioRtcCtaHandler groupAudioRtcCtaHandler, String str) {
        this.A03 = groupAudioRtcCtaHandler;
        this.A00 = view;
        this.A01 = fbUserSession;
        this.A02 = threadKey;
        this.A04 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((C125125um) C273418w.A0D(this.A03.A01)).A04(this.A00.getContext(), this.A01, this.A02, AbstractC93734aB.A0y(this.A04), "marketplace_thread", false, false);
    }
}
