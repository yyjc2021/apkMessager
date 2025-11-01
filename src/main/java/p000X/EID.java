package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.viewer.reaction.MontageViewerReactionsComposerScrollView;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class EID implements HOR {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ MontageViewerReactionsComposerScrollView A01;

    public EID(FbUserSession fbUserSession, MontageViewerReactionsComposerScrollView montageViewerReactionsComposerScrollView) {
        this.A01 = montageViewerReactionsComposerScrollView;
        this.A00 = fbUserSession;
    }

    @Override // p000X.HOR
    public final void CRt(int i, int i2, int i3, int i4) throws Resources.NotFoundException {
        MontageViewerReactionsComposerScrollView montageViewerReactionsComposerScrollView = this.A01;
        Iterator itA11 = AnonymousClass001.A11(montageViewerReactionsComposerScrollView.A0D);
        while (itA11.hasNext()) {
            ((HWK) itA11.next()).A00 = 0.7f;
        }
        float fComputeHorizontalScrollOffset = montageViewerReactionsComposerScrollView.computeHorizontalScrollOffset() / (montageViewerReactionsComposerScrollView.computeHorizontalScrollRange() - montageViewerReactionsComposerScrollView.computeHorizontalScrollExtent());
        FbUserSession fbUserSession = this.A00;
        boolean zA1Z = ECH.A1Z((fComputeHorizontalScrollOffset > 0.0f ? 1 : (fComputeHorizontalScrollOffset == 0.0f ? 0 : -1)));
        if (montageViewerReactionsComposerScrollView.A04 != zA1Z) {
            montageViewerReactionsComposerScrollView.A04 = zA1Z;
            MontageViewerReactionsComposerScrollView.A03(fbUserSession, montageViewerReactionsComposerScrollView);
        }
        InterfaceC36375HQa interfaceC36375HQa = montageViewerReactionsComposerScrollView.A01;
        if (interfaceC36375HQa != null) {
            interfaceC36375HQa.CRs(fComputeHorizontalScrollOffset);
        }
    }
}
