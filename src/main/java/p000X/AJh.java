package p000X;

import android.content.Intent;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.datasource.event.DataSourceComposerEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.replacement.event.CtaClickEvent;
import com.facebook.xapp.messaging.msys.threadsummary.metadata.ccdeprecationcomposerblockmetadata.CcDeprecationComposerBlockMetadata;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes5.dex */
public final class AJh implements InterfaceC164527mK {
    public ThreadKey A00;
    public C146906tL A01;
    public HashSet A02;
    public boolean A03;

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A02;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSetA0y = AnonymousClass001.A0y(new Class[]{DataSourceComposerEvent.class, CtaClickEvent.class});
        this.A02 = hashSetA0y;
        return hashSetA0y;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "CcDeprecationComposerBlockCTAHandlerPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        CcDeprecationComposerBlockMetadata ccDeprecationComposerBlockMetadata;
        String str;
        CcDeprecationComposerBlockMetadata ccDeprecationComposerBlockMetadata2;
        if (composerEvent instanceof DataSourceComposerEvent) {
            Object obj = ((DataSourceComposerEvent) composerEvent).A00;
            if (obj instanceof C60X) {
                if (!this.A03) {
                    this.A03 = true;
                }
                C146906tL c146906tL = this.A01;
                C24750yX.A0I(obj, c146906tL);
                c146906tL.A00 = obj;
                return;
            }
        }
        if (composerEvent instanceof CtaClickEvent) {
            if (!this.A03) {
                this.A03 = true;
            }
            CtaClickEvent ctaClickEvent = (CtaClickEvent) composerEvent;
            C60X c60x = (C60X) this.A01.A00;
            ThreadKey threadKey = this.A00;
            C24750yX.A0G(c137236bs, 0);
            C18O.A1L(ctaClickEvent, 1, threadKey);
            C6FS c6fsAX7 = ctaClickEvent.A00.AX7();
            if ((c6fsAX7 == C6FS.A0Y || c6fsAX7 == C6FS.A0Z) && threadKey.A17()) {
                if (c6fsAX7.ordinal() != 119) {
                    if (c60x == null || (ccDeprecationComposerBlockMetadata2 = (CcDeprecationComposerBlockMetadata) c60x.A00().A00(CcDeprecationComposerBlockMetadata.A06)) == null) {
                        return;
                    } else {
                        str = ccDeprecationComposerBlockMetadata2.A03;
                    }
                } else if (c60x == null || (ccDeprecationComposerBlockMetadata = (CcDeprecationComposerBlockMetadata) c60x.A00().A00(CcDeprecationComposerBlockMetadata.A06)) == null) {
                    return;
                } else {
                    str = ccDeprecationComposerBlockMetadata.A01;
                }
                if (str != null) {
                    C18O.A0M().A0B(c137236bs.A00, new Intent("android.intent.action.VIEW", AbstractC93734aB.A0H(str)));
                }
            }
        }
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z || this.A03) {
            return;
        }
        this.A03 = true;
    }
}
