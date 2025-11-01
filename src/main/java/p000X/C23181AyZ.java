package p000X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbFrameLayout;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.AyZ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23181AyZ extends C4K7 {
    public Context A00;
    public C0X0 A01;
    public C2ON A02;
    public FbUserSession A03;
    public C23341B4m A04;
    public CUR A05;
    public List A06;

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ void A0E(C44C c44c) {
        ViewOnClickListenerC23216Az8 viewOnClickListenerC23216Az8 = (ViewOnClickListenerC23216Az8) c44c;
        C24750yX.A0G(viewOnClickListenerC23216Az8, 0);
        CZL czl = viewOnClickListenerC23216Az8.A08;
        if (czl != null) {
            czl.A0B = true;
            czl.A01(true);
            CZL czl2 = viewOnClickListenerC23216Az8.A08;
            if (czl2 != null) {
                czl2.A02(this.A05.A02.A0E);
                return;
            }
        }
        C24750yX.A0O("embeddedThreadViewCreator");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ void A0H(C44C c44c) {
        ViewOnClickListenerC23216Az8 viewOnClickListenerC23216Az8 = (ViewOnClickListenerC23216Az8) c44c;
        C24750yX.A0G(viewOnClickListenerC23216Az8, 0);
        CZL czl = viewOnClickListenerC23216Az8.A08;
        if (czl == null) {
            C24750yX.A0O("embeddedThreadViewCreator");
            throw C0RU.createAndThrow();
        }
        czl.A0B = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00e9  */
    @Override // p000X.C4K7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void Bro(C44C c44c, int i) {
        BRU bru;
        ViewOnClickListenerC23216Az8 viewOnClickListenerC23216Az8 = (ViewOnClickListenerC23216Az8) c44c;
        C24750yX.A0G(viewOnClickListenerC23216Az8, 0);
        boolean zA1P = AnonymousClass001.A1P(((C23938BRp) this.A05.A02.A0D.getValue()).A00, i);
        Context context = this.A00;
        FbUserSession fbUserSession = this.A03;
        BRU bru2 = (BRU) this.A06.get(i);
        C18O.A1K(context, 0, fbUserSession);
        C24750yX.A0G(bru2, 2);
        viewOnClickListenerC23216Az8.A07 = bru2;
        View view = viewOnClickListenerC23216Az8.A01;
        viewOnClickListenerC23216Az8.A09 = (FbFrameLayout) view.findViewById(R.id._name_removed__res_0x7f0b02b1);
        ViewGroup viewGroup = (ViewGroup) view.findViewById(R.id._name_removed__res_0x7f0b00dd);
        viewOnClickListenerC23216Az8.A06 = (C81093pf) C1C7.A05(fbUserSession, 82613);
        C0X0 c0x0 = viewOnClickListenerC23216Az8.A02;
        CUR cur = viewOnClickListenerC23216Az8.A05;
        BRU bru3 = viewOnClickListenerC23216Az8.A07;
        String str = "currentPreviewItemViewState";
        if (bru3 != null) {
            C2ON c2on = viewOnClickListenerC23216Az8.A03;
            C18O.A1M(c0x0, 2, cur);
            CZL czl = new CZL();
            czl.A01 = context;
            czl.A03 = c0x0;
            czl.A05 = fbUserSession;
            czl.A08 = cur;
            czl.A0A = bru3;
            czl.A04 = c2on;
            czl.A09 = viewOnClickListenerC23216Az8;
            czl.A06 = C273518x.A00(67762);
            czl.A07 = AbstractC29061Hl.A02(fbUserSession, 82613);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            viewOnClickListenerC23216Az8.A08 = czl;
            C23054Aw9 c23054Aw9 = new C23054Aw9(czl.A01, czl);
            c23054Aw9.setId(View.generateViewId());
            AbstractC22356AkH.A15(c23054Aw9, -1);
            int dimension = (int) c23054Aw9.getResources().getDimension(2132344848);
            C27263Crb c27263Crb = czl.A08.A01;
            c23054Aw9.setPadding(0, dimension, 0, c27263Crb.A01 + c27263Crb.A00);
            c23054Aw9.setClipToPadding(false);
            czl.A02 = c23054Aw9;
            if (zA1P) {
                CZL czl2 = viewOnClickListenerC23216Az8.A08;
                if (czl2 == null) {
                    str = "embeddedThreadViewCreator";
                } else {
                    czl2.A00();
                    viewGroup.removeAllViews();
                    viewGroup.addView(c23054Aw9, new FrameLayout.LayoutParams(-1, -1));
                    C34781ei c34781ei = (C34781ei) C272118f.A01(67762);
                    viewOnClickListenerC23216Az8.A0A = C18N.A1X(C1CO.A08(), 36325471886334487L);
                    bru = viewOnClickListenerC23216Az8.A07;
                    if (bru != null) {
                    }
                }
            } else {
                viewGroup.removeAllViews();
                viewGroup.addView(c23054Aw9, new FrameLayout.LayoutParams(-1, -1));
                C34781ei c34781ei2 = (C34781ei) C272118f.A01(67762);
                viewOnClickListenerC23216Az8.A0A = C18N.A1X(C1CO.A08(), 36325471886334487L);
                bru = viewOnClickListenerC23216Az8.A07;
                if (bru != null) {
                    viewOnClickListenerC23216Az8.A0A(context, fbUserSession, bru, c34781ei2);
                    return;
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ C44C Byn(ViewGroup viewGroup, int i) {
        C24750yX.A0G(viewGroup, 0);
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(C01932._name_removed__res_0x7f1e005f, viewGroup, false);
        List list = C44C.A0J;
        C24750yX.A0F(viewInflate);
        C0X0 c0x0 = this.A01;
        CUR cur = this.A05;
        C2ON c2on = this.A02;
        C23341B4m c23341B4m = this.A04;
        C18Q.A0W(viewInflate, c0x0, cur);
        C24750yX.A0G(c23341B4m, 5);
        ViewOnClickListenerC23216Az8 viewOnClickListenerC23216Az8 = new ViewOnClickListenerC23216Az8(viewInflate);
        viewOnClickListenerC23216Az8.A01 = viewInflate;
        viewOnClickListenerC23216Az8.A02 = c0x0;
        viewOnClickListenerC23216Az8.A05 = cur;
        viewOnClickListenerC23216Az8.A03 = c2on;
        viewOnClickListenerC23216Az8.A04 = c23341B4m;
        viewInflate.setOnClickListener(viewOnClickListenerC23216Az8);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return viewOnClickListenerC23216Az8;
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        return this.A06.size();
    }
}
