package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.messaging.rtc.incall.impl.widgets.EndedCallButtonsView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.8yM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C190658yM extends C62082rd {
    public static final String __redex_internal_original_name = "EndedCallFragment";
    public C1928998d A00;
    public C8GE A01;
    public C186958qt A02;
    public final InterfaceC90164Io A03 = C1CO.A08();

    @NeverInline
    public C190658yM() {
    }

    @Override // p000X.AbstractC883449r
    public LayoutInflater A15() {
        boolean zA1X = C18N.A1X(this.A03, 36323895632286550L);
        Context contextRequireContext = requireContext();
        if (!zA1X) {
            return LayoutInflater.from(contextRequireContext);
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(contextRequireContext);
        C24750yX.A0C(layoutInflaterFrom);
        return new C37220Hkc(requireContext(), layoutInflaterFrom);
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A02 = (C186958qt) AbstractC29061Hl.A06(C18P.A0L(this), 66841);
    }

    @Override // androidx.fragment.app.Fragment, p000X.C0LR
    public Context getContext() {
        C8GE c8ge = this.A01;
        if (c8ge == null) {
            Context context = super.getContext();
            if (context != null) {
                String string = requireArguments().getString("local_call_id");
                if (string == null) {
                    throw AnonymousClass001.A0O();
                }
                c8ge = new C8GE(context, string, C18N.A1X(this.A03, 36323887043531599L));
            } else {
                c8ge = null;
            }
            this.A01 = c8ge;
        }
        return c8ge;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(883608043);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e03ab, viewGroup, false);
        C0DX.A08(1924763815, iA02);
        return viewInflate;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onDetach() {
        int iA02 = C0DX.A02(1550056348);
        this.A01 = null;
        super.onDetach();
        C0DX.A08(248222049, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(2122759153);
        super.onResume();
        C186958qt c186958qt = this.A02;
        if (c186958qt == null) {
            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
            C0DX.A08(1494087219, iA02);
            throw illegalStateExceptionA0O;
        }
        C186958qt.A05(c186958qt, 16252964, (short) 2);
        C186958qt.A05(c186958qt, 51592696, (short) 2);
        C0DX.A08(-1143832263, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        ((EndedCallButtonsView) C62082rd.A0U(this, R.id._name_removed__res_0x7f0b07c6)).A00 = new C98Y(this);
    }
}
