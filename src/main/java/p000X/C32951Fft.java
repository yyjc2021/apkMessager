package p000X;

import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.resources.p103ui.FbTextView;
import java.util.concurrent.Executor;

/* renamed from: X.Fft */
/* loaded from: classes7.dex */
public final class C32951Fft {
    public static int A0L = 8;
    public View A00;
    public View A01;
    public View A02;
    public ImageView A03;
    public ImageView A04;
    public ImageView A05;
    public C113595Um A06;
    public C45761zk A07;
    public C0M4 A08;
    public C0M4 A09;
    public C0M4 A0A;
    public C0M4 A0B;
    public InterfaceC76673fl A0C;
    public LithoView A0D;
    public C34781ei A0E;
    public C33253FmT A0F;
    public MigColorScheme A0G;
    public FbTextView A0H;
    public FbTextView A0I;
    public FbTextView A0J;
    public FbTextView A0K;

    public void A00(View view, FbUserSession fbUserSession, HQZ hqz, C6HV c6hv) {
        View viewFindViewById;
        this.A01 = view.requireViewById(R.id._name_removed__res_0x7f0b15a0);
        this.A02 = view.requireViewById(R.id._name_removed__res_0x7f0b15a1);
        this.A00 = view.requireViewById(R.id._name_removed__res_0x7f0b15a2);
        this.A0D = (LithoView) view.requireViewById(R.id._name_removed__res_0x7f0b129f);
        FbTextView fbTextView = (FbTextView) view.requireViewById(R.id._name_removed__res_0x7f0b07aa);
        this.A0K = fbTextView;
        if (fbTextView != null) {
            ECG.A1B(fbTextView, this.A0G);
            this.A0K.setVisibility(A0L);
        }
        this.A05 = (ImageView) view.requireViewById(R.id._name_removed__res_0x7f0b0fd9);
        this.A0J = (FbTextView) view.requireViewById(R.id._name_removed__res_0x7f0b0fdb);
        this.A04 = (ImageView) view.requireViewById(R.id._name_removed__res_0x7f0b0fd6);
        this.A0I = (FbTextView) view.requireViewById(R.id._name_removed__res_0x7f0b0fd8);
        this.A03 = (ImageView) view.requireViewById(R.id._name_removed__res_0x7f0b0fdc);
        this.A0H = (FbTextView) view.requireViewById(R.id._name_removed__res_0x7f0b0fde);
        MigColorScheme migColorScheme = this.A0G;
        C18P.A11(view, migColorScheme);
        boolean zA1X = C18N.A1X(C1CO.A0B(fbUserSession, 0), 36321052373435517L);
        float f = 0.43f;
        float f2 = 0.044f;
        if (zA1X) {
            f = 0.29f;
            f2 = 0.02f;
        }
        C113595Um c113595Um = this.A06;
        int iMin = Math.min(c113595Um.A05(), c113595Um.A07());
        ViewGroup.LayoutParams layoutParams = this.A01.getLayoutParams();
        float f3 = iMin;
        int i = (int) (f3 * f);
        layoutParams.width = i;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.A02.getLayoutParams();
        ((ViewGroup.LayoutParams) marginLayoutParams).width = i;
        int i2 = (int) (f3 * f2);
        marginLayoutParams.setMargins(i2, 0, 0, 0);
        marginLayoutParams.setMarginStart(i2);
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.A00.getLayoutParams();
        ((ViewGroup.LayoutParams) marginLayoutParams2).width = i;
        marginLayoutParams2.setMargins(0, 0, i2, 0);
        marginLayoutParams2.setMarginEnd(i2);
        this.A01.setLayoutParams(layoutParams);
        this.A02.setLayoutParams(marginLayoutParams);
        this.A00.setLayoutParams(marginLayoutParams2);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(view.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19000a));
        gradientDrawable.setColor(migColorScheme.BCk());
        this.A01.setBackground(gradientDrawable);
        this.A02.setBackground(gradientDrawable);
        this.A00.setBackground(gradientDrawable);
        ImageView imageView = this.A05;
        C45761zk c45761zk = this.A07;
        imageView.setImageDrawable(c45761zk.A0A(EnumC34131dQ.A7S, migColorScheme.B7S()));
        this.A04.setImageDrawable(c45761zk.A0A(EnumC34131dQ.A1c, migColorScheme.B7S()));
        this.A03.setImageDrawable(c45761zk.A0A(EnumC34131dQ.A3y, migColorScheme.B7S()));
        AbstractC22355AkG.A16(this.A0J, migColorScheme);
        AbstractC22355AkG.A16(this.A0I, migColorScheme);
        AbstractC22355AkG.A16(this.A0H, migColorScheme);
        View viewRequireViewById = view.requireViewById(R.id._name_removed__res_0x7f0b15a0);
        if (!((C34331dm) this.A09.get()).A03(fbUserSession, 37) || c6hv == C6HV.A0Y) {
            viewRequireViewById.setVisibility(8);
        } else {
            C2KC.A01(viewRequireViewById, C0RG.A01);
            viewRequireViewById.setOnClickListener(new ViewOnClickListenerC34483GaG(4, this, fbUserSession, hqz, c6hv));
        }
        View viewFindViewById2 = view.findViewById(R.id._name_removed__res_0x7f0b15a1);
        if (viewFindViewById2 != null) {
            if (c6hv == C6HV.A03 || c6hv == C6HV.A0Y) {
                viewFindViewById2.setVisibility(8);
            } else {
                C2KC.A01(viewFindViewById2, C0RG.A01);
                viewFindViewById2.setOnClickListener(new ViewOnClickListenerC34483GaG(5, this, fbUserSession, hqz, c6hv));
            }
        }
        if (zA1X && (viewFindViewById = view.findViewById(R.id._name_removed__res_0x7f0b15a2)) != null) {
            if (C18N.A1X(C1CO.A08(), 36321052385166542L)) {
                this.A0H.setText(2132027297);
            }
            C2KC.A01(viewFindViewById, C0RG.A01);
            viewFindViewById.setVisibility(0);
            ((C1079354x) this.A0A.get()).A01(EnumC32521FNx.AI_IMPRESSION, c6hv == null ? "" : c6hv.toString());
            viewFindViewById.setOnClickListener(new ViewOnClickListenerC34483GaG(6, this, fbUserSession, hqz, c6hv));
        }
        if (C18N.A1X(C1CO.A03(), 72340400454505342L)) {
            Executor executorA17 = ECH.A17();
            C33870FxJ c33870FxJ = (C33870FxJ) AbstractC272018e.A09(this.A0C, 101101);
            C24750yX.A0G(this.A0D.getContext(), 1);
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U.A06("collection_label", "COLLECTION_1");
            C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C31267Ejn.class, null, "MessengerReadyMadeContentCollectionQuery", null, "fbandroid", null, -513800570, 0, 2094514339L, 2094514339L, false, true));
            ECI.A1K(c84793wtA0F);
            C1E6.A0E(new C30430EMt(5, c6hv, C272118f.A01(65663), this, fbUserSession, hqz), ECJ.A0Z(c33870FxJ.A00, ECW.A01(E1E.A00, 29), AbstractC93744aC.A0T(fbUserSession, c84793wtA0F)), executorA17);
        }
    }
}
