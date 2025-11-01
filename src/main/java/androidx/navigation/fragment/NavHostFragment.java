package androidx.navigation.fragment;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentContainerView;
import com.facebook.orca.R;
import java.io.IOException;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.C09O;
import p000X.C0A7;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C18M;
import p000X.C24750yX;
import p000X.C51134Oki;
import p000X.C55043RYg;
import p000X.QD5;
import p000X.QD6;

/* loaded from: classes10.dex */
public class NavHostFragment extends Fragment {
    public int A00;
    public View A01;
    public boolean A02;
    public final C0K4 A03 = C55043RYg.A00(this, 11);

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C24750yX.A0G(context, 0);
        super.onAttach(context);
        if (this.A02) {
            C0A7 c0a7 = new C0A7(getParentFragmentManager());
            c0a7.A0M(this);
            c0a7.A06();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws IOException {
        int iA02 = C0DX.A02(790983267);
        this.A03.getValue();
        if (bundle != null && bundle.getBoolean("android-support-nav:fragment:defaultHost", false)) {
            this.A02 = true;
            C0A7 c0a7 = new C0A7(getParentFragmentManager());
            c0a7.A0M(this);
            c0a7.A06();
        }
        super.onCreate(bundle);
        C0DX.A08(-1007324016, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1833111976);
        C24750yX.A0G(layoutInflater, 0);
        Context context = layoutInflater.getContext();
        C24750yX.A0C(context);
        FragmentContainerView fragmentContainerView = new FragmentContainerView(context);
        int i = this.mFragmentId;
        if (i == 0 || i == -1) {
            i = R.id._name_removed__res_0x7f0b0f4b;
        }
        fragmentContainerView.setId(i);
        C0DX.A08(171836467, iA02);
        return fragmentContainerView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-34808896);
        super.onDestroyView();
        View view = this.A01;
        if (view != null) {
            Object objA02 = C09O.A02(C09O.A08(new C51134Oki(8), C51134Oki.A00(view, 7)));
            if (objA02 == null) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append(AnonymousClass000.A00(56));
                sbA0k.append(view);
                throw AnonymousClass001.A0Q(" does not have a NavController set", sbA0k);
            }
            if (objA02 == this.A03.getValue()) {
                view.setTag(R.id._name_removed__res_0x7f0b0f49, null);
            }
        }
        this.A01 = null;
        C0DX.A08(-459550580, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onInflate(Context context, AttributeSet attributeSet, Bundle bundle) {
        boolean zA0Q = C24750yX.A0Q(0, context, attributeSet);
        super.onInflate(context, attributeSet, bundle);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, QD5.A01);
        C24750yX.A0C(typedArrayObtainStyledAttributes);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            this.A00 = resourceId;
        }
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, QD6.A02);
        C24750yX.A0C(typedArrayObtainStyledAttributes2);
        if (typedArrayObtainStyledAttributes2.getBoolean(0, false)) {
            this.A02 = zA0Q;
        }
        typedArrayObtainStyledAttributes2.recycle();
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        if (this.A02) {
            bundle.putBoolean("android-support-nav:fragment:defaultHost", true);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        if (!(view instanceof ViewGroup)) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("created host view ");
            sbA0k.append(view);
            throw AnonymousClass001.A0Q(" is not a ViewGroup", sbA0k);
        }
        C0K4 c0k4 = this.A03;
        view.setTag(R.id._name_removed__res_0x7f0b0f49, c0k4.getValue());
        if (view.getParent() != null) {
            Object parent = view.getParent();
            C24750yX.A0K(parent, C18M.A00(0));
            View view2 = (View) parent;
            this.A01 = view2;
            C24750yX.A0F(view2);
            if (view2.getId() == this.mFragmentId) {
                View view3 = this.A01;
                C24750yX.A0F(view3);
                Object value = c0k4.getValue();
                C24750yX.A0G(view3, 0);
                view3.setTag(R.id._name_removed__res_0x7f0b0f49, value);
            }
        }
    }
}
