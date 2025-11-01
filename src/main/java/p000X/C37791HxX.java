package p000X;

import android.content.Intent;
import android.graphics.drawable.StateListDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.media.mediapicker.mediapickerenvironment.MediaPickerEnvironment;
import com.facebook.messaging.media.picker.MediaPickerPopupVideoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.composer.MontageComposerFragment;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.attachments.source.MediaResourceSendSource;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.resources.p103ui.FbImageButton;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;

/* renamed from: X.HxX */
/* loaded from: classes8.dex */
public final class C37791HxX extends C62082rd implements InterfaceC44639Kzy {
    public static final String __redex_internal_original_name = "CanvasBaseMediaPickerFragment";
    public FbUserSession A00;
    public C0M4 A01;
    public MediaPickerEnvironment A02;
    public C41999JtV A03;
    public J8Q A04;
    public C41976Jt4 A05;
    public C6HV A06;
    public String A07;
    public View A08;
    public final C0M4 A0D = C271918d.A00(546);
    public final C0M4 A09 = C271918d.A00(114870);
    public final C0M4 A0E = C271818c.A00(114869);
    public final C0M4 A0A = AbstractC36436HSr.A0a();
    public final C0M4 A0B = new C271918d(this, 66203);
    public final C0M4 A0F = C271918d.A00(49243);
    public final C0M4 A0C = C271918d.A00(114808);

    private void A01() {
        if (this.A08 == null || this.A03 != null) {
            return;
        }
        AnonymousClass066.A00(this.A02);
        AnonymousClass066.A00(this.A06);
        HTL htl = (HTL) this.A0D.get();
        FbUserSession fbUserSession = this.A00;
        AnonymousClass066.A00(fbUserSession);
        C41999JtV c41999JtVA0d = htl.A0d((ViewGroup) this.A08, fbUserSession, this.A02, this.A06);
        this.A03 = c41999JtVA0d;
        c41999JtVA0d.A05();
        this.A03.A0A(((C51p) this.A0F.get()).A01(this));
        C41999JtV c41999JtV = this.A03;
        c41999JtV.A0R = new KC1(this);
        c41999JtV.A0Q = new KC0(this);
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A18() {
        super.A18();
        this.A08 = null;
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1P(boolean z, boolean z2) {
        super.A1P(z, z2);
        if (!z) {
            if (this.A07 != null) {
                ((C40912JXp) this.A09.get()).A01(this.A07);
                return;
            }
            return;
        }
        if (isAdded()) {
            A01();
            C41999JtV c41999JtV = this.A03;
            if (c41999JtV != null) {
                AbstractC36438HSt.A1A(c41999JtV.A0T);
                JXS jxs = c41999JtV.A0S;
                if (jxs == null || !jxs.A0A.A0E) {
                    C41999JtV.A02(c41999JtV);
                }
                FbImageButton fbImageButton = c41999JtV.A0X;
                if (fbImageButton != null) {
                    fbImageButton.setVisibility(AbstractC36437HSs.A04(!c41999JtV.A0O.A0C ? 1 : 0));
                }
                C41999JtV c41999JtV2 = this.A03;
                FbUserSession fbUserSession = this.A00;
                AnonymousClass066.A00(fbUserSession);
                c41999JtV2.A08(fbUserSession);
            }
        }
        if (this.A06 != null) {
            if (this.A07 == null) {
                this.A07 = C18P.A0i();
            }
            C40912JXp c40912JXp = (C40912JXp) this.A09.get();
            FbUserSession fbUserSession2 = this.A00;
            AnonymousClass066.A00(fbUserSession2);
            c40912JXp.A00(fbUserSession2, this.A06, this.A07, C18O.A1W(EnumC40731qI.A03, AbstractC40711qG.A00(getContext())));
            ((C40913JXq) this.A01.get()).A01(this.A06, this.A07, "gallery_loaded", ImmutableMap.m424of((Object) "media_picker_type", (Object) "montage_picker"));
        }
        C41976Jt4 c41976Jt4 = this.A05;
        if (c41976Jt4 != null) {
            C42349K4c c42349K4c = c41976Jt4.A00;
            CallerContext callerContext = C42349K4c.A1j;
            MontageComposerFragment montageComposerFragment = c42349K4c.A1D;
            ThreadKey threadKey = montageComposerFragment.A0B.A05;
            if (threadKey != null && C6HW.A04(montageComposerFragment.A0A)) {
                C131586Hi c131586Hi = (C131586Hi) c42349K4c.A0G.get();
                String str = c42349K4c.A1b;
                c131586Hi.A03(threadKey.A06, C0RG.A01, JEY.A00(montageComposerFragment.A0A), str);
            }
            if (!C6HW.A04(montageComposerFragment.A0A) || montageComposerFragment.A0B.A0G == null || c42349K4c.A1h) {
                return;
            }
            c42349K4c.A1h = true;
            if (threadKey != null) {
                C131586Hi c131586Hi2 = (C131586Hi) c42349K4c.A0G.get();
                String str2 = c42349K4c.A1b;
                c131586Hi2.A02(threadKey.A06, C0RG.A0C, C0RG.A01, JEY.A00(montageComposerFragment.A0A), str2);
            }
            C42349K4c.A0J(c42349K4c, montageComposerFragment.A0B.A0G);
        }
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        J8Q j8q;
        C6HV c6hv;
        String strName;
        this.A00 = ECJ.A09(this);
        this.A06 = (C6HV) requireArguments().getSerializable("MONTAGE_COMPOSER_ENTRY_POINT_KEY");
        JQC jqc = (JQC) this.A0E.get();
        C6HV c6hv2 = this.A06;
        if (!jqc.A00) {
            QuickPerformanceLogger quickPerformanceLoggerA0C = C273418w.A0C(jqc.A01);
            if (c6hv2 == null || (strName = c6hv2.name()) == null) {
                strName = "";
            }
            quickPerformanceLoggerA0C.markerStart(5505178, "entry_point", strName);
        }
        this.A01 = C271918d.A00(114868);
        if (bundle == null) {
            Bundle bundle2 = this.mArguments;
            if (bundle2 != null) {
                this.A02 = (MediaPickerEnvironment) bundle2.getParcelable("picker_environment");
                bundle = this.mArguments;
            }
            j8q = this.A04;
            if (j8q != null || !j8q.A00.A1D.A0B.A0I.contains(C6HZ.A02) || (c6hv = this.A06) == null || this.A02 == null) {
                return;
            }
            boolean zA03 = C6HW.A03(c6hv);
            boolean zA02 = C6HW.A02(c6hv);
            C147906v1 c147906v1 = new C147906v1(this.A02);
            c147906v1.A05 = zA03;
            c147906v1.A09 = zA03;
            c147906v1.A0E = zA02;
            c147906v1.A07 = !zA02;
            this.A02 = new MediaPickerEnvironment(c147906v1);
            return;
        }
        this.A02 = (MediaPickerEnvironment) bundle.getParcelable("picker_environment");
        this.A07 = bundle.getString("MONTAGE_CREATION_SESSION_ID");
        j8q = this.A04;
        if (j8q != null) {
        }
    }

    @Override // p000X.InterfaceC44639Kzy
    public EnumC131566Hd Adw() {
        return EnumC131566Hd.A03;
    }

    @Override // p000X.InterfaceC44639Kzy
    public C6HZ Adx() {
        return C6HZ.A04;
    }

    @Override // p000X.InterfaceC44639Kzy
    public boolean Bqr() {
        C41999JtV c41999JtV;
        AnonymousClass066.A00(this.A04);
        if (KD2.A00(this.A04).A00 != EnumC39799Iv6.A02 || (c41999JtV = this.A03) == null) {
            return false;
        }
        FbUserSession fbUserSession = this.A00;
        AnonymousClass066.A00(fbUserSession);
        if (!c41999JtV.A0B()) {
            return false;
        }
        C37893Hzj c37893HzjA05 = ((C93784aG) c41999JtV.A0D.get()).A05(c41999JtV.A03.getContext());
        c37893HzjA05.A03(2132025413);
        c37893HzjA05.A02(2132025412);
        c37893HzjA05.A04(DialogInterfaceOnClickListenerC42096JvP.A00(c41999JtV, 8), 2132025414);
        c37893HzjA05.A05(new DialogInterfaceOnClickListenerC42081JvA(fbUserSession, c41999JtV, 1), 2132025411);
        ((C41804Jnv) c37893HzjA05).A01.A0I = true;
        DialogC37024HhJ dialogC37024HhJA00 = c37893HzjA05.A00();
        c41999JtV.A08 = dialogC37024HhJA00;
        JFP.A00(dialogC37024HhJA00);
        return true;
    }

    @Override // p000X.InterfaceC44639Kzy
    public void BtO() {
        C40287J8i c40287J8i;
        C41976Jt4 c41976Jt4 = this.A05;
        if (c41976Jt4 != null) {
            C42349K4c.A0E(c41976Jt4.A00);
        }
        C41999JtV c41999JtV = this.A03;
        if (c41999JtV != null) {
            FbUserSession fbUserSession = this.A00;
            AnonymousClass066.A00(fbUserSession);
            JXS jxs = c41999JtV.A0S;
            if (jxs == null || (c40287J8i = jxs.A0B) == null) {
                return;
            }
            c40287J8i.A01(fbUserSession);
        }
    }

    @Override // p000X.InterfaceC44639Kzy
    public void Bwv(EnumC39741IuA enumC39741IuA) {
    }

    @Override // p000X.InterfaceC44639Kzy
    public void Bww(boolean z) {
        JXR jxr;
        InterfaceC44604KzO interfaceC44604KzO;
        C41999JtV c41999JtV = this.A03;
        if (c41999JtV == null || (jxr = c41999JtV.A0P) == null || z || (interfaceC44604KzO = jxr.A08) == null) {
            return;
        }
        interfaceC44604KzO.Bws();
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        C41999JtV c41999JtV;
        Uri data;
        C40287J8i c40287J8i;
        C37520HsF c37520HsF;
        if (i != 1 || -1 != i2 || (c41999JtV = this.A03) == null || intent == null || (data = intent.getData()) == null) {
            return;
        }
        C6HV c6hv = c41999JtV.A0U;
        String strA00 = AbstractC22351AkC.A00(321);
        MediaResourceSendSource mediaResourceSendSource = new MediaResourceSendSource(AbstractC157977az.A01(c6hv, 3, true), C5VZ.A07, strA00);
        C5VS c5vsA00 = ((C32994Fgt) c41999JtV.A0C.get()).A00(data, data, intent.getType());
        c5vsA00.A09(mediaResourceSendSource);
        MediaResource mediaResourceA0p = AbstractC93734aB.A0p(c5vsA00);
        JXS jxs = c41999JtV.A0S;
        if (jxs != null && jxs.A0A.A0E && (c37520HsF = jxs.A0G) != null) {
            c37520HsF.A0K.clear();
            c37520HsF.A07();
        }
        C40820JTw c40820JTw = new C40820JTw();
        c40820JTw.A04 = strA00;
        C40821JTx c40821JTx = new C40821JTx(c40820JTw);
        if (c41999JtV.A0R != null) {
            JXS jxs2 = c41999JtV.A0S;
            if (jxs2 != null && (c40287J8i = jxs2.A0B) != null) {
                c40287J8i.A00();
            }
            c41999JtV.A0R.CUe(c40821JTx, mediaResourceA0p);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ImageView imageViewA0k;
        int iA02 = C0DX.A02(1662704828);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e047a, viewGroup, false);
        ImageView imageViewA0k2 = AbstractC36435HSq.A0k(viewInflate, R.id._name_removed__res_0x7f0b1727);
        if (imageViewA0k2 != null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            C0M4 c0m4 = this.A0A;
            stateListDrawable.addState(new int[0], AbstractC36435HSq.A0q(c0m4).A0A(EnumC34131dQ.A1q, -16777216));
            stateListDrawable.addState(new int[]{android.R.attr.state_selected}, AbstractC36435HSq.A0q(c0m4).A0A(EnumC34131dQ.A1p, -16777216));
            imageViewA0k2.setImageDrawable(stateListDrawable);
        }
        MediaPickerEnvironment mediaPickerEnvironment = this.A02;
        if (mediaPickerEnvironment != null && !mediaPickerEnvironment.A0F && mediaPickerEnvironment.A0B && (imageViewA0k = AbstractC36435HSq.A0k(viewInflate, R.id._name_removed__res_0x7f0b1726)) != null) {
            imageViewA0k.setVisibility(0);
            AbstractC36436HSr.A1H(imageViewA0k, EnumC34131dQ.A4I, AbstractC36435HSq.A0q(this.A0A), -1291845633);
            C41976Jt4 c41976Jt4 = this.A05;
            if (c41976Jt4 != null) {
                C42349K4c c42349K4c = c41976Jt4.A00;
                CallerContext callerContext = C42349K4c.A1j;
                c42349K4c.A1L.A0L.A00 = true;
            }
        }
        MediaPickerEnvironment mediaPickerEnvironment2 = this.A02;
        if (mediaPickerEnvironment2 != null && mediaPickerEnvironment2.A0F) {
            View viewFindViewById = viewInflate.findViewById(R.id._name_removed__res_0x7f0b0d88);
            if (viewFindViewById != null) {
                C18P.A11(viewFindViewById, ECF.A0v(this.A0B));
            }
            View viewFindViewById2 = viewInflate.findViewById(R.id._name_removed__res_0x7f0b0ee1);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setVisibility(0);
                TextView textViewA0D = ECF.A0D(viewFindViewById2, R.id._name_removed__res_0x7f0b15a5);
                if (C6HW.A04(this.A06) && textViewA0D != null) {
                    textViewA0D.setText(2132027238);
                    textViewA0D.setTextSize(0, AbstractC93744aC.A05(this).getDimensionPixelSize(C01882._name_removed__res_0x7f190062));
                }
                AbstractC93754aD.A17(viewFindViewById2.findViewById(R.id._name_removed__res_0x7f0b00eb));
            }
        }
        C0DX.A08(-626683569, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        RecyclerView recyclerView;
        int iA02 = C0DX.A02(1686495683);
        super.onDestroy();
        C41999JtV c41999JtV = this.A03;
        if (c41999JtV != null) {
            JXS jxs = c41999JtV.A0S;
            if (jxs != null) {
                FbUserSession fbUserSession = c41999JtV.A07;
                if (jxs.A0F != null) {
                    ((C131646Hq) jxs.A09.get()).A00(fbUserSession, jxs.A0A.A01).Cou(jxs.A0F);
                }
                C40287J8i c40287J8i = jxs.A0B;
                if (c40287J8i != null) {
                    GridLayoutManager gridLayoutManager = c40287J8i.A01;
                    if (gridLayoutManager != null && c40287J8i.A05 != null) {
                        int iA1t = c40287J8i.A01.A1t();
                        for (int iA1r = gridLayoutManager.A1r(); iA1r <= iA1t; iA1r++) {
                            C44C c44cA0l = c40287J8i.A02.A0l(iA1r);
                            if (c44cA0l != null && (c44cA0l instanceof HtT)) {
                                HtT htT = (HtT) c44cA0l;
                                J6O j6o = htT.A04;
                                if (j6o.A05 == C5VO.A0I) {
                                    FbUserSession fbUserSession2 = htT.A00;
                                    MediaPickerPopupVideoView mediaPickerPopupVideoView = j6o.A03;
                                    if (mediaPickerPopupVideoView != null) {
                                        MediaPickerPopupVideoView.A00(fbUserSession2, mediaPickerPopupVideoView, EnumC105054wK.A1k);
                                    }
                                }
                            }
                        }
                    }
                    ViewTreeObserverOnGlobalLayoutListenerC42264K0v viewTreeObserverOnGlobalLayoutListenerC42264K0v = c40287J8i.A03;
                    if (viewTreeObserverOnGlobalLayoutListenerC42264K0v != null && (recyclerView = viewTreeObserverOnGlobalLayoutListenerC42264K0v.A01.A02) != null && recyclerView.getViewTreeObserver() != null) {
                        AbstractC36436HSr.A1B(recyclerView, viewTreeObserverOnGlobalLayoutListenerC42264K0v);
                    }
                }
                C37520HsF c37520HsF = jxs.A0G;
                if (c37520HsF != null) {
                    c37520HsF.A0C = null;
                    c37520HsF.A0K(ImmutableList.m410of());
                }
                RecyclerView recyclerView2 = jxs.A00;
                if (recyclerView2 != null) {
                    recyclerView2.removeAllViews();
                    recyclerView2.A19(null);
                }
                jxs.A0D = null;
            }
            if (c41999JtV.A02 != null) {
                c41999JtV.A01.getContentResolver().unregisterContentObserver(c41999JtV.A02);
                c41999JtV.A02 = null;
            }
        }
        C41976Jt4 c41976Jt4 = this.A05;
        if (c41976Jt4 != null) {
            c41976Jt4.A06(false);
        }
        J8Q j8q = this.A04;
        if (j8q != null && j8q.A00.A1G.A04() == C6HZ.A04 && this.A07 != null) {
            ((C40912JXp) this.A09.get()).A01(this.A07);
        }
        C0DX.A08(-1922132727, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(1462436605);
        C41999JtV c41999JtV = this.A03;
        if (c41999JtV != null) {
            JXS jxs = c41999JtV.A0S;
            if (jxs != null) {
                jxs.A02.A03();
                jxs.A03.A00();
            }
            DialogC37024HhJ dialogC37024HhJ = c41999JtV.A08;
            if (dialogC37024HhJ != null && dialogC37024HhJ.isShowing()) {
                c41999JtV.A08.dismiss();
            }
            DialogC37024HhJ dialogC37024HhJ2 = c41999JtV.A09;
            if (dialogC37024HhJ2 != null && dialogC37024HhJ2.isShowing()) {
                c41999JtV.A09.dismiss();
            }
        }
        super.onPause();
        C0DX.A08(-345739855, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(858813318);
        C41999JtV c41999JtV = this.A03;
        if (c41999JtV != null) {
            FbUserSession fbUserSession = this.A00;
            AnonymousClass066.A00(fbUserSession);
            c41999JtV.A08(fbUserSession);
        }
        super.onResume();
        C0DX.A08(-1071242201, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putParcelable("picker_environment", this.A02);
        bundle.putString("MONTAGE_CREATION_SESSION_ID", this.A07);
        super.onSaveInstanceState(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        J6H j6h;
        int iA02 = C0DX.A02(1255314224);
        C41999JtV c41999JtV = this.A03;
        if (c41999JtV != null) {
            JXS jxs = c41999JtV.A0S;
            if (jxs != null) {
                JUS jus = jxs.A0E;
                if (jus != null) {
                    jus.A08 = false;
                    C34698Gdq c34698Gdq = jus.A03;
                    c34698Gdq.A00 = null;
                    c34698Gdq.AEA();
                }
                C40287J8i c40287J8i = jxs.A0B;
                if (c40287J8i != null) {
                    c40287J8i.A00();
                }
            }
            JXR jxr = c41999JtV.A0P;
            if (jxr != null && (j6h = jxr.A0B) != null) {
                C0M4 c0m4 = j6h.A02;
                ((C48Q) c0m4.get()).Cwp(null);
                ((C48Q) c0m4.get()).AEA();
                j6h.A07 = false;
            }
        }
        super.onStop();
        C0DX.A08(-841769584, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.A08 = view;
        J8Q j8q = this.A04;
        if (j8q != null && j8q.A00.A1G.A04() == C6HZ.A04) {
            A01();
            C41999JtV c41999JtV = this.A03;
            if (c41999JtV != null) {
                FbUserSession fbUserSession = this.A00;
                AnonymousClass066.A00(fbUserSession);
                c41999JtV.A08(fbUserSession);
            }
        }
        if (this.A06 != null) {
            C41951JsL c41951JsL = (C41951JsL) this.A0C.get();
            FbUserSession fbUserSession2 = this.A00;
            AnonymousClass066.A00(fbUserSession2);
            C6HV c6hv = this.A06;
            C24750yX.A0I(fbUserSession2, c6hv);
            C40974Ja4 c40974Ja4A00 = C41951JsL.A00(c41951JsL);
            C2KN c2kn = C2KN.A0U;
            C2KO c2ko = C2KO.A0i;
            C2KS c2ks = C2KS.A0v;
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c40974Ja4A00.A00), C18M.A00(1756));
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A0B();
                C37730Hvh c37730Hvh = new C37730Hvh();
                AbstractC22358AkJ.A15(c2kn, c2ko, c37730Hvh);
                c37730Hvh.A01(C6HW.A00(c6hv), "entry_point");
                c62112rgA0A.A7h(c37730Hvh, "surface");
                C37731Hvi c37731Hvi = new C37731Hvi();
                c37731Hvi.A01(c2ks, "type");
                c62112rgA0A.A7h(c37731Hvi, "target");
                c62112rgA0A.Beo();
            }
        }
    }
}
