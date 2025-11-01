package p000X;

import android.content.Context;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.montage.composer.MontageComposerActivity;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.messaging.montage.viewer.swipeablemediapicker.MontageViewerSwipeableMediaPickerContainerView;
import com.facebook.messaging.montage.viewer.swipeablemediapicker.MontageViewerSwipeableMediaPickerView;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.p116ui.media.attachments.model.MediaResource;

/* renamed from: X.Gmv */
/* loaded from: classes7.dex */
public final class C35210Gmv implements L6B {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ EW7 A01;

    public C35210Gmv(FbUserSession fbUserSession, EW7 ew7) {
        this.A01 = ew7;
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC44577Kyx
    public void BvF() {
        EW7 ew7 = this.A01;
        MontageViewerSwipeableMediaPickerView montageViewerSwipeableMediaPickerView = ew7.A06;
        if (montageViewerSwipeableMediaPickerView != null) {
            if (ew7.A00 == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            montageViewerSwipeableMediaPickerView.A0W(true);
        }
    }

    @Override // p000X.InterfaceC44577Kyx
    public void CAe(MediaResource mediaResource) {
        EW7 ew7 = this.A01;
        ew7.onPause();
        NavigationTrigger navigationTriggerA03 = NavigationTrigger.A03("messenger_montage_end_card");
        MontageComposerFragmentParams montageComposerFragmentParamsA03 = AbstractC147896v0.A03(C6HV.A0Q, mediaResource, ew7.A07);
        if (ew7.getContext() != null) {
            AbstractC10200Or.A04(MontageComposerActivity.A1A(ew7.requireContext(), montageComposerFragmentParamsA03, navigationTriggerA03), ew7, 1001);
        }
        FwP fwP = (FwP) C273418w.A0D(ew7.A0I);
        String str = ((FbUserSessionImpl) this.A00).A00;
        long j = str.length() == 0 ? 0L : Long.parseLong(str);
        EnumC143056mU enumC143056mUA1X = ew7.A1X();
        C24750yX.A0G(enumC143056mUA1X, 1);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(fwP.A00), C18M.A00(1728));
        if (c62112rgA0A.isSampled()) {
            C30551ESe c30551ESe = new C30551ESe();
            AbstractC22352AkD.A1A(C2KS.A0R, c30551ESe);
            C30552ESf c30552ESf = new C30552ESf();
            AbstractC22358AkJ.A16(c30552ESf, j);
            c30551ESe.A02(c30552ESf, "user");
            C30550ESd c30550ESd = new C30550ESd();
            ECF.A1M(C2KN.A0V, c30550ESd);
            ECK.A1P(C2KO.A0e, c30550ESd, enumC143056mUA1X);
            c62112rgA0A.A0C();
            C62112rg.A01(c30550ESd, c30551ESe, c62112rgA0A);
            c62112rgA0A.Beo();
        }
    }

    @Override // p000X.InterfaceC44577Kyx
    public void CCX() {
        EW7 ew7 = this.A01;
        C0M4 c0m4 = ew7.A0G.A00;
        C34382GKx c34382GKx = (C34382GKx) c0m4.get();
        Context contextRequireContext = ew7.requireContext();
        FbUserSession fbUserSession = ew7.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        c34382GKx.A01(contextRequireContext, fbUserSession, new C35204Gmp(ew7), ((C34382GKx) c0m4.get()).A00().A00);
    }

    @Override // p000X.InterfaceC44577Kyx
    public void CDu() {
    }

    @Override // p000X.L6B
    public void CG0() {
        EW7 ew7 = this.A01;
        ew7.A1Z(EW7.A01(ew7));
    }

    @Override // p000X.InterfaceC44577Kyx
    public void Cah() {
        EW7 ew7 = this.A01;
        MontageViewerSwipeableMediaPickerView montageViewerSwipeableMediaPickerView = ew7.A06;
        if (montageViewerSwipeableMediaPickerView != null) {
            MontageViewerSwipeableMediaPickerContainerView montageViewerSwipeableMediaPickerContainerView = montageViewerSwipeableMediaPickerView.A04;
            ViewGroup.LayoutParams layoutParams = montageViewerSwipeableMediaPickerContainerView.getLayoutParams();
            if (layoutParams.height < MontageViewerSwipeableMediaPickerView.A00(montageViewerSwipeableMediaPickerView)) {
                layoutParams.height = MontageViewerSwipeableMediaPickerView.A00(montageViewerSwipeableMediaPickerView);
                montageViewerSwipeableMediaPickerContainerView.requestLayout();
            }
        }
        ew7.A1Y();
    }
}
