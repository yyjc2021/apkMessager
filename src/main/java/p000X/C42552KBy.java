package p000X;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$color.C01872;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.List;

/* renamed from: X.KBy, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42552KBy implements InterfaceC44604KzO {
    public int A00;
    public Context A01;
    public ViewGroup A02;
    public RecyclerView A03;
    public FbUserSession A04;
    public C0M4 A05;
    public C0M4 A06;
    public InterfaceC44574Kyu A07;
    public C37510Hs5 A08;

    private void A00(FbUserSession fbUserSession) {
        if (this.A08 == null) {
            HTL htl = (HTL) this.A06.get();
            Context context = this.A02.getContext();
            C37510Hs5 c37510Hs5A0e = htl.A0e(context, fbUserSession, ECF.A0v(this.A05), Integer.valueOf(context.getColor(C01872._name_removed__res_0x7f180083)));
            this.A08 = c37510Hs5A0e;
            c37510Hs5A0e.A07 = new KC4(this);
        }
    }

    public static void A01(C42552KBy c42552KBy) {
        if (c42552KBy.A03 != null) {
            ViewGroup viewGroup = c42552KBy.A02;
            C37614Htn c37614Htn = new C37614Htn();
            InterfaceC44413KwH interfaceC44413KwH = C37614Htn.A01;
            c37614Htn.A00 = interfaceC44413KwH;
            c37614Htn.A00 = interfaceC44413KwH;
            S8w s8w = new S8w();
            s8w.A00 = 80;
            c37614Htn.A0e(s8w);
            C56343S1r.A03(viewGroup, c37614Htn);
            viewGroup.removeView(c42552KBy.A03);
            c42552KBy.A03 = null;
            InterfaceC44574Kyu interfaceC44574Kyu = c42552KBy.A07;
            if (interfaceC44574Kyu != null) {
                interfaceC44574Kyu.onDismiss();
            }
        }
    }

    @Override // p000X.InterfaceC44604KzO
    public void BjH() {
        A01(this);
    }

    @Override // p000X.InterfaceC44604KzO
    public void Bws() {
    }

    @Override // p000X.InterfaceC44604KzO
    public void Cxj(int i) {
        this.A00 = i;
        RecyclerView recyclerView = this.A03;
        if (recyclerView != null) {
            recyclerView.getLayoutParams().height = this.A00;
            this.A03.requestLayout();
        }
    }

    @Override // p000X.InterfaceC44604KzO
    public void Cyv(List list) {
        A00(this.A04);
        C37510Hs5 c37510Hs5 = this.A08;
        if (c37510Hs5 != null) {
            c37510Hs5.A0A = ImmutableList.copyOf((Collection) list);
            c37510Hs5.A07();
        }
    }

    @Override // p000X.InterfaceC44604KzO
    public void CzC(FbUserSession fbUserSession, List list) {
        A00(fbUserSession);
        C37510Hs5 c37510Hs5 = this.A08;
        if (c37510Hs5 != null) {
            c37510Hs5.A0B = ImmutableList.copyOf((Collection) list);
            c37510Hs5.A07();
        }
    }

    @Override // p000X.InterfaceC44604KzO
    public void D0i(InterfaceC44574Kyu interfaceC44574Kyu) {
        this.A07 = interfaceC44574Kyu;
    }

    @Override // p000X.InterfaceC44604KzO
    public void D1N(MigColorScheme migColorScheme) {
    }

    @Override // p000X.InterfaceC44604KzO
    public void D9M() {
        A00(this.A04);
        float f = RecyclerView.A1F;
        ViewGroup viewGroup = this.A02;
        Context context = viewGroup.getContext();
        RecyclerView recyclerView = new RecyclerView(context);
        this.A03 = recyclerView;
        AbstractC22359AkK.A19(recyclerView);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context, 1, false);
        linearLayoutManager.A0j();
        this.A03.A1G(linearLayoutManager);
        RecyclerView recyclerView2 = this.A03;
        if (recyclerView2 != null) {
            recyclerView2.getLayoutParams().height = this.A00;
            this.A03.requestLayout();
        }
        RecyclerView recyclerView3 = this.A03;
        C18Q.A0L(recyclerView3.getContext(), recyclerView3, C01872._name_removed__res_0x7f180083);
        C37510Hs5 c37510Hs5 = this.A08;
        if (c37510Hs5 != null) {
            c37510Hs5.A08 = ECF.A0v(this.A05);
            c37510Hs5.A07();
        }
        this.A03.A19(this.A08);
        C37614Htn c37614Htn = new C37614Htn();
        InterfaceC44413KwH interfaceC44413KwH = C37614Htn.A01;
        c37614Htn.A00 = interfaceC44413KwH;
        c37614Htn.A00 = interfaceC44413KwH;
        S8w s8w = new S8w();
        s8w.A00 = 80;
        c37614Htn.A0e(s8w);
        C56343S1r.A03(viewGroup, c37614Htn);
        viewGroup.addView(this.A03);
        this.A03.post(new RunnableC42926KRe(this));
        InterfaceC44574Kyu interfaceC44574Kyu = this.A07;
        if (interfaceC44574Kyu != null) {
            interfaceC44574Kyu.CUH();
        }
    }
}
