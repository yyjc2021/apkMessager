package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.List;

/* renamed from: X.KHj */
/* loaded from: classes8.dex */
public final class C42691KHj implements InterfaceC50571OZg, OX6 {
    public OV0 A00;
    public AbstractC40249J6m A01;
    public ImmutableList A02;
    public boolean A03;
    public final Toolbar A04;
    public final FbUserSession A05;
    public final View.OnClickListener A06;
    public final View.OnTouchListener A07;
    public final InterfaceC44204Ksm A08;

    public C42691KHj(Toolbar toolbar) {
        if (toolbar == null) {
            throw AnonymousClass001.A0O();
        }
        this.A04 = toolbar;
        ImmutableList immutableList = AbstractC41187Jdb.A00;
        this.A02 = ImmutableList.m410of();
        this.A03 = true;
        K07 k07 = new K07(this, 68);
        this.A06 = k07;
        ViewOnTouchListenerC42255K0m viewOnTouchListenerC42255K0m = new ViewOnTouchListenerC42255K0m(this, 15);
        this.A07 = viewOnTouchListenerC42255K0m;
        this.A05 = AbstractC22362AkN.A0B(AbstractC93734aB.A0B(toolbar));
        K2A k2a = new K2A(this, 1);
        this.A08 = k2a;
        toolbar.A0P(k07);
        View viewFindViewById = toolbar.findViewById(R.id._name_removed__res_0x7f0b17d6);
        if (viewFindViewById != null) {
            viewFindViewById.setOnTouchListener(viewOnTouchListenerC42255K0m);
        }
        toolbar.A0K = k2a;
    }

    private final void A00(int i) {
        Toolbar toolbar = this.A04;
        Context context = toolbar.getContext();
        Drawable drawable = context.getDrawable(i);
        if (drawable != null) {
            C45811zp c45811zp = C45801zo.A03;
            drawable.setColorFilter(C45811zp.A00(C0DE.A01(context, R.attr._name_removed__res_0x7f04023f, AbstractC22353AkE.A03(context, EnumC41571rt.A1O))));
        }
        toolbar.A0O(drawable);
    }

    @Override // p000X.OX6
    public void BSb() {
        this.A04.setVisibility(8);
    }

    @Override // p000X.InterfaceC50571OZg
    public void CwY(View.OnClickListener onClickListener) {
        throw AnonymousClass001.A0q("Not supported. Try setHasBackButton().");
    }

    @Override // p000X.InterfaceC50571OZg
    public void Cwm(List list) {
        if (list == null) {
            list = ImmutableList.m410of();
        }
        this.A02 = ImmutableList.copyOf((Collection) list);
        K2O k2oA0F = this.A04.A0F();
        k2oA0F.clear();
        ImmutableList immutableList = AbstractC41187Jdb.A00;
        ImmutableList immutableList2 = this.A02;
        C24750yX.A0B(immutableList2);
        AbstractC40474JFt.A00(k2oA0F, immutableList2);
        AbstractC41187Jdb.A00(k2oA0F, this.A05, this.A01, this.A02);
    }

    @Override // p000X.InterfaceC50571OZg
    public void Czd(boolean z) {
        if (this.A03 != z) {
            this.A03 = z;
            if (z) {
                A00(R.drawable.fb_abc_ic_ab_back_mtrl_am_alpha);
            } else {
                this.A04.A0O(null);
            }
        }
    }

    @Override // p000X.InterfaceC50571OZg
    public void D1u(OV0 ov0) {
        C24750yX.A0G(ov0, 0);
        this.A00 = ov0;
    }

    @Override // p000X.InterfaceC50571OZg
    public void D2D(AbstractC40249J6m abstractC40249J6m) {
        this.A01 = abstractC40249J6m;
    }

    @Override // p000X.InterfaceC50571OZg
    public void D5Y(int i) {
        D5Z(this.A04.getResources().getString(i));
    }

    @Override // p000X.InterfaceC50571OZg
    public void D5Z(CharSequence charSequence) {
        this.A04.A0S(charSequence);
    }

    @Override // p000X.InterfaceC50571OZg
    public void D5d(View.OnClickListener onClickListener) {
        Czd(false);
        A00(C01892.fb_abc_ic_clear_mtrl_alpha);
        D1u(new O12(this, onClickListener, 7));
    }

    @Override // p000X.OX6
    public void DAi() {
        this.A04.setVisibility(0);
    }
}
