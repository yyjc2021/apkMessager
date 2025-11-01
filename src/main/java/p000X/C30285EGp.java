package p000X;

import com.facebook.messaging.montage.viewer.replystatus.MontageViewerReplyStatusView;
import com.facebook.user.tiles.UserTileView;

/* renamed from: X.EGp */
/* loaded from: classes7.dex */
public final class C30285EGp extends HU3 {
    public final /* synthetic */ MontageViewerReplyStatusView A00;

    public C30285EGp(MontageViewerReplyStatusView montageViewerReplyStatusView) {
        this.A00 = montageViewerReplyStatusView;
    }

    @Override // p000X.HU3, p000X.InterfaceC164477mF
    public void CVa(C113475Ty c113475Ty) {
        C24750yX.A0G(c113475Ty, 0);
        float f = (float) c113475Ty.A09.A00;
        UserTileView userTileView = this.A00.A0B;
        userTileView.setScaleX(f);
        userTileView.setScaleY(f);
    }
}
