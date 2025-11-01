package p000X;

import android.view.View;
import com.facebook.messaging.montage.viewer.reaction.MontageViewerReactionsComposerScrollView;

/* loaded from: classes7.dex */
public final class EIC implements InterfaceC44218Kt0 {
    public final /* synthetic */ MontageViewerReactionsComposerScrollView A00;

    public EIC(MontageViewerReactionsComposerScrollView montageViewerReactionsComposerScrollView) {
        this.A00 = montageViewerReactionsComposerScrollView;
    }

    @Override // p000X.InterfaceC44218Kt0
    public void onClick(View view) {
        String strA0c;
        C24750yX.A0G(view, 0);
        MontageViewerReactionsComposerScrollView montageViewerReactionsComposerScrollView = this.A00;
        if (montageViewerReactionsComposerScrollView.A01 == null || (strA0c = AnonymousClass001.A0c(view, montageViewerReactionsComposerScrollView.A0C.BUa())) == null) {
            return;
        }
        InterfaceC36375HQa interfaceC36375HQa = montageViewerReactionsComposerScrollView.A01;
        C24750yX.A0F(interfaceC36375HQa);
        interfaceC36375HQa.C2k(view, strA0c);
        view.performHapticFeedback(1);
        montageViewerReactionsComposerScrollView.A04();
    }
}
