package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.aibot.discover.activity.AiBotDiscoverActivity;
import com.facebook.xapp.messaging.composer.aibot.event.LaunchAIBotDiscoverEvent;
import com.facebook.xapp.messaging.composer.aibot.event.LaunchAIBotDiscoverIntentEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.softinput.event.RequestHideSoftInput;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes6.dex */
public final class DZ1 implements InterfaceC164527mK {
    public Context A00;
    public C2ON A01;
    public FbUserSession A02;
    public ThreadKey A03;
    public InterfaceC30152EAm A04;
    public Integer A05;
    public HashSet A06;
    public boolean A07;
    public boolean A08;

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A06;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSetA0y = AnonymousClass001.A0y(new Class[]{LaunchAIBotDiscoverIntentEvent.class, LaunchAIBotDiscoverEvent.class});
        this.A06 = hashSetA0y;
        return hashSetA0y;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "AiBotDiscoverPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        if (composerEvent instanceof LaunchAIBotDiscoverEvent) {
            if (!this.A08) {
                this.A08 = true;
            }
            boolean z = this.A07;
            C24750yX.A0G(c137236bs, 0);
            if (z) {
                AbstractC167517se.A02(c137236bs, RequestHideSoftInput.A03);
            }
            AbstractC167517se.A02(c137236bs, new LaunchAIBotDiscoverIntentEvent());
            return;
        }
        if (composerEvent instanceof LaunchAIBotDiscoverIntentEvent) {
            if (!this.A08) {
                this.A08 = true;
            }
            Context context = this.A00;
            FbUserSession fbUserSession = this.A02;
            InterfaceC30152EAm interfaceC30152EAm = this.A04;
            Integer num = this.A05;
            ThreadKey threadKey = this.A03;
            C2ON c2on = this.A01;
            boolean z2 = this.A07;
            boolean zA1a = AbstractC22361AkM.A1a(c137236bs, context, fbUserSession);
            C24750yX.A0G(threadKey, 5);
            C36627Hac c36627Hac = new C36627Hac(zA1a ? 1 : 0, c137236bs, interfaceC30152EAm);
            C27410CuX c27410CuX = (C27410CuX) AbstractC272018e.A05(81943);
            HXU.A00(context);
            if (AnonymousClass039.A00(context, InterfaceC31981Xl.class) != null) {
                AbstractC22354AkF.A10(context, C18N.A0E(context, AiBotDiscoverActivity.class), AbstractC22359AkK.A0q());
            } else {
                c27410CuX.A00(context, fbUserSession, num, c36627Hac);
            }
            C2J8.A04(c2on, null, C2J9.A00(threadKey), null, null, AbstractC165627oS.A10(), Boolean.valueOf(threadKey.A15()), "hamburger_menu", AbstractC93744aC.A0n(threadKey), null, null, null, null, null, 0, 18, !z2 ? 1 : 0);
        }
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z || this.A08) {
            return;
        }
        this.A08 = true;
    }
}
