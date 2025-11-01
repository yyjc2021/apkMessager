package p000X;

import android.content.Context;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.smartcapture.p109ui.view.FaceCaptureProgressView;
import java.lang.ref.WeakReference;

/* renamed from: X.Hqd */
/* loaded from: classes8.dex */
public final class C37437Hqd extends Fragment {
    public static final String __redex_internal_original_name = "DefaultSelfieInstructionsFragment";
    public WeakReference A00;
    public FaceCaptureProgressView A01;
    public final RectF A02;

    public C37437Hqd(int i) {
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C24750yX.A0G(context, 0);
        super.onAttach(context);
        this.A00 = context instanceof InterfaceC55915RsI ? AbstractC93734aB.A1C(context) : null;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1007565367);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e0190, viewGroup, false);
        C0DX.A08(1960373529, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        FaceCaptureProgressView faceCaptureProgressView = (FaceCaptureProgressView) view.requireViewById(R.id._name_removed__res_0x7f0b07fe);
        this.A01 = faceCaptureProgressView;
        if (faceCaptureProgressView == null) {
            C24750yX.A0O("captureProgressView");
            throw C0RU.createAndThrow();
        }
        faceCaptureProgressView.A02 = false;
        faceCaptureProgressView.invalidate();
        K07.A01(AbstractC36436HSr.A0M(view, R.id._name_removed__res_0x7f0b0324), this, 50);
        JFI.A00(ECI.A0C(view, R.id._name_removed__res_0x7f0b17be), ECI.A0C(view, R.id._name_removed__res_0x7f0b17b8));
    }

    public C37437Hqd() {
        this.A02 = AbstractC36435HSq.A0a();
    }
}
