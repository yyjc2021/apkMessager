package p000X;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.rsys.call.gen.CallModel;
import kotlin.jvm.functions.Function0;

/* renamed from: X.9Bs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C193609Bs extends C62082rd {
    public static final String __redex_internal_original_name = "MultiCallFragment";
    public FbUserSession A00;
    public C8GE A01;
    public boolean A02;
    public final C0K4 A03;
    public final C0K4 A04;
    public final C0K4 A05;

    public C193609Bs() {
        Resources resources;
        Configuration configuration;
        Integer num = C0RG.A0C;
        this.A04 = C187098rB.A00(num, this, 25);
        this.A05 = C187098rB.A00(num, this, 26);
        this.A03 = C187098rB.A00(num, this, 21);
        Context context = getContext();
        this.A02 = (context == null || (resources = context.getResources()) == null || (configuration = resources.getConfiguration()) == null || configuration.orientation != 2) ? false : true;
    }

    public static final void A01(View view, View view2, BTJ btj, C193609Bs c193609Bs, String str) {
        TextView textView = (TextView) AbstractC165617oR.A0B(view2, R.id._name_removed__res_0x7f0b07b3);
        A8B.A01(textView, c193609Bs, 63);
        TextView textView2 = (TextView) AbstractC165617oR.A0B(view2, R.id._name_removed__res_0x7f0b0675);
        A8B.A01(textView2, c193609Bs, 64);
        LithoView lithoView = (LithoView) AbstractC165617oR.A0B(view, R.id._name_removed__res_0x7f0b03a9);
        C271918d c271918d = new C271918d(AbstractC93734aB.A0B(view), 66204);
        C53292Zf c53292Zf = c193609Bs.A02 ? AbstractC53282Ze.A0A : AbstractC53282Ze.A00;
        C53332Zj c53332ZjA05 = C53322Zi.A05(new C41681s6(lithoView.getContext()));
        FbUserSession fbUserSession = c193609Bs.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        c53332ZjA05.A2P(fbUserSession);
        c53332ZjA05.A2R((MigColorScheme) c271918d.get());
        c53332ZjA05.A2Q(c53292Zf);
        c53332ZjA05.A2S((InterfaceC78183kB) btj.A01);
        lithoView.A10(c53332ZjA05.A2N());
        ((TextView) AbstractC165617oR.A0B(view, R.id._name_removed__res_0x7f0b03a7)).setText(((C53062Yh) btj.A00).A03);
        ((TextView) AbstractC165617oR.A0B(view, R.id._name_removed__res_0x7f0b038c)).setText(str);
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        Context context = view2.getContext();
        Drawable drawableA00 = AbstractC36561HYo.A00(C18N.A0F(context), C01903.incoming_conflict_call_control_button_green, c45761zkA0O.A04(btj.A02 ? EnumC34131dQ.A1U : EnumC34131dQ.A5X));
        Drawable drawableA002 = AbstractC36561HYo.A00(C18N.A0F(context), C01903.incoming_conflict_call_control_button_red, c45761zkA0O.A00());
        textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, drawableA00, (Drawable) null, (Drawable) null);
        textView2.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, drawableA002, (Drawable) null, (Drawable) null);
    }

    @Override // androidx.fragment.app.Fragment, p000X.C0LR
    public Context getContext() {
        C8GE c8ge = this.A01;
        if (c8ge == null) {
            Context context = super.getContext();
            c8ge = null;
            if (context != null) {
                String str = ((C9HS) this.A04.getValue()).A00;
                if (this.A00 == null) {
                    C18N.A1A();
                    throw C0RU.createAndThrow();
                }
                c8ge = new C8GE(context, str, C18N.A1X(C1CO.A08(), 36323887043531599L));
            }
            this.A01 = c8ge;
        }
        return c8ge;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C24750yX.A0G(context, 0);
        super.onAttach(context);
        this.A00 = C18P.A0L(this);
        A5X a5x = (A5X) this.A05.getValue();
        C9HS c9hs = a5x.A09;
        Function0 function0A01 = AbstractC79973nY.A01(null, c9hs.A00, false).A01(new C190528y9(a5x, 28), true);
        String str = c9hs.A01;
        a5x.A02 = new C90W(39, AbstractC79973nY.A01(null, str, false).A01(new C190528y9(a5x, 29), true), function0A01);
        CallModel callModelA0i = AbstractC165637oT.A0i(AbstractC79973nY.A01(null, str, false));
        if (callModelA0i == null || !C8R2.A0H(callModelA0i)) {
            return;
        }
        a5x.A01 = ((C8GQ) C273418w.A0D(a5x.A06)).A01(a5x.A05, null, "MultiCallPresenter");
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        BTJ btjA00;
        View view;
        C24750yX.A0G(configuration, 0);
        super.onConfigurationChanged(configuration);
        this.A02 = AnonymousClass001.A1P(configuration.orientation, 2);
        AbstractC201259gm abstractC201259gm = (AbstractC201259gm) ((A5X) this.A05.getValue()).A03.getValue();
        if (abstractC201259gm == null || (btjA00 = abstractC201259gm.A00()) == null || (view = this.mView) == null) {
            return;
        }
        View viewRequireViewById = view.requireViewById(R.id._name_removed__res_0x7f0b03a8);
        C24750yX.A0C(viewRequireViewById);
        View viewRequireViewById2 = view.requireViewById(R.id._name_removed__res_0x7f0b0350);
        C24750yX.A0C(viewRequireViewById2);
        A01(viewRequireViewById, viewRequireViewById2, btjA00, this, abstractC201259gm.A01(AbstractC93734aB.A0B(view)));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-585850238);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e0512, viewGroup, false);
        C24750yX.A0C(viewInflate);
        C0DX.A08(1591186702, iA02);
        return viewInflate;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onDetach() {
        int iA02 = C0DX.A02(113760107);
        super.onDetach();
        A5X a5x = (A5X) this.A05.getValue();
        Function0 function0 = a5x.A02;
        if (function0 != null) {
            function0.invoke();
        }
        A5X.A01(a5x);
        this.A01 = null;
        C0DX.A08(-1523459530, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(1918684102);
        super.onResume();
        ((C191158zE) this.A03.getValue()).A04(((C9HS) this.A04.getValue()).A00, 21);
        C0DX.A08(-723368033, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        View viewRequireViewById = view.requireViewById(R.id._name_removed__res_0x7f0b03a8);
        C24750yX.A0C(viewRequireViewById);
        viewRequireViewById.setOnApplyWindowInsetsListener(ViewOnApplyWindowInsetsListenerC36761Hcr.A00);
        View viewRequireViewById2 = view.requireViewById(R.id._name_removed__res_0x7f0b0350);
        C24750yX.A0C(viewRequireViewById2);
        viewRequireViewById2.setOnApplyWindowInsetsListener(ViewOnApplyWindowInsetsListenerC36762Hcs.A00);
        View viewRequireViewById3 = view.requireViewById(R.id._name_removed__res_0x7f0b1228);
        C24750yX.A0C(viewRequireViewById3);
        ((A5X) this.A05.getValue()).A03.observe(getViewLifecycleOwner(), new HUD(new C22419AlJ(30, this, viewRequireViewById, viewRequireViewById2, viewRequireViewById3, view), 24));
    }
}
