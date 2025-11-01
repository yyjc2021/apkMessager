package p000X;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class B4Z extends C62082rd {
    public static final int A06 = View.generateViewId();
    public static final String __redex_internal_original_name = "E2EEXmaYoutubePlayerScreenFragment";
    public C0PO A00;
    public FbUserSession A01;
    public LithoView A02;
    public final C273418w A03 = AbstractC22354AkF.A0V(this);
    public final C0K4 A04 = AbstractC22352AkD.A0C(new C187108rC(this, 36), new C187108rC(this, 35), C22398Aky.A04(null, this, 38), AbstractC93734aB.A1G(C51413Osp.class));
    public final Function2 A05 = C22595AoE.A00(this, 12);

    public static final void A01(B4Z b4z) {
        String string = b4z.requireArguments().getString("arg_video_id");
        if (string != null) {
            C0K4 c0k4 = b4z.A04;
            C41668JlR c41668JlR = AbstractC22363AkO.A0f(c0k4).A06;
            if (c41668JlR != null) {
                FragmentActivity activity = b4z.getActivity();
                boolean zIsInPictureInPictureMode = activity != null ? activity.isInPictureInPictureMode() : false;
                C28505Dbv c28505Dbv = new C28505Dbv(b4z);
                MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(b4z.A03);
                boolean zA1X = AbstractC22359AkK.A1X((Boolean) AbstractC22363AkO.A0f(c0k4).A03.getValue());
                boolean z = AbstractC22363AkO.A0f(c0k4).A0A;
                Number number = (Number) AbstractC22363AkO.A0f(c0k4).A02.getValue();
                int iIntValue = number != null ? number.intValue() : 0;
                Function0 function0 = AbstractC22363AkO.A0f(c0k4).A08;
                C0PO c0po = b4z.A00;
                long j = C25109Bqc.A0A;
                AbstractC165617oR.A1U(migColorSchemeA0o, 2, function0);
                C25109Bqc c25109Bqc = new C25109Bqc();
                c25109Bqc.A05 = string;
                c25109Bqc.A02 = migColorSchemeA0o;
                c25109Bqc.A07 = zIsInPictureInPictureMode;
                c25109Bqc.A08 = zA1X;
                c25109Bqc.A09 = z;
                c25109Bqc.A00 = iIntValue;
                c25109Bqc.A03 = c41668JlR;
                c25109Bqc.A06 = function0;
                c25109Bqc.A04 = c28505Dbv;
                c25109Bqc.A01 = c0po;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                LithoView lithoView = b4z.A02;
                if (lithoView != null) {
                    lithoView.A10(c25109Bqc);
                }
            }
        }
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A01 = C18P.A0L(this);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        C24750yX.A0G(configuration, 0);
        super.onConfigurationChanged(configuration);
        A01(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1616084038);
        this.A02 = AbstractC22360AkL.A0Q(this);
        FrameLayout frameLayoutA0K = AbstractC22358AkJ.A0K(this);
        frameLayoutA0K.setId(A06);
        AbstractC22363AkO.A0z(frameLayoutA0K);
        frameLayoutA0K.addView(this.A02);
        C0DX.A08(-1780508162, iA02);
        return frameLayoutA0K;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(1281392425);
        super.onDestroy();
        C51413Osp c51413OspA0f = AbstractC22363AkO.A0f(this.A04);
        if (this.A01 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        c51413OspA0f.A00();
        C0DX.A08(673899516, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(1071252931);
        super.onDestroyView();
        C51413Osp c51413OspA0f = AbstractC22363AkO.A0f(this.A04);
        if (this.A01 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        c51413OspA0f.A00();
        this.A02 = null;
        C0DX.A08(-707911816, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPictureInPictureModeChanged(boolean z) {
        A01(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(1520231504);
        super.onResume();
        A01(this);
        C0DX.A08(-19189094, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        if (AbstractC41561rs.A01(requireContext())) {
            C0B9.A00(view, new DG1(this.A05, 3));
        }
        DGL.A00(getViewLifecycleOwner(), AbstractC22363AkO.A0f(this.A04).A03, new C187458rp(this, 30), 95);
        A01(this);
    }
}
