package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.ads.adcontext.MessengerAdContextView;
import com.facebook.messaging.business.ads.adcontext.MessengerAdsContextExtensionInputParams;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import redex.C$StoreFenceHelper;

/* renamed from: X.HxT, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37787HxT extends C62082rd implements InterfaceC30063E7a {
    public static final String __redex_internal_original_name = "MessengerAdsContextExtensionFragment";
    public ProgressBar A00;
    public FbUserSession A01;
    public MessengerAdContextView A02;
    public MessengerAdsContextExtensionInputParams A03;
    public InterfaceC44599KzJ A04;

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) throws Exception {
        this.A01 = ECJ.A09(this);
        if (bundle != null && bundle.containsKey("threadKey") && bundle.containsKey("adId")) {
            ThreadKey threadKeyA0Q = ThreadKey.A0Q(bundle.getString("threadKey"), true);
            String string = bundle.getString("adId");
            MessengerAdsContextExtensionInputParams messengerAdsContextExtensionInputParams = new MessengerAdsContextExtensionInputParams();
            messengerAdsContextExtensionInputParams.A00 = threadKeyA0Q;
            messengerAdsContextExtensionInputParams.A01 = string;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A03 = messengerAdsContextExtensionInputParams;
        }
    }

    public void A1X(Context context) throws Resources.NotFoundException {
        C23061AwO c23061AwOA04 = ((C93784aG) AbstractC272018e.A05(68401)).A04(context);
        c23061AwOA04.A0P(context.getResources().getString(2132017942));
        c23061AwOA04.A0J(context.getResources().getString(2132017941));
        c23061AwOA04.A0G(DialogInterfaceOnClickListenerC42096JvP.A00(this, 6), context.getResources().getString(2132017943));
        c23061AwOA04.A03();
        InterfaceC44599KzJ interfaceC44599KzJ = this.A04;
        if (interfaceC44599KzJ != null) {
            interfaceC44599KzJ.AOh(null, C0RG.A05);
        }
    }

    @Override // p000X.InterfaceC30063E7a
    public void Cwr(InterfaceC44599KzJ interfaceC44599KzJ) {
        this.A04 = interfaceC44599KzJ;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1204460879);
        View viewA0C = ECF.A0C(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e0055);
        C0DX.A08(561949409, iA02);
        return viewA0C;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(1052565018);
        super.onDestroy();
        AbstractC36439HSu.A0b(((JLP) AbstractC272018e.A05(114995)).A00).A02();
        C0DX.A08(-1739311595, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        MessengerAdsContextExtensionInputParams messengerAdsContextExtensionInputParams = this.A03;
        if (messengerAdsContextExtensionInputParams != null && messengerAdsContextExtensionInputParams.A00 != null && !TextUtils.isEmpty(messengerAdsContextExtensionInputParams.A01)) {
            bundle.putString("threadKey", this.A03.A00.toString());
            bundle.putString("adId", this.A03.A01);
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        super.onViewCreated(view, bundle);
        this.A00 = (ProgressBar) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0094);
        MessengerAdContextView messengerAdContextView = (MessengerAdContextView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b00cd);
        this.A02 = messengerAdContextView;
        MessengerAdsContextExtensionInputParams messengerAdsContextExtensionInputParams = this.A03;
        FbUserSession fbUserSession = this.A01;
        messengerAdContextView.A02 = messengerAdsContextExtensionInputParams;
        messengerAdContextView.A00 = fbUserSession;
        Context context = view.getContext();
        if (context != null) {
            if (messengerAdsContextExtensionInputParams == null || messengerAdsContextExtensionInputParams.A01 == null || messengerAdsContextExtensionInputParams.A00 == null) {
                A1X(context);
                return;
            }
            JLP jlp = (JLP) AbstractC272018e.A05(114995);
            FbUserSession fbUserSession2 = this.A01;
            AnonymousClass066.A00(fbUserSession2);
            MessengerAdsContextExtensionInputParams messengerAdsContextExtensionInputParams2 = this.A03;
            String str = messengerAdsContextExtensionInputParams2.A01;
            String string = messengerAdsContextExtensionInputParams2.A00.toString();
            JW5 jw5 = new JW5(context, this);
            C58472je c58472jeA0H = AbstractC22352AkD.A0H(1);
            c58472jeA0H.A0A("ad_id", str);
            c58472jeA0H.A0A("thread_id", string);
            K8I k8i = new K8I();
            k8i.A01.A01(c58472jeA0H, ECE.A00(198));
            C37787HxT c37787HxT = jw5.A01;
            c37787HxT.A00.setVisibility(0);
            c37787HxT.A02.setVisibility(8);
            AbstractC36439HSu.A0b(jlp.A00).A08(new C37820Hy2(jw5, jlp, 2), AnonymousClass001.A0Z(c58472jeA0H, "MessengerAdContextFetcher", AnonymousClass001.A0k()), new CallableC36777Hd7(1, jlp, fbUserSession2, k8i));
        }
    }
}
