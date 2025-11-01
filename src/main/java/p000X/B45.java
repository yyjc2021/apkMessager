package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes6.dex */
public final class B45 extends C62082rd {
    public static Integer A02 = null;
    public static final int A03 = View.generateViewId();
    public static final String __redex_internal_original_name = "EventListWrapperFragment";
    public final C0K4 A01 = AnonymousClass016.A01(C22592AoB.A00(this, 15));
    public final C273418w A00 = AbstractC22354AkF.A0V(this);

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        if (bundle == null) {
            bundle = requireArguments();
        }
        String string = bundle.getString("thread_type");
        if (string == null) {
            throw AnonymousClass001.A0O();
        }
        A02 = AbstractC26402Cct.A00(string);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1941733813);
        LinearLayout linearLayout = new LinearLayout(requireContext());
        linearLayout.setOrientation(1);
        AbstractC22355AkG.A15(linearLayout, -1);
        LithoView lithoViewA0Q = AbstractC22360AkL.A0Q(this);
        C93934aX c93934aXA0X = AbstractC22355AkG.A0X(lithoViewA0Q.A0A, false);
        C28261DSh.A03(c93934aXA0X, this, 67);
        c93934aXA0X.A2T(AbstractC165627oS.A0o(this.A00));
        c93934aXA0X.A2X(getString(2132022397));
        c93934aXA0X.A2E(true);
        AbstractC22355AkG.A1M(lithoViewA0Q, c93934aXA0X);
        linearLayout.addView(lithoViewA0Q);
        FrameLayout frameLayoutA0K = AbstractC22358AkJ.A0K(this);
        frameLayoutA0K.setId(A03);
        AbstractC22355AkG.A15(frameLayoutA0K, -1);
        linearLayout.addView(frameLayoutA0K);
        C0DX.A08(1312122368, iA02);
        return linearLayout;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C23340B4k c23340B4kA01;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        if (bundle == null) {
            C18P.A11(view, AbstractC165627oS.A0o(this.A00));
            Integer num = A02;
            if (num == null) {
                C24750yX.A0O("eventThreadType");
                throw C0RU.createAndThrow();
            }
            int iIntValue = num.intValue();
            if (iIntValue == 0) {
                c23340B4kA01 = D08.A01((ThreadKey) this.A01.getValue());
            } else {
                if (iIntValue != 1) {
                    throw C18N.A16();
                }
                c23340B4kA01 = D08.A00((ThreadKey) this.A01.getValue());
            }
            C0A7 c0a7A0H = AbstractC22360AkL.A0H(this);
            c0a7A0H.A0O(c23340B4kA01, A03);
            c0a7A0H.A06();
        }
    }
}
