package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbui.widget.layout.ImageBlockLayout;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.payments.p093ui.ctabutton.SingleTextCtaButtonView;
import com.facebook.payments.p2p.form.PaymentSectionsParams;
import com.facebook.widget.text.textwithentitiesview.TextWithEntitiesView;
import java.text.SimpleDateFormat;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hwz */
/* loaded from: classes8.dex */
public final class C37759Hwz extends C62082rd {
    public static final String __redex_internal_original_name = "PaymentSectionsFragment";
    public Context A00;
    public LinearLayout A01;
    public LinearLayout A02;
    public FbUserSession A03;
    public C40774JRt A04;
    public C40791JSl A05;
    public PaymentSectionsParams A06;
    public C40455JEy A07;

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A03 = AbstractC35491g3.A00(this, (InterfaceC90234Iy) AbstractC76803hP.A0G(requireContext()));
        this.A07 = (C40455JEy) AbstractC272018e.A05(115389);
        this.A04 = (C40774JRt) AbstractC272018e.A05(115388);
        Bundle bundle2 = this.mArguments;
        AnonymousClass066.A00(bundle2);
        this.A06 = (PaymentSectionsParams) bundle2.getParcelable(AbstractC44809L6o.A00(512));
        this.A00 = C0DE.A06(getContext(), R.attr._name_removed__res_0x7f040a90, C01942._name_removed__res_0x7f1f036f);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-139764443);
        View viewA0C = ECF.A0C(layoutInflater.cloneInContext(this.A00), viewGroup, C01932._name_removed__res_0x7f1e0612);
        C0DX.A08(474768972, iA02);
        return viewA0C;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:126:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0242  */
    /* JADX WARN: Type inference failed for: r0v108, types: [android.view.View, com.facebook.payments.ui.ctabutton.SingleTextCtaButtonView] */
    /* JADX WARN: Type inference failed for: r0v109, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v25, types: [android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r0v26, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r0v27, types: [android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r3v3, types: [X.HTS, X.IkI, android.view.View] */
    /* JADX WARN: Type inference failed for: r3v4, types: [X.IdA, X.IdE, android.view.View, android.view.View$OnClickListener, com.facebook.payments.ui.PaymentFormEditTextView] */
    /* JADX WARN: Type inference failed for: r3v5, types: [X.IdE] */
    /* JADX WARN: Type inference failed for: r3v7, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v8, types: [X.Ijb, android.view.View, android.view.View$OnClickListener, android.widget.LinearLayout, com.facebook.widget.CustomLinearLayout] */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.IjD, android.view.View, android.view.ViewGroup, android.widget.LinearLayout, com.facebook.widget.CustomLinearLayout] */
    /* JADX WARN: Type inference failed for: r6v0, types: [X.IjC, android.view.View, android.view.ViewGroup, android.widget.LinearLayout, com.facebook.widget.CustomLinearLayout] */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) {
        C39244IkJ c38965Id9;
        C39244IkJ c39244IkJ;
        super.onViewCreated(view, bundle);
        this.A02 = (LinearLayout) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0d2c);
        this.A01 = (LinearLayout) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0105);
        C4GG it = this.A06.A00.iterator();
        while (it.hasNext()) {
            C58462jc c58462jcA0S = ECF.A0S(it);
            Context context = this.A00;
            String strA0u = c58462jcA0S.A0u(GraphQLStringDefUtil.A00(), "GraphQLPaymentsSectionType");
            if (strA0u == null) {
                strA0u = "DEFAULT";
            }
            ?? c39207IjD = new C39207IjD(context);
            c39207IjD.A00 = strA0u;
            c39207IjD.A0E(C01932._name_removed__res_0x7f1e0611);
            c39207IjD.setOrientation(1);
            String str = c39207IjD.A00;
            AbstractC165617oR.A11(c39207IjD, !str.equals("FOOTER") ? !str.equals("HEADER") ? 0 : c39207IjD.getContext().getColor(C01872._name_removed__res_0x7f18034b) : -1);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C4GG it2 = c58462jcA0S.A1K(3506649, 774605642).iterator();
            while (it2.hasNext()) {
                HT4 ht4A0V = AbstractC93734aB.A0V(it2);
                Context context2 = this.A00;
                String str2 = c39207IjD.A00;
                ?? c39206IjC = new C39206IjC(context2);
                c39206IjC.A00 = str2;
                c39206IjC.A0E(C01932._name_removed__res_0x7f1e0611);
                c39206IjC.setOrientation(0);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C4GG c4ggA0T = AbstractC36440HSv.A0T(ht4A0V, C58462jc.class, -1274708295, -295102722);
                while (c4ggA0T.hasNext()) {
                    C58462jc c58462jcA0S2 = ECF.A0S(c4ggA0T);
                    AnonymousClass066.A00(this.A03);
                    String strA1L = c58462jcA0S2.A1L();
                    if (strA1L != null) {
                        switch (strA1L.hashCode()) {
                            case -1702679004:
                                if (!strA1L.equals("FILE_UPLOAD")) {
                                    break;
                                } else {
                                    ?? viewOnClickListenerC39218Ijb = new ViewOnClickListenerC39218Ijb(context2);
                                    viewOnClickListenerC39218Ijb.A07 = C18N.A11();
                                    viewOnClickListenerC39218Ijb.A08 = false;
                                    viewOnClickListenerC39218Ijb.A05 = (N0J) AbstractC272018e.A07(viewOnClickListenerC39218Ijb.getContext(), 115391);
                                    viewOnClickListenerC39218Ijb.A0E(C01932._name_removed__res_0x7f1e0610);
                                    viewOnClickListenerC39218Ijb.setOrientation(1);
                                    viewOnClickListenerC39218Ijb.A04 = (SingleTextCtaButtonView) AbstractC07540Bh.A02(viewOnClickListenerC39218Ijb, R.id._name_removed__res_0x7f0b17da);
                                    viewOnClickListenerC39218Ijb.A03 = AbstractC36436HSr.A0S(viewOnClickListenerC39218Ijb, R.id._name_removed__res_0x7f0b17de);
                                    viewOnClickListenerC39218Ijb.A06 = AbstractC93764aE.A0P(viewOnClickListenerC39218Ijb, R.id._name_removed__res_0x7f0b0872);
                                    viewOnClickListenerC39218Ijb.A02 = AbstractC07540Bh.A02(viewOnClickListenerC39218Ijb, R.id._name_removed__res_0x7f0b11f4);
                                    viewOnClickListenerC39218Ijb.A01 = AbstractC07540Bh.A02(viewOnClickListenerC39218Ijb, R.id._name_removed__res_0x7f0b073f);
                                    SingleTextCtaButtonView singleTextCtaButtonView = viewOnClickListenerC39218Ijb.A04;
                                    AbstractC36440HSv.A0m(singleTextCtaButtonView.getContext(), singleTextCtaButtonView, C01903.payments_button_enabled_light_blue_background);
                                    SingleTextCtaButtonView singleTextCtaButtonView2 = viewOnClickListenerC39218Ijb.A04;
                                    singleTextCtaButtonView2.A00.setImageResource(C01892.fb_ic_contact_outline_16);
                                    singleTextCtaButtonView2.A00.setVisibility(0);
                                    viewOnClickListenerC39218Ijb.A04.setOnClickListener(viewOnClickListenerC39218Ijb);
                                    viewOnClickListenerC39218Ijb.A01.setOnClickListener(viewOnClickListenerC39218Ijb);
                                    c38965Id9 = viewOnClickListenerC39218Ijb;
                                    if (c38965Id9 instanceof InterfaceC44528KyA) {
                                        C40774JRt c40774JRt = this.A04;
                                        InterfaceC44528KyA interfaceC44528KyA = (InterfaceC44528KyA) c38965Id9;
                                        c40774JRt.A00.add(interfaceC44528KyA);
                                        interfaceC44528KyA.A68(c40774JRt);
                                    }
                                    if (c38965Id9 instanceof InterfaceC44117KrN) {
                                        c38965Id9.A01.add(this);
                                    }
                                    c38965Id9.Cy8(c58462jcA0S2);
                                    c39244IkJ = c38965Id9;
                                    if (c39244IkJ instanceof InterfaceC44118KrO) {
                                        C39243IkI c39243IkI = (C39243IkI) ((InterfaceC44118KrO) c39244IkJ);
                                        if ("HEADER".equals(c39206IjC.A00)) {
                                            c39243IkI.A03.setTextSize(C0CS.A06(c39243IkI.getResources(), C01882._name_removed__res_0x7f190017));
                                            c39243IkI.A00.setPadding(0, 0, 0, 0);
                                            AbstractC165617oR.A11(c39243IkI.A01, 0);
                                        }
                                    }
                                    c39244IkJ.setLayoutParams(new LinearLayout.LayoutParams(-1, -1, 1.0f));
                                    c39206IjC.addView(c39244IkJ);
                                    break;
                                }
                            case -711527608:
                                if (!strA1L.equals("TEXT_FIELD")) {
                                    break;
                                } else {
                                    c38965Id9 = new C38965Id9(context2);
                                    if (c38965Id9 instanceof InterfaceC44528KyA) {
                                    }
                                    if (c38965Id9 instanceof InterfaceC44117KrN) {
                                    }
                                    c38965Id9.Cy8(c58462jcA0S2);
                                    c39244IkJ = c38965Id9;
                                    if (c39244IkJ instanceof InterfaceC44118KrO) {
                                    }
                                    c39244IkJ.setLayoutParams(new LinearLayout.LayoutParams(-1, -1, 1.0f));
                                    c39206IjC.addView(c39244IkJ);
                                    break;
                                }
                                break;
                            case 2090926:
                                if (!strA1L.equals("DATE")) {
                                    break;
                                } else {
                                    ?? viewOnClickListenerC38966IdA = new ViewOnClickListenerC38966IdA(context2);
                                    viewOnClickListenerC38966IdA.A02 = null;
                                    viewOnClickListenerC38966IdA.A00 = AbstractC93744aC.A0G();
                                    viewOnClickListenerC38966IdA.setOnClickListener(viewOnClickListenerC38966IdA);
                                    viewOnClickListenerC38966IdA.A01 = new SimpleDateFormat("yyyy-MM-dd");
                                    viewOnClickListenerC38966IdA.setForeground((Drawable) C0DE.A09(viewOnClickListenerC38966IdA.getContext(), android.R.attr.selectableItemBackground).orNull());
                                    viewOnClickListenerC38966IdA.A02.setCursorVisible(false);
                                    c38965Id9 = viewOnClickListenerC38966IdA;
                                    if (c38965Id9 instanceof InterfaceC44528KyA) {
                                    }
                                    if (c38965Id9 instanceof InterfaceC44117KrN) {
                                    }
                                    c38965Id9.Cy8(c58462jcA0S2);
                                    c39244IkJ = c38965Id9;
                                    if (c39244IkJ instanceof InterfaceC44118KrO) {
                                    }
                                    c39244IkJ.setLayoutParams(new LinearLayout.LayoutParams(-1, -1, 1.0f));
                                    c39206IjC.addView(c39244IkJ);
                                    break;
                                }
                                break;
                            case 43324620:
                                if (!strA1L.equals("IMAGE_TEXT_FIELD")) {
                                    break;
                                } else {
                                    ?? c39243IkI2 = new C39243IkI(context2);
                                    c39243IkI2.setContentView(C01932._name_removed__res_0x7f1e060f);
                                    c39243IkI2.A01 = (ImageBlockLayout) AbstractC07540Bh.A02(c39243IkI2, R.id._name_removed__res_0x7f0b0581);
                                    c39243IkI2.A03 = (TextWithEntitiesView) AbstractC07540Bh.A02(c39243IkI2, R.id._name_removed__res_0x7f0b16b2);
                                    c39243IkI2.A00 = AbstractC36436HSr.A0S(c39243IkI2, R.id._name_removed__res_0x7f0b0a10);
                                    c39243IkI2.A02 = AbstractC93764aE.A0P(c39243IkI2, R.id._name_removed__res_0x7f0b1717);
                                    ImageBlockLayout imageBlockLayout = c39243IkI2.A01;
                                    Context context3 = c39243IkI2.getContext();
                                    imageBlockLayout.A0F(AbstractC36437HSs.A09(context3, C01882._name_removed__res_0x7f19001b));
                                    c39243IkI2.A00.setPadding(AbstractC36437HSs.A09(context3, C01882._name_removed__res_0x7f190004), 0, AbstractC36437HSs.A09(context3, C01882._name_removed__res_0x7f190004), 0);
                                    c38965Id9 = c39243IkI2;
                                    if (c38965Id9 instanceof InterfaceC44528KyA) {
                                    }
                                    if (c38965Id9 instanceof InterfaceC44117KrN) {
                                    }
                                    c38965Id9.Cy8(c58462jcA0S2);
                                    c39244IkJ = c38965Id9;
                                    if (c39244IkJ instanceof InterfaceC44118KrO) {
                                    }
                                    c39244IkJ.setLayoutParams(new LinearLayout.LayoutParams(-1, -1, 1.0f));
                                    c39206IjC.addView(c39244IkJ);
                                    break;
                                }
                                break;
                            case 1970608946:
                                if (!strA1L.equals("BUTTON")) {
                                    break;
                                } else {
                                    C39244IkJ c39244IkJ2 = new C39244IkJ(context2);
                                    c39244IkJ2.A01 = C18N.A11();
                                    c39244IkJ2.setContentView(C01932._name_removed__res_0x7f1e060e);
                                    SingleTextCtaButtonView singleTextCtaButtonView3 = (SingleTextCtaButtonView) AbstractC07540Bh.A02(c39244IkJ2, R.id._name_removed__res_0x7f0b13f7);
                                    c39244IkJ2.A00 = singleTextCtaButtonView3;
                                    AbstractC36440HSv.A0m(singleTextCtaButtonView3.getContext(), singleTextCtaButtonView3, C01903.payments_button_enabled_light_blue_background);
                                    c38965Id9 = c39244IkJ2;
                                    if (c38965Id9 instanceof InterfaceC44528KyA) {
                                    }
                                    if (c38965Id9 instanceof InterfaceC44117KrN) {
                                    }
                                    c38965Id9.Cy8(c58462jcA0S2);
                                    c39244IkJ = c38965Id9;
                                    if (c39244IkJ instanceof InterfaceC44118KrO) {
                                    }
                                    c39244IkJ.setLayoutParams(new LinearLayout.LayoutParams(-1, -1, 1.0f));
                                    c39206IjC.addView(c39244IkJ);
                                    break;
                                }
                                break;
                        }
                    }
                }
                c39207IjD.addView(c39206IjC);
            }
            ("BOTTOM".equals(c58462jcA0S.A0v(GraphQLStringDefUtil.A00(), "GraphQLPaymentsSectionAnchor", -1413299531)) ? this.A01 : this.A02).addView(c39207IjD);
        }
    }
}
