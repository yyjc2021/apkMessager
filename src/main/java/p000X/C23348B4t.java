package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.quicklog.reliability.CancelReason;
import com.facebook.widget.CustomLinearLayout;

/* renamed from: X.B4t, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23348B4t extends C62082rd implements C4AH {
    public static final String __redex_internal_original_name = "MessageSearchScrimScreenFragment";
    public GestureDetector A00;
    public LithoView A01;
    public LithoView A02;
    public C6VF A03;
    public ThreadSummary A04;
    public String A05;
    public final InterfaceC30140EAa A0D = new DQF(this, 1);
    public final C273418w A07 = AbstractC22354AkF.A0V(this);
    public final C273418w A0B = AbstractC165607oQ.A0M();
    public final C273418w A08 = C273318u.A00(98595);
    public final C273418w A09 = C273318u.A00(148024);
    public final C273418w A0A = C273518x.A00(68631);
    public final C273418w A0C = C273518x.A00(66086);
    public final C273418w A06 = C273318u.A00(115372);

    public static final void A01(C23348B4t c23348B4t) {
        C27487Cvw c27487Cvw = (C27487Cvw) C273418w.A0D(c23348B4t.A0A);
        C18P.A0L(c23348B4t);
        AbstractC93744aC.A0O(c27487Cvw.A01).flowEndCancel(c27487Cvw.A00, CancelReason.USER_CANCELLED);
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        if (bundle != null) {
            this.A04 = (ThreadSummary) bundle.getParcelable("thread_summary");
            this.A05 = bundle.getString("query");
        } else {
            Bundle bundle2 = this.mArguments;
            if (bundle2 != null) {
                this.A04 = (ThreadSummary) bundle2.getParcelable("thread_summary");
            }
        }
        this.A00 = new GestureDetector(getContext(), new C23040Avt(this));
        this.A03 = (C6VF) AbstractC29061Hl.A06(C18P.A0L(this), 67823);
        C27487Cvw c27487Cvw = (C27487Cvw) C273418w.A0D(this.A0A);
        C18P.A0L(this);
        c27487Cvw.A00();
        C6VF c6vf = this.A03;
        if (c6vf != null) {
            c6vf.A06(this.A04, C0RG.A01, C0RG.A00, null);
        }
    }

    @Override // p000X.C4AH
    public boolean Bqr() {
        A01(this);
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1749272189);
        CustomLinearLayout customLinearLayout = new CustomLinearLayout(requireContext());
        customLinearLayout.setOrientation(1);
        AbstractC22355AkG.A15(customLinearLayout, -1);
        Context context = customLinearLayout.getContext();
        LithoView lithoView = new LithoView(context, (AttributeSet) null);
        this.A02 = lithoView;
        customLinearLayout.addView(lithoView, new LinearLayout.LayoutParams(-1, -2));
        LithoView lithoView2 = new LithoView(context, (AttributeSet) null);
        this.A01 = lithoView2;
        customLinearLayout.addView(lithoView2, new LinearLayout.LayoutParams(-1, -1));
        C0DX.A08(-463765714, iA02);
        return customLinearLayout;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        bundle.putParcelable("thread_summary", this.A04);
        bundle.putString("query", this.A05);
        ((C70133Jl) C273418w.A0D(this.A06)).A01(getContext(), bundle, "thread_summary");
        super.onSaveInstanceState(bundle);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        C41681s6 c41681s6;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        LithoView lithoView = this.A02;
        if (lithoView != null && (c41681s6 = lithoView.A0A) != null) {
            BZZ bzzA05 = C25480BxI.A05(c41681s6);
            bzzA05.A2Q(C18P.A0L(this));
            bzzA05.A01.A0A = this.A05;
            C0M4 c0m4 = this.A07.A00;
            bzzA05.A01.A07 = AbstractC22354AkF.A0i(c0m4);
            String string = AbstractC165607oQ.A09(c41681s6).getString(2132026046);
            C24750yX.A0F(string);
            bzzA05.A2T(string);
            int iB5o = AbstractC22354AkF.A0i(c0m4).B5o();
            C25480BxI c25480BxI = bzzA05.A01;
            c25480BxI.A00 = iB5o;
            bzzA05.A2R(C29T.A0C);
            bzzA05.A2S(this.A0D);
            c25480BxI.A01 = 268435459;
            bzzA05.A2P(AbstractC165617oR.A0D(this.A0B).A00());
            C25480BxI c25480BxI2 = bzzA05.A01;
            c25480BxI2.A0E = true;
            c25480BxI2.A0C = "search_in_chat_edit_text_tag";
            bzzA05.A01.A0B = Integer.valueOf(AbstractC22354AkF.A0i(c0m4).B7P());
            lithoView.A10(bzzA05.A2N());
        }
        LithoView lithoView2 = this.A01;
        if (lithoView2 != null) {
            lithoView2.setVisibility(0);
        }
        LithoView lithoView3 = this.A01;
        if (lithoView3 != null) {
            C51762Ra c51762RaA05 = C2RZ.A05(lithoView3.A0A);
            c51762RaA05.A2P(AbstractC165627oS.A0o(this.A07).Ak5());
            c51762RaA05.A0R();
            c51762RaA05.A0Q();
            c51762RaA05.A2E(true);
            lithoView3.A10(c51762RaA05.A2N());
        }
        LithoView lithoView4 = this.A01;
        if (lithoView4 != null) {
            lithoView4.setOnTouchListener(new DFY(this, 8));
        }
    }
}
