package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.replacement.event.CtaClickEvent;
import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes5.dex */
public final class AJo implements InterfaceC164527mK {
    public HashSet A00;
    public boolean A01;
    public final FbUserSession A02;
    public final ThreadKey A03;

    @NeverInline
    public AJo(C206869ra c206869ra) {
        ThreadKey threadKey = c206869ra.A01;
        Preconditions.checkNotNull(threadKey);
        this.A03 = threadKey;
        FbUserSession fbUserSession = c206869ra.A00;
        Preconditions.checkNotNull(fbUserSession);
        this.A02 = fbUserSession;
        this.A00 = null;
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A00;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSetA0y = AnonymousClass001.A0y(new Class[]{CtaClickEvent.class});
        this.A00 = hashSetA0y;
        return hashSetA0y;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "DisappearingMessagesUpdateAppComposerHandlerPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        if (composerEvent instanceof CtaClickEvent) {
            if (!this.A01) {
                this.A01 = true;
            }
            CtaClickEvent ctaClickEvent = (CtaClickEvent) composerEvent;
            FbUserSession fbUserSession = this.A02;
            ThreadKey threadKey = this.A03;
            C24750yX.A0G(c137236bs, 0);
            C24750yX.A0G(ctaClickEvent, 1);
            int iA0A = AbstractC165627oS.A0A(fbUserSession, threadKey, 2);
            int iOrdinal = ctaClickEvent.A00.AX7().ordinal();
            if (iOrdinal == 84) {
                ((MXJ) C1C7.A02(null, fbUserSession, 131547)).A00(threadKey, null, 0, 1L);
                return;
            }
            if (iOrdinal == 85) {
                Context context = c137236bs.A00;
                C111455Kn c111455Kn = (C111455Kn) AbstractC272018e.A05(67683);
                String packageName = context.getPackageName();
                if (c111455Kn.A08() && c111455Kn.A09()) {
                    C24750yX.A0F(packageName);
                    c111455Kn.A06(context, packageName);
                } else {
                    Uri uriA04 = null;
                    try {
                        uriA04 = C0C4.A04(AbstractC10760Rg.A0Z(AbstractC44809L6o.A00(AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS), packageName));
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                    ((C06I) C272118f.A01(iA0A)).A06().A0B(context, AbstractC93734aB.A0D(uriA04));
                }
            }
        }
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z || this.A01) {
            return;
        }
        this.A01 = true;
    }
}
