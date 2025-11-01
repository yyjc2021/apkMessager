package p000X;

import android.content.Context;
import android.view.View;
import android.widget.ScrollView;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.p070ui.searchbar.ExpressionSearchBarView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbImageButton;
import com.facebook.stickers.keyboardls.stickergrid.StickerGridView;
import com.facebook.widget.text.BetterTextView;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import redex.C$StoreFenceHelper;

/* renamed from: X.IfW */
/* loaded from: classes8.dex */
public final class C39060IfW extends AbstractC57340Slf {
    public InterfaceC44608KzS A00;
    public String A01;
    public C0X0 A02;
    public LifecycleOwner A03;
    public ThreadKey A04;
    public MigColorScheme A05;
    public C39196Iiu A06;
    public Capabilities A07;
    public String A08;

    @Override // p000X.AbstractC57340Slf
    public String A02() {
        C39196Iiu c39196Iiu = this.A06;
        if (c39196Iiu != null) {
            return c39196Iiu.A0W;
        }
        return null;
    }

    @Override // p000X.AbstractC57340Slf
    public void A03() {
        C39196Iiu c39196Iiu = this.A06;
        if (c39196Iiu != null) {
            c39196Iiu.A0a = false;
        }
    }

    @Override // p000X.AbstractC57340Slf
    public void A04() {
        C39196Iiu c39196Iiu = this.A06;
        if (c39196Iiu != null) {
            C39196Iiu.A01(AbstractC36439HSu.A0H(c39196Iiu), c39196Iiu);
        }
    }

    @Override // p000X.AbstractC57340Slf
    public void A06(FbUserSession fbUserSession, boolean z) {
        C24750yX.A0G(fbUserSession, 0);
        C39196Iiu c39196Iiu = this.A06;
        if (c39196Iiu != null) {
            c39196Iiu.A0Y = z;
            C39196Iiu.A09(c39196Iiu, false);
        }
    }

    @Override // p000X.AbstractC57340Slf
    public void A07(ThreadKey threadKey) {
        this.A04 = threadKey;
        C39196Iiu c39196Iiu = this.A06;
        if (c39196Iiu != null) {
            c39196Iiu.A0F = threadKey;
        }
    }

    @Override // p000X.AbstractC57340Slf
    public void A08(Capabilities capabilities) {
        this.A07 = capabilities;
        C39196Iiu c39196Iiu = this.A06;
        if (c39196Iiu != null) {
            c39196Iiu.A0Q = capabilities;
            C39196Iiu.A07(c39196Iiu);
        }
    }

    @Override // p000X.AbstractC57340Slf
    public void A09(String str) {
        C24750yX.A0G(str, 0);
        C39196Iiu c39196Iiu = this.A06;
        if (c39196Iiu != null) {
            c39196Iiu.A0W(str);
        } else {
            this.A08 = str;
        }
    }

    @Override // p000X.AbstractC57340Slf
    public int A0B() {
        return 2;
    }

    @Override // p000X.AbstractC57340Slf
    public View A0C(Context context, View view, FbUserSession fbUserSession) {
        C39196Iiu c39196Iiu;
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, context);
        if (view instanceof C39196Iiu) {
            c39196Iiu = (C39196Iiu) view;
        } else {
            c39196Iiu = new C39196Iiu(context, null, 0);
            c39196Iiu.A0A = C273318u.A01(context, 99397);
            c39196Iiu.A05 = C273318u.A00(83238);
            c39196Iiu.A0B = C273318u.A01(context, 115597);
            c39196Iiu.A09 = C273518x.A00(115585);
            c39196Iiu.A06 = C273518x.A00(68452);
            c39196Iiu.A08 = C273318u.A00(115517);
            c39196Iiu.A0D = C273318u.A01(context, 115593);
            c39196Iiu.A0E = C273518x.A00(16426);
            c39196Iiu.A0C = C273318u.A00(69268);
            c39196Iiu.A07 = C273318u.A00(69471);
            Integer num = C0RG.A00;
            c39196Iiu.A0V = num;
            c39196Iiu.A0H = LightColorScheme.A00();
            c39196Iiu.A0Y = zA0Q;
            c39196Iiu.A0U = num;
            c39196Iiu.A0L = new C42677KGv(c39196Iiu);
            c39196Iiu.A0T(C01932._name_removed__res_0x7f1e06fa);
            c39196Iiu.A01 = (ScrollView) c39196Iiu.findViewById(R.id._name_removed__res_0x7f0b1576);
            RecyclerView recyclerView = (RecyclerView) c39196Iiu.findViewById(R.id._name_removed__res_0x7f0b1578);
            c39196Iiu.A04 = recyclerView;
            StickerGridView stickerGridView = (StickerGridView) c39196Iiu.findViewById(R.id._name_removed__res_0x7f0b0940);
            c39196Iiu.A0M = stickerGridView;
            BetterTextView betterTextView = stickerGridView.A07;
            if (betterTextView == null) {
                C24750yX.A0O("_actionView");
                throw C0RU.createAndThrow();
            }
            c39196Iiu.A0P = betterTextView;
            stickerGridView.A0g(C5VY.A05);
            betterTextView.setText(2132023163);
            StickerGridView stickerGridView2 = (StickerGridView) c39196Iiu.findViewById(R.id._name_removed__res_0x7f0b13e3);
            c39196Iiu.A0N = stickerGridView2;
            stickerGridView2.A0j("search_tab_id");
            ExpressionSearchBarView expressionSearchBarView = (ExpressionSearchBarView) c39196Iiu.findViewById(R.id._name_removed__res_0x7f0b13c7);
            c39196Iiu.A0G = expressionSearchBarView;
            expressionSearchBarView.A01 = new JWI(context, c39196Iiu);
            FbImageButton fbImageButton = expressionSearchBarView.A04;
            fbImageButton.setVisibility(0);
            FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
            K0A.A02(fbImageButton, c39196Iiu, fbUserSessionA08, 74);
            c39196Iiu.A0O = (C147596uV) AbstractC29061Hl.A06(fbUserSessionA08, 115598);
            MigColorScheme migColorScheme = c39196Iiu.A0H;
            C24750yX.A0G(migColorScheme, zA0Q ? 1 : 0);
            C37507Hs2 c37507Hs2 = new C37507Hs2();
            c37507Hs2.A01 = migColorScheme;
            c37507Hs2.A00 = 2132032697;
            c37507Hs2.A03 = C18N.A0c();
            c39196Iiu.A0K = c37507Hs2;
            recyclerView.A19(c37507Hs2);
            recyclerView.A1G(new LinearLayoutManager(context, 0, false));
            recyclerView.A1E(new C37538HsX());
            c37507Hs2.A02 = new C40732JQb(context, c39196Iiu);
            C39196Iiu.A07(c39196Iiu);
            c39196Iiu.A0J = new C42673KGr(context, c39196Iiu);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            InterfaceC44608KzS interfaceC44608KzS = this.A00;
            C24750yX.A0G(interfaceC44608KzS, 0);
            interfaceC44608KzS.CmH(c39196Iiu.A0G.A02, new C42530KBc(c39196Iiu));
        }
        this.A06 = c39196Iiu;
        if (super.A00) {
            c39196Iiu.A0U();
        }
        C147596uV c147596uV = c39196Iiu.A0O;
        ((C48Q) c147596uV).A01 = new C42358K4m(c39196Iiu, zA0Q ? 1 : 0);
        Integer num2 = C0RG.A01;
        C155757Pa c155757Pa = new C155757Pa();
        c155757Pa.A00 = num2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c147596uV.DCN(c155757Pa);
        ((C34704Gdw) C273418w.A0D(c39196Iiu.A0A)).A00 = new C42359K4n(c39196Iiu, fbUserSession, 4);
        ((C34704Gdw) C273418w.A0D(c39196Iiu.A0A)).A00(new JFN());
        ((C48Q) C273418w.A0D(c39196Iiu.A0B)).A01 = new C42359K4n(c39196Iiu, fbUserSession, 2);
        ((C42361K4p) C273418w.A0D(c39196Iiu.A0D)).A02 = new C42359K4n(c39196Iiu, fbUserSession, 3);
        C39196Iiu.A01(fbUserSession, c39196Iiu);
        c39196Iiu.A0I = this.A00;
        StickerGridView stickerGridView3 = c39196Iiu.A0N;
        InterfaceC44608KzS interfaceC44608KzS2 = c39196Iiu.A0J;
        stickerGridView3.A0d(interfaceC44608KzS2);
        c39196Iiu.A0M.A0d(interfaceC44608KzS2);
        c39196Iiu.A0F = this.A04;
        c39196Iiu.A0Q = this.A07;
        C39196Iiu.A07(c39196Iiu);
        MigColorScheme migColorSchemeA00 = this.A05;
        if (migColorSchemeA00 == null) {
            migColorSchemeA00 = LightColorScheme.A00();
        }
        c39196Iiu.A0V(migColorSchemeA00);
        String str = this.A08;
        if (str != null) {
            c39196Iiu.A0W(str);
        }
        C0X0 c0x0 = this.A02;
        if (c0x0 != null) {
            c39196Iiu.A02 = c0x0;
            c39196Iiu.A0M.A0b(c0x0);
            c39196Iiu.A0N.A0b(c0x0);
        }
        LifecycleOwner lifecycleOwner = this.A03;
        if (lifecycleOwner != null) {
            c39196Iiu.A03 = lifecycleOwner;
        }
        this.A08 = null;
        return c39196Iiu;
    }

    @Override // p000X.AbstractC57340Slf
    public EnumC34131dQ A0D() {
        return EnumC34131dQ.A4s;
    }

    @Override // p000X.AbstractC57340Slf
    public String A0E() {
        return "search_tab_id";
    }

    @Override // p000X.AbstractC57340Slf
    public String A0F() {
        return this.A01;
    }

    @Override // p000X.AbstractC57340Slf
    public void A0G() {
        super.A00 = false;
        C39196Iiu c39196Iiu = this.A06;
        if (c39196Iiu != null) {
            c39196Iiu.A0M.A0X();
            c39196Iiu.A0N.A0X();
            C41954JsP c41954JsP = (C41954JsP) C273418w.A0D(c39196Iiu.A09);
            String strA0p = AbstractC22356AkH.A0p(c39196Iiu.A0G.A02);
            C24750yX.A0G(strA0p, 0);
            FbUserSession fbUserSession = C19p.A07;
            AbstractC93754aD.A1E(c41954JsP.A05);
            String str = c41954JsP.A00;
            if (str != null) {
                C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(((C40593JKj) C273418w.A0D(c41954JsP.A02)).A00), C18M.A00(999));
                C37667Hug c37667Hug = new C37667Hug();
                if (AbstractC36436HSr.A1Y(c37667Hug, c62112rgA0A, "search_query", strA0p)) {
                    AbstractC36439HSu.A1I(c37667Hug, c62112rgA0A, str);
                    c62112rgA0A.Beo();
                }
            }
            c41954JsP.A06.clear();
            c41954JsP.A00 = null;
            if (c39196Iiu.A0G.getVisibility() != 0 || c39196Iiu.A04.getVisibility() == 0) {
                return;
            }
            c39196Iiu.A0J.BjD();
        }
    }

    @Override // p000X.AbstractC57340Slf
    public void A0H(C0X0 c0x0) {
        C24750yX.A0G(c0x0, 0);
        C39196Iiu c39196Iiu = this.A06;
        if (c39196Iiu != null) {
            c39196Iiu.A02 = c0x0;
            c39196Iiu.A0M.A0b(c0x0);
            c39196Iiu.A0N.A0b(c0x0);
        }
        this.A02 = c0x0;
    }

    @Override // p000X.AbstractC57340Slf
    public void A0I(LifecycleOwner lifecycleOwner) {
        C39196Iiu c39196Iiu = this.A06;
        if (c39196Iiu != null) {
            c39196Iiu.A03 = lifecycleOwner;
        }
        this.A03 = lifecycleOwner;
    }

    @Override // p000X.AbstractC57340Slf
    public void A0J(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        super.A00 = true;
        C39196Iiu c39196Iiu = this.A06;
        if (c39196Iiu != null) {
            c39196Iiu.A0U();
        }
    }

    @Override // p000X.AbstractC57340Slf
    public void A0K(FbUserSession fbUserSession, MigColorScheme migColorScheme) {
        C24750yX.A0I(fbUserSession, migColorScheme);
        this.A05 = migColorScheme;
        C39196Iiu c39196Iiu = this.A06;
        if (c39196Iiu != null) {
            c39196Iiu.A0V(migColorScheme);
        }
    }

    @Override // p000X.AbstractC57340Slf
    public boolean A0L() {
        C39196Iiu c39196Iiu = this.A06;
        if (c39196Iiu != null) {
            return c39196Iiu.A01.canScrollVertically(-1);
        }
        return false;
    }
}
