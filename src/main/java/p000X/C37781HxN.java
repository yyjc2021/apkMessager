package p000X;

import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;

/* renamed from: X.HxN, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37781HxN extends C62082rd implements InterfaceC876245z {
    public static final String __redex_internal_original_name = "SetupCompleteFragment";
    public C40776JRv A00;
    public final Handler A02 = AnonymousClass001.A09();
    public boolean A01 = false;

    @Override // p000X.InterfaceC876245z
    public boolean Bqr() {
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(418218087);
        View viewA0C = ECF.A0C(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e0716);
        C0DX.A08(-1222980070, iA02);
        return viewA0C;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        super.onViewCreated(view, bundle);
        int dimensionPixelSize = AbstractC93744aC.A05(this).getDimensionPixelSize(C01882._name_removed__res_0x7f19001c);
        View viewA07 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0a00);
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(viewA07, new C37202HkK(), 0, dimensionPixelSize);
        objectAnimatorOfInt.setInterpolator(new OvershootInterpolator());
        objectAnimatorOfInt.setDuration(500L);
        objectAnimatorOfInt.setStartDelay(150L);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewA07, new C37201HkJ(), 180.0f, 360.0f);
        objectAnimatorOfFloat.setInterpolator(new OvershootInterpolator());
        objectAnimatorOfFloat.setDuration(500L);
        objectAnimatorOfFloat.setStartDelay(150L);
        C0ID.A00(objectAnimatorOfInt);
        C0ID.A00(objectAnimatorOfFloat);
        this.A02.postDelayed(new KSW(this), 2000L);
    }
}
