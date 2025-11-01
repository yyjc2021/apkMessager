package p000X;

import android.content.res.Resources;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.datasource.event.DataSourceComposerEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.replacement.event.CtaClickEvent;
import com.google.common.base.Preconditions;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.6z7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C150296z7 implements InterfaceC164527mK {
    public C0M4 A00;
    public HashSet A01;
    public boolean A02;
    public final Fragment A03;
    public final C0X0 A04;
    public final FbUserSession A05;
    public final ThreadKey A06;
    public final C146906tL A07 = new C146906tL();

    /* JADX WARN: Multi-variable type inference failed */
    public C150296z7(C150286z6 c150286z6) {
        Fragment fragment = c150286z6.A00;
        Fragment fragment2 = fragment;
        if (fragment != null) {
            this.A03 = fragment;
            ThreadKey threadKey = c150286z6.A03;
            fragment2 = threadKey;
            if (threadKey != 0) {
                this.A06 = threadKey;
                C0X0 c0x0 = c150286z6.A01;
                fragment2 = c0x0;
                if (c0x0 != 0) {
                    this.A04 = c0x0;
                    FbUserSession fbUserSession = c150286z6.A02;
                    fragment2 = fbUserSession;
                    if (fbUserSession != 0) {
                        this.A05 = fbUserSession;
                        this.A01 = null;
                        return;
                    }
                }
            }
        }
        Preconditions.checkNotNull(fragment2);
        throw C0RU.createAndThrow();
    }

    private void A00(C137236bs c137236bs) {
        if (this.A02) {
            return;
        }
        this.A00 = new C271918d(c137236bs.A00, 82766);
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
        return "AboveComposerBannerLeaveHandlerPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) throws Resources.NotFoundException {
        if (composerEvent instanceof DataSourceComposerEvent) {
            Object obj = ((DataSourceComposerEvent) composerEvent).A00;
            if (obj instanceof C60X) {
                A00(c137236bs);
                C146906tL c146906tL = this.A07;
                C24750yX.A0G(obj, 0);
                C24750yX.A0G(c146906tL, 1);
                c146906tL.A00 = obj;
                return;
            }
        }
        if (composerEvent instanceof CtaClickEvent) {
            A00(c137236bs);
            CtaClickEvent ctaClickEvent = (CtaClickEvent) composerEvent;
            C0X0 c0x0 = this.A04;
            ThreadKey threadKey = this.A06;
            FbUserSession fbUserSession = this.A05;
            Fragment fragment = this.A03;
            CZQ czq = (CZQ) this.A00.get();
            C60X c60xA00 = C146906tL.A00(this.A07, ctaClickEvent);
            C18Q.A0J(1, c0x0, threadKey, fbUserSession, fragment);
            AbstractC93754aD.A1M(czq, c60xA00);
            if (InterfaceC1519178w.A00(ctaClickEvent) == C6FS.A1C) {
                if (fragment instanceof InterfaceC89624Gb) {
                    czq.A04 = new C28233DRf(fragment);
                }
                czq.A02(c0x0, fbUserSession, C7UH.A00(threadKey, c60xA00));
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
