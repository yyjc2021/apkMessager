package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;

/* renamed from: X.C6a, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25703C6a extends AbstractC25831CFz {
    public static final String __redex_internal_original_name = "MarketplaceCallingFragment";
    public FbUserSession A00;
    public InterfaceC875145m A01;
    public String A02;
    public String A03;
    public boolean A04;
    public boolean A05;
    public final C273418w A06 = C273318u.A00(99688);

    @Override // p000X.AbstractC25831CFz, p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A00 = C18P.A0L(this);
        this.A03 = requireArguments().getString("other_participant_name", null);
        String string = requireArguments().getString(AbstractC93724aA.A00(139));
        if (string == null) {
            throw AnonymousClass001.A0O();
        }
        this.A02 = string;
        this.A04 = requireArguments().getBoolean("is_calling_permitted");
        this.A05 = requireArguments().getBoolean("is_current_user_seller");
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C24750yX.A0G(context, 0);
        super.onAttach(context);
        A1d();
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1018450035);
        C24750yX.A0G(layoutInflater, 0);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        LithoView lithoViewA08 = AbstractC25831CFz.A08(layoutInflater, viewGroup, this);
        AbstractC22364AkP.A11(AbstractC22354AkF.A0a(lithoViewA08), lithoViewA08, AnonymousClass051.A00(AnonymousClass050.defaultInstance));
        C0DX.A08(-2103232330, iA02);
        return lithoViewA08;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A01 = AbstractC44921yC.A00(view);
    }
}
