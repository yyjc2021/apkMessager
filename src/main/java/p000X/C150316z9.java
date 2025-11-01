package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.blocking.params.BlockUnblockParams;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.datasource.event.DataSourceComposerEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.replacement.event.CtaClickEvent;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.6z9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C150316z9 implements InterfaceC164527mK {
    public C0M4 A00;
    public HashSet A01;
    public boolean A02;
    public final C0X0 A03;
    public final ThreadKey A04;
    public final C146906tL A05 = new C146906tL();

    /* JADX WARN: Multi-variable type inference failed */
    public C150316z9(C150306z8 c150306z8) {
        ThreadKey threadKey = c150306z8.A01;
        ThreadKey threadKey2 = threadKey;
        if (threadKey != null) {
            this.A04 = threadKey;
            C0X0 c0x0 = c150306z8.A00;
            threadKey2 = c0x0;
            if (c0x0 != 0) {
                this.A03 = c0x0;
                this.A01 = null;
                return;
            }
        }
        Preconditions.checkNotNull(threadKey2);
        throw C0RU.createAndThrow();
    }

    private void A00(C137236bs c137236bs) {
        if (this.A02) {
            return;
        }
        this.A00 = new C271918d(c137236bs.A00, 99573);
        this.A02 = true;
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A01;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSet2 = new HashSet(Arrays.asList(DataSourceComposerEvent.class, CtaClickEvent.class));
        this.A01 = hashSet2;
        return hashSet2;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "AboveComposerBannerBlockHandlerPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        if (composerEvent instanceof DataSourceComposerEvent) {
            Object obj = ((DataSourceComposerEvent) composerEvent).A00;
            if (obj instanceof C60X) {
                A00(c137236bs);
                C146906tL c146906tL = this.A05;
                C24750yX.A0G(obj, 0);
                C24750yX.A0G(c146906tL, 1);
                c146906tL.A00 = obj;
                return;
            }
        }
        if (composerEvent instanceof CtaClickEvent) {
            A00(c137236bs);
            CtaClickEvent ctaClickEvent = (CtaClickEvent) composerEvent;
            C0X0 c0x0 = this.A03;
            ThreadKey threadKey = this.A04;
            C34424GQq c34424GQq = (C34424GQq) this.A00.get();
            C60X c60xA00 = C146906tL.A00(this.A05, c137236bs);
            C18Q.A0J(1, ctaClickEvent, c0x0, threadKey, c34424GQq);
            C24750yX.A0G(c60xA00, 5);
            C6FS c6fsA00 = InterfaceC1519178w.A00(ctaClickEvent);
            if (c6fsA00 == C6FS.A0K || c6fsA00 == C6FS.A1z) {
                FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(c137236bs.A00);
                ImmutableList immutableList = c60xA00.A04;
                C24750yX.A0C(immutableList);
                C5W0 c5w0 = (C5W0) AbstractC12100Xa.A0U(immutableList);
                UserKey userKey = c5w0.A03;
                if (userKey == null) {
                    throw AnonymousClass001.A0P("Participant authorUserKey cannot be null");
                }
                String str = c5w0.A07;
                C2N6.A07(str, "displayNameOrFullName");
                String str2 = c5w0.A0A;
                if (str2 == null) {
                    str2 = "";
                }
                C2N6.A07(str2, "shortDisplayName");
                c34424GQq.A04(c0x0, fbUserSessionA0M, new BlockUnblockParams(userKey, str, str2), C7UH.A00(threadKey, c60xA00), FNA.A0g);
            }
        }
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z) {
            return;
        }
        A00(c137236bs);
    }
}
