package p000X;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.montage.viewer.MontageViewerFragment;
import com.facebook.messaging.montage.viewer.controlsoverlay.MontageViewerControlsContainer;
import com.facebook.messaging.montage.viewer.progressindicator.MontageProgressIndicatorView;
import com.facebook.messaging.montage.viewer.swipeablemediapicker.MontageViewerSwipeableMediaPickerView;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbImageButton;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class EW7 extends C62082rd implements InterfaceC36391HQq, HQ5 {
    public static final String __redex_internal_original_name = "MontageMetaGalleryFragment";
    public FbUserSession A00;
    public MontageViewerFragment A01;
    public MontageViewerControlsContainer A02;
    public InterfaceC30146EAg A03;
    public FhG A04;
    public MontageProgressIndicatorView A05;
    public MontageViewerSwipeableMediaPickerView A06;
    public String A07;
    public long A08;
    public long A09;
    public View A0A;
    public FbImageButton A0B;
    public boolean A0C;
    public boolean A0D;
    public final C273418w A0I = C273318u.A00(101142);
    public final C273418w A0E = AbstractC93734aB.A0d();
    public final C273418w A0J = AbstractC22354AkF.A0V(this);
    public final C273418w A0K = AbstractC165607oQ.A0M();
    public final C273418w A0G = C273318u.A00(99512);
    public final C273418w A0F = AbstractC22354AkF.A0C();
    public final C273418w A0H = C273318u.A00(16396);
    public final Runnable A0M = new HAS(this);
    public final C273418w A0L = C273318u.A00(99141);

    public static final long A01(EW7 ew7) {
        if (C273418w.A0D(ew7.A0L) == null) {
            throw AnonymousClass001.A0O();
        }
        Bundle bundle = ew7.mArguments;
        if (bundle != null) {
            return (bundle.getBoolean("is_end_card_arg") ? 10000L : 9000L) - ew7.A08;
        }
        throw AnonymousClass001.A0O();
    }

    public static final ImmutableList A02(EW7 ew7) {
        Uri uriA04;
        Uri uriA042;
        C5VO c5vo;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator itA10 = AbstractC22353AkE.A10(((C34382GKx) C273418w.A0D(ew7.A0G)).A00().A02);
        while (itA10.hasNext()) {
            C23951BSo c23951BSo = (C23951BSo) itA10.next();
            try {
                uriA04 = C0C4.A04(c23951BSo.A00);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            if (uriA04 == null) {
                uriA04 = Uri.EMPTY;
                C24750yX.A0D(uriA04);
            }
            try {
                uriA042 = C0C4.A04(c23951BSo.A03);
            } catch (SecurityException | UnsupportedOperationException unused2) {
            }
            if (uriA042 == null) {
                uriA042 = Uri.EMPTY;
                C24750yX.A0D(uriA042);
            }
            String str = c23951BSo.A01;
            if (C24750yX.areEqual(str, "video")) {
                c5vo = C5VO.A0I;
            } else if (C24750yX.areEqual(str, "photo")) {
                c5vo = C5VO.A0G;
            }
            C5VS c5vs = new C5VS();
            c5vs.A0G = uriA04;
            c5vs.A0F = uriA042;
            c5vs.A0R = c5vo;
            if (c5vo == C5VO.A0I) {
                int i = Integer.parseInt(C18N.A0w(C18O.A0w(c23951BSo.A02, ":", 0), 0));
                c5vs.A08 = ((i * 60) + Integer.parseInt(C18N.A0w(r1, 1))) * 1000;
            }
            arrayListA0t.add(AbstractC93734aB.A0p(c5vs));
        }
        return C18N.A0d(arrayListA0t);
    }

    private final void A03() {
        Handler handler;
        C0M4 c0m4 = this.A0H.A00;
        if (c0m4.get() == null || (handler = (Handler) c0m4.get()) == null) {
            return;
        }
        handler.removeCallbacks(this.A0M);
    }

    public static final void A04(EW7 ew7) {
        MontageViewerControlsContainer montageViewerControlsContainer = ew7.A02;
        MontageProgressIndicatorView montageProgressIndicatorView = ew7.A05;
        View view = ew7.A0A;
        if (montageViewerControlsContainer == null || montageProgressIndicatorView == null || view == null) {
            return;
        }
        int i = montageViewerControlsContainer.A03() ? 4 : 0;
        montageProgressIndicatorView.setVisibility(i);
        view.setVisibility(i);
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1P(boolean z, boolean z2) {
        super.A1P(z, z2);
        this.A0D = z;
        this.A0C = false;
        this.A08 = 0L;
        if (!z) {
            this.A09 = 0L;
            A03();
            MontageProgressIndicatorView montageProgressIndicatorView = this.A05;
            if (montageProgressIndicatorView != null) {
                montageProgressIndicatorView.A02();
                return;
            }
            return;
        }
        A1Z(A01(this));
        ((G9b) C273418w.A0D(this.A0L)).A00();
        FwP fwP = (FwP) C273418w.A0D(this.A0I);
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            C24750yX.A0O("fbUserSession");
            throw C0RU.createAndThrow();
        }
        String str = ((FbUserSessionImpl) fbUserSession).A00;
        long j = str.length() != 0 ? Long.parseLong(str) : 0L;
        EnumC143056mU enumC143056mUA1X = A1X();
        C24750yX.A0G(enumC143056mUA1X, 1);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(fwP.A00), C18M.A00(1729));
        if (c62112rgA0A.isSampled()) {
            C30554ESh c30554ESh = new C30554ESh();
            AbstractC22352AkD.A1A(C2KS.A0R, c30554ESh);
            C30555ESi c30555ESi = new C30555ESi();
            AbstractC22358AkJ.A16(c30555ESi, j);
            c30554ESh.A02(c30555ESi, "user");
            C30553ESg c30553ESg = new C30553ESg();
            ECF.A1M(C2KN.A0V, c30553ESg);
            ECK.A1P(C2KO.A0e, c30553ESg, enumC143056mUA1X);
            AbstractC22362AkN.A1F(c30553ESg, c30554ESh, c62112rgA0A);
        }
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = C1g4.A01(this, AbstractC165627oS.A0L(), (InterfaceC90234Iy) AbstractC165617oR.A0l(this, 65552));
    }

    public final EnumC143056mU A1X() {
        Bundle bundle = this.mArguments;
        if (bundle == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        String string = bundle.getString("montage_viewer_launch_source_arg");
        if (string == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        try {
            return EnumC143056mU.valueOf(AbstractC93754aD.A0t(string));
        } catch (IllegalArgumentException unused) {
            return EnumC143056mU.A0X;
        }
    }

    public void A1Y() {
        if (this.A0C) {
            this.A0C = false;
            this.A08 += C273418w.A00(this.A0E) - this.A09;
            MontageProgressIndicatorView montageProgressIndicatorView = this.A05;
            if (montageProgressIndicatorView != null) {
                montageProgressIndicatorView.A04();
                A03();
            }
        }
    }

    public void A1Z(long j) {
        if (j < 0 || this.A0C || !this.A0D) {
            return;
        }
        this.A09 = C273418w.A00(this.A0E);
        this.A0C = true;
        if (this.A05 != null) {
            C0M4 c0m4 = this.A0H.A00;
            if (c0m4.get() != null) {
                A03();
                MontageProgressIndicatorView montageProgressIndicatorView = this.A05;
                if (montageProgressIndicatorView != null) {
                    montageProgressIndicatorView.A07(j);
                }
                Handler handler = (Handler) c0m4.get();
                if (handler != null) {
                    handler.postDelayed(this.A0M, j);
                }
            }
        }
    }

    @Override // p000X.InterfaceC36391HQq
    public void Bxx(Throwable th) {
    }

    @Override // p000X.InterfaceC36391HQq
    public void Bxy() {
    }

    @Override // p000X.InterfaceC36391HQq
    public void By1() {
        FhG fhG = this.A04;
        if (fhG != null) {
            fhG.A06(this);
        }
    }

    @Override // p000X.InterfaceC36391HQq
    public void By2() {
        FhG fhG = this.A04;
        if (fhG != null) {
            fhG.A02();
        }
    }

    @Override // p000X.InterfaceC36391HQq
    public void By3() {
    }

    @Override // p000X.HQ5
    public void Cxe(int i) {
    }

    @Override // p000X.HQ5
    public void Cxf(Drawable drawable) {
    }

    @Override // p000X.HQ5
    public void DIu(float f) {
        float fMin = Math.min(Math.max(0.0f, f), 1.0f);
        MontageProgressIndicatorView montageProgressIndicatorView = this.A05;
        if (montageProgressIndicatorView != null) {
            montageProgressIndicatorView.A05(fMin);
        }
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        FhG fhG;
        super.onActivityResult(i, i2, intent);
        if (i2 != -1 || (fhG = this.A04) == null) {
            onResume();
        } else {
            fhG.A03();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-2022044517);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.cloneInContext(requireContext()).inflate(C01932._name_removed__res_0x7f1e023c, viewGroup, false);
        C0DX.A08(733419670, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-1118305201);
        super.onDestroyView();
        this.A05 = null;
        this.A02 = null;
        this.A0A = null;
        this.A06 = null;
        C0DX.A08(1192896761, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(-1237055673);
        super.onPause();
        A03();
        C0DX.A08(-967378243, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(1172343024);
        super.onResume();
        this.A08 = 0L;
        this.A0C = false;
        if (this.A0D) {
            A1Z(A01(this));
        }
        C0DX.A08(-1828977127, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        MontageViewerControlsContainer montageViewerControlsContainer = (MontageViewerControlsContainer) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0eae);
        this.A02 = montageViewerControlsContainer;
        C30360EJs c30360EJs = new C30360EJs(this, 5);
        this.A03 = c30360EJs;
        if (montageViewerControlsContainer != null) {
            montageViewerControlsContainer.A00(c30360EJs);
        }
        MontageProgressIndicatorView montageProgressIndicatorView = (MontageProgressIndicatorView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0e50);
        this.A05 = montageProgressIndicatorView;
        if (montageProgressIndicatorView != null) {
            montageProgressIndicatorView.setPosition(0, 1);
        }
        MontageProgressIndicatorView montageProgressIndicatorView2 = this.A05;
        if (montageProgressIndicatorView2 != null) {
            montageProgressIndicatorView2.A06(A01(this));
        }
        MontageProgressIndicatorView montageProgressIndicatorView3 = this.A05;
        if (montageProgressIndicatorView3 != null) {
            montageProgressIndicatorView3.A02();
        }
        this.A0A = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0e4f);
        FbImageButton fbImageButton = (FbImageButton) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0480);
        this.A0B = fbImageButton;
        if (fbImageButton != null) {
            ViewOnClickListenerC34510Gai.A01(fbImageButton, this, 79);
        }
        this.A06 = (MontageViewerSwipeableMediaPickerView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0401);
        FbUserSession fbUserSessionA0C = AbstractC22361AkM.A0C(this, this.A0F);
        MontageViewerSwipeableMediaPickerView montageViewerSwipeableMediaPickerView = this.A06;
        if (montageViewerSwipeableMediaPickerView != null) {
            montageViewerSwipeableMediaPickerView.A0V(fbUserSessionA0C);
        }
        MontageViewerSwipeableMediaPickerView montageViewerSwipeableMediaPickerView2 = this.A06;
        if (montageViewerSwipeableMediaPickerView2 != null) {
            C35210Gmv c35210Gmv = new C35210Gmv(fbUserSessionA0C, this);
            montageViewerSwipeableMediaPickerView2.A02 = c35210Gmv;
            montageViewerSwipeableMediaPickerView2.A04.A04 = c35210Gmv;
        }
        C0M4 c0m4 = this.A0G.A00;
        if (!((List) ((C34382GKx) c0m4.get()).A00().A02).isEmpty()) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.runOnUiThread(new HAT(this));
            }
        } else {
            C34382GKx c34382GKx = (C34382GKx) c0m4.get();
            Context contextRequireContext = requireContext();
            FbUserSession fbUserSession = this.A00;
            if (fbUserSession == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            c34382GKx.A01(contextRequireContext, fbUserSession, new C35203Gmo(this), null);
        }
        AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0ee8).setBackgroundResource(C01903.msgr_montage_viewer_swipeable_media_picker_inner_background);
        TextView textView = (TextView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0ee6);
        C0M4 c0m42 = this.A0J.A00;
        AbstractC22355AkG.A16(textView, AbstractC22354AkF.A0i(c0m42));
        ImageView imageView = (ImageView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0ee5);
        imageView.setImageResource(AbstractC165617oR.A0D(this.A0K).A04(EnumC34131dQ.A1r));
        imageView.setColorFilter(AbstractC22354AkF.A0i(c0m42).B7P());
        ((TextView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0ee9)).setText(getString(2132027003));
        this.A07 = C18P.A0i();
    }
}
