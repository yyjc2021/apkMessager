package com.facebook.stickers.keyboardls.stickergrid;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbLinearLayout;
import com.facebook.stickers.model.Sticker;
import com.facebook.widget.CustomFrameLayout;
import com.facebook.widget.recyclerview.BetterGridLayoutManager;
import com.facebook.widget.text.BetterTextView;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;
import p000X.AbstractC07540Bh;
import p000X.AbstractC165637oT;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC272018e;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36438HSt;
import p000X.AbstractC56454S8e;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0RG;
import p000X.C0X0;
import p000X.C18N;
import p000X.C1C4;
import p000X.C24750yX;
import p000X.C271918d;
import p000X.C273318u;
import p000X.C36749Hce;
import p000X.C37489Hrk;
import p000X.C37539HsY;
import p000X.C40884JWn;
import p000X.C4GG;
import p000X.C5NW;
import p000X.C5VY;
import p000X.CKJ;
import p000X.ECG;
import p000X.HTL;
import p000X.InterfaceC30094E8g;
import p000X.InterfaceC44608KzS;
import p000X.J7X;
import p000X.JFM;
import p000X.JOX;
import p000X.KT4;
import p000X.KT6;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class StickerGridView extends CustomFrameLayout {
    public int A00;
    public GridLayoutManager A01;
    public RecyclerView A02;
    public FbLinearLayout A03;
    public FbLinearLayout A04;
    public C37489Hrk A05;
    public J7X A06;
    public BetterTextView A07;
    public BetterTextView A08;
    public BetterTextView A09;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickerGridView(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        A01();
    }

    public static final ImmutableList A00(ImmutableList immutableList, Integer num) {
        C24750yX.A0G(immutableList, 0);
        ImmutableList.Builder builder = ImmutableList.builder();
        if (num != null) {
            builder.add((Object) new C40884JWn(null, num));
        }
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            builder.add((Object) new C40884JWn((Sticker) c4ggA0e.next(), C0RG.A00));
        }
        return C1C4.A01(builder);
    }

    private final void A01() throws Resources.NotFoundException {
        AbstractC272018e.A05(164131);
        Context context = getContext();
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(context);
        C24750yX.A0G(fbUserSessionA0G, 1);
        C37489Hrk c37489Hrk = new C37489Hrk(C37489Hrk.A0L);
        c37489Hrk.A02 = fbUserSessionA0G;
        c37489Hrk.A00 = context;
        c37489Hrk.A06 = C273318u.A00(471);
        c37489Hrk.A07 = C273318u.A00(472);
        c37489Hrk.A09 = C273318u.A00(69152);
        c37489Hrk.A04 = C273318u.A00(69267);
        c37489Hrk.A08 = C273318u.A00(69266);
        c37489Hrk.A0E = ((HTL) C271918d.A00(151).get()).A1M(context, fbUserSessionA0G, null, null, false);
        c37489Hrk.A05 = C273318u.A00(101275);
        c37489Hrk.A03 = C273318u.A00(68588);
        c37489Hrk.A0F = C5VY.A0E;
        LightColorScheme lightColorSchemeA00 = LightColorScheme.A00();
        c37489Hrk.A0A = lightColorSchemeA00;
        c37489Hrk.A0G = new C5NW(lightColorSchemeA00);
        c37489Hrk.A0H = CKJ.A07;
        c37489Hrk.A0D = new JOX(c37489Hrk);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A05 = c37489Hrk;
        A0T(C01932._name_removed__res_0x7f1e0757);
        BetterTextView betterTextView = (BetterTextView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1563);
        this.A09 = betterTextView;
        AbstractC93754aD.A17(betterTextView);
        this.A07 = (BetterTextView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b155d);
        this.A08 = (BetterTextView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1562);
        this.A04 = (FbLinearLayout) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b155f);
        this.A03 = (FbLinearLayout) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b155e);
        this.A02 = (RecyclerView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b155c);
        A02(this);
        RecyclerView recyclerView = this.A02;
        if (recyclerView != null) {
            recyclerView.A1E(new C37539HsY());
        }
        RecyclerView recyclerView2 = this.A02;
        if (recyclerView2 != null) {
            C37489Hrk c37489Hrk2 = this.A05;
            if (c37489Hrk2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            recyclerView2.A19(c37489Hrk2);
        }
        RecyclerView recyclerView3 = this.A02;
        if (recyclerView3 != null) {
            recyclerView3.A1D(null);
        }
        C37489Hrk c37489Hrk3 = this.A05;
        if (c37489Hrk3 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        J7X j7x = new J7X();
        j7x.A01 = c37489Hrk3;
        j7x.A04 = AnonymousClass001.A0x();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A06 = j7x;
        RecyclerView recyclerView4 = this.A02;
        if (recyclerView4 != null) {
            recyclerView4.A1J(new C36749Hce(this, 7));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A02(StickerGridView stickerGridView) throws Resources.NotFoundException {
        int integer;
        Resources resources;
        int i;
        RecyclerView recyclerView;
        Context contextA0B = AbstractC93734aB.A0B(stickerGridView);
        if (AbstractC22358AkJ.A04(contextA0B) != 2) {
            integer = stickerGridView.A00;
            if (integer == 0) {
                resources = stickerGridView.getResources();
                i = R.integer._name_removed__res_0x7f0c0011;
            }
            BetterGridLayoutManager betterGridLayoutManager = new BetterGridLayoutManager(contextA0B, integer);
            stickerGridView.A01 = betterGridLayoutManager;
            recyclerView = stickerGridView.A02;
            if (recyclerView == null) {
                recyclerView.A1G(betterGridLayoutManager);
                return;
            }
            return;
        }
        resources = stickerGridView.getResources();
        i = R.integer._name_removed__res_0x7f0c0035;
        integer = resources.getInteger(i);
        BetterGridLayoutManager betterGridLayoutManager2 = new BetterGridLayoutManager(contextA0B, integer);
        stickerGridView.A01 = betterGridLayoutManager2;
        recyclerView = stickerGridView.A02;
        if (recyclerView == null) {
        }
    }

    private final void A03(String str) {
        if (str == null || str.length() == 0) {
            BetterTextView betterTextView = this.A09;
            if (betterTextView != null) {
                betterTextView.setVisibility(8);
                return;
            }
            return;
        }
        AbstractC36438HSt.A1A(this.A09);
        BetterTextView betterTextView2 = this.A09;
        if (betterTextView2 != null) {
            betterTextView2.setText(str);
        }
    }

    public final int A0U(String str) {
        C24750yX.A0G(str, 0);
        C37489Hrk c37489Hrk = this.A05;
        if (c37489Hrk == null) {
            throw AnonymousClass001.A0O();
        }
        List list = ((AbstractC56454S8e) c37489Hrk).A00.A02;
        C24750yX.A0C(list);
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Sticker stickerA00 = ((C40884JWn) list.get(i)).A00();
            if (str.equals(stickerA00 != null ? stickerA00.A0D : null)) {
                return i;
            }
        }
        return -1;
    }

    public final ArrayList A0V() {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C37489Hrk c37489Hrk = this.A05;
        if (c37489Hrk != null) {
            List<C40884JWn> list = ((AbstractC56454S8e) c37489Hrk).A00.A02;
            C24750yX.A0C(list);
            for (C40884JWn c40884JWn : list) {
                if (c40884JWn.A01 == C0RG.A00) {
                    Sticker stickerA00 = c40884JWn.A00();
                    if (stickerA00 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    arrayListA0t.add(stickerA00);
                }
            }
        }
        return arrayListA0t;
    }

    public final void A0W() {
        J7X j7x;
        int iA1r;
        int iA1t;
        C37489Hrk c37489Hrk = this.A05;
        if (c37489Hrk == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        c37489Hrk.A0K = true;
        if (JFM.A00(this.A01, this.A02, this.A06, true)) {
            return;
        }
        C37489Hrk c37489Hrk2 = this.A05;
        if (c37489Hrk2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        c37489Hrk2.A07();
        GridLayoutManager gridLayoutManager = this.A01;
        if (gridLayoutManager == null || (j7x = this.A06) == null || j7x.A00 == null || (iA1r = gridLayoutManager.A1r()) > (iA1t = gridLayoutManager.A1t())) {
            return;
        }
        while (true) {
            j7x.A00(iA1r);
            if (iA1r == iA1t) {
                return;
            } else {
                iA1r++;
            }
        }
    }

    public final void A0X() {
        C37489Hrk c37489Hrk = this.A05;
        if (c37489Hrk == null) {
            throw AnonymousClass001.A0O();
        }
        c37489Hrk.A0K = false;
        J7X j7x = this.A06;
        if (j7x != null) {
            j7x.A04.clear();
        }
        JFM.A00(this.A01, this.A02, null, false);
    }

    public final void A0Y() {
        A03(null);
        int iA0D = AbstractC36437HSs.A0D(this.A08);
        FbLinearLayout fbLinearLayout = this.A04;
        if (fbLinearLayout != null) {
            fbLinearLayout.setVisibility(iA0D);
        }
        RecyclerView recyclerView = this.A02;
        if (recyclerView != null) {
            recyclerView.setVisibility(iA0D);
        }
        FbLinearLayout fbLinearLayout2 = this.A04;
        if (fbLinearLayout2 != null) {
            fbLinearLayout2.setVisibility(iA0D);
        }
    }

    public final void A0Z(int i, boolean z) {
        C37489Hrk c37489Hrk = this.A05;
        if (c37489Hrk == null) {
            throw AnonymousClass001.A0O();
        }
        List list = ((AbstractC56454S8e) c37489Hrk).A00.A02;
        C24750yX.A0C(list);
        if (i < list.size()) {
            C40884JWn c40884JWn = (C40884JWn) list.get(i);
            Integer num = z ? C0RG.A0C : C0RG.A00;
            C24750yX.A0G(num, 0);
            c40884JWn.A01 = num;
            c37489Hrk.A08(i);
        }
    }

    public final void A0a(View view, String str, String str2) {
        View view2;
        AbstractC93754aD.A17(this.A02);
        A03(str2);
        if (view != null) {
            FbLinearLayout fbLinearLayout = this.A04;
            if (fbLinearLayout != null) {
                fbLinearLayout.addView(view);
            }
            FbLinearLayout fbLinearLayout2 = this.A04;
            if (fbLinearLayout2 != null) {
                fbLinearLayout2.setVisibility(0);
            }
            view2 = this.A08;
        } else {
            BetterTextView betterTextView = this.A08;
            if (betterTextView != null) {
                betterTextView.setText(str);
            }
            BetterTextView betterTextView2 = this.A08;
            if (betterTextView2 != null) {
                betterTextView2.setVisibility(0);
            }
            view2 = this.A04;
        }
        if (view2 != null) {
            view2.setVisibility(8);
        }
        FbLinearLayout fbLinearLayout3 = this.A03;
        if (fbLinearLayout3 != null) {
            fbLinearLayout3.setVisibility(8);
        }
    }

    public final void A0b(C0X0 c0x0) {
        C24750yX.A0G(c0x0, 0);
        C37489Hrk c37489Hrk = this.A05;
        if (c37489Hrk == null) {
            throw AnonymousClass001.A0O();
        }
        c37489Hrk.A01 = c0x0;
    }

    public final void A0c(MigColorScheme migColorScheme) {
        C24750yX.A0G(migColorScheme, 0);
        BetterTextView betterTextView = this.A09;
        if (betterTextView != null) {
            ECG.A1B(betterTextView, migColorScheme);
        }
        BetterTextView betterTextView2 = this.A08;
        if (betterTextView2 != null) {
            ECG.A1B(betterTextView2, migColorScheme);
        }
        C37489Hrk c37489Hrk = this.A05;
        if (c37489Hrk == null) {
            throw AnonymousClass001.A0O();
        }
        c37489Hrk.A0A = migColorScheme;
        c37489Hrk.A0G = new C5NW(migColorScheme);
    }

    public final void A0d(InterfaceC44608KzS interfaceC44608KzS) {
        C24750yX.A0G(interfaceC44608KzS, 0);
        C37489Hrk c37489Hrk = this.A05;
        if (c37489Hrk == null) {
            throw AnonymousClass001.A0O();
        }
        c37489Hrk.A0B = interfaceC44608KzS;
        J7X j7x = this.A06;
        if (j7x != null) {
            j7x.A00 = interfaceC44608KzS;
        }
    }

    public final void A0e(InterfaceC30094E8g interfaceC30094E8g, ImmutableList immutableList, String str, String str2, boolean z) {
        C37489Hrk c37489Hrk = this.A05;
        if (c37489Hrk == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        c37489Hrk.A0K = z;
        KT4 kt4 = new KT4(this);
        c37489Hrk.A0I = str2;
        ((AbstractC56454S8e) c37489Hrk).A00.A00(kt4, immutableList);
        C37489Hrk c37489Hrk2 = this.A05;
        if (c37489Hrk2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        c37489Hrk2.A0C = interfaceC30094E8g;
        A03(str);
        J7X j7x = this.A06;
        if (j7x != null) {
            j7x.A03 = str2;
        }
    }

    public final void A0f(Sticker sticker, int i) {
        C37489Hrk c37489Hrk = this.A05;
        if (c37489Hrk == null) {
            throw AnonymousClass001.A0O();
        }
        List list = ((AbstractC56454S8e) c37489Hrk).A00.A02;
        C24750yX.A0C(list);
        if (i < list.size()) {
            C40884JWn c40884JWn = (C40884JWn) list.get(i);
            if (sticker != null && c40884JWn.A00 == null) {
                c40884JWn.A00 = sticker;
            }
            c40884JWn.A02 = true;
            c37489Hrk.A08(i);
        }
    }

    public final void A0g(C5VY c5vy) {
        C24750yX.A0G(c5vy, 0);
        C37489Hrk c37489Hrk = this.A05;
        if (c37489Hrk == null) {
            throw AnonymousClass001.A0O();
        }
        c37489Hrk.A0F = c5vy;
        J7X j7x = this.A06;
        if (j7x != null) {
            j7x.A02 = c5vy;
        }
    }

    public final void A0h(ImmutableList immutableList, Integer num) {
        C24750yX.A0G(immutableList, 0);
        C37489Hrk c37489Hrk = this.A05;
        if (c37489Hrk == null) {
            throw AnonymousClass001.A0O();
        }
        ImmutableList immutableListA00 = A00(immutableList, num);
        KT6 kt6 = new KT6(this);
        c37489Hrk.A0I = null;
        ((AbstractC56454S8e) c37489Hrk).A00.A00(kt6, immutableListA00);
    }

    public final void A0i(ImmutableList immutableList, String str, String str2, boolean z) {
        C24750yX.A0G(immutableList, 0);
        A0e(null, A00(immutableList, (Integer) null), str, str2, z);
    }

    public final void A0j(String str) {
        C37489Hrk c37489Hrk = this.A05;
        if (c37489Hrk == null) {
            throw AnonymousClass001.A0O();
        }
        c37489Hrk.A0J = str;
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i) {
        RecyclerView recyclerView = this.A02;
        return recyclerView != null && recyclerView.canScrollVertically(i);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) throws Resources.NotFoundException {
        C24750yX.A0G(configuration, 0);
        super.onConfigurationChanged(configuration);
        A02(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickerGridView(Context context) throws Resources.NotFoundException {
        super(context);
        C24750yX.A0G(context, 1);
        A01();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickerGridView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        A01();
    }
}
