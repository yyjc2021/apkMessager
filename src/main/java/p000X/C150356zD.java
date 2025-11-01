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

/* renamed from: X.6zD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C150356zD implements InterfaceC164527mK {
    public HashSet A00;
    public boolean A01;
    public final C0X0 A02;
    public final FbUserSession A03;
    public final ThreadKey A04;

    /* JADX WARN: Multi-variable type inference failed */
    public C150356zD(C150346zC c150346zC) {
        ThreadKey threadKey = c150346zC.A02;
        ThreadKey threadKey2 = threadKey;
        if (threadKey != null) {
            this.A04 = threadKey;
            C0X0 c0x0 = c150346zC.A00;
            threadKey2 = c0x0;
            if (c0x0 != 0) {
                this.A02 = c0x0;
                FbUserSession fbUserSession = c150346zC.A01;
                threadKey2 = fbUserSession;
                if (fbUserSession != 0) {
                    this.A03 = fbUserSession;
                    this.A00 = null;
                    return;
                }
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
        return "AcceptMessageRequestHandlerPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        if (composerEvent instanceof CtaClickEvent) {
            if (!this.A01) {
                this.A01 = true;
            }
            CtaClickEvent ctaClickEvent = (CtaClickEvent) composerEvent;
            FbUserSession fbUserSession = this.A03;
            ThreadKey threadKey = this.A04;
            C0X0 c0x0 = this.A02;
            AbstractC93764aE.A13(c137236bs, ctaClickEvent, fbUserSession);
            C18O.A1M(threadKey, 3, c0x0);
            if (InterfaceC1519178w.A00(ctaClickEvent) == C6FS.A02) {
                C273418w c273418wA01 = C273318u.A01(c137236bs.A00, 99300);
                AbstractC42681u7.A02(null, null, new C22684Apk(c273418wA01, threadKey, c137236bs, c0x0, fbUserSession, (InterfaceC09350Kg) null, 22), AbstractC93754aD.A10(), 3);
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
