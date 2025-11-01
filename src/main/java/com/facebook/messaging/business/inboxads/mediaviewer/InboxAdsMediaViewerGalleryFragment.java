package com.facebook.messaging.business.inboxads.mediaviewer;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.messaging.business.inboxads.common.InboxAdsData;
import com.facebook.messaging.fullscreendialog.FullScreenDialogFragment;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC121995on;
import p000X.AbstractC1286864n;
import p000X.AbstractC165617oR;
import p000X.AbstractC1732086v;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22364AkP;
import p000X.AbstractC36436HSr;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass066;
import p000X.C0DE;
import p000X.C0DX;
import p000X.C0Js;
import p000X.C18M;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C36831iR;
import p000X.C37620Htt;
import p000X.C62112rg;
import p000X.ECF;
import p000X.ECJ;
import p000X.J7Z;
import p000X.JLS;
import p000X.K09;
import p000X.K38;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public class InboxAdsMediaViewerGalleryFragment extends FullScreenDialogFragment implements CallerContextable {
    public static final CallerContext A06 = CallerContext.A06(InboxAdsMediaViewerGalleryFragment.class);
    public FbUserSession A00;
    public InboxAdsData A01;
    public J7Z A02;
    public long A03;
    public C0Js A04;
    public final C36831iR A05 = (C36831iR) C272118f.A01(65892);

    @Override // com.facebook.messaging.fullscreendialog.FullScreenDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-557115400);
        super.onCreate(bundle);
        this.A00 = ECJ.A09(this);
        A0q(2, C0DE.A03(getContext(), R.attr._name_removed__res_0x7f0409e5, C01942._name_removed__res_0x7f1f04f1));
        this.A02 = (J7Z) AbstractC165617oR.A0l(this, 99189);
        this.A04 = (C0Js) C272118f.A01(65750);
        C0DX.A08(999852765, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(411868843);
        View viewA0C = ECF.A0C(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e02a0);
        C0DX.A08(-1996644154, iA02);
        return viewA0C;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(1986870075);
        super.onPause();
        C36831iR c36831iR = this.A05;
        AnonymousClass066.A00(this.A00);
        long jNow = this.A04.now() - this.A03;
        String str = AbstractC121995on.A00(this.A01).A0C;
        int i = AbstractC121995on.A00(this.A01).A01;
        C24750yX.A0G(str, 2);
        C62112rg c62112rgA0A = C18O.A0A(C36831iR.A00(c36831iR), C18M.A00(1406));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("client_token", str);
            c62112rgA0A.A6X("time_on_screen", Long.valueOf(jNow));
            c62112rgA0A.A69("ad_position", Integer.valueOf(i));
            c62112rgA0A.A7f("pigeon_reserved_keyword_module", "messenger_inbox_ads");
            c62112rgA0A.Beo();
        }
        C0DX.A08(329282150, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-189836903);
        super.onResume();
        this.A03 = this.A04.now();
        C0DX.A08(-1851448591, iA02);
    }

    @Override // com.facebook.messaging.fullscreendialog.FullScreenDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Bundle bundle2 = this.mArguments;
        AnonymousClass066.A00(bundle2);
        this.A01 = (InboxAdsData) bundle2.getParcelable("inbox_ads_data");
        int i = bundle2.getInt("inbox_ads_mediainfo_start_index");
        ViewPager viewPager = (ViewPager) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0a45);
        FbUserSession fbUserSession = this.A00;
        AnonymousClass066.A00(fbUserSession);
        ImmutableList immutableListA07 = this.A01.A07();
        JLS jls = new JLS(this);
        C37620Htt c37620Htt = new C37620Htt();
        c37620Htt.A00 = fbUserSession;
        c37620Htt.A02 = immutableListA07;
        c37620Htt.A01 = jls;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        viewPager.A0T(c37620Htt);
        viewPager.A0M(i);
        viewPager.A0U(new K38(viewPager, this, 0));
        viewPager.A0O(AbstractC93744aC.A05(this).getDimensionPixelSize(C01882._name_removed__res_0x7f19000e));
        View viewA07 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0db7);
        viewA07.measure(0, 0);
        Resources resourcesA05 = AbstractC93744aC.A05(this);
        ((TextView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0db8)).setMaxWidth(((((AbstractC1732086v.A01(getContext()) - (AbstractC36436HSr.A0A(resourcesA05) * 2)) - (resourcesA05.getDimensionPixelSize(C01882._name_removed__res_0x7f19000b) * 2)) - resourcesA05.getDimensionPixelSize(C01882._name_removed__res_0x7f19000e)) - viewA07.getMeasuredWidth()) - resourcesA05.getDimensionPixelSize(C01882._name_removed__res_0x7f190004));
        ((TextView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0db8)).setText(AbstractC121995on.A00(this.A01).A0B);
        AbstractC1286864n.A01(this.A01.A02(), AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0dbd), AbstractC22352AkD.A0G(AbstractC22364AkP.A0F()), A06);
        K09.A01(AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0dba), this, 39);
    }
}
