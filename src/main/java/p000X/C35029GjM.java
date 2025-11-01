package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fresco.vito.view.ImageViewWithAspectRatio;
import com.facebook.messaging.business.montageads.models.MontageAdsImage;
import com.facebook.messaging.business.montageads.models.MontageAdsMediaInfo;
import com.facebook.messaging.business.montageads.models.SingleMontageAd;
import com.google.common.base.Preconditions;

/* renamed from: X.GjM, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35029GjM implements HQX, CallerContextable {
    public static final CallerContext A06 = CallerContext.A06(C35029GjM.class);
    public static final String __redex_internal_original_name = "MontageViewerAdsImageController";
    public int A00;
    public Context A01;
    public FbUserSession A02;
    public ImageViewWithAspectRatio A03;
    public SingleMontageAd A04;
    public InterfaceC36391HQq A05;

    @Override // p000X.HQX
    public void BrI() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.HQX
    public void Brn(C62082rd c62082rd, SingleMontageAd singleMontageAd, int i) {
        this.A04 = singleMontageAd;
        this.A00 = i;
        FbUserSession fbUserSession = this.A02;
        ImageViewWithAspectRatio imageViewWithAspectRatio = this.A03;
        imageViewWithAspectRatio.setVisibility(0);
        MontageAdsImage montageAdsImage = ((MontageAdsMediaInfo) this.A04.A04.get(this.A00)).A04;
        Preconditions.checkNotNull(montageAdsImage);
        InterfaceC162197iL interfaceC162197iLA01 = C5LL.A01(montageAdsImage.A02, null);
        C53G c53gA0E = AbstractC165607oQ.A0E();
        ((HTF) c53gA0E).A0B = true;
        InterfaceC84623wX interfaceC84623wX = InterfaceC84623wX.A01;
        c53gA0E.A01(interfaceC84623wX);
        c53gA0E.A0E = interfaceC84623wX;
        AbstractC1286864n.A03(imageViewWithAspectRatio, new C189468wC(this, fbUserSession, 1), new C53F(c53gA0E), interfaceC162197iLA01, A06);
    }

    @Override // p000X.HQX
    public void CG1() {
    }

    @Override // p000X.HQX
    public void CKL(boolean z) {
    }
}
