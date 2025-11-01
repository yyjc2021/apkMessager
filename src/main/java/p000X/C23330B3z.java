package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.meta.metaai.aistudio.immersivethread.embodiment.render.AlphaMaskTextureViewRenderer;
import com.meta.metaai.aistudio.immersivethread.view.StackedMediaView;
import java.util.concurrent.ConcurrentLinkedQueue;
import redex.C$StoreFenceHelper;

/* renamed from: X.B3z */
/* loaded from: classes6.dex */
public final class C23330B3z extends C62082rd {
    public static final String __redex_internal_original_name = "AiBotEmbodimentFragment";
    public long A00;
    public FrameLayout A01;
    public LithoView A02;
    public LithoView A03;
    public LithoView A04;
    public Cxg A05;
    public C26749Ciw A06;
    public String A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C0K4 A0D;
    public final C0K4 A0E;
    public final C0K4 A0F;
    public final C0K4 A0G;
    public final C0K4 A0H;
    public final C0K4 A0I;
    public final C0K4 A0J;

    public C23330B3z() {
        Integer num = C0RG.A0C;
        this.A0G = C29682Dwb.A00(num, this, 46);
        this.A08 = AbstractC22354AkF.A0G();
        this.A0D = C29682Dwb.A00(num, this, 44);
        this.A0F = C29682Dwb.A00(num, this, 45);
        this.A0I = C29684Dwd.A00(num, this, 3);
        C0K4 c0k4A00 = C29682Dwb.A00(num, C29682Dwb.A01(this, 47), 48);
        C08O c08oA1G = AbstractC93734aB.A1G(C23154Ay6.class);
        this.A0H = AbstractC22352AkD.A0C(C29682Dwb.A01(c0k4A00, 49), C29692Dwl.A00(this, c0k4A00, 21), C29692Dwl.A00(c0k4A00, null, 20), c08oA1G);
        C29684Dwd c29684DwdA01 = C29684Dwd.A01(this, 4);
        C0K4 c0k4A002 = C29684Dwd.A00(num, C29684Dwd.A01(this, 0), 1);
        this.A0J = AbstractC22352AkD.A0C(C29684Dwd.A01(c0k4A002, 2), c29684DwdA01, C29692Dwl.A00(c0k4A002, null, 22), AbstractC93734aB.A1G(C23143Axu.class));
        this.A0C = C273318u.A00(49243);
        this.A0B = AbstractC22358AkJ.A0R(this.A0G, 82613);
        this.A09 = AbstractC22354AkF.A0V(this);
        this.A0A = AbstractC165607oQ.A0M();
        this.A0E = AnonymousClass016.A00(num, C29181DoS.A00);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C23058AwG c23058AwG;
        int iA02 = C0DX.A02(-1046464272);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e005a, viewGroup, false);
        AbstractC22364AkP.A0q(viewInflate, this.A09.A00);
        this.A01 = (FrameLayout) viewInflate.requireViewById(R.id._name_removed__res_0x7f0b0789);
        this.A02 = (LithoView) viewInflate.requireViewById(R.id._name_removed__res_0x7f0b0788);
        this.A03 = (LithoView) viewInflate.requireViewById(R.id._name_removed__res_0x7f0b0807);
        this.A04 = (LithoView) viewInflate.requireViewById(R.id._name_removed__res_0x7f0b0bd2);
        FrameLayout frameLayout = this.A01;
        ViewGroup.LayoutParams layoutParams = frameLayout != null ? frameLayout.getLayoutParams() : null;
        C24750yX.A0K(layoutParams, AbstractC165597oP.A00(211));
        ((C125605vf) layoutParams).A0k = (AbstractC93744aC.A05(this).getDisplayMetrics().widthPixels * 7) / 6;
        FrameLayout frameLayout2 = this.A01;
        if (frameLayout2 != null) {
            BQV bqv = (BQV) ((C23143Axu) this.A0J.getValue()).A0F.getValue();
            if (bqv.A07) {
                this.A05 = new Cxg(this);
                this.A06 = new C26749Ciw(this);
                frameLayout2.setVisibility(0);
                C27204CqZ c27204CqZ = (C27204CqZ) this.A0E.getValue();
                Context contextRequireContext = requireContext();
                D5Y d5y = bqv.A02;
                Cxg cxg = this.A05;
                if (cxg == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C26749Ciw c26749Ciw = this.A06;
                if (c26749Ciw == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C24750yX.A0G(d5y, 1);
                c27204CqZ.A01.A01 = d5y;
                if (d5y.A07) {
                    C23057AwF c23057AwF = new C23057AwF(contextRequireContext, null, 0);
                    LayoutInflater.from(contextRequireContext).inflate(C01932._name_removed__res_0x7f1e037b, (ViewGroup) c23057AwF, true);
                    View viewRequireViewById = c23057AwF.requireViewById(R.id._name_removed__res_0x7f0b0a40);
                    C24750yX.A0C(viewRequireViewById);
                    StackedMediaView stackedMediaView = (StackedMediaView) viewRequireViewById;
                    stackedMediaView.A00();
                    c23057AwF.A03 = stackedMediaView;
                    C23046Aw0 c23046Aw0 = new C23046Aw0(contextRequireContext, null, 0);
                    c23046Aw0.A02 = C18N.A10();
                    Resources resources = c23046Aw0.getResources();
                    c23046Aw0.A01 = (int) AbstractC165617oR.A00(resources, 8.0f);
                    c23046Aw0.A00 = AbstractC165617oR.A00(resources, 16.0f);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c23057AwF.A01 = c23046Aw0;
                    c23046Aw0.removeAllViews();
                    int i = (int) (4.0f * C18O.A08(contextRequireContext).density);
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
                    layoutParams2.setMargins(i, i, i, i);
                    c23057AwF.addView(c23046Aw0, layoutParams2);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c27204CqZ.A00 = c23057AwF;
                    c23057AwF.A00 = cxg;
                    c23057AwF.A02 = d5y;
                    c23058AwG = c23057AwF;
                } else {
                    C23058AwG c23058AwG2 = new C23058AwG(contextRequireContext, null, 0);
                    LayoutInflater.from(contextRequireContext).inflate(C01932._name_removed__res_0x7f1e0381, (ViewGroup) c23058AwG2, true);
                    View viewRequireViewById2 = c23058AwG2.requireViewById(R.id._name_removed__res_0x7f0b0a40);
                    C24750yX.A0C(viewRequireViewById2);
                    StackedMediaView stackedMediaView2 = (StackedMediaView) viewRequireViewById2;
                    stackedMediaView2.A00();
                    c23058AwG2.A0B = stackedMediaView2;
                    AlphaMaskTextureViewRenderer alphaMaskTextureViewRenderer = (AlphaMaskTextureViewRenderer) c23058AwG2.requireViewById(R.id._name_removed__res_0x7f0b078b);
                    c23058AwG2.A09 = alphaMaskTextureViewRenderer;
                    C43983Koa c43983Koa = new C43983Koa(c23058AwG2, 44);
                    C24750yX.A0G(alphaMaskTextureViewRenderer, 3);
                    D8V d8v = new D8V();
                    d8v.A01 = c23058AwG2;
                    d8v.A05 = stackedMediaView2;
                    d8v.A00 = alphaMaskTextureViewRenderer;
                    d8v.A07 = c43983Koa;
                    d8v.A06 = new ConcurrentLinkedQueue();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c23058AwG2.A08 = d8v;
                    c23058AwG2.A04 = (TextView) c23058AwG2.requireViewById(R.id._name_removed__res_0x7f0b0435);
                    TextView textView = (TextView) c23058AwG2.requireViewById(R.id._name_removed__res_0x7f0b05d2);
                    c23058AwG2.A05 = textView;
                    c23058AwG2.A01 = (ImageView) c23058AwG2.requireViewById(R.id._name_removed__res_0x7f0b047a);
                    ViewParent parent = textView.getParent();
                    C24750yX.A0K(parent, "null cannot be cast to non-null type android.widget.LinearLayout");
                    c23058AwG2.A03 = (LinearLayout) parent;
                    c23058AwG2.A02 = (LinearLayout) c23058AwG2.requireViewById(R.id._name_removed__res_0x7f0b0cee);
                    c23058AwG2.A0C = AbstractC16250gj.A1H((ImageView) c23058AwG2.requireViewById(R.id._name_removed__res_0x7f0b0ce8), (ImageView) c23058AwG2.requireViewById(R.id._name_removed__res_0x7f0b0ce9), (ImageView) c23058AwG2.requireViewById(R.id._name_removed__res_0x7f0b0cea), (ImageView) c23058AwG2.requireViewById(R.id._name_removed__res_0x7f0b0ceb), (ImageView) c23058AwG2.requireViewById(R.id._name_removed__res_0x7f0b0cec));
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c27204CqZ.A00 = c23058AwG2;
                    c23058AwG2.A06 = cxg;
                    c23058AwG2.A07 = c26749Ciw;
                    c23058AwG2.A09.A03(d5y.A04, d5y.A06);
                    C27623Cyo c27623Cyo = d5y.A00;
                    c23058AwG2.A0A = c27623Cyo;
                    c23058AwG = c23058AwG2;
                    if (c27623Cyo.A00) {
                        if (!c23058AwG2.A0E) {
                            c23058AwG2.A0E = true;
                            CountDownTimerC37144HjO countDownTimerC37144HjO = new CountDownTimerC37144HjO(c23058AwG2);
                            c23058AwG2.A00 = countDownTimerC37144HjO;
                            countDownTimerC37144HjO.start();
                        }
                        c23058AwG2.A02.setVisibility(0);
                        C23058AwG.A00(c23058AwG2, 0);
                        c23058AwG = c23058AwG2;
                    }
                }
                frameLayout2.addView(c23058AwG, new FrameLayout.LayoutParams(-1, -1));
            } else {
                frameLayout2.setVisibility(8);
            }
        }
        C81093pf c81093pfA0O = AbstractC22357AkI.A0O(this.A0B);
        c81093pfA0O.A0D("voice_view_loaded");
        C81093pf.A02(c81093pfA0O, C0RG.A00, 283779575);
        C0DX.A08(-605212302, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        Window window;
        int iA02 = C0DX.A02(800395339);
        super.onDestroyView();
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            window.clearFlags(128);
        }
        C27204CqZ c27204CqZ = (C27204CqZ) this.A0E.getValue();
        C27785D4c c27785D4c = c27204CqZ.A01;
        C27636Cz3 c27636Cz3 = c27785D4c.A02;
        if (c27636Cz3 != null) {
            C27629Cyv c27629Cyv = c27636Cz3.A00;
            C27629Cyv c27629Cyv2 = c27636Cz3.A01;
            CKO cko = CKO.A04;
            C27785D4c.A00(c27785D4c, new D5Z(c27629Cyv, c27629Cyv2, cko, cko, null, null, null, null, false, false));
        }
        InterfaceC30153EAn interfaceC30153EAn = c27204CqZ.A00;
        if (interfaceC30153EAn != null) {
            interfaceC30153EAn.Cbw();
        }
        c27204CqZ.A00 = null;
        FrameLayout frameLayout = this.A01;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        this.A01 = null;
        this.A05 = null;
        this.A06 = null;
        this.A02 = null;
        this.A03 = null;
        this.A04 = null;
        C0DX.A08(880964860, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        int iA02 = C0DX.A02(191432262);
        super.onStop();
        ((C23143Axu) this.A0J.getValue()).A0A.A05();
        C0DX.A08(-2063414678, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Window window;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            window.addFlags(128);
        }
        C29038Dm0.A00(view, this, AbstractC22355AkG.A0E(this), 30);
        view.post(new RunnableC28573Dd1(this));
    }
}
