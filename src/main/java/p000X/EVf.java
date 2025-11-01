package p000X;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.widget.CustomLinearLayout;
import com.google.common.collect.ImmutableList;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* loaded from: classes7.dex */
public final class EVf extends C62082rd {
    public static final SimpleDateFormat A08 = new SimpleDateFormat("yyyy-MM-dd' 'HH:mm:ss", Locale.US);
    public static final String __redex_internal_original_name = "ScoreHistoryFragment";
    public FbUserSession A00;
    public LithoView A01;
    public LithoView A02;
    public FUP A03;
    public EnumC36231hP A04;
    public MigColorScheme A05;
    public String A06;
    public String A07;

    public static void A01(EVf eVf, ImmutableList immutableList) {
        LithoView lithoView = eVf.A01;
        C22957AuU c22957AuUA05 = C22945AuI.A05(lithoView.A0A);
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        if (!immutableList.isEmpty()) {
            C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
            c1083656wA0c.A08(eVf.A04.loggingName);
            c1083656wA0c.A07(AbstractC10760Rg.A0k(eVf.A07, ": ", eVf.A06));
            AbstractC22354AkF.A1V(c1083656wA0c, builderA0x);
        }
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            C32736FaT c32736FaT = (C32736FaT) it.next();
            C1083656w c1083656wA0c2 = AbstractC22352AkD.A0c();
            c1083656wA0c2.A08(AbstractC22357AkI.A12(A08, c32736FaT.A04 * 1000));
            c1083656wA0c2.A02 = AbstractC22743Aqr.A00(eVf.getContext().getResources().getString(2132027541, Double.valueOf(c32736FaT.A01), Integer.valueOf(c32736FaT.A03), Double.valueOf(c32736FaT.A00), Integer.valueOf(c32736FaT.A02)));
            AbstractC22354AkF.A1V(c1083656wA0c2, builderA0x);
        }
        c22957AuUA05.A2O(builderA0x.build());
        c22957AuUA05.A0K();
        c22957AuUA05.A0D();
        lithoView.A10(c22957AuUA05.A01);
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = ECJ.A09(this);
        this.A05 = (MigColorScheme) AbstractC165617oR.A0l(this, 66203);
        this.A03 = (FUP) AbstractC165617oR.A0l(this, 98570);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(469618791);
        CustomLinearLayout customLinearLayout = new CustomLinearLayout(getContext());
        AbstractC22355AkG.A15(customLinearLayout, -1);
        customLinearLayout.setOrientation(1);
        Context context = customLinearLayout.getContext();
        LithoView lithoView = new LithoView(context, (AttributeSet) null);
        this.A02 = lithoView;
        customLinearLayout.addView(lithoView, new ViewGroup.LayoutParams(-1, -2));
        LithoView lithoView2 = new LithoView(context, (AttributeSet) null);
        this.A01 = lithoView2;
        customLinearLayout.addView(lithoView2, new ViewGroup.LayoutParams(-1, -1));
        C0DX.A08(-1296515617, iA02);
        return customLinearLayout;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        LithoView lithoView = this.A02;
        C93934aX c93934aXA0X = AbstractC22355AkG.A0X(lithoView.A0A, false);
        c93934aXA0X.A2X(this.A02.getContext().getResources().getString(2132027540));
        c93934aXA0X.A2T(this.A05);
        c93934aXA0X.A2P();
        c93934aXA0X.A2a(false);
        c93934aXA0X.A2V(GwU.A00(this, 8));
        AbstractC22355AkG.A1M(lithoView, c93934aXA0X);
        ECF.A1L(this.A01, this.A05);
        A01(this, ImmutableList.m410of());
        this.A06 = this.mArguments.getString("param_fbid");
        this.A07 = this.mArguments.getString("param_username");
        this.A04 = (EnumC36231hP) this.mArguments.getSerializable("param_score_type");
        FUP fup = this.A03;
        FbUserSession fbUserSession = this.A00;
        AnonymousClass066.A00(fbUserSession);
        String str = this.A06;
        EnumC36231hP enumC36231hP = this.A04;
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        String strA01 = C3KB.A01(enumC36231hP);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        C24750yX.A0G(str, 0);
        graphQlQueryParamSetA0U.A06("target_id", str);
        graphQlQueryParamSetA0U.A06("rank_type", strA01);
        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C30881EdW.class, null, "MessagingRankingTargetScoreHistoryQuery", null, "fbandroid", null, 1230319126, 0, 3412618368L, 3412618368L, false, true));
        AbstractC93754aD.A1B(c84793wtA0F, false);
        AbstractC93734aB.A1N(c84793wtA0F, 802523197203077L);
        C85303yD c85303yDA03 = c1obA02.A03(c84793wtA0F);
        ECW ecwA00 = ECW.A00(fup, 10);
        C1E5 c1e5 = C1E5.A01;
        EDM.A02(C2AA.A02(ecwA00, c85303yDA03, c1e5), this, c1e5, 15);
    }
}
