package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.preview.viewmodel.AiBotImmersivePreviewTabViewModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bdu, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24321Bdu extends C1H4 {
    public FbUserSession A00;
    public EB1 A01;
    public AiBotImmersivePreviewTabViewModel A02;
    public MigColorScheme A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C45761zk c45761zk = (C45761zk) C2J4.A00(c479229a, C29195Dog.A00, AbstractC22355AkG.A1b(c479229a));
        AiBotImmersivePreviewTabViewModel aiBotImmersivePreviewTabViewModel = this.A02;
        BST bst = (BST) AbstractC51082Nu.A00(c479229a, aiBotImmersivePreviewTabViewModel.A0D);
        return D9V.A01(this.A00, c45761zk, c479229a, this.A01, (BQB) C2J4.A00(c479229a, C29684Dwd.A01(this, 44), AbstractC93744aC.A1a(AiBotImmersivePreviewTabViewModel.A03(aiBotImmersivePreviewTabViewModel.A06(), aiBotImmersivePreviewTabViewModel))), this.A03, !bst.A05);
    }
}
