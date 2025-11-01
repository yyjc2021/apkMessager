package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbProgressBar;
import redex.C$StoreFenceHelper;

/* renamed from: X.IfY, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39062IfY extends AbstractC57340Slf implements LifecycleObserver {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public InterfaceC44608KzS A03;
    public String A04;
    public C0X0 A05;
    public LifecycleOwner A06;
    public ThreadKey A07;
    public C38992Ie8 A08;
    public boolean A09;

    @Override // p000X.AbstractC57340Slf
    public void A07(ThreadKey threadKey) {
        C38992Ie8 c38992Ie8;
        this.A07 = threadKey;
        if (threadKey != null && (c38992Ie8 = this.A08) != null) {
            c38992Ie8.A0H = threadKey;
            C41998JtT c41998JtT = c38992Ie8.A0K;
            c41998JtT.A00 = threadKey;
            J0S j0s = (J0S) c41998JtT.A07.getValue();
            if (j0s instanceof C39051IfN) {
                C39051IfN c39051IfN = (C39051IfN) j0s;
                C41998JtT.A03(c41998JtT, c39051IfN.A02, c39051IfN.A03);
            }
            c41998JtT.A07(threadKey);
            C38992Ie8.A01(c38992Ie8);
        }
        this.A09 = true;
    }

    @Override // p000X.AbstractC57340Slf
    public int A0B() {
        return 4;
    }

    @Override // p000X.AbstractC57340Slf
    public View A0C(Context context, View view, FbUserSession fbUserSession) throws Resources.NotFoundException {
        C38992Ie8 c38992Ie8;
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, context);
        ThreadKey threadKey = this.A07;
        if ((view instanceof C38992Ie8) && !this.A09) {
            c38992Ie8 = (C38992Ie8) view;
        } else if (threadKey != null) {
            c38992Ie8 = new C38992Ie8(context);
            c38992Ie8.A0D = C273318u.A00(148120);
            c38992Ie8.A06 = C273318u.A00(115580);
            c38992Ie8.A0C = C273318u.A00(115581);
            C0K4 c0k4A00 = AnonymousClass016.A00(C0RG.A0C, new C50888OgQ(context, 19));
            c38992Ie8.A0O = c0k4A00;
            c38992Ie8.A08 = C273318u.A00(115550);
            c38992Ie8.A07 = AbstractC29061Hl.A02((AnonymousClass473) c0k4A00.getValue(), 115583);
            c38992Ie8.A0B = AbstractC29061Hl.A02((AnonymousClass473) c38992Ie8.A0O.getValue(), 115567);
            c38992Ie8.A0A = AbstractC29061Hl.A02((AnonymousClass473) c38992Ie8.A0O.getValue(), 115568);
            c38992Ie8.A09 = C273318u.A00(115555);
            C273418w.A0G(c38992Ie8.A0D);
            C41998JtT c41998JtT = new C41998JtT(context, threadKey, null, false);
            c38992Ie8.A0K = c41998JtT;
            c38992Ie8.A03 = new C42300K2f(c38992Ie8, 2);
            c38992Ie8.A02 = new C42300K2f(c38992Ie8, zA0Q ? 1 : 0);
            c38992Ie8.A0H = threadKey;
            c38992Ie8.A0E = AbstractC22352AkD.A0L(context);
            c38992Ie8.A0N = AnonymousClass016.A01(new C50888OgQ(c38992Ie8, 18));
            c38992Ie8.A0M = new JS2(context, threadKey, c38992Ie8);
            View.inflate(context, C01932._name_removed__res_0x7f1e009a, c38992Ie8);
            RecyclerView recyclerView = (RecyclerView) c38992Ie8.findViewById(R.id._name_removed__res_0x7f0b01d5);
            c38992Ie8.A04 = recyclerView;
            c38992Ie8.A0J = (FbProgressBar) c38992Ie8.findViewById(R.id._name_removed__res_0x7f0b0cce);
            c38992Ie8.A0F = AbstractC22352AkD.A0R(c38992Ie8, R.id._name_removed__res_0x7f0b0708);
            c38992Ie8.A0G = AbstractC22352AkD.A0R(c38992Ie8, R.id._name_removed__res_0x7f0b0fb5);
            FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
            C273418w.A0G(c38992Ie8.A09);
            int iA00 = C141816kF.A00(fbUserSessionA08);
            C37551Hsk c37551Hsk = new C37551Hsk();
            c37551Hsk.A00 = iA00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c38992Ie8.A05 = c37551Hsk;
            c37551Hsk.A01 = new C50888OgQ(c38992Ie8, 17);
            recyclerView.A19((C4K7) C273418w.A0D(c38992Ie8.A06));
            recyclerView.A1D(new C7C9());
            Resources resources = c38992Ie8.getResources();
            int iA0I = AbstractC36435HSq.A0I(resources);
            int i = R.integer._name_removed__res_0x7f0c0011;
            if (iA0I == 2) {
                i = R.integer._name_removed__res_0x7f0c0035;
            }
            int integer = resources.getInteger(i);
            GridLayoutManager gridLayoutManager = new GridLayoutManager(c38992Ie8.getContext(), integer);
            gridLayoutManager.A03 = new C37485Hrd(c38992Ie8, integer);
            recyclerView.A1G(gridLayoutManager);
            c38992Ie8.A0I = AbstractC93754aD.A0Y(context);
            c41998JtT.A07(threadKey);
            C38992Ie8.A01(c38992Ie8);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            LifecycleOwner lifecycleOwner = this.A06;
            if (lifecycleOwner != null) {
                lifecycleOwner.getLifecycle().addObserver(c38992Ie8);
                c38992Ie8.A01 = lifecycleOwner;
            }
            c38992Ie8.A0L = new C40731JQa(fbUserSession, this);
            c38992Ie8.A00 = this.A05;
            if (super.A00) {
                c38992Ie8.A03(zA0Q);
            }
        } else {
            c38992Ie8 = null;
        }
        this.A08 = c38992Ie8;
        return c38992Ie8 == null ? new View(context) : c38992Ie8;
    }

    @Override // p000X.AbstractC57340Slf
    public EnumC34131dQ A0D() {
        return AnonymousClass701.A00().migIconName;
    }

    @Override // p000X.AbstractC57340Slf
    public String A0E() {
        return AbstractC56223RyW.A00(97);
    }

    @Override // p000X.AbstractC57340Slf
    public String A0F() {
        return this.A04;
    }

    @Override // p000X.AbstractC57340Slf
    public void A0G() {
        super.A00 = false;
        C38992Ie8 c38992Ie8 = this.A08;
        if (c38992Ie8 != null) {
            c38992Ie8.A03(false);
        }
    }

    @Override // p000X.AbstractC57340Slf
    public void A0H(C0X0 c0x0) {
        C24750yX.A0G(c0x0, 0);
        C38992Ie8 c38992Ie8 = this.A08;
        if (c38992Ie8 != null) {
            c38992Ie8.A00 = c0x0;
        }
        this.A05 = c0x0;
    }

    @Override // p000X.AbstractC57340Slf
    public void A0I(LifecycleOwner lifecycleOwner) {
        this.A06 = lifecycleOwner;
        lifecycleOwner.getLifecycle().addObserver(this);
        this.A09 = true;
    }

    @Override // p000X.AbstractC57340Slf
    public void A0J(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        super.A00 = true;
        C38992Ie8 c38992Ie8 = this.A08;
        if (c38992Ie8 != null) {
            c38992Ie8.A03(true);
        }
    }

    @Override // p000X.AbstractC57340Slf
    public void A0K(FbUserSession fbUserSession, MigColorScheme migColorScheme) {
        boolean zA0V = C24750yX.A0V(fbUserSession, migColorScheme);
        C38992Ie8 c38992Ie8 = this.A08;
        if (c38992Ie8 != null && !migColorScheme.equals(c38992Ie8.A0I)) {
            c38992Ie8.A0I = migColorScheme;
            C38992Ie8.A01(c38992Ie8);
        }
        this.A09 = zA0V;
    }

    @Override // p000X.AbstractC57340Slf
    public boolean A0L() {
        C38992Ie8 c38992Ie8 = this.A08;
        if (c38992Ie8 != null) {
            return AbstractC22354AkF.A1Z(c38992Ie8.A04);
        }
        return false;
    }
}
