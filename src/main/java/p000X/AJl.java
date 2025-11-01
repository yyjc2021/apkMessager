package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.datasource.event.DataSourceComposerEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.replacement.event.CtaClickEvent;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes5.dex */
public final class AJl implements InterfaceC164527mK {
    public FbUserSession A00;
    public ThreadKey A01;
    public C202669jO A02;
    public C146906tL A03;
    public HashSet A04;
    public boolean A05;

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A04;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSetA0y = AnonymousClass001.A0y(new Class[]{DataSourceComposerEvent.class, CtaClickEvent.class});
        this.A04 = hashSetA0y;
        return hashSetA0y;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "CommunityPausedGroupThreadCtaHandlerPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) throws Resources.NotFoundException {
        if (!(composerEvent instanceof CtaClickEvent)) {
            if (composerEvent instanceof DataSourceComposerEvent) {
                Object obj = ((DataSourceComposerEvent) composerEvent).A00;
                if (obj instanceof C60X) {
                    if (!this.A05) {
                        this.A05 = true;
                    }
                    C60X c60x = (C60X) obj;
                    C146906tL c146906tL = this.A03;
                    C24750yX.A0I(c60x, c146906tL);
                    c146906tL.A00 = c60x.A00().A00(C1515873j.A03);
                    return;
                }
                return;
            }
            return;
        }
        if (!this.A05) {
            this.A05 = true;
        }
        CtaClickEvent ctaClickEvent = (CtaClickEvent) composerEvent;
        ThreadKey threadKey = this.A01;
        FbUserSession fbUserSession = this.A00;
        C202669jO c202669jO = this.A02;
        C1515873j c1515873j = (C1515873j) this.A03.A00;
        C24750yX.A0G(c137236bs, 0);
        C18Q.A0J(1, ctaClickEvent, threadKey, fbUserSession, c202669jO);
        if (ctaClickEvent.A00.AX7() != C6FS.A0a || c1515873j == null) {
            return;
        }
        Context context = c137236bs.A00;
        AbstractC272018e.A05(100439);
        C34384GKz c34384GKz = new C34384GKz(context, "thread_view");
        Long l = c1515873j.A02;
        c34384GKz.A01(context, null, fbUserSession, threadKey, l != null ? ThreadKey.A09(l.longValue()) : null, c1515873j.A00, c1515873j.A01);
        AbstractC165627oS.A0a().A03(new CommunityMessagingLoggerModel(null, null, String.valueOf(c1515873j.A02), String.valueOf(c1515873j.A01), threadKey.toString(), null, "resume_chat_button", "thread_view", "resume_chat_initiated", null, null, null));
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z || this.A05) {
            return;
        }
        this.A05 = true;
    }
}
