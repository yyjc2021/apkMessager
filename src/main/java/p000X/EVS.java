package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbui.widget.facepile.FacepileView;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$layout.C01932;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EVS extends C62082rd {
    public static final String __redex_internal_original_name = "InstallFb4aInterstitialFragment";
    public C36051h5 A00;
    public C36051h5 A01;
    public C32664FUo A02;
    public ImmutableList A03;
    public ImmutableList A04;
    public FbUserSession A05;
    public final C0M4 A06 = C271818c.A00(99344);

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A05 = ECJ.A09(this);
        Bundle bundle2 = this.mArguments;
        AnonymousClass066.A00(bundle2);
        String string = bundle2.getString("extra_user_id");
        AnonymousClass066.A00(string);
        C0M4 c0m4 = this.A06;
        c0m4.get();
        C36051h5 c36051h5A01 = C36021h2.A01(10);
        this.A01 = c36051h5A01;
        c36051h5A01.A01 = new C34692Gdk(this, 6);
        C36021h2 c36021h2 = (C36021h2) c0m4.get();
        FbUserSession fbUserSession = this.A05;
        ImmutableList immutableListM411of = ImmutableList.m411of((Object) string);
        C24750yX.A0I(fbUserSession, immutableListM411of);
        C36051h5 c36051h5A03 = c36021h2.A03(fbUserSession, immutableListM411of, -1);
        this.A00 = c36051h5A03;
        c36051h5A03.A01 = new C34692Gdk(this, 7);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        int iA02 = C0DX.A02(519009792);
        super.onActivityCreated(bundle);
        this.A01.A0A();
        this.A00.A0A();
        C0DX.A08(458868052, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-761199565);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        View viewA0C = ECF.A0C(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e0360);
        View viewFindViewById = viewA0C.findViewById(R.id._name_removed__res_0x7f0b031f);
        AnonymousClass066.A00(viewFindViewById);
        ViewOnClickListenerC34510Gai.A01(viewFindViewById, this, 55);
        View viewFindViewById2 = viewA0C.findViewById(R.id._name_removed__res_0x7f0b1245);
        AnonymousClass066.A00(viewFindViewById2);
        ((ImageView) viewFindViewById2).setImageResource(C01892.fb_promo_sticker);
        FacepileView facepileView = (FacepileView) viewA0C.findViewById(R.id._name_removed__res_0x7f0b0e3c);
        TextView textViewA0D = ECF.A0D(viewA0C, R.id._name_removed__res_0x7f0b0808);
        C32664FUo c32664FUo = new C32664FUo();
        c32664FUo.A01 = facepileView;
        c32664FUo.A00 = textViewA0D;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = c32664FUo;
        C0DX.A08(-1123192951, iA02);
        return viewA0C;
    }
}
