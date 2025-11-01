package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.replacement.event.CtaClickEvent;
import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* renamed from: X.6zO */
/* loaded from: classes4.dex */
public final class C150466zO implements InterfaceC164527mK {
    public HashSet A00;
    public boolean A01;
    public final FbUserSession A02;

    @NeverInline
    public C150466zO(C26951CmF c26951CmF) {
        FbUserSession fbUserSession = c26951CmF.A00;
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
        HashSet hashSet2 = new HashSet(Arrays.asList(CtaClickEvent.class));
        this.A00 = hashSet2;
        return hashSet2;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "ReachabilitySettingsHandlerPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        if (composerEvent instanceof CtaClickEvent) {
            if (!this.A01) {
                this.A01 = true;
            }
            CtaClickEvent ctaClickEvent = (CtaClickEvent) composerEvent;
            FbUserSession fbUserSession = this.A02;
            C24750yX.A0G(c137236bs, 0);
            C24750yX.A0G(ctaClickEvent, 1);
            C24750yX.A0G(fbUserSession, 2);
            if (ctaClickEvent.A00.AX7() == C6FS.A1h) {
                AbstractC272018e.A05(82825);
                boolean zA1O = C18P.A1O();
                boolean zA1X = C18N.A1X(C1CO.A08(), 36326622936718519L);
                C34433GRo.A00(5);
                if (!zA1X || !zA1O) {
                    AbstractC272018e.A05(69540);
                    C210059z8.A00(c137236bs.A00, C9ZN.UPSELL);
                    return;
                }
                LinkedHashMap linkedHashMapA10 = C18N.A10();
                if (AbstractC93734aB.A1D(0).nextClearBit(0) < 0) {
                    throw AnonymousClass001.A0P(AbstractC165597oP.A00(65));
                }
                LinkedHashMap linkedHashMapA102 = C18N.A10();
                Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
                while (itA10.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                    if (AbstractC21105A8m.A00.contains(entryA13.getKey())) {
                        AbstractC93754aD.A1P(linkedHashMapA102, entryA13);
                    }
                }
                C48944Ndo c48944Ndo = new C48944Ndo(true, AbstractC165597oP.A00(468), null, C05A.A0A(linkedHashMapA10), linkedHashMapA102, 719983200, 0L, true);
                Context context = c137236bs.A00;
                c48944Ndo.A01(context, new LFO(null, null, null, null, null, false), AbstractC40364JBh.A00(context, null, true));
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
