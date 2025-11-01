package com.facebook.messaging.business.inboxads.postclick.fragment;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Insets;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.business.inboxads.common.InboxAdsData;
import com.facebook.messaging.business.inboxads.common.InboxAdsItem;
import com.facebook.messaging.business.inboxads.postclick.fragment.InboxAdsPostClickFragment;
import com.facebook.messaging.business.inboxads.renderstate.InboxAdsPostclickRenderState;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import p000X.AbstractC121995on;
import p000X.AbstractC165617oR;
import p000X.AbstractC36438HSt;
import p000X.AbstractC48312Ay;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.AnonymousClass066;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C0X0;
import p000X.C120365lq;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1C7;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C273418w;
import p000X.C27801Bb;
import p000X.C35301fk;
import p000X.C36452HTm;
import p000X.C36831iR;
import p000X.C40985JaF;
import p000X.C41570Jjm;
import p000X.C4KZ;
import p000X.C62112rg;
import p000X.C70133Jl;
import p000X.DialogInterfaceOnKeyListenerC42108Jvb;
import p000X.ECJ;
import p000X.EnumC105054wK;
import p000X.J6C;
import p000X.JRX;
import p000X.JUN;
import p000X.JUX;
import p000X.JVC;
import p000X.JVD;
import p000X.JWU;
import p000X.K4T;

/* loaded from: classes8.dex */
public class InboxAdsPostClickFragment extends AbstractC48312Ay {
    public FbUserSession A00;
    public C0M4 A01;
    public LithoView A02;
    public InboxAdsItem A03;
    public C120365lq A04;
    public InboxAdsPostclickRenderState A05;
    public final C0M4 A07 = new C27801Bb(this, 131209);
    public final C0M4 A09 = C271918d.A00(115246);
    public final C0M4 A08 = new C271918d(this, 99064);
    public final C0M4 A0C = new C271918d(this, 115221);
    public final C0M4 A06 = new C271918d(this, 115243);
    public final C0M4 A0A = C271918d.A00(115247);
    public final C0M4 A0B = C271918d.A00(115372);

    public static /* synthetic */ WindowInsets A06(View view, WindowInsets windowInsets) {
        Insets insets = windowInsets.getInsets(WindowInsets.Type.systemBars());
        view.setPadding(insets.left, insets.top, insets.right, insets.bottom);
        return WindowInsets.CONSUMED;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0062  */
    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onCreate(Bundle bundle) {
        Parcelable parcelable;
        int i;
        InboxAdsItem inboxAdsItem;
        int iA02 = C0DX.A02(-901104483);
        this.A00 = ECJ.A09(this);
        Context contextRequireContext = requireContext();
        if (bundle != null && C18N.A1X(C1CO.A08(), 36316787466055312L)) {
            bundle = ((C70133Jl) this.A0B.get()).A00(contextRequireContext, bundle);
        }
        super.onCreate(bundle);
        this.A01 = C271818c.A00(115248);
        A0q(2, C01942._name_removed__res_0x7f1f04f2);
        if (!C18N.A1X(C1CO.A08(), 36316787466055312L)) {
            Bundle bundle2 = this.mArguments;
            AnonymousClass066.A00(bundle2);
            parcelable = bundle2.getParcelable("data");
        } else {
            if (bundle == null || !bundle.containsKey("data")) {
                Bundle bundle3 = this.mArguments;
                AnonymousClass066.A00(bundle3);
                inboxAdsItem = (InboxAdsItem) bundle3.getParcelable("data");
                if (inboxAdsItem != null) {
                    Bundle bundle4 = this.mArguments;
                    bundle4.remove("data");
                    setArguments(bundle4);
                    if (inboxAdsItem == null) {
                        this.A03 = inboxAdsItem;
                        Bundle bundle5 = this.mArguments;
                        AnonymousClass066.A00(bundle5);
                        InboxAdsPostclickRenderState inboxAdsPostclickRenderState = (InboxAdsPostclickRenderState) bundle5.getParcelable("renderState");
                        this.A05 = inboxAdsPostclickRenderState;
                        AnonymousClass066.A00(inboxAdsPostclickRenderState);
                        C0M4 c0m4 = this.A09;
                        JUN jun = (JUN) c0m4.get();
                        InboxAdsData inboxAdsData = this.A03.A00;
                        jun.A01 = getContext();
                        jun.A02 = inboxAdsData;
                        jun.A03 = false;
                        jun.A05 = AnonymousClass001.A0x();
                        jun.A06 = AnonymousClass001.A0x();
                        C0M4 c0m42 = this.A0C;
                        J6C j6c = (J6C) c0m42.get();
                        Context context = getContext();
                        C0X0 c0x0 = this.mFragmentManager;
                        InboxAdsData inboxAdsData2 = this.A03.A00;
                        JVC jvc = new JVC(this);
                        j6c.A00 = context;
                        j6c.A01 = c0x0;
                        j6c.A06 = inboxAdsData2;
                        j6c.A07 = jvc;
                        JUX jux = (JUX) this.A06.get();
                        InboxAdsData inboxAdsData3 = this.A03.A00;
                        InboxAdsPostclickRenderState inboxAdsPostclickRenderState2 = this.A05;
                        J6C j6c2 = (J6C) c0m42.get();
                        FbUserSession fbUserSession = this.A00;
                        AnonymousClass066.A00(fbUserSession);
                        C40985JaF c40985JaF = new C40985JaF(fbUserSession, new C41570Jjm(j6c2), j6c2);
                        JVD jvd = new JVD((JUN) c0m4.get());
                        FbUserSession fbUserSession2 = this.A00;
                        jux.A09 = this;
                        jux.A04 = inboxAdsData3;
                        jux.A07 = inboxAdsPostclickRenderState2;
                        jux.A08 = new C36452HTm(fbUserSession2, jux, 0);
                        ((C35301fk) C1C7.A03(jux.A02, fbUserSession2, 68397)).A00(jux.A08);
                        jux.A05 = c40985JaF;
                        jux.A06 = jvd;
                        JRX jrx = (JRX) this.A0A.get();
                        InboxAdsData inboxAdsData4 = this.A03.A00;
                        FbUserSession fbUserSession3 = this.A00;
                        jrx.A01 = AnonymousClass001.A1S(AbstractC121995on.A00(inboxAdsData4).A06);
                        jrx.A00 = fbUserSession3;
                        i = 1258228755;
                    }
                    C0DX.A08(i, iA02);
                }
                i = -501614861;
                C0DX.A08(i, iA02);
            }
            parcelable = bundle.getParcelable("data");
        }
        inboxAdsItem = (InboxAdsItem) parcelable;
        if (inboxAdsItem == null) {
            i = -501614861;
        }
        C0DX.A08(i, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1805792484);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        final View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e02a2, viewGroup);
        this.A02 = (LithoView) viewInflate.requireViewById(R.id._name_removed__res_0x7f0b11e7);
        Dialog dialog = this.mDialog;
        if (dialog != null) {
            dialog.setOnKeyListener(new DialogInterfaceOnKeyListenerC42108Jvb(this, 1));
            if (dialog.getWindow() != null && this.A05.A07) {
                dialog.getWindow().setSoftInputMode(2);
                dialog.getWindow().setSoftInputMode(16);
            }
            if (Build.VERSION.SDK_INT >= 35 && requireContext().getApplicationInfo().targetSdkVersion >= 35) {
                viewInflate.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: X.Jz4
                    @Override // android.view.View.OnApplyWindowInsetsListener
                    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                        return InboxAdsPostClickFragment.A06(viewInflate, windowInsets);
                    }
                });
            }
        }
        JUX jux = (JUX) this.A06.get();
        FbUserSession fbUserSession = this.A00;
        AnonymousClass066.A00(fbUserSession);
        jux.A03 = this.A02;
        JUX.A00(fbUserSession, jux);
        C0DX.A08(585597346, iA02);
        return viewInflate;
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-2102544610);
        JUX jux = (JUX) this.A06.get();
        FbUserSession fbUserSession = this.A00;
        AnonymousClass066.A00(fbUserSession);
        jux.A05 = null;
        C35301fk c35301fk = (C35301fk) C1C7.A03(jux.A02, fbUserSession, 68397);
        C4KZ c4kz = jux.A08;
        Preconditions.checkNotNull(c4kz);
        c35301fk.A01(c4kz);
        jux.A08 = null;
        jux.A03 = null;
        jux.A09 = null;
        J6C j6c = (J6C) this.A0C.get();
        j6c.A07 = null;
        j6c.A01 = null;
        j6c.A00 = null;
        K4T k4t = (K4T) ((JRX) this.A0A.get()).A02.get();
        synchronized (k4t) {
            k4t.A01 = 0;
        }
        this.A04 = null;
        super.onDestroy();
        C0DX.A08(2026004356, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        String str;
        int iA02 = C0DX.A02(-1818873758);
        JUN jun = (JUN) this.A09.get();
        AnonymousClass066.A00(this.A00);
        C36831iR c36831iR = (C36831iR) jun.A08.get();
        InboxAdsData inboxAdsData = jun.A02;
        long jA0E = C18P.A0E(jun.A07) - jun.A00;
        Integer num = jun.A04;
        ArrayList arrayListA0v = AnonymousClass001.A0v(jun.A05);
        ArrayList arrayListA0v2 = AnonymousClass001.A0v(jun.A06);
        boolean zBooleanValue = jun.A03.booleanValue();
        Context context = jun.A01;
        Preconditions.checkNotNull(context);
        int i = AbstractC165617oR.A0A(context).screenWidthDp;
        int i2 = AbstractC165617oR.A0A(jun.A01).screenHeightDp;
        C18P.A1J(inboxAdsData, num);
        C62112rg c62112rgA0A = C18O.A0A(C36831iR.A00(c36831iR), C18M.A00(1410));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A6X("ad_position", C18N.A0l(AbstractC121995on.A00(inboxAdsData).A01));
            c62112rgA0A.A7f("client_token", inboxAdsData.A0F);
            c62112rgA0A.A6X("time_on_screen", Long.valueOf(jA0E));
            switch (num.intValue()) {
                case 0:
                    str = "AD_CLICK";
                    break;
                case 1:
                    str = "CLOSE";
                    break;
                case 2:
                    str = "HIDE";
                    break;
                default:
                    str = "PAUSE";
                    break;
            }
            c62112rgA0A.A7f("exit_reason", str);
            C273418w.A0G(c36831iR.A03);
            C24750yX.A0C(inboxAdsData.A07());
            c62112rgA0A.A0J(C18M.A00(541));
            c62112rgA0A.A7u("postclick_visible_first_render", arrayListA0v);
            c62112rgA0A.A7u("postclick_visible_during_session", arrayListA0v2);
            c62112rgA0A.A5N("postclick_user_did_scroll", Boolean.valueOf(zBooleanValue));
            c62112rgA0A.A6X("device_screen_height", C18N.A0l(i2));
            c62112rgA0A.A6X("device_screen_width", C18N.A0l(i));
            c62112rgA0A.Beo();
        }
        JRX jrx = (JRX) this.A0A.get();
        EnumC105054wK enumC105054wK = EnumC105054wK.A2g;
        if (jrx.A01) {
            ((K4T) jrx.A02.get()).A00(enumC105054wK);
        }
        if (this.A03 != null) {
            JWU jwuA0k = AbstractC36438HSt.A0k(this);
            String str2 = this.A03.A00.A0F;
            if (jwuA0k.A00 != 0 && (str2 == null || str2.equals(jwuA0k.A01))) {
                AbstractC93744aC.A0O(jwuA0k.A02).flowEndSuccess(jwuA0k.A00);
                jwuA0k.A00 = 0L;
            }
        }
        super.onPause();
        C0DX.A08(2013404272, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-2051778484);
        super.onResume();
        JUN jun = (JUN) this.A09.get();
        jun.A04 = C0RG.A0N;
        jun.A00 = C18P.A0E(jun.A07);
        if (this.A03 != null) {
            AbstractC36438HSt.A0k(this).A00("postclick_render_complete", this.A03.A00.A0F);
        }
        C0DX.A08(-1663116522, iA02);
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        if (C18N.A1X(C1CO.A08(), 36316787466055312L)) {
            bundle.putParcelable("data", this.A03);
            ((C70133Jl) this.A0B.get()).A01(requireContext(), bundle, "data");
        }
        super.onSaveInstanceState(bundle);
    }
}
