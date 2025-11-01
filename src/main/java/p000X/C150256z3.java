package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.replacement.event.CtaClickEvent;
import com.google.common.base.Preconditions;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.6z3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C150256z3 implements InterfaceC164527mK {
    public HashSet A00;
    public boolean A01;
    public final FbUserSession A02;
    public final ThreadKey A03;

    /* JADX WARN: Multi-variable type inference failed */
    public C150256z3(C150246z2 c150246z2) {
        ThreadKey threadKey = c150246z2.A01;
        ThreadKey threadKey2 = threadKey;
        if (threadKey != null) {
            this.A03 = threadKey;
            FbUserSession fbUserSession = c150246z2.A00;
            threadKey2 = fbUserSession;
            if (fbUserSession != 0) {
                this.A02 = fbUserSession;
                this.A00 = null;
                return;
            }
        }
        Preconditions.checkNotNull(threadKey2);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A00;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSet2 = new HashSet(Arrays.asList(CtaClickEvent.class));
        this.A00 = hashSet2;
        return hashSet2;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "LinkCtaActionPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) throws NumberFormatException {
        String str;
        if (composerEvent instanceof CtaClickEvent) {
            if (!this.A01) {
                this.A01 = true;
            }
            FbUserSession fbUserSession = this.A02;
            ThreadKey threadKey = this.A03;
            CtaClickEvent ctaClickEvent = (CtaClickEvent) composerEvent;
            C24750yX.A0G(c137236bs, 0);
            C18Q.A0W(fbUserSession, threadKey, ctaClickEvent);
            InterfaceC1519178w interfaceC1519178w = ctaClickEvent.A00;
            if (interfaceC1519178w instanceof C7JX) {
                C24750yX.A0K(interfaceC1519178w, "null cannot be cast to non-null type com.facebook.xapp.messaging.calltoaction.externallink.ExternalLinkCallToAction");
                C7JX c7jx = (C7JX) interfaceC1519178w;
                String str2 = c7jx.A01;
                if (str2 == null || str2.length() == 0) {
                    return;
                }
                if (c7jx.A00.ordinal() == 8) {
                    C271918d c271918dA00 = C271918d.A00(68298);
                    if (!threadKey.A11()) {
                        str = threadKey.A12() ? "messenger_encrypted_direct_thread" : "messenger_encrypted_group_thread";
                    }
                    A0U.A00(EnumC198489Zf.A02, (A0U) c271918dA00.get(), null, null, str, 2);
                }
                ((C140926iV) C272118f.A01(100027)).A0M(c137236bs.A00, AbstractC93734aB.A0G(str2), fbUserSession, "LinkCtaActionPluginSpec.handleLinkCtaClicked");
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
