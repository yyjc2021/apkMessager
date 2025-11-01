package p000X;

import android.graphics.Rect;
import android.view.View;
import com.facebook.messaging.aibot.digest.p023ui.composer.MetaAiDigestComposerLayout;
import com.facebook.messaging.montage.viewer.reaction.MontageMessageReactionViewModel;
import com.facebook.messaging.montage.viewer.reaction.MontageViewerReactionsOverlayView;
import com.facebook.user.model.UserKey;

/* renamed from: X.DOc */
/* loaded from: classes6.dex */
public final class C28152DOc implements InterfaceC36375HQa {
    public final /* synthetic */ MetaAiDigestComposerLayout A00;

    public C28152DOc(MetaAiDigestComposerLayout metaAiDigestComposerLayout) {
        this.A00 = metaAiDigestComposerLayout;
    }

    @Override // p000X.InterfaceC36375HQa
    public void C2k(View view, String str) {
        MetaAiDigestComposerLayout metaAiDigestComposerLayout = this.A00;
        int iA00 = ((C22620Aog) C273418w.A0D(metaAiDigestComposerLayout.A0G)).A00(str);
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        MontageMessageReactionViewModel montageMessageReactionViewModel = new MontageMessageReactionViewModel(rect, (UserKey) C273418w.A0D(metaAiDigestComposerLayout.A0F), str, iA00, 0);
        C43961wV c43961wV = metaAiDigestComposerLayout.A08;
        if (c43961wV != null) {
            ((MontageViewerReactionsOverlayView) c43961wV.A01()).A0U(montageMessageReactionViewModel);
            C43961wV c43961wV2 = metaAiDigestComposerLayout.A08;
            if (c43961wV2 != null) {
                c43961wV2.A04();
                C23932BRj c23932BRjA00 = MetaAiDigestComposerLayout.A00(metaAiDigestComposerLayout);
                boolean z = c23932BRjA00.A06;
                boolean z2 = c23932BRjA00.A03;
                boolean z3 = c23932BRjA00.A04;
                boolean z4 = c23932BRjA00.A02;
                float f = c23932BRjA00.A00;
                String str2 = c23932BRjA00.A01;
                C24750yX.A0G(str2, 6);
                MetaAiDigestComposerLayout.A01(new C23932BRj(str2, f, z, z2, true, z3, z4), metaAiDigestComposerLayout);
                return;
            }
        }
        C24750yX.A0O("reactionOverlayViewStubHolder");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC36375HQa
    public void CIM(Integer num) {
        MetaAiDigestComposerLayout metaAiDigestComposerLayout = this.A00;
        C23932BRj c23932BRjA00 = MetaAiDigestComposerLayout.A00(metaAiDigestComposerLayout);
        boolean z = c23932BRjA00.A05;
        boolean z2 = c23932BRjA00.A02;
        String str = c23932BRjA00.A01;
        C24750yX.A0G(str, 6);
        MetaAiDigestComposerLayout.A01(new C23932BRj(str, 1.0f, false, true, z, true, z2), metaAiDigestComposerLayout);
    }

    @Override // p000X.InterfaceC36375HQa
    public void CIU() {
    }

    @Override // p000X.InterfaceC36375HQa
    public void CRs(float f) {
        MetaAiDigestComposerLayout metaAiDigestComposerLayout = this.A00;
        C23932BRj c23932BRjA00 = MetaAiDigestComposerLayout.A00(metaAiDigestComposerLayout);
        boolean zA1O = AnonymousClass001.A1O((f > 0.0f ? 1 : (f == 0.0f ? 0 : -1)));
        boolean z = c23932BRjA00.A06;
        boolean z2 = c23932BRjA00.A03;
        boolean z3 = c23932BRjA00.A05;
        boolean z4 = c23932BRjA00.A04;
        String str = c23932BRjA00.A01;
        C24750yX.A0G(str, 6);
        MetaAiDigestComposerLayout.A01(new C23932BRj(str, f, z, z2, z3, z4, zA1O), metaAiDigestComposerLayout);
    }
}
