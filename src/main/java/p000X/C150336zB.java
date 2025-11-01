package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.datasource.event.DataSourceComposerEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.replacement.event.CtaClickEvent;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.6zB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C150336zB implements InterfaceC164527mK {
    public C0M4 A00;
    public HashSet A01;
    public boolean A02;
    public final C0X0 A03;
    public final FbUserSession A04;
    public final ThreadKey A05;
    public final C146906tL A06 = new C146906tL();

    /* JADX WARN: Multi-variable type inference failed */
    public C150336zB(C150326zA c150326zA) {
        ThreadKey threadKey = c150326zA.A02;
        ThreadKey threadKey2 = threadKey;
        if (threadKey != null) {
            this.A05 = threadKey;
            C0X0 c0x0 = c150326zA.A00;
            threadKey2 = c0x0;
            if (c0x0 != 0) {
                this.A03 = c0x0;
                FbUserSession fbUserSession = c150326zA.A01;
                threadKey2 = fbUserSession;
                if (fbUserSession != 0) {
                    this.A04 = fbUserSession;
                    this.A01 = null;
                    return;
                }
            }
        }
        Preconditions.checkNotNull(threadKey2);
        throw C0RU.createAndThrow();
    }

    private void A00(C137236bs c137236bs) {
        if (this.A02) {
            return;
        }
        this.A00 = new C271918d(c137236bs.A00, 65696);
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
        return "AboveComposerBannerReportHandlerPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        if (composerEvent instanceof DataSourceComposerEvent) {
            Object obj = ((DataSourceComposerEvent) composerEvent).A00;
            if (obj instanceof C60X) {
                A00(c137236bs);
                C146906tL c146906tL = this.A06;
                C24750yX.A0G(obj, 0);
                C24750yX.A0G(c146906tL, 1);
                c146906tL.A00 = obj;
                return;
            }
        }
        if (composerEvent instanceof CtaClickEvent) {
            A00(c137236bs);
            CtaClickEvent ctaClickEvent = (CtaClickEvent) composerEvent;
            FbUserSession fbUserSession = this.A04;
            C0X0 c0x0 = this.A03;
            ThreadKey threadKey = this.A05;
            HRJ hrj = (HRJ) this.A00.get();
            C60X c60xA00 = C146906tL.A00(this.A06, ctaClickEvent);
            C18Q.A0J(1, fbUserSession, c0x0, threadKey, hrj);
            C24750yX.A0G(c60xA00, 5);
            if (InterfaceC1519178w.A00(ctaClickEvent) == C6FS.A1i) {
                ImmutableList immutableList = c60xA00.A04;
                if (immutableList.size() != 1 || !C7VT.A00(((C5W0) AbstractC12100Xa.A0U(immutableList)).A05)) {
                    hrj.D9s(c0x0, fbUserSession, C7UH.A00(threadKey, c60xA00), EnumC113315Th.A03);
                } else {
                    hrj.D9z(c0x0, fbUserSession, EnumC113335Tj.A12, C7UH.A00(threadKey, c60xA00));
                }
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
