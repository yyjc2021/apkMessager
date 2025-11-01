package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.composer.MontageComposerActivity;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.messaging.montage.composer.plugins.fbstorieseditor.impl.MontageFbStoriesEditorLauncherImpl;
import com.facebook.messaging.montage.viewer.swipeablemediapicker.MontageViewerSwipeableMediaPickerContainerView;
import com.facebook.messaging.montage.viewer.swipeablemediapicker.MontageViewerSwipeableMediaPickerView;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.widget.text.BetterTextView;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.Gmu */
/* loaded from: classes7.dex */
public final class C35209Gmu implements L6B {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ EW9 A01;

    public C35209Gmu(FbUserSession fbUserSession, EW9 ew9) {
        this.A01 = ew9;
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC44577Kyx
    public void BvF() {
        EW9 ew9 = this.A01;
        MontageViewerSwipeableMediaPickerView montageViewerSwipeableMediaPickerView = ew9.A0C;
        if (montageViewerSwipeableMediaPickerView != null) {
            if (ew9.A06 == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            montageViewerSwipeableMediaPickerView.A0W(true);
        }
    }

    @Override // p000X.InterfaceC44577Kyx
    public void CAe(MediaResource mediaResource) {
        EW9 ew9 = this.A01;
        ew9.onPause();
        Context context = ew9.getContext();
        if (context != null) {
            JYW jywA00 = JYW.A00(this.A00);
            if (jywA00.A02(context) && jywA00.A01()) {
                Uri uri = mediaResource.A0G;
                String str = ew9.A0H;
                if (str == null) {
                    throw AnonymousClass001.A0O();
                }
                HCN hcn = new HCN(ew9, mediaResource);
                C34072G3i c34072G3i = jywA00.A00.A00;
                AtomicInteger atomicIntegerA15 = C18N.A15();
                C1YE c1ye = c34072G3i.A03;
                c1ye.A05(AbstractC36434HSp.A00(117), "onOpenMontageEditorFromEndCard");
                try {
                    if (C34072G3i.A00(c34072G3i)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04(AbstractC36434HSp.A00(50), "onOpenMontageEditorFromEndCard");
                        try {
                            try {
                                MontageFbStoriesEditorLauncherImpl montageFbStoriesEditorLauncherImpl = c34072G3i.A02;
                                C24750yX.A0G(uri, 0);
                                MontageFbStoriesEditorLauncherImpl.A00(context, montageFbStoriesEditorLauncherImpl.A00, new RunnableC36076HDs(context, uri, str), hcn, str);
                                C18P.A18(c1ye);
                            } catch (Exception e) {
                                throw e;
                            }
                        } catch (Throwable th) {
                            C18P.A18(c1ye);
                            throw th;
                        }
                    }
                } finally {
                    c1ye.A00();
                }
            } else {
                NavigationTrigger navigationTriggerA03 = NavigationTrigger.A03("messenger_montage_end_card");
                MontageComposerFragmentParams montageComposerFragmentParamsA03 = AbstractC147896v0.A03(C6HV.A0S, mediaResource, ew9.A0H);
                if (ew9.getContext() != null) {
                    AbstractC10200Or.A04(MontageComposerActivity.A1A(ew9.requireContext(), montageComposerFragmentParamsA03, navigationTriggerA03), ew9, 102);
                }
            }
            ((C34194GBx) C273418w.A0D(ew9.A0U)).A00(Pih.THUMBNAIL, ew9.A0H, "gallery", EW9.A01(ew9));
        }
    }

    @Override // p000X.InterfaceC44577Kyx
    public void CCX() {
    }

    @Override // p000X.InterfaceC44577Kyx
    public void CDu() {
        EW9 ew9 = this.A01;
        Context context = ew9.getContext();
        if (context != null) {
            if (ew9.A06 == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            if (C18N.A1X(C1CO.A03(), 72340842839021548L)) {
                return;
            }
            View view = ew9.A03;
            if (view != null) {
                view.setVisibility(0);
            }
            AbstractC93754aD.A17(ew9.A0D);
            BetterTextView betterTextView = ew9.A0G;
            if (betterTextView != null) {
                betterTextView.setText(2132027271);
            }
            View view2 = ew9.A02;
            ViewGroup.LayoutParams layoutParams = view2 != null ? view2.getLayoutParams() : null;
            C24750yX.A0K(layoutParams, AbstractC165597oP.A00(9));
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            Resources resources = context.getResources();
            ((ViewGroup.LayoutParams) marginLayoutParams).height = resources.getDimensionPixelOffset(C01882._name_removed__res_0x7f190042);
            marginLayoutParams.topMargin = resources.getDimensionPixelOffset(C01882._name_removed__res_0x7f190092);
            View view3 = ew9.A02;
            if (view3 != null) {
                view3.setLayoutParams(marginLayoutParams);
            }
        }
    }

    @Override // p000X.L6B
    public void CG0() {
        EW9 ew9 = this.A01;
        ew9.A1Y(EW9.A02(ew9));
    }

    @Override // p000X.InterfaceC44577Kyx
    public void Cah() {
        EW9 ew9 = this.A01;
        MontageViewerSwipeableMediaPickerView montageViewerSwipeableMediaPickerView = ew9.A0C;
        if (montageViewerSwipeableMediaPickerView != null) {
            MontageViewerSwipeableMediaPickerContainerView montageViewerSwipeableMediaPickerContainerView = montageViewerSwipeableMediaPickerView.A04;
            ViewGroup.LayoutParams layoutParams = montageViewerSwipeableMediaPickerContainerView.getLayoutParams();
            if (layoutParams.height < MontageViewerSwipeableMediaPickerView.A00(montageViewerSwipeableMediaPickerView)) {
                layoutParams.height = MontageViewerSwipeableMediaPickerView.A00(montageViewerSwipeableMediaPickerView);
                montageViewerSwipeableMediaPickerContainerView.requestLayout();
            }
        }
        ew9.A0I = "composer_navigation";
        ew9.A1X();
    }
}
