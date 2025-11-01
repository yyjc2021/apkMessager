package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$layout.C01932;
import com.mapbox.mapboxsdk.C0424R;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class B3m extends C62082rd {
    public static final String __redex_internal_original_name = "SafetyTipsNux";
    public FbUserSession A00;
    public MigColorScheme A01;
    public boolean A02;
    public final C0K4 A04 = AnonymousClass016.A00(C0RG.A0C, new C30379EKm(this, 29));
    public final View.OnClickListener A03 = DFH.A01(this, 149);

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A01 = AbstractC22361AkM.A0V(this);
        this.A00 = C18P.A0L(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-2101004176);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e06eb, viewGroup, false);
        C0DX.A08(679532633, iA02);
        return viewInflate;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        BW5 bw5A00;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        C0K4 c0k4 = this.A04;
        LithoView lithoView = (LithoView) c0k4.getValue();
        C41681s6 c41681s6A0O = AbstractC22352AkD.A0O((LithoView) c0k4.getValue());
        C30379EKm c30379EKm = new C30379EKm(this, 28);
        MigColorScheme migColorScheme = this.A01;
        if (migColorScheme != null) {
            BT7 bt7 = new BT7(DFH.A01(this, 148), null, c41681s6A0O.A0P(2132032543), null);
            if (this.A02) {
                String strA0P = c41681s6A0O.A0P(2132032885);
                CAX cax = new CAX(CO9.A0V, 1.588983f, false);
                EnumC34131dQ enumC34131dQ = EnumC34131dQ.A3U;
                String strA0P2 = c41681s6A0O.A0P(2132032888);
                C29V c29v = C29V.A09;
                C29T c29t = C29T.A0D;
                bw5A00 = BW5.A00(bt7, cax, strA0P, AbstractC22356AkH.A10(BSR.A00(enumC34131dQ, c29v, c29t, strA0P2), BSR.A00(EnumC34131dQ.A47, c29v, c29t, c41681s6A0O.A0P(2132032886)), BSR.A00(EnumC34131dQ.A4M, c29v, c29t, c41681s6A0O.A0P(2132032887))));
            } else {
                String strA0P3 = c41681s6A0O.A0P(2132031461);
                CAX cax2 = new CAX(CO9.A0W, 1.588983f, false);
                EnumC34131dQ enumC34131dQ2 = EnumC34131dQ.A3h;
                String strA0P4 = c41681s6A0O.A0P(2132031463);
                C29V c29v2 = C29V.A09;
                C29T c29t2 = C29T.A0D;
                BSR bsrA00 = BSR.A00(enumC34131dQ2, c29v2, c29t2, strA0P4);
                BSR bsrA002 = BSR.A00(EnumC34131dQ.A15, c29v2, c29t2, c41681s6A0O.A0P(2132031462));
                EnumC34131dQ enumC34131dQ3 = EnumC34131dQ.A16;
                View.OnClickListener onClickListener = this.A03;
                EFW efwA0p = AbstractC165627oS.A0p();
                Resources resourcesA0E = AbstractC93754aD.A0E();
                Context contextA00 = C41681s6.A00(c41681s6A0O);
                MigColorScheme migColorScheme2 = this.A01;
                if (migColorScheme2 != null) {
                    AbstractC30254EFd abstractC30254EFdA0h = AbstractC22352AkD.A0h(contextA00, onClickListener, migColorScheme2, efwA0p);
                    C0DK c0dk = new C0DK(resourcesA0E);
                    c0dk.A02(C0424R.string.mapbox_telemetrySettings);
                    bw5A00 = BW5.A00(bt7, cax2, strA0P3, AbstractC22356AkH.A10(bsrA00, bsrA002, BSR.A00(enumC34131dQ3, c29v2, c29t2, AbstractC22359AkK.A0D(c0dk, abstractC30254EFdA0h, "%1$s", c41681s6A0O.A0P(2132032534)))));
                }
            }
            C24293BdS c24293BdS = new C24293BdS();
            c24293BdS.A02 = c30379EKm;
            c24293BdS.A01 = migColorScheme;
            c24293BdS.A00 = bw5A00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            lithoView.A10(c24293BdS);
            return;
        }
        AbstractC22352AkD.A15();
        throw C0RU.createAndThrow();
    }
}
