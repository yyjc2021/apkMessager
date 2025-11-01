package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;
import com.google.common.base.Optional;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.List;

/* renamed from: X.KHi, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42690KHi implements InterfaceC50571OZg, OX6 {
    public JB6 A00;
    public Optional A01;
    public ImmutableList A02;
    public Menu A03;
    public OV0 A04;
    public AbstractC40249J6m A05;

    public final void A00(Menu menu) {
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(this.A00.A02());
        ImmutableList immutableList = AbstractC41187Jdb.A00;
        ImmutableList immutableList2 = this.A02;
        C24750yX.A0B(immutableList2);
        AbstractC40474JFt.A00(menu, immutableList2);
        AbstractC41187Jdb.A00(menu, fbUserSessionA0G, this.A05, this.A02);
        this.A03 = menu;
    }

    @Override // p000X.OX6
    public void BSb() {
        this.A00.A03();
    }

    @Override // p000X.InterfaceC50571OZg
    public void CwY(View.OnClickListener onClickListener) {
    }

    @Override // p000X.InterfaceC50571OZg
    public void Cwm(List list) {
        this.A02 = list != null ? ImmutableList.copyOf((Collection) list) : ImmutableList.m410of();
        if (this.A03 != null) {
            FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(this.A00.A02());
            Menu menu = this.A03;
            if (menu != null) {
                menu.clear();
            }
            ImmutableList immutableList = AbstractC41187Jdb.A00;
            Menu menu2 = this.A03;
            if (menu2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            ImmutableList immutableList2 = this.A02;
            C24750yX.A0B(immutableList2);
            AbstractC40474JFt.A00(menu2, immutableList2);
            Menu menu3 = this.A03;
            if (menu3 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            AbstractC41187Jdb.A00(menu3, fbUserSessionA0G, this.A05, this.A02);
        }
        Optional optional = this.A01;
        if (optional.isPresent()) {
            ((InterfaceC879547v) optional.get()).DE7();
        }
    }

    @Override // p000X.InterfaceC50571OZg
    public void Czd(boolean z) {
        int iA02 = AbstractC36437HSs.A02(z ? 1 : 0);
        JB6 jb6 = this.A00;
        jb6.A05((z ? 4 : 0) | iA02, iA02 | 4);
        (jb6 instanceof C37355Hod ? ((C37355Hod) jb6).A0B : ((C37354Hoc) jb6).A02).D1h(null);
    }

    @Override // p000X.InterfaceC50571OZg
    public void D1u(OV0 ov0) {
        C24750yX.A0G(ov0, 0);
        this.A04 = ov0;
    }

    @Override // p000X.InterfaceC50571OZg
    public void D2D(AbstractC40249J6m abstractC40249J6m) {
        this.A05 = abstractC40249J6m;
    }

    @Override // p000X.InterfaceC50571OZg
    public void D5Y(int i) {
        JB6 jb6 = this.A00;
        jb6.A05(10, 26);
        jb6.A04(i);
    }

    @Override // p000X.InterfaceC50571OZg
    public void D5Z(CharSequence charSequence) {
        JB6 jb6 = this.A00;
        jb6.A05(10, 26);
        (jb6 instanceof C37355Hod ? ((C37355Hod) jb6).A0B : ((C37354Hoc) jb6).A02).D5Z(charSequence);
    }

    @Override // p000X.InterfaceC50571OZg
    public void D5d(View.OnClickListener onClickListener) {
        JB6 jb6 = this.A00;
        Context contextA02 = jb6.A02();
        Drawable drawable = contextA02.getDrawable(C01892.fb_abc_ic_clear_mtrl_alpha);
        if (drawable != null) {
            C45811zp c45811zp = C45801zo.A03;
            drawable.setColorFilter(C45811zp.A00(C0DE.A01(contextA02, R.attr._name_removed__res_0x7f04023f, AbstractC22353AkE.A03(contextA02, EnumC41571rt.A1O))));
        }
        (jb6 instanceof C37355Hod ? ((C37355Hod) jb6).A0B : ((C37354Hoc) jb6).A02).D1h(drawable);
        D1u(new O12(contextA02, onClickListener, 6));
    }

    @Override // p000X.OX6
    public void DAi() {
        JB6 jb6 = this.A00;
        if (!(jb6 instanceof C37355Hod)) {
            ((K27) ((C37354Hoc) jb6).A02).A09.setVisibility(0);
            return;
        }
        C37355Hod c37355Hod = (C37355Hod) jb6;
        if (c37355Hod.A0F) {
            c37355Hod.A0F = false;
            C37355Hod.A01(c37355Hod, false);
        }
    }
}
