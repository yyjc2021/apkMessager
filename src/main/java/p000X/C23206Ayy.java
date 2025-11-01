package p000X;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.android.maps.model.LatLng;
import com.facebook.locationsharing.core.models.MultiLocationDirectionViewModel;
import com.facebook.messaging.livelocation.staticmultilocationmap.LocationMultiLocationMapCardDialogFragment;
import com.meta.metaai.imagine.canvas.viewmodel.InspirationViewModel;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ayy */
/* loaded from: classes6.dex */
public final class C23206Ayy extends AbstractC89334Eq {

    /* renamed from: $t */
    public final int f1049$t;
    public final Object A00;
    public final Object A01;

    public C23206Ayy(Object obj, Object obj2, int i) {
        this.f1049$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // p000X.AbstractC89334Eq
    public void A06(RecyclerView recyclerView, int i) {
        View viewA07;
        switch (this.f1049$t) {
            case 0:
                C24750yX.A0G(recyclerView, 0);
                if (i == 0 && (viewA07 = ((AbstractC36968HgI) this.A00).A07(recyclerView.A0K)) != null) {
                    LocationMultiLocationMapCardDialogFragment locationMultiLocationMapCardDialogFragment = (LocationMultiLocationMapCardDialogFragment) this.A01;
                    int iA04 = RecyclerView.A04(viewA07);
                    if (iA04 != -1) {
                        MultiLocationDirectionViewModel multiLocationDirectionViewModel = (MultiLocationDirectionViewModel) locationMultiLocationMapCardDialogFragment.A04.get(iA04);
                        LocationMultiLocationMapCardDialogFragment.A06(new LatLng(multiLocationDirectionViewModel.A00, multiLocationDirectionViewModel.A01), locationMultiLocationMapCardDialogFragment);
                        break;
                    }
                }
                break;
            case 2:
                InterfaceC30165EAz interfaceC30165EAz = ((C24838BmF) this.A01).A05;
                if (i != 0) {
                    interfaceC30165EAz.Cel(AbstractC22360AkL.A1X((C1075453g) this.A00));
                    break;
                } else {
                    interfaceC30165EAz.Cem();
                    ((C1075453g) this.A00).A01(C18N.A0g());
                    break;
                }
            case 3:
                if (i == 0) {
                    InspirationViewModel inspirationViewModel = ((C38524IOr) this.A01).A02;
                    String str = ((C39478Iph) ((AbstractC40180J3u) this.A00)).A00.A06;
                    C42798KLv c42798KLv = new C42798KLv();
                    c42798KLv.A00 = str;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    inspirationViewModel.A05(c42798KLv);
                    break;
                }
                break;
        }
    }

    @Override // p000X.AbstractC89334Eq
    public void A07(RecyclerView recyclerView, int i, int i2) {
        switch (this.f1049$t) {
            case 1:
                C24750yX.A0G(recyclerView, 0);
                AbstractC882949k abstractC882949k = recyclerView.A0K;
                C24750yX.A0K(abstractC882949k, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                int iA1r = ((LinearLayoutManager) abstractC882949k).A1r();
                if (iA1r != -1) {
                    ((C2JG) this.A00).A03(AbstractC22354AkF.A0y(AbstractC22358AkJ.A0O(), C0RG.A06, ((BQT) AbstractC22352AkD.A0o(((BTS) this.A01).A00, iA1r)).A02));
                    break;
                }
                break;
            case 2:
                if (AbstractC22360AkL.A1X((C1075453g) this.A00)) {
                    ((C24838BmF) this.A01).A05.Cek();
                    break;
                }
                break;
        }
    }
}
