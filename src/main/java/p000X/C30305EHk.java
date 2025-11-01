package p000X;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.litho.LithoView;
import com.facebook.messaging.montage.forked.viewer.model.StoryBackgroundInfo;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.model.montagemetadata.MontageMetadata;

/* renamed from: X.EHk, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30305EHk implements InterfaceC60151UAv {
    public final C0M4 A00;
    public final /* synthetic */ C30303EHi A01;

    public C30305EHk(C0M4 c0m4, C30303EHi c30303EHi) {
        this.A01 = c30303EHi;
        this.A00 = c0m4;
    }

    @Override // p000X.InterfaceC60151UAv
    public void C4k(Drawable drawable, Throwable th, long j) {
        InterfaceC36408HRi interfaceC36408HRi;
        MontageCard montageCard;
        MontageMetadata montageMetadata;
        StoryBackgroundInfo storyBackgroundInfo;
        C30303EHi c30303EHi = this.A01;
        if (c30303EHi.A04) {
            return;
        }
        View view = ((AbstractC30302EHh) c30303EHi).A00;
        if (view != null && (interfaceC36408HRi = c30303EHi.A01) != null && (montageCard = ((EIG) interfaceC36408HRi).A01) != null && (montageMetadata = montageCard.A0A) != null && (storyBackgroundInfo = montageMetadata.A03) != null) {
            ((LithoView) view).A11(new C22659ApL(HXL.A00(storyBackgroundInfo), c30303EHi.A05, InterfaceC84623wX.A00, null, null, null, null));
            c30303EHi.A01 = null;
        }
        EIN ein = c30303EHi.A00;
        if (ein != null) {
            ein.A00.Bxx(th);
        }
    }

    @Override // p000X.InterfaceC60151UAv
    public void C5g(Drawable drawable, C4LF c4lf, int i, long j) {
        C30303EHi c30303EHi = this.A01;
        c30303EHi.A04 = true;
        EHW ehw = ((AbstractC30302EHh) c30303EHi).A06;
        EHX ehx = new EHX(ehw.A02());
        ehx.A09 = true;
        EHW.A00(ehx, ehw);
    }

    @Override // p000X.InterfaceC60151UAv
    public void C9r(long j, Throwable th) {
    }

    @Override // p000X.InterfaceC60151UAv
    public void C9w(C4LF c4lf, long j) {
        if (c4lf != null) {
            C30280EGi c30280EGi = (C30280EGi) this.A00.get();
            String str = this.A01.A03;
            synchronized (c30280EGi) {
                c30280EGi.A0A(str, "viewer_intermediate_image_loaded");
            }
        }
    }

    @Override // p000X.InterfaceC60151UAv
    public void CKE(Drawable drawable, long j) {
    }

    @Override // p000X.InterfaceC60151UAv
    public void COj(long j) {
    }

    @Override // p000X.InterfaceC60151UAv
    public void CXS(long j, Object obj) {
    }
}
