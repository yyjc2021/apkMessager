package p000X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.LithoView;
import com.facebook.messaging.montage.util.colors.MontageBackgroundColor;
import com.facebook.widget.CustomFrameLayout;
import java.io.Serializable;
import redex.C$StoreFenceHelper;

/* renamed from: X.HxW */
/* loaded from: classes8.dex */
public final class C37790HxW extends C62082rd implements InterfaceC44639Kzy {
    public static final String __redex_internal_original_name = "CanvasBasePaletteFragment";
    public FbUserSession A00;
    public C41976Jt4 A01;
    public MontageBackgroundColor A02;
    public View A03;
    public C6HV A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C0WC A09;

    public C37790HxW() {
        C273418w c273418wA00 = C273518x.A00(114795);
        this.A06 = c273418wA00;
        this.A05 = C18N.A0L();
        this.A08 = C273318u.A00(100771);
        this.A09 = AbstractC07270Ab.A00(((C41685Jlm) C273418w.A0D(c273418wA00)).A01);
        this.A07 = AbstractC36436HSr.A0e();
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        C6HV c6hv;
        this.A00 = C18P.A0L(this);
        Bundle bundle2 = this.mArguments;
        Serializable serializable = bundle2 != null ? bundle2.getSerializable("MONTAGE_COMPOSER_ENTRY_POINT_KEY") : null;
        if (!(serializable instanceof C6HV) || (c6hv = (C6HV) serializable) == null) {
            c6hv = C6HV.A1A;
        }
        this.A04 = c6hv;
    }

    public final MontageBackgroundColor A1X() {
        MontageBackgroundColor montageBackgroundColor = this.A02;
        if (montageBackgroundColor == null) {
            montageBackgroundColor = ((C41685Jlm) C273418w.A0D(this.A06)).A01;
            this.A02 = montageBackgroundColor;
            if (montageBackgroundColor == null) {
                C24750yX.A0O("currentBackgroundColor");
                throw C0RU.createAndThrow();
            }
        }
        return montageBackgroundColor;
    }

    public final void A1Y(MontageBackgroundColor montageBackgroundColor) {
        C24750yX.A0G(montageBackgroundColor, 0);
        this.A02 = montageBackgroundColor;
        while (!AbstractC22355AkG.A1a(montageBackgroundColor, this.A09)) {
        }
        View view = this.A03;
        if (view != null) {
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TL_BR, montageBackgroundColor.A01);
            gradientDrawable.setShape(0);
            view.setBackground(gradientDrawable);
        }
    }

    @Override // p000X.InterfaceC44639Kzy
    public EnumC131566Hd Adw() {
        return EnumC131566Hd.A03;
    }

    @Override // p000X.InterfaceC44639Kzy
    public C6HZ Adx() {
        return C6HZ.A06;
    }

    @Override // p000X.InterfaceC44639Kzy
    public boolean Bqr() {
        return false;
    }

    @Override // p000X.InterfaceC44639Kzy
    public void BtO() {
        C41976Jt4 c41976Jt4 = this.A01;
        if (c41976Jt4 != null) {
            C42349K4c c42349K4c = c41976Jt4.A00;
            CallerContext callerContext = C42349K4c.A1j;
            ((AbstractC186918qp) c42349K4c.A0W.get()).A00.markerEnd(5505156, (short) 4);
            JTP.A00(c42349K4c.A17);
            c42349K4c.A11.A0Z();
            KDA kda = c42349K4c.A1L;
            kda.A02();
            kda.D9g();
            c42349K4c.A11.A0h();
        }
        MontageBackgroundColor montageBackgroundColor = this.A02;
        if (montageBackgroundColor != null) {
            C0M4 c0m4 = this.A06.A00;
            if (montageBackgroundColor.equals(((C41685Jlm) c0m4.get()).A01)) {
                return;
            }
            A1Y(((C41685Jlm) c0m4.get()).A01);
        }
    }

    @Override // p000X.InterfaceC44639Kzy
    public void Bwv(EnumC39741IuA enumC39741IuA) {
    }

    @Override // p000X.InterfaceC44639Kzy
    public void Bww(boolean z) {
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x003d  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String str;
        View view;
        int iA02 = C0DX.A02(-1097710563);
        C122295pL c122295pL = (C122295pL) C273418w.A0D(this.A08);
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession != null) {
            C122295pL.A00(fbUserSession, c122295pL, KJX.A01(new C42564KCk(this), 11));
            if (viewGroup != null) {
                C273418w.A0G(this.A07);
                if (this.A00 != null) {
                    C6HV c6hv = this.A04;
                    if (c6hv == null) {
                        str = "montageComposerEntrypoint";
                    } else if (C6HW.A03(c6hv) && C18N.A1X(C1CO.A03(), 72341152074046048L)) {
                        Context context = getContext();
                        C0WC c0wc = this.A09;
                        C24750yX.A0G(c0wc, 1);
                        C24084Ba5 c24084Ba5 = new C24084Ba5();
                        c24084Ba5.A00 = c0wc;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        view = LithoView.A01(context, c24084Ba5);
                        C24750yX.A0F(view);
                    } else {
                        Context context2 = getContext();
                        if (context2 == null) {
                            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
                            C0DX.A08(-1965856313, iA02);
                            throw illegalStateExceptionA0O;
                        }
                        CustomFrameLayout customFrameLayout = new CustomFrameLayout(context2);
                        this.A03 = customFrameLayout;
                        AbstractC22359AkK.A19(customFrameLayout);
                        view = this.A03;
                        if (view == null) {
                            view = new View(requireContext());
                        }
                    }
                } else {
                    str = "fbUserSession";
                }
            }
            C0DX.A08(-1165150736, iA02);
            return view;
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(33858883);
        super.onDestroyView();
        this.A03 = null;
        C0DX.A08(1538828870, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        MontageBackgroundColor montageBackgroundColor = this.A02;
        if (montageBackgroundColor != null) {
            bundle.putParcelable("bg_color", montageBackgroundColor);
        }
        super.onSaveInstanceState(bundle);
    }
}
