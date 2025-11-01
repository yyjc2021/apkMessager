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
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;

/* renamed from: X.994, reason: invalid class name */
/* loaded from: classes5.dex */
public final class AnonymousClass994 extends C62082rd {
    public static final String __redex_internal_original_name = "EndedCallSurveyFragment";
    public long A00;
    public FbUserSession A01;
    public C208749vw A02;
    public C186958qt A03;
    public InterfaceC22204Ahd A04;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public final C273418w A0D = AbstractC165607oQ.A0M();
    public final C273418w A0A = C273318u.A02(this, 67086);
    public final C273418w A0C = C18N.A0L();
    public final C273418w A0B = C273518x.A00(66450);
    public final C273418w A0E = C273318u.A00(147947);
    public String A05 = "";
    public String A06 = "";

    private final void A01(View view, int i) {
        View viewA0B = AbstractC165617oR.A0B(view, R.id._name_removed__res_0x7f0b187e);
        int i2 = R.id._name_removed__res_0x7f0b16f6;
        if (i == 5) {
            i2 = R.id._name_removed__res_0x7f0b16f8;
        }
        ImageView imageView = (ImageView) AbstractC165617oR.A0B(view, i2);
        imageView.setBackgroundResource(C01903.close_icon_background);
        imageView.setImageResource(AbstractC165617oR.A0D(this.A0D).A04(EnumC34131dQ.A4h));
        if (i == 1) {
            imageView.setRotation(180.0f);
        }
        imageView.setOnClickListener(new ViewOnClickListenerC48802NbF(i, 0, view, viewA0B, this));
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C24750yX.A0G(context, 0);
        super.onAttach(context);
        this.A04 = AbstractC26573Cfw.A00(context);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Resources.NotFoundException {
        String str;
        Resources resources;
        int iA02 = C0DX.A02(378924614);
        C24750yX.A0G(layoutInflater, 0);
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        this.A01 = fbUserSessionA0L;
        String string = null;
        if (fbUserSessionA0L != null) {
            this.A03 = (C186958qt) C1C7.A02(null, fbUserSessionA0L, 66841);
            View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e01d6, viewGroup, false);
            C0M4 c0m4 = this.A0A.A00;
            C175318Gf c175318Gf = (C175318Gf) c0m4.get();
            str = "localCallId";
            String string2 = requireArguments().getString("localCallId");
            if (string2 == null) {
                IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
                C0DX.A08(-1642015136, iA02);
                throw illegalStateExceptionA0O;
            }
            C186958qt c186958qt = this.A03;
            c175318Gf.A02 = null;
            c175318Gf.A04 = string2;
            c175318Gf.A01 = c186958qt;
            C175318Gf.A00(c175318Gf);
            viewInflate.setBackgroundColor(-16777216);
            Drawable drawableA09 = AbstractC165617oR.A0D(this.A0D).A09(EnumC34131dQ.A2J);
            ImageView imageView = (ImageView) viewInflate.findViewById(R.id._name_removed__res_0x7f0b07b8);
            if (imageView != null) {
                imageView.setImageDrawable(drawableA09);
            }
            View viewFindViewById = viewInflate.findViewById(R.id._name_removed__res_0x7f0b07b7);
            if (viewFindViewById != null) {
                A8B.A01(viewFindViewById, this, 38);
                C2KC.A01(viewFindViewById, C0RG.A01);
                Context context = getContext();
                if (context != null && (resources = context.getResources()) != null) {
                    string = resources.getString(2132020112);
                }
                viewFindViewById.setContentDescription(string);
            }
            C174278Bu.A00(this.A0B).markerPoint(887560851, "rating_displayed");
            C208749vw c208749vw = this.A02;
            if (c208749vw != null) {
                C8G2.A05(c208749vw.A00, 300000L);
            }
            A01(viewInflate, 5);
            A01(viewInflate, 1);
            C175318Gf c175318Gf2 = (C175318Gf) c0m4.get();
            if (c175318Gf2.A03 != null) {
                C206129q8 c206129q8 = (C206129q8) C273418w.A0D(c175318Gf2.A08);
                String str2 = c175318Gf2.A04;
                if (str2 != null) {
                    String strValueOf = String.valueOf(c175318Gf2.A03);
                    long j = c175318Gf2.A00;
                    C24750yX.A0G(strValueOf, 1);
                    C62112rg c62112rgA0A = C18O.A0A(((C200939g6) C273418w.A0D(c206129q8.A00)).A00, C18M.A00(1513));
                    if (c62112rgA0A.isSampled()) {
                        c62112rgA0A.A7f("local_call_id", str2);
                        c62112rgA0A.A7f("shared_call_id", strValueOf);
                        c62112rgA0A.A6X("peer_id", Long.valueOf(j));
                        c62112rgA0A.A6X("rating_style", 1L);
                        c62112rgA0A.Beo();
                    }
                }
            }
            C0DX.A08(1569172794, iA02);
            return viewInflate;
        }
        str = "fbUserSession";
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(1947323712);
        C174278Bu.A00(this.A0B).markerPoint(887560851, "rating_dismissed");
        super.onDestroyView();
        C0DX.A08(-1471770556, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C26u c26uA01;
        C1GB c1gbA0T;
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
        AbstractC191478zr abstractC191478zrA00 = AbstractC176918Pr.A00(AbstractC165627oS.A0r(this.A05));
        if (abstractC191478zrA00 instanceof C185368ng) {
            FbUserSession fbUserSession = this.A01;
            if (fbUserSession != null) {
                C36571hz c36571hz = (C36571hz) C1C7.A02(null, fbUserSession, 16670);
                MigColorScheme migColorSchemeA0Z = AbstractC93754aD.A0Z(requireContext().getApplicationContext(), 66204);
                C51332Ox c51332OxA0J = c36571hz.A0J(((C185368ng) abstractC191478zrA00).A00, true);
                c26uA01 = C26D.A01(c41681s6, null, 0);
                c26uA01.A2U();
                C53332Zj c53332ZjA05 = C53322Zi.A05(c41681s6);
                FbUserSession fbUserSession2 = this.A01;
                if (fbUserSession2 != null) {
                    c53332ZjA05.A2P(fbUserSession2);
                    c53332ZjA05.A2R(migColorSchemeA0Z);
                    c53332ZjA05.A2Q(AbstractC53282Ze.A00);
                    c53332ZjA05.A2S(c51332OxA0J);
                    c53332ZjA05.A2L("Profile Picture");
                    c1gbA0T = c53332ZjA05.A2N();
                }
            }
            C24750yX.A0O("fbUserSession");
            throw C0RU.createAndThrow();
        }
        c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A2U();
        I1Z i1z = new I1Z(c41681s6);
        i1z.A0s(this.A06);
        i1z.A0D = "Profile Picture";
        i1z.A0r(EnumC39932IxF.A02);
        i1z.A0q(EnumC39909Iws.A0E);
        c1gbA0T = i1z.A0T(CallerContext.A0B(__redex_internal_original_name));
        lithoView.A10(AbstractC165607oQ.A0X(c26uA01, c1gbA0T));
        View viewFindViewById = view.findViewById(R.id._name_removed__res_0x7f0b120e);
        C0AH.A0B(viewFindViewById, new C37401Hpt(3));
        viewFindViewById.setOnClickListener(new A7l(this, c41681s6, 12));
    }
}
