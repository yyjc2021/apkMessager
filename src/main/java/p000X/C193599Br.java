package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import java.util.Set;

/* renamed from: X.9Br */
/* loaded from: classes5.dex */
public final class C193599Br extends C62082rd {
    public static final String __redex_internal_original_name = "EndedCallCustomSurveyFragment";
    public long A00;
    public Context A01;
    public View A02;
    public C206069q1 A03;
    public boolean A07;
    public final C273418w A08 = AbstractC165607oQ.A0M();
    public final C273418w A09 = C273318u.A00(69457);
    public final Set A0A = AbstractC165607oQ.A1B();
    public String A06 = "";
    public String A04 = "";
    public String A05 = "";
    public final C0K4 A0B = C187138rF.A00(C0RG.A0C, this, 19);

    private final void A01(View view, String str, int i) {
        View viewRequireViewById = view.requireViewById(i);
        C24750yX.A0C(viewRequireViewById);
        Context context = this.A01;
        if (context != null) {
            Resources resources = context.getResources();
            Context context2 = this.A01;
            if (context2 != null) {
                viewRequireViewById.setBackground(resources.getDrawable(C01903.options_button_background, context2.getTheme()));
                viewRequireViewById.setOnClickListener(new A7u(this, viewRequireViewById, str, 4));
                return;
            }
        }
        C24750yX.A0O("darkTheme");
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1722787050);
        C24750yX.A0G(layoutInflater, 0);
        this.A01 = AbstractC41929Jru.A01(requireContext());
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e01d2, viewGroup, false);
        Context contextRequireContext = requireContext();
        EnumC41571rt enumC41571rt = EnumC41571rt.A04;
        C41611rx c41611rx = C41601rw.A02;
        viewInflate.setBackgroundColor(c41611rx.A03(contextRequireContext, enumC41571rt));
        Drawable drawableA0A = AbstractC165617oR.A0D(this.A08).A0A(EnumC34131dQ.A2J, c41611rx.A01(requireContext()));
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id._name_removed__res_0x7f0b07b8);
        if (imageView != null) {
            imageView.setImageDrawable(drawableA0A);
        }
        View viewFindViewById = viewInflate.findViewById(R.id._name_removed__res_0x7f0b07b7);
        if (viewFindViewById != null) {
            A8B.A01(viewFindViewById, this, 44);
            C2KC.A01(viewFindViewById, C0RG.A01);
        }
        A01(viewInflate, "qualified_lead", R.id._name_removed__res_0x7f0b1269);
        A01(viewInflate, AbstractC44809L6o.A00(152), R.id._name_removed__res_0x7f0b1254);
        A01(viewInflate, "appointment_scheduled", R.id._name_removed__res_0x7f0b0141);
        View viewFindViewById2 = viewInflate.findViewById(R.id._name_removed__res_0x7f0b143e);
        Context context = this.A01;
        if (context != null) {
            Resources resources = context.getResources();
            Context context2 = this.A01;
            if (context2 != null) {
                viewFindViewById2.setBackground(resources.getDrawable(C01903.send_feedback_button_background, context2.getTheme()));
                A8B.A01(viewFindViewById2, this, 46);
                this.A02 = viewInflate;
                C0DX.A08(1878666722, iA02);
                return viewInflate;
            }
        }
        C24750yX.A0O("darkTheme");
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-1721021049);
        super.onDestroy();
        this.A02 = null;
        C0DX.A08(-755638987, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        TextView textView = (TextView) view.findViewById(R.id._name_removed__res_0x7f0b0372);
        Resources resourcesA05 = AbstractC93744aC.A05(this);
        long jA07 = AbstractC93734aB.A07(this.A00);
        long j = jA07 / 3600;
        long j2 = jA07 - (3600 * j);
        long j3 = j2 / 60;
        long j4 = j2 - (60 * j3);
        String strLocaleSafe = j == 0 ? StringFormatUtil.formatStrLocaleSafe("%d:%02d", Long.valueOf(j3), Long.valueOf(j4)) : StringFormatUtil.formatStrLocaleSafe("%d:%02d:%02d", Long.valueOf(j), Long.valueOf(j3), Long.valueOf(j4));
        C24750yX.A0F(strLocaleSafe);
        textView.setText(AbstractC93744aC.A0l(resourcesA05, strLocaleSafe, 2132035157));
        LithoView lithoView = (LithoView) AbstractC165617oR.A0B(requireView(), R.id._name_removed__res_0x7f0b1220);
        C41681s6 c41681s6 = new C41681s6(view.getContext());
        C26u c26uA00 = C26D.A00(c41681s6);
        c26uA00.A2U();
        I1Z i1z = new I1Z(c41681s6);
        i1z.A0s(this.A06);
        i1z.A0D = "Profile Picture";
        i1z.A0r(EnumC39932IxF.A02);
        i1z.A0q(EnumC39909Iws.A0E);
        lithoView.A10(AbstractC165607oQ.A0X(c26uA00, i1z.A0T(CallerContext.A0B(__redex_internal_original_name))));
        A8B.A01(view.findViewById(R.id._name_removed__res_0x7f0b120e), c41681s6, 45);
        C205549p2 c205549p2 = (C205549p2) C273418w.A0D(this.A09);
        String str = this.A04;
        String str2 = (String) this.A0B.getValue();
        Long lA0g = AbstractC18180ln.A0g(this.A05);
        C24750yX.A0G(str, 0);
        C24750yX.A0G(str2, 1);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c205549p2.A00), "page_rtc_reported_outcomes_survey_shown");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("page_id", str);
            c62112rgA0A.A7f("local_call_id", str2);
            c62112rgA0A.A6X("peer_id", lA0g);
            c62112rgA0A.Beo();
        }
        C206069q1 c206069q1 = this.A03;
        if (c206069q1 != null) {
            C8G2.A05(c206069q1.A00, 300000L);
        }
    }
}
