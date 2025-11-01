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
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class B4W extends C62082rd {
    public static final int A07 = View.generateViewId();
    public static final String __redex_internal_original_name = "GenericXmaYoutubePlayerScreenFragment";
    public C0PO A00;
    public FbUserSession A01;
    public LithoView A02;
    public final C273418w A03 = AbstractC22354AkF.A0V(this);
    public final C273418w A04 = C273518x.A00(66918);
    public final C0K4 A05 = AbstractC22352AkD.A0C(new C22377Akd(this, 4), new C22377Akd(this, 3), new C22371AkX(43, null, this), AbstractC93734aB.A1G(C51413Osp.class));
    public final Function2 A06 = new C22446Alm(this, 37);

    public static final void A01(B4W b4w) {
        String string = b4w.requireArguments().getString("arg_video_id");
        if (string != null) {
            C0K4 c0k4 = b4w.A05;
            C41668JlR c41668JlR = AbstractC22363AkO.A0f(c0k4).A06;
            if (c41668JlR != null) {
                FragmentActivity activity = b4w.getActivity();
                boolean zIsInPictureInPictureMode = activity != null ? activity.isInPictureInPictureMode() : false;
                C28506Dbw c28506Dbw = new C28506Dbw(b4w);
                MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(b4w.A03);
                boolean zA1X = AbstractC22359AkK.A1X((Boolean) AbstractC22363AkO.A0f(c0k4).A03.getValue());
                boolean z = AbstractC22363AkO.A0f(c0k4).A0A;
                Number number = (Number) AbstractC22363AkO.A0f(c0k4).A02.getValue();
                int iIntValue = number != null ? number.intValue() : 0;
                Function0 function0 = AbstractC22363AkO.A0f(c0k4).A08;
                C0PO c0po = b4w.A00;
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
                c25109Bqc.A04 = c28506Dbw;
                c25109Bqc.A01 = c0po;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                LithoView lithoView = b4w.A02;
                if (lithoView != null) {
                    lithoView.A10(c25109Bqc);
                }
                MessagingPerformanceLogger messagingPerformanceLogger = (MessagingPerformanceLogger) C273418w.A0D(b4w.A04);
                FbUserSession fbUserSession = b4w.A01;
                if (fbUserSession != null) {
                    MessagingPerformanceLogger.A0C(fbUserSession, messagingPerformanceLogger, "youtube_player");
                    FbUserSession fbUserSession2 = b4w.A01;
                    if (fbUserSession2 != null) {
                        D39 d39 = (D39) C1C7.A05(fbUserSession2, 83079);
                        if (d39.A01 && C24750yX.areEqual(d39.A00, string)) {
                            D39.A00(d39, (short) 2);
                            return;
                        }
                        return;
                    }
                }
                C24750yX.A0O("fbUserSession");
                throw C0RU.createAndThrow();
            }
        }
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        C24750yX.A0G(configuration, 0);
        super.onConfigurationChanged(configuration);
        A01(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-825099034);
        this.A01 = C18P.A0L(this);
        this.A02 = AbstractC22360AkL.A0Q(this);
        FrameLayout frameLayoutA0K = AbstractC22358AkJ.A0K(this);
        frameLayoutA0K.setId(A07);
        AbstractC22363AkO.A0z(frameLayoutA0K);
        frameLayoutA0K.addView(this.A02);
        C0DX.A08(2116951155, iA02);
        return frameLayoutA0K;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-1359644608);
        super.onDestroy();
        C51413Osp c51413OspA0f = AbstractC22363AkO.A0f(this.A05);
        if (this.A01 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        c51413OspA0f.A00();
        C0DX.A08(-2021317655, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(1308551001);
        super.onDestroyView();
        C51413Osp c51413OspA0f = AbstractC22363AkO.A0f(this.A05);
        if (this.A01 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        c51413OspA0f.A00();
        this.A02 = null;
        C0DX.A08(1815810485, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPictureInPictureModeChanged(boolean z) {
        A01(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-60955128);
        super.onResume();
        A01(this);
        C0DX.A08(-1362736933, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        if (AbstractC41561rs.A01(requireContext())) {
            C0B9.A00(view, new DG1(this.A06, 6));
        }
        DGL.A00(getViewLifecycleOwner(), AbstractC22363AkO.A0f(this.A05).A03, new ECa(this, 35), 116);
        A01(this);
    }
}
