package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicksilver.common.sharing.InstantGameImageShareMedia;
import com.facebook.quicksilver.common.sharing.InstantGameShareMedia;
import com.facebook.quicksilver.webviewservice.QuicksilverWebviewService;

/* loaded from: classes9.dex */
public final class Nz0 implements InterfaceC50528OWz {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ QuicksilverWebviewService A02;

    public Nz0(Context context, FbUserSession fbUserSession, QuicksilverWebviewService quicksilverWebviewService) {
        this.A02 = quicksilverWebviewService;
        this.A01 = fbUserSession;
        this.A00 = context;
    }

    @Override // p000X.InterfaceC50528OWz
    public void CXy(C45884Llo c45884Llo) {
        if (c45884Llo.A0w() == null) {
            Throwable thA1I = ECF.A1I("Empty share link graphql response");
            QuicksilverWebviewService quicksilverWebviewService = this.A02;
            ((NP2) C273418w.A0D(quicksilverWebviewService.A12)).A0L("share_link_data_fetch_error", "Error fetching shareable link", thA1I);
            QuicksilverWebviewService.A04(quicksilverWebviewService, QuicksilverWebviewService.A01(quicksilverWebviewService));
            return;
        }
        C45725Lj6 c45725Lj6A0w = c45884Llo.A0w();
        if (c45725Lj6A0w != null) {
            QuicksilverWebviewService quicksilverWebviewService2 = this.A02;
            FbUserSession fbUserSession = this.A01;
            QuicksilverWebviewService.A04(quicksilverWebviewService2, c45725Lj6A0w.A0t(1500913996));
            String strA0m = c45725Lj6A0w.A0m();
            if (strA0m == null || quicksilverWebviewService2.A0S == null) {
                ((NP2) C273418w.A0D(quicksilverWebviewService2.A12)).A0L("share_link_data_fetch_error", "Error updating the share link image after creation", ECF.A1I("A required value was empty"));
                return;
            }
            C273418w.A0G(quicksilverWebviewService2.A11);
            MVQ mvq = quicksilverWebviewService2.A0S;
            InstantGameShareMedia instantGameShareMedia = mvq != null ? mvq.A00 : null;
            C24750yX.A0K(instantGameShareMedia, "null cannot be cast to non-null type com.facebook.quicksilver.common.sharing.InstantGameImageShareMedia");
            C41721JmR.A01(fbUserSession, strA0m, ((InstantGameImageShareMedia) instantGameShareMedia).A00);
        }
    }

    @Override // p000X.InterfaceC50528OWz
    public void onFailure(Throwable th) {
        QuicksilverWebviewService quicksilverWebviewService = this.A02;
        ((NP2) C273418w.A0D(quicksilverWebviewService.A12)).A0L("share_link_data_fetch_error", "Error fetching share link data from graphql", th);
        QuicksilverWebviewService.A04(quicksilverWebviewService, QuicksilverWebviewService.A01(quicksilverWebviewService));
    }
}
