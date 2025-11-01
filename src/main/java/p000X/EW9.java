package p000X;

import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.media.loader.LocalMediaLoaderParams;
import com.facebook.messaging.montage.viewer.MontageViewerFragment;
import com.facebook.messaging.montage.viewer.controlsoverlay.MontageViewerControlsContainer;
import com.facebook.messaging.montage.viewer.progressindicator.MontageProgressIndicatorView;
import com.facebook.messaging.montage.viewer.swipeablemediapicker.MontageViewerSwipeableMediaPickerContainerView;
import com.facebook.messaging.montage.viewer.swipeablemediapicker.MontageViewerSwipeableMediaPickerView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.p116ui.media.attachments.source.MediaResourceSendSource;
import com.facebook.resources.p103ui.FbButton;
import com.facebook.resources.p103ui.FbImageButton;
import com.facebook.user.model.User;
import com.facebook.user.tiles.UserTileView;
import com.facebook.widget.text.BetterTextView;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EW9 extends C62082rd implements InterfaceC36391HQq, HQ5, C4Ib {
    public static final String __redex_internal_original_name = "MontageEndCardWithMediaPickerViewerPageFragment";
    public View.OnClickListener A00;
    public View.OnTouchListener A01;
    public View A02;
    public View A03;
    public View A04;
    public View A05;
    public FbUserSession A06;
    public LithoView A07;
    public MontageViewerFragment A08;
    public InterfaceC30146EAg A09;
    public FhG A0A;
    public MontageProgressIndicatorView A0B;
    public MontageViewerSwipeableMediaPickerView A0C;
    public FbButton A0D;
    public FbImageButton A0E;
    public UserTileView A0F;
    public BetterTextView A0G;
    public String A0H;
    public String A0I;
    public InterfaceC12750aj A0J;
    public long A0K;
    public long A0L;
    public LithoView A0M;
    public MontageViewerControlsContainer A0N;
    public boolean A0O;
    public boolean A0P;
    public final C273418w A0W = AbstractC165607oQ.A0M();
    public final Runnable A0a = new HAH(this);
    public final C273418w A0V = AbstractC22354AkF.A0V(this);
    public final C273418w A0S = C273318u.A00(16396);
    public final C273418w A0Q = AbstractC93734aB.A0d();
    public final C273418w A0X = C273318u.A00(83179);
    public final C273418w A0T = C273318u.A00(114870);
    public final C273418w A0U = C273318u.A00(101143);
    public final C273418w A0Y = C273318u.A00(99141);
    public final C273418w A0R = AbstractC22354AkF.A0C();
    public final C2Pl A0Z = (C2Pl) C272118f.A01(98439);

    public static final int A01(EW9 ew9) {
        Bundle bundle = ew9.mArguments;
        if (bundle != null) {
            return bundle.getInt("position_arg");
        }
        throw AnonymousClass001.A0O();
    }

    public static final long A02(EW9 ew9) {
        if (C273418w.A0D(ew9.A0Y) == null) {
            throw AnonymousClass001.A0O();
        }
        Bundle bundle = ew9.mArguments;
        if (bundle != null) {
            return (bundle.getBoolean("is_end_card_arg") ? 10000L : 9000L) - ew9.A0K;
        }
        throw AnonymousClass001.A0O();
    }

    private final EnumC143056mU A03() {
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

    private final void A04() {
        Handler handler;
        if (getContext() != null) {
            C0M4 c0m4 = this.A0S.A00;
            if (c0m4.get() == null || c0m4.get() == null || (handler = (Handler) c0m4.get()) == null) {
                return;
            }
            handler.removeCallbacks(this.A0a);
        }
    }

    public static final void A05(EW9 ew9) {
        int i;
        if (ew9.A0B == null || ew9.A04 == null) {
            return;
        }
        MontageViewerControlsContainer montageViewerControlsContainer = ew9.A0N;
        if (montageViewerControlsContainer == null) {
            C24750yX.A0O("controlsContainer");
            throw C0RU.createAndThrow();
        }
        boolean zA03 = montageViewerControlsContainer.A03();
        View view = ew9.A04;
        if (zA03) {
            if (view == null) {
                return;
            } else {
                i = 8;
            }
        } else if (view == null) {
            return;
        } else {
            i = 0;
        }
        view.setVisibility(i);
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1P(boolean z, boolean z2) {
        super.A1P(z, z2);
        this.A0P = z;
        if (z) {
            C34194GBx c34194GBx = (C34194GBx) C273418w.A0D(this.A0U);
            String str = this.A0H;
            long jA01 = A01(this);
            C56332fO c56332fO = new C56332fO(C18O.A0A(C273418w.A03(c34194GBx.A00), "msgr_mid_card"), 166);
            if (C0JZ.A00(c56332fO)) {
                c56332fO.A0C("action", "impression");
                ECJ.A0x(c56332fO, "gallery", str, jA01);
                c56332fO.Beo();
            }
            A1Y(A02(this));
            C0M4 c0m4 = this.A0Y.A00;
            ((G9b) c0m4.get()).A00();
            G9b g9b = (G9b) c0m4.get();
            if (g9b == null) {
                throw AnonymousClass001.A0O();
            }
            C48c c48cA0A = C273418w.A0A(g9b.A01);
            c48cA0A.CkF(GI1.A0E, "GALLERY");
            c48cA0A.commit();
        } else {
            this.A0K = 0L;
            this.A0L = 0L;
            A04();
            MontageProgressIndicatorView montageProgressIndicatorView = this.A0B;
            if (montageProgressIndicatorView != null) {
                montageProgressIndicatorView.A02();
            }
            this.A0O = true;
        }
        Context context = getContext();
        if (this.A0H != null || context == null) {
            return;
        }
        this.A0H = C18P.A0i();
        C40912JXp c40912JXp = (C40912JXp) C273418w.A0D(this.A0T);
        FbUserSession fbUserSession = this.A06;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        String str2 = this.A0H;
        if (str2 == null) {
            throw AnonymousClass001.A0O();
        }
        c40912JXp.A00(fbUserSession, C6HV.A0S, str2, AbstractC31971Xk.A00(context));
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A06 = C18P.A0L(this);
        this.A0J = C36144HGi.A00;
    }

    public void A1X() {
        if (this.A0O) {
            return;
        }
        this.A0O = true;
        this.A0K += C273418w.A00(this.A0Q) - this.A0L;
        MontageProgressIndicatorView montageProgressIndicatorView = this.A0B;
        if (montageProgressIndicatorView != null) {
            montageProgressIndicatorView.A04();
            A04();
        }
        if (this.A0I != null) {
            C34194GBx c34194GBx = (C34194GBx) C273418w.A0D(this.A0U);
            String str = this.A0H;
            long jA01 = A01(this);
            String str2 = this.A0I;
            C56332fO c56332fO = new C56332fO(C18O.A0A(C273418w.A03(c34194GBx.A00), "msgr_mid_card"), 166);
            if (C0JZ.A00(c56332fO)) {
                c56332fO.A0C("action", "pause");
                ECJ.A0x(c56332fO, "gallery", str, jA01);
                c56332fO.A0C("pause_type", str2);
                c56332fO.Beo();
            }
        }
    }

    public void A1Y(long j) {
        if (j >= 0 && this.A0O && this.A0P) {
            this.A0L = C273418w.A00(this.A0Q);
            this.A0O = false;
            if (this.A0B != null) {
                C0M4 c0m4 = this.A0S.A00;
                if (c0m4.get() != null) {
                    A04();
                    MontageProgressIndicatorView montageProgressIndicatorView = this.A0B;
                    if (montageProgressIndicatorView != null) {
                        montageProgressIndicatorView.A07(j);
                    }
                    Handler handler = (Handler) c0m4.get();
                    if (handler != null) {
                        handler.postDelayed(this.A0a, j);
                    }
                }
            }
            if (this.A0I != null) {
                C34194GBx c34194GBx = (C34194GBx) C273418w.A0D(this.A0U);
                String str = this.A0H;
                long jA01 = A01(this);
                String str2 = this.A0I;
                C56332fO c56332fO = new C56332fO(C18O.A0A(C273418w.A03(c34194GBx.A00), "msgr_mid_card"), 166);
                if (C0JZ.A00(c56332fO)) {
                    c56332fO.A0C("action", "resume");
                    ECJ.A0x(c56332fO, "gallery", str, jA01);
                    c56332fO.A0C("pause_type", str2);
                    c56332fO.Beo();
                }
                this.A0I = null;
            }
        }
    }

    @Override // p000X.C4Ib
    public boolean ADi(MotionEvent motionEvent) {
        C24750yX.A0G(motionEvent, 0);
        MontageViewerSwipeableMediaPickerView montageViewerSwipeableMediaPickerView = this.A0C;
        if (montageViewerSwipeableMediaPickerView != null) {
            MontageViewerSwipeableMediaPickerContainerView montageViewerSwipeableMediaPickerContainerView = montageViewerSwipeableMediaPickerView.A04;
            RecyclerView recyclerView = montageViewerSwipeableMediaPickerContainerView.A02;
            if (recyclerView != null && AbstractC22354AkF.A1Z(recyclerView) && motionEvent.getAction() == 0) {
                RecyclerView recyclerView2 = montageViewerSwipeableMediaPickerContainerView.A02;
                C24750yX.A0F(recyclerView2);
                Rect rect = montageViewerSwipeableMediaPickerContainerView.A0D;
                recyclerView2.getHitRect(rect);
                int[] iArr = new int[2];
                recyclerView2.getLocationOnScreen(iArr);
                rect.offsetTo(iArr[0], iArr[1]);
                if (!rect.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // p000X.InterfaceC36391HQq
    public void Bxx(Throwable th) {
    }

    @Override // p000X.InterfaceC36391HQq
    public void Bxy() {
    }

    @Override // p000X.InterfaceC36391HQq
    public void By1() {
        FhG fhG;
        if (!this.A0P || (fhG = this.A0A) == null) {
            return;
        }
        fhG.A06(this);
    }

    @Override // p000X.InterfaceC36391HQq
    public void By2() {
        FhG fhG = this.A0A;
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
        float fMin = (float) Math.min(Math.max(0.0d, f), 1.0d);
        MontageProgressIndicatorView montageProgressIndicatorView = this.A0B;
        if (montageProgressIndicatorView != null) {
            montageProgressIndicatorView.A05(fMin);
        }
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        if (i2 != -1 || this.A0A == null) {
            onResume();
            return;
        }
        ((C34194GBx) C273418w.A0D(this.A0U)).A01(this.A0H, A01(this), "successful_post");
        FhG fhG = this.A0A;
        if (fhG != null) {
            fhG.A03();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(240253561);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.cloneInContext(requireContext()).inflate(C01932._name_removed__res_0x7f1e04d7, viewGroup, false);
        C0DX.A08(541524810, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(1681127384);
        super.onDestroy();
        String str = this.A0H;
        if (str != null) {
            ((C40912JXp) C273418w.A0D(this.A0T)).A01(str);
        }
        C0DX.A08(558693022, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(9971266);
        super.onDestroyView();
        this.A0G = null;
        this.A02 = null;
        this.A03 = null;
        C0DX.A08(725643635, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(-296112242);
        super.onPause();
        A1X();
        C0DX.A08(-118573958, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-1451654561);
        super.onResume();
        this.A0K = 0L;
        this.A0O = true;
        if (this.A0P) {
            A1Y(A02(this));
        }
        C0DX.A08(-2099638429, iA02);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00da  */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) {
        MontageViewerControlsContainer montageViewerControlsContainer;
        FbButton fbButton;
        FbImageButton fbImageButton;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A05 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0ec1);
        this.A0N = (MontageViewerControlsContainer) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b07bb);
        this.A0F = (UserTileView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b07bf);
        this.A0C = (MontageViewerSwipeableMediaPickerView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b07c0);
        this.A0E = (FbImageButton) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0480);
        this.A0G = (BetterTextView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b1809);
        this.A02 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b09c1);
        this.A03 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0d85);
        this.A04 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b07bd);
        String str = "fbUserSession";
        if (this.A06 != null) {
            if (C18N.A1X(C1CO.A03(), 72340842839021548L)) {
                InterfaceC12750aj interfaceC12750aj = this.A0J;
                if (interfaceC12750aj == null) {
                    throw AnonymousClass001.A0O();
                }
                User user = (User) interfaceC12750aj.get();
                View viewA07 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0e5c);
                C24750yX.A0K(viewA07, C18M.A00(4));
                View viewInflate = ((ViewStub) viewA07).inflate();
                C24750yX.A0K(viewInflate, C18M.A00(14));
                LithoView lithoView = (LithoView) viewInflate;
                this.A0M = lithoView;
                if (lithoView != null) {
                    FbUserSession fbUserSession = this.A06;
                    if (fbUserSession != null) {
                        C24750yX.A0F(user);
                        C24750yX.A0G(user, 2);
                        Ev9 ev9 = new Ev9();
                        ev9.A00 = fbUserSession;
                        ev9.A01 = user;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        lithoView.A11(ev9);
                        C30360EJs c30360EJs = new C30360EJs(this, 2);
                        this.A09 = c30360EJs;
                        montageViewerControlsContainer = this.A0N;
                        if (montageViewerControlsContainer != null) {
                        }
                    }
                }
            } else {
                C30360EJs c30360EJs2 = new C30360EJs(this, 2);
                this.A09 = c30360EJs2;
                montageViewerControlsContainer = this.A0N;
                if (montageViewerControlsContainer != null) {
                    str = "controlsContainer";
                } else {
                    montageViewerControlsContainer.A00(c30360EJs2);
                    if (!AbstractC30338EIu.A00(A03())) {
                        FbUserSession fbUserSessionA0C = AbstractC22361AkM.A0C(this, this.A0R);
                        MontageViewerSwipeableMediaPickerView montageViewerSwipeableMediaPickerView = this.A0C;
                        if (montageViewerSwipeableMediaPickerView != null) {
                            montageViewerSwipeableMediaPickerView.A0V(fbUserSessionA0C);
                        }
                        MontageViewerSwipeableMediaPickerView montageViewerSwipeableMediaPickerView2 = this.A0C;
                        if (montageViewerSwipeableMediaPickerView2 != null) {
                            C35209Gmu c35209Gmu = new C35209Gmu(fbUserSessionA0C, this);
                            montageViewerSwipeableMediaPickerView2.A02 = c35209Gmu;
                            MontageViewerSwipeableMediaPickerContainerView montageViewerSwipeableMediaPickerContainerView = montageViewerSwipeableMediaPickerView2.A04;
                            montageViewerSwipeableMediaPickerContainerView.A04 = c35209Gmu;
                            C24750yX.A0G(C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(AbstractC93734aB.A0B(montageViewerSwipeableMediaPickerView2), 65552)), 0);
                            C0M4 c0m4 = montageViewerSwipeableMediaPickerContainerView.A0E.A00;
                            ((C34698Gdq) c0m4.get()).A00 = new EXl(montageViewerSwipeableMediaPickerContainerView, 7);
                            ((C34698Gdq) c0m4.get()).A06 = new C40631JLz(100);
                            if (((L77) C273418w.A0D(montageViewerSwipeableMediaPickerContainerView.A0G)).A09(AbstractC105624xc.A00(montageViewerSwipeableMediaPickerContainerView.A0C, new String[]{"android.permission.READ_EXTERNAL_STORAGE"}))) {
                                ((C34698Gdq) c0m4.get()).DCN(new LocalMediaLoaderParams(new MediaResourceSendSource(C5VY.A0J, C5VZ.A07), null, Integer.MAX_VALUE, true, true, true));
                            }
                        }
                    }
                    FbImageButton fbImageButton2 = this.A0E;
                    if (fbImageButton2 != null) {
                        ViewOnClickListenerC34510Gai.A01(fbImageButton2, this, 67);
                    }
                    FbImageButton fbImageButton3 = this.A0E;
                    if (fbImageButton3 != null) {
                        fbImageButton3.setImageResource(AbstractC165617oR.A0D(this.A0W).A00());
                    }
                    FbImageButton fbImageButton4 = this.A0E;
                    if (fbImageButton4 != null) {
                        fbImageButton4.setColorFilter(AbstractC165627oS.A0o(this.A0V).B7P());
                    }
                    if (this.A06 != null) {
                        if (C18N.A1X(C1CO.A03(), 72340842839021548L) && (fbImageButton = this.A0E) != null) {
                            fbImageButton.setColorFilter(AbstractC165627oS.A0o(this.A0V).AYk());
                        }
                        if (this.A06 != null) {
                            if (!C18N.A1X(C1CO.A03(), 72340842839021548L)) {
                                AbstractC22364AkP.A0q(AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b07b9), this.A0V.A00);
                            }
                            C0M4 c0m42 = this.A0V.A00;
                            boolean z = c0m42.get() instanceof LightColorScheme;
                            if (this.A06 != null) {
                                if (C18N.A1X(C1CO.A03(), 72340842839021548L)) {
                                    z = false;
                                }
                                this.A0B = new MontageProgressIndicatorView(requireContext(), z);
                                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, (int) AbstractC93744aC.A05(this).getDimension(C01882._name_removed__res_0x7f190008));
                                int dimension = (int) AbstractC93744aC.A05(this).getDimension(C01882._name_removed__res_0x7f19001b);
                                ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = dimension;
                                ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = dimension;
                                ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = dimension;
                                MontageProgressIndicatorView montageProgressIndicatorView = this.A0B;
                                if (montageProgressIndicatorView != null) {
                                    montageProgressIndicatorView.setLayoutParams(layoutParams);
                                }
                                View view2 = this.A04;
                                C24750yX.A0K(view2, "null cannot be cast to non-null type android.view.ViewGroup");
                                ((ViewGroup) view2).addView(this.A0B, 0);
                                MontageProgressIndicatorView montageProgressIndicatorView2 = this.A0B;
                                if (montageProgressIndicatorView2 != null) {
                                    montageProgressIndicatorView2.setPosition(0, 1);
                                }
                                MontageProgressIndicatorView montageProgressIndicatorView3 = this.A0B;
                                if (montageProgressIndicatorView3 != null) {
                                    if (C273418w.A0D(this.A0Y) == null) {
                                        throw AnonymousClass001.A0O();
                                    }
                                    Bundle bundle2 = this.mArguments;
                                    if (bundle2 == null) {
                                        throw AnonymousClass001.A0O();
                                    }
                                    montageProgressIndicatorView3.A06(bundle2.getBoolean("is_end_card_arg") ? 10000L : 9000L);
                                }
                                MontageProgressIndicatorView montageProgressIndicatorView4 = this.A0B;
                                if (montageProgressIndicatorView4 != null) {
                                    montageProgressIndicatorView4.A02();
                                }
                                if (getContext() != null) {
                                    InterfaceC12750aj interfaceC12750aj2 = this.A0J;
                                    if (interfaceC12750aj2 == null) {
                                        throw AnonymousClass001.A0O();
                                    }
                                    User user2 = (User) interfaceC12750aj2.get();
                                    if (this.A06 != null) {
                                        boolean zA1X = C18N.A1X(C1CO.A03(), 72340842839021548L);
                                        String strA00 = C18M.A00(14);
                                        String strA002 = C18M.A00(4);
                                        if (zA1X) {
                                            ViewGroup viewGroup = (ViewGroup) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0ebe);
                                            viewGroup.setVisibility(8);
                                            viewGroup.removeAllViews();
                                            View viewA072 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0e5d);
                                            C24750yX.A0K(viewA072, strA002);
                                            View viewInflate2 = ((ViewStub) viewA072).inflate();
                                            C24750yX.A0K(viewInflate2, strA00);
                                            this.A07 = (LithoView) viewInflate2;
                                            AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0ebf).setVisibility(0);
                                            LithoView lithoView2 = this.A07;
                                            if (lithoView2 != null) {
                                                FbUserSession fbUserSession2 = this.A06;
                                                if (fbUserSession2 != null) {
                                                    InterfaceC30146EAg interfaceC30146EAg = this.A09;
                                                    if (interfaceC30146EAg != null) {
                                                        View.OnClickListener onClickListenerA00 = this.A00;
                                                        if (onClickListenerA00 == null) {
                                                            onClickListenerA00 = ViewOnClickListenerC34510Gai.A00(this, 66);
                                                            this.A00 = onClickListenerA00;
                                                        }
                                                        boolean zA00 = AbstractC30338EIu.A00(A03());
                                                        MigColorScheme migColorSchemeA0i = AbstractC22354AkF.A0i(c0m42);
                                                        C24750yX.A0F(user2);
                                                        AbstractC93754aD.A1M(migColorSchemeA0i, user2);
                                                        C24617Big c24617Big = new C24617Big();
                                                        c24617Big.A01 = fbUserSession2;
                                                        c24617Big.A02 = interfaceC30146EAg;
                                                        c24617Big.A00 = onClickListenerA00;
                                                        c24617Big.A05 = zA00;
                                                        c24617Big.A03 = migColorSchemeA0i;
                                                        c24617Big.A04 = user2;
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        lithoView2.A11(c24617Big);
                                                    }
                                                    C24750yX.A0O("controlsContainerListener");
                                                    throw C0RU.createAndThrow();
                                                }
                                            }
                                        } else {
                                            UserTileView userTileView = this.A0F;
                                            if (userTileView != null) {
                                                userTileView.A03(C53512a1.A03(user2.A0n));
                                            }
                                            if (AbstractC30338EIu.A00(A03())) {
                                                View viewA073 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0e5d);
                                                C24750yX.A0K(viewA073, strA002);
                                                View viewInflate3 = ((ViewStub) viewA073).inflate();
                                                C24750yX.A0K(viewInflate3, strA00);
                                                this.A07 = (LithoView) viewInflate3;
                                                BetterTextView betterTextView = this.A0G;
                                                if (betterTextView != null) {
                                                    betterTextView.setVisibility(4);
                                                }
                                                LithoView lithoView3 = this.A07;
                                                if (lithoView3 != null) {
                                                    FbUserSession fbUserSession3 = this.A06;
                                                    if (fbUserSession3 != null) {
                                                        MigColorScheme migColorSchemeA0i2 = AbstractC22354AkF.A0i(c0m42);
                                                        InterfaceC30146EAg interfaceC30146EAg2 = this.A09;
                                                        if (interfaceC30146EAg2 != null) {
                                                            View.OnClickListener onClickListenerA002 = this.A00;
                                                            if (onClickListenerA002 == null) {
                                                                onClickListenerA002 = ViewOnClickListenerC34510Gai.A00(this, 66);
                                                                this.A00 = onClickListenerA002;
                                                            }
                                                            C24750yX.A0G(migColorSchemeA0i2, 2);
                                                            C31900EvR c31900EvR = new C31900EvR();
                                                            c31900EvR.A01 = fbUserSession3;
                                                            c31900EvR.A03 = migColorSchemeA0i2;
                                                            c31900EvR.A02 = interfaceC30146EAg2;
                                                            c31900EvR.A00 = onClickListenerA002;
                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                            lithoView3.A11(c31900EvR);
                                                        }
                                                        C24750yX.A0O("controlsContainerListener");
                                                        throw C0RU.createAndThrow();
                                                    }
                                                }
                                                View view3 = this.A05;
                                                if (view3 == null) {
                                                    str = "tileViewLayout";
                                                } else {
                                                    AbstractC22356AkH.A15(view3, -1);
                                                }
                                            } else {
                                                BetterTextView betterTextView2 = this.A0G;
                                                if (betterTextView2 != null) {
                                                    betterTextView2.setText(2132027263);
                                                }
                                                BetterTextView betterTextView3 = this.A0G;
                                                if (betterTextView3 != null) {
                                                    AbstractC22355AkG.A16(betterTextView3, AbstractC22354AkF.A0i(c0m42));
                                                }
                                                View viewA074 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0edb);
                                                C24750yX.A0K(viewA074, strA002);
                                                View viewInflate4 = ((ViewStub) viewA074).inflate();
                                                C24750yX.A0K(viewInflate4, AbstractC165597oP.A00(102));
                                                this.A0D = (FbButton) viewInflate4;
                                                if (this.A06 != null) {
                                                    if (C18N.A1X(C1CO.A03(), 72340842839021548L) && (fbButton = this.A0D) != null) {
                                                        fbButton.setText(2132027268);
                                                    }
                                                    FbButton fbButton2 = this.A0D;
                                                    if (fbButton2 != null) {
                                                        View.OnClickListener onClickListenerA003 = this.A00;
                                                        if (onClickListenerA003 == null) {
                                                            onClickListenerA003 = ViewOnClickListenerC34510Gai.A00(this, 66);
                                                            this.A00 = onClickListenerA003;
                                                        }
                                                        fbButton2.setOnClickListener(onClickListenerA003);
                                                    }
                                                    FbButton fbButton3 = this.A0D;
                                                    if (fbButton3 != null) {
                                                        View.OnTouchListener egn = this.A01;
                                                        if (egn == null) {
                                                            egn = new EGN(this, 0);
                                                            this.A01 = egn;
                                                        }
                                                        fbButton3.setOnTouchListener(egn);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                AbstractC22364AkP.A0q(AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0ee8), c0m42);
                                AbstractC22355AkG.A16((TextView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0ee6), AbstractC22354AkF.A0i(c0m42));
                                ImageView imageView = (ImageView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0ee5);
                                imageView.setImageResource(AbstractC165617oR.A0D(this.A0W).A04(EnumC34131dQ.A1r));
                                imageView.setColorFilter(AbstractC22354AkF.A0i(c0m42).B7P());
                                return;
                            }
                        }
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
