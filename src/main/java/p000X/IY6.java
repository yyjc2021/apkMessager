package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ProgressBar;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.listview.BetterListView;
import com.google.common.util.concurrent.ListenableFuture;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IY6 extends AbstractC37746Hwm {
    public static final String __redex_internal_original_name = "CommerceOrderHistoryFragment";
    public ProgressBar A00;
    public ProgressBar A01;
    public C37276HmH A02;
    public J6N A03;
    public JVB A04;
    public BetterListView A05;
    public String A06;
    public FbUserSession A07;
    public final C0M4 A08 = AbstractC36439HSu.A0Q();

    public static void A02(IY6 iy6, String str) {
        String strA0t;
        J6N j6n = iy6.A03;
        AnonymousClass066.A00(j6n);
        C58462jc c58462jc = j6n.A01;
        if (c58462jc == null || AbstractC22353AkE.A1Y(c58462jc)) {
            if (iy6.A02.isEmpty()) {
                iy6.A01.setVisibility(0);
            } else if (iy6.A05.getFooterViewsCount() == 0) {
                iy6.A05.addFooterView(iy6.A00);
            }
            J6N j6n2 = iy6.A03;
            AnonymousClass066.A00(j6n2);
            FbUserSession fbUserSession = iy6.A07;
            AnonymousClass066.A00(fbUserSession);
            if (j6n2.A07 == null) {
                C64352vo c64352voA00 = C64352vo.A00(23);
                c64352voA00.A05(str, AbstractC165597oP.A00(MapboxConstants.ANIMATION_DURATION_SHORT));
                c64352voA00.A05("10", "receipt_count");
                c64352voA00.A05(AbstractC36436HSr.A0m(), "item_count");
                C58462jc c58462jc2 = j6n2.A01;
                if (c58462jc2 != null && AbstractC22353AkE.A1Y(c58462jc2) && (strA0t = c58462jc2.A0t(-77796550)) != null) {
                    c64352voA00.A05(strA0t, "receipt_after_cursor");
                }
                C84793wt c84793wtA00 = C84793wt.A00(c64352voA00);
                c84793wtA00.A0C(120L);
                c84793wtA00.A0B(120L);
                long jNow = j6n2.A00.now();
                j6n2.A02.get();
                C85303yD c85303yDA0A = ECG.A0A(fbUserSession, c84793wtA00);
                j6n2.A07 = c85303yDA0A;
                C1E6.A0E(new KJK(0, jNow, fbUserSession, j6n2), c85303yDA0A, j6n2.A08);
            }
        }
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A07 = ECJ.A09(this);
        this.A03 = (J6N) AbstractC165617oR.A0l(this, 115647);
    }

    @Override // androidx.fragment.app.Fragment, p000X.C0LR
    public Context getContext() {
        Context context = super.getContext();
        AnonymousClass066.A00(context);
        return context;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(271857534);
        View viewA0C = ECF.A0C(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e056c);
        C0DX.A08(-428061956, iA02);
        return viewA0C;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(-216336547);
        super.onPause();
        J6N j6n = this.A03;
        AnonymousClass066.A00(j6n);
        ListenableFuture listenableFuture = j6n.A07;
        if (listenableFuture != null) {
            listenableFuture.cancel(true);
            j6n.A07 = null;
        }
        C0DX.A08(-1799566223, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.A01 = (ProgressBar) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0cb1);
        this.A05 = (BetterListView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b102c);
        ProgressBar progressBar = (ProgressBar) ECF.A0C(LayoutInflater.from(getContext()), this.A05, C01932._name_removed__res_0x7f1e056d);
        this.A00 = progressBar;
        this.A05.addFooterView(progressBar);
        FbUserSession fbUserSession = this.A07;
        AnonymousClass066.A00(fbUserSession);
        Context context = getContext();
        C37276HmH c37276HmH = new C37276HmH();
        c37276HmH.A02 = AnonymousClass001.A0t();
        c37276HmH.A01 = fbUserSession;
        c37276HmH.A00 = context;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = c37276HmH;
        this.A05.setAdapter((ListAdapter) c37276HmH);
        this.A05.removeFooterView(this.A00);
        this.A05.setOnItemClickListener(new K1H(this, 2));
        this.A05.A04(new C48843Nbu(this, 1));
        J6N j6n = this.A03;
        AnonymousClass066.A00(j6n);
        j6n.A06 = new JLR(this);
        String str = this.A06;
        if (str != null) {
            A02(this, str);
        }
    }
}
