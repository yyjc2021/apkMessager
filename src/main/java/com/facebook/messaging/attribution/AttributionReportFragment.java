package com.facebook.messaging.attribution;

import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.webview.FacebookWebViewDoNotUse;
import com.facebook.widget.listview.EmptyListViewItem;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22352AkD;
import p000X.AbstractC272018e;
import p000X.AbstractC48312Ay;
import p000X.AbstractC93724aA;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.LJE;
import p000X.NLN;
import p000X.SXZ;

/* loaded from: classes9.dex */
public final class AttributionReportFragment extends AbstractC48312Ay {
    public FacebookWebViewDoNotUse A00;
    public EmptyListViewItem A01;
    public NLN A02;
    public String A03;
    public final C273418w A04 = AbstractC165607oQ.A0O();

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(1271028574);
        super.onCreate(bundle);
        this.A02 = (NLN) AbstractC272018e.A05(101184);
        String string = requireArguments().getString(AbstractC93724aA.A00(30));
        if (string == null) {
            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
            C0DX.A08(19278748, iA02);
            throw illegalStateExceptionA0O;
        }
        this.A03 = string;
        A0q(0, C01942._name_removed__res_0x7f1f0510);
        C0DX.A08(760040523, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-856768432);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e0080, viewGroup, false);
        C0DX.A08(665708227, iA02);
        return viewInflate;
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A00 = (FacebookWebViewDoNotUse) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b1892);
        EmptyListViewItem emptyListViewItem = (EmptyListViewItem) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b07a9);
        this.A01 = emptyListViewItem;
        if (emptyListViewItem != null) {
            emptyListViewItem.A0G(true);
        }
        EmptyListViewItem emptyListViewItem2 = this.A01;
        if (emptyListViewItem2 != null) {
            emptyListViewItem2.A0E(2132023201);
        }
        Uri uriA0G = AbstractC93734aB.A0G(StringFormatUtil.formatStrLocaleSafe(AbstractC93724aA.A00(1198), this.A03, SXZ.A0E, "messenger"));
        FacebookWebViewDoNotUse facebookWebViewDoNotUse = this.A00;
        if (facebookWebViewDoNotUse != null) {
            facebookWebViewDoNotUse.setWebViewClient(new LJE(this, 2));
        }
        FacebookWebViewDoNotUse facebookWebViewDoNotUse2 = this.A00;
        if (facebookWebViewDoNotUse2 != null) {
            NLN nln = this.A02;
            if (nln == null) {
                C24750yX.A0O("secureWebViewHelper");
                throw C0RU.createAndThrow();
            }
            nln.A01(facebookWebViewDoNotUse2, uriA0G.toString());
        }
    }
}
