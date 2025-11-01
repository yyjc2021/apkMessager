package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.rtc.links.api.VideoChatLink;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.FgL */
/* loaded from: classes7.dex */
public final class C32969FgL {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;

    public final void A00(Context context, FbUserSession fbUserSession, HRJ hrj, MigColorScheme migColorScheme) {
        C18Q.A0W(fbUserSession, migColorScheme, hrj);
        C40611px c40611px = (C40611px) AbstractC93754aD.A0m(this.A00, fbUserSession, 66479);
        GK2 gk2 = (GK2) C273418w.A0D(this.A02);
        VideoChatLink videoChatLink = c40611px.A01;
        gk2.A02(context, fbUserSession, hrj, migColorScheme, c40611px.A08(), EnumC113315Th.A0A, videoChatLink != null ? videoChatLink.A0F : null);
    }

    public final void A01(Context context, FbUserSession fbUserSession, HRJ hrj, MigColorScheme migColorScheme) {
        C18Q.A0W(fbUserSession, migColorScheme, hrj);
        C40611px c40611px = (C40611px) AbstractC93754aD.A0m(this.A00, fbUserSession, 66479);
        GK2 gk2 = (GK2) C273418w.A0D(this.A02);
        VideoChatLink videoChatLink = c40611px.A01;
        gk2.A02(context, fbUserSession, hrj, migColorScheme, c40611px.A08(), EnumC113315Th.A0M, videoChatLink != null ? videoChatLink.A0H : null);
    }
}
