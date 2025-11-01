package p000X;

import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import com.facebook.messaging.aibot.digest.p023ui.composer.MetaAiDigestComposerLayout;
import com.facebook.messaging.groups.create.model.CreateGroupFragmentParams;
import com.facebook.messaging.montage.viewer.reaction.MontageViewerReactionsOverlayView;
import com.facebook.messaging.montage.widget.tile.MontageTileView;
import com.facebook.orca.R;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.H5e */
/* loaded from: classes7.dex */
public final class C35866H5e implements InterfaceC76003eL {

    /* renamed from: $t */
    public final int f2014$t;
    public final Object A00;

    @NeverInline
    public C35866H5e(Object obj, int i) {
        this.f2014$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC76003eL
    public /* bridge */ /* synthetic */ void C98(View view) {
        MontageViewerReactionsOverlayView montageViewerReactionsOverlayView;
        HN8 hn8;
        switch (this.f2014$t) {
            case 0:
                montageViewerReactionsOverlayView = (MontageViewerReactionsOverlayView) view;
                C24750yX.A0G(montageViewerReactionsOverlayView, 0);
                hn8 = ((MetaAiDigestComposerLayout) this.A00).A0J;
                C24750yX.A0G(hn8, 0);
                break;
            case 1:
                C32398FFm c32398FFm = (C32398FFm) this.A00;
                MontageTileView montageTileView = (MontageTileView) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b0eb8);
                c32398FFm.A0C = montageTileView;
                ViewOnClickListenerC34510Gai.A01(montageTileView, this, 37);
                return;
            case 2:
                EVq eVq = (EVq) this.A00;
                Toolbar toolbar = (Toolbar) AbstractC22352AkD.A07(eVq, R.id._name_removed__res_0x7f0b099c);
                eVq.A04 = toolbar;
                toolbar.setMinimumHeight(toolbar.getHeight());
                Resources resources = eVq.A04.getContext().getResources();
                eVq.A04.setElevation(resources.getDimension(2132344832));
                C1YA c1ya = (C1YA) C272118f.A01(67656);
                CreateGroupFragmentParams createGroupFragmentParams = eVq.A0C;
                if (createGroupFragmentParams.A0L) {
                    eVq.A04.A0S(resources.getString(c1ya.A00() ? 2132027080 : 2132027079));
                } else {
                    eVq.A04.A0S(resources.getString(ECG.A1X(createGroupFragmentParams) ? 2132027077 : 2132027082));
                    eVq.A04.A0R(resources.getString(2132017999));
                }
                ViewOnClickListenerC34510Gai viewOnClickListenerC34510GaiA00 = ViewOnClickListenerC34510Gai.A00(eVq, 44);
                eVq.A01 = viewOnClickListenerC34510GaiA00;
                eVq.A04.A0P(viewOnClickListenerC34510GaiA00);
                eVq.A04.A0J(R.menu._name_removed__res_0x7f0f000b);
                eVq.A00 = eVq.A04.A0F().findItem(R.id._name_removed__res_0x7f0b173a);
                C27462CvW c27462CvW = eVq.A0G;
                AnonymousClass066.A00(eVq.A05);
                c27462CvW.A00(eVq.getContext(), eVq.A00);
                eVq.A04.A0K = new C34542GbF(eVq, 0);
                SearchView searchView = (SearchView) AbstractC22352AkD.A07(eVq, R.id._name_removed__res_0x7f0b1730);
                eVq.A03 = searchView;
                searchView.setQueryHint(eVq.getString(2132027081));
                eVq.A03.mOnQueryTextFocusChangeListener = new HV2(eVq, 1);
                if (AbstractC93744aC.A1S(eVq)) {
                    eVq.A03.setVisibility(0);
                    eVq.A03.onActionViewExpanded();
                    eVq.A00.setVisible(false);
                    eVq.A03.requestFocus();
                    eVq.A03.clearFocus();
                    return;
                }
                return;
            case 3:
                ViewOnClickListenerC34510Gai.A01(view, this.A00, 70);
                return;
            case 4:
                final EGJ egj = (EGJ) this.A00;
                montageViewerReactionsOverlayView = (MontageViewerReactionsOverlayView) view;
                hn8 = new HN8() { // from class: X.Gms
                    @Override // p000X.HN8
                    public final void CO0() {
                        EGJ egj2 = egj;
                        egj2.A12 = false;
                        EGJ.A0n(egj2);
                    }
                };
                break;
            default:
                C24750yX.A0G(view, 0);
                ((EI4) this.A00).A00 = (TextView) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b16b1);
                return;
        }
        montageViewerReactionsOverlayView.A00 = hn8;
    }
}
