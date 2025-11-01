package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.composer.block.BlockComposerView;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes7.dex */
public final class FG6 extends MWJ {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ BlockComposerView A01;

    @NeverInline
    public FG6(FbUserSession fbUserSession, BlockComposerView blockComposerView) {
        this.A01 = blockComposerView;
        this.A00 = fbUserSession;
    }

    @Override // p000X.MWJ
    public void A00() throws NumberFormatException {
        Uri uri;
        C140926iV c140926iV;
        BlockComposerView blockComposerView = this.A01;
        C157247Zb c157247Zb = blockComposerView.A02;
        if (c157247Zb == null || (uri = c157247Zb.A03) == null) {
            return;
        }
        FbUserSession fbUserSession = this.A00;
        C0M4 c0m4 = blockComposerView.A01;
        if (c0m4 == null || (c140926iV = (C140926iV) c0m4.get()) == null) {
            return;
        }
        c140926iV.A0M(AbstractC93734aB.A0B(blockComposerView), uri, fbUserSession, "BlockComposerView.getLearnMoreLinkSpan");
    }
}
