package p000X;

import android.content.Context;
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
public final class AJp implements InterfaceC164527mK {
    public HashSet A00;
    public boolean A01;
    public final Context A02;
    public final FbUserSession A03;
    public final ThreadKey A04;

    @NeverInline
    public AJp(C207369sn c207369sn) {
        ThreadKey threadKey = c207369sn.A02;
        Preconditions.checkNotNull(threadKey);
        this.A04 = threadKey;
        Context context = c207369sn.A00;
        Preconditions.checkNotNull(context);
        this.A02 = context;
        FbUserSession fbUserSession = c207369sn.A01;
        Preconditions.checkNotNull(fbUserSession);
        this.A03 = fbUserSession;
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
        return "BYOSComposerBlockCTAHandlerPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        if (composerEvent instanceof CtaClickEvent) {
            if (!this.A01) {
                this.A01 = true;
            }
            CtaClickEvent ctaClickEvent = (CtaClickEvent) composerEvent;
            FbUserSession fbUserSession = this.A03;
            Context context = this.A02;
            ThreadKey threadKey = this.A04;
            C24750yX.A0G(ctaClickEvent, 0);
            C24750yX.A0G(interfaceC1518978u, 1);
            C24750yX.A0G(fbUserSession, 2);
            C18O.A1M(context, 3, threadKey);
            C6FS c6fsAX7 = ctaClickEvent.A00.AX7();
            if (c6fsAX7 == C6FS.A0P || c6fsAX7 == C6FS.A0R || c6fsAX7 == C6FS.A0Q) {
                int iOrdinal = c6fsAX7.ordinal();
                if (iOrdinal == 126) {
                    ((C27515CwX) C1C7.A02(null, fbUserSession, 82464)).A01(fbUserSession, AbstractC93734aB.A15(threadKey), "BYOS");
                    interfaceC1518978u.Cvj(new C70N(null, 0));
                } else if (iOrdinal != 125) {
                    if (iOrdinal == 127) {
                        ((GTB) AbstractC272018e.A05(101283)).A0D(context, AbstractC93734aB.A0G("https://www.facebook.com/help/messenger-app/719578818758231?ref=android"), fbUserSession, EnumC93794aH.A13);
                    }
                } else {
                    ((C26180CWl) C1C7.A02(null, fbUserSession, 82467)).A00(fbUserSession, AbstractC93734aB.A15(threadKey));
                    interfaceC1518978u.Cvj(new C70N(null, 0));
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
