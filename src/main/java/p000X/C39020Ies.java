package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.smartcapture.p109ui.consent.ResolvedConsentTextsProvider;

/* renamed from: X.Ies, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39020Ies extends AbstractC39022Ieu {
    public static final String __redex_internal_original_name = "DefaultSelfieDataInformationFragment";
    public C40242J6f A00;

    public C39020Ies(int i) {
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(159431393);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e0173, viewGroup, false);
        C0DX.A08(-1857540839, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        ResolvedConsentTextsProvider resolvedConsentTextsProvider;
        C24750yX.A0G(view, 0);
        Bundle bundle2 = this.mArguments;
        if (bundle2 == null || (resolvedConsentTextsProvider = (ResolvedConsentTextsProvider) bundle2.getParcelable("texts_provider")) == null) {
            throw new IllegalArgumentException();
        }
        requireContext();
        C40242J6f c40242J6f = resolvedConsentTextsProvider.A00;
        C24750yX.A0G(c40242J6f, 0);
        this.A00 = c40242J6f;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            ImageView imageView = (ImageView) AbstractC165617oR.A0B(view, R.id._name_removed__res_0x7f0b0a0c);
            ImageView imageView2 = (ImageView) AbstractC165617oR.A0B(view, R.id._name_removed__res_0x7f0b0a0d);
            ImageView imageView3 = (ImageView) AbstractC165617oR.A0B(view, R.id._name_removed__res_0x7f0b0bf4);
            imageView.setColorFilter(AbstractC41984JtF.A01(activity, R.attr._name_removed__res_0x7f040b96));
            imageView2.setColorFilter(AbstractC41984JtF.A01(activity, R.attr._name_removed__res_0x7f040b96));
            imageView3.setColorFilter(AbstractC41984JtF.A01(activity, R.attr._name_removed__res_0x7f040b96));
            C41788JnZ c41788JnZ = super.A00;
            if (c41788JnZ != null) {
                imageView.setImageDrawable(c41788JnZ.A04().A02(activity, SY2.AFv));
                C41788JnZ c41788JnZ2 = super.A00;
                C24750yX.A0F(c41788JnZ2);
                imageView2.setImageDrawable(c41788JnZ2.A04().A02(activity, SY2.AG8));
                C41788JnZ c41788JnZ3 = super.A00;
                C24750yX.A0F(c41788JnZ3);
                imageView3.setImageDrawable(c41788JnZ3.A02(activity));
            }
            K07.A01(imageView3, this, 49);
        }
        C40242J6f c40242J6f2 = this.A00;
        if (c40242J6f2 != null) {
            ECI.A0C(view, R.id._name_removed__res_0x7f0b0641).setText(c40242J6f2.A0G);
            C40242J6f c40242J6f3 = this.A00;
            if (c40242J6f3 != null) {
                ECI.A0C(view, R.id._name_removed__res_0x7f0b063b).setText(c40242J6f3.A0A);
                C40242J6f c40242J6f4 = this.A00;
                if (c40242J6f4 != null) {
                    ECI.A0C(view, R.id._name_removed__res_0x7f0b063e).setText(c40242J6f4.A0D);
                    C40242J6f c40242J6f5 = this.A00;
                    if (c40242J6f5 != null) {
                        ECI.A0C(view, R.id._name_removed__res_0x7f0b063c).setText(c40242J6f5.A0B);
                        C40242J6f c40242J6f6 = this.A00;
                        if (c40242J6f6 != null) {
                            ECI.A0C(view, R.id._name_removed__res_0x7f0b063d).setText(c40242J6f6.A0C);
                            C40242J6f c40242J6f7 = this.A00;
                            if (c40242J6f7 != null) {
                                ECI.A0C(view, R.id._name_removed__res_0x7f0b0640).setText(c40242J6f7.A0F);
                                C40242J6f c40242J6f8 = this.A00;
                                if (c40242J6f8 != null) {
                                    ECI.A0C(view, R.id._name_removed__res_0x7f0b063f).setText(c40242J6f8.A0E);
                                    return;
                                }
                            }
                        }
                    }
                }
            }
        }
        C24750yX.A0O("consentTexts");
        throw C0RU.createAndThrow();
    }

    public C39020Ies() {
    }
}
