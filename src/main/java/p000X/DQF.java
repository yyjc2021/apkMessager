package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.analytics.ttrc.surface.search.event.messagesearch.SearchInConversationQuerySearchStart;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* loaded from: classes6.dex */
public final class DQF implements InterfaceC30140EAa {

    /* renamed from: $t */
    public final int f1270$t;
    public final Object A00;

    public DQF(Object obj, int i) {
        this.f1270$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC30140EAa
    public void C6T(View view, boolean z) {
    }

    @Override // p000X.InterfaceC30140EAa
    public void CNb(CharSequence charSequence) {
        Long l;
        if (this.f1270$t == 0) {
            B5O b5o = (B5O) this.A00;
            ((C23100Ax7) b5o.A07.getValue()).A02(b5o.getViewLifecycleOwner(), charSequence.toString());
            ((D9J) C273418w.A0D(b5o.A04)).A09(B5O.A01(b5o), AbstractC165607oQ.A0C(b5o.A06));
            return;
        }
        if (AbstractC18130li.A0Q(charSequence)) {
            return;
        }
        C23348B4t c23348B4t = (C23348B4t) this.A00;
        if (c23348B4t.getContext() != null) {
            String string = charSequence.toString();
            InterfaceC875945w interfaceC875945wA00 = C1ON.A00();
            ThreadSummary threadSummary = c23348B4t.A04;
            ThreadKey threadKey = null;
            if (threadSummary != null) {
                l = threadSummary.A1Y;
                threadKey = threadSummary.A0i;
            } else {
                l = null;
            }
            interfaceC875945wA00.Cjl(new SearchInConversationQuerySearchStart(threadKey, l, string));
            C27487Cvw c27487Cvw = (C27487Cvw) C273418w.A0D(c23348B4t.A0A);
            AbstractC93744aC.A0O(c27487Cvw.A01).flowMarkPoint(c27487Cvw.A00, "search_clicked");
            C273418w.A0G(c23348B4t.A0C);
            boolean zA1X = C18N.A1X(AbstractC93734aB.A0o(C18P.A0L(c23348B4t), 0), 72341615930449201L);
            C6VF c6vf = c23348B4t.A03;
            if (zA1X) {
                if (c6vf != null) {
                    c6vf.A07(c23348B4t.A04, string);
                }
            } else if (c6vf != null) {
                c6vf.A07(c23348B4t.A04, null);
            }
            C273418w.A0G(c23348B4t.A08);
            FbUserSession fbUserSessionA0L = C18P.A0L(c23348B4t);
            Context contextRequireContext = c23348B4t.requireContext();
            ThreadSummary threadSummary2 = c23348B4t.A04;
            C24750yX.A0G(fbUserSessionA0L, 0);
            AbstractC33330Fnl.A00(contextRequireContext, threadSummary2, string, "thread_settings", null, null);
            View view = c23348B4t.mView;
            if (view != null) {
                C273418w.A0G(c23348B4t.A09);
                C18P.A0L(c23348B4t);
                InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
                if (interfaceC875145mA00.Baj()) {
                    interfaceC875145mA00.Coh("message_search_scrim_screen_fragment_content_tag");
                }
            }
        }
    }

    @Override // p000X.InterfaceC30140EAa
    public void CSP(CharSequence charSequence) {
        if (this.f1270$t != 0) {
            C24750yX.A0G(charSequence, 0);
            ((C23348B4t) this.A00).A05 = AbstractC18130li.A0Q(charSequence) ? null : charSequence.toString();
            return;
        }
        C24750yX.A0G(charSequence, 0);
        if (charSequence.length() == 0) {
            B5O b5o = (B5O) this.A00;
            C273418w.A0G(b5o.A02);
            if (C18N.A1X(AbstractC93734aB.A0o(b5o.A06.getValue(), 0), 72340211478368754L)) {
                ((C23100Ax7) b5o.A07.getValue()).A01(b5o.getViewLifecycleOwner());
                return;
            }
        }
        B5O b5o2 = (B5O) this.A00;
        ((C23100Ax7) b5o2.A07.getValue()).A02(b5o2.getViewLifecycleOwner(), charSequence.toString());
        ((D9J) C273418w.A0D(b5o2.A04)).A09(B5O.A01(b5o2), AbstractC165607oQ.A0C(b5o2.A06));
    }

    @Override // p000X.InterfaceC30140EAa
    public void onBackPressed() {
        if (this.f1270$t == 0) {
            B5O b5o = (B5O) this.A00;
            View view = b5o.mView;
            if (view != null) {
                AbstractC22363AkO.A10(view);
            }
            InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(b5o.mView);
            if (interfaceC875145mA00.Baj()) {
                interfaceC875145mA00.Coh(B5O.__redex_internal_original_name);
                return;
            }
            return;
        }
        C23348B4t c23348B4t = (C23348B4t) this.A00;
        View view2 = c23348B4t.mView;
        if (view2 != null) {
            C23348B4t.A01(c23348B4t);
            C273418w.A0G(c23348B4t.A09);
            C18P.A0L(c23348B4t);
            InterfaceC875145m interfaceC875145mA002 = AbstractC44921yC.A00(view2);
            if (interfaceC875145mA002.Baj()) {
                interfaceC875145mA002.Coh("message_search_scrim_screen_fragment_content_tag");
            }
            View view3 = c23348B4t.mView;
            if (view3 != null) {
                AbstractC22359AkK.A1A(view3, AbstractC22361AkM.A07(c23348B4t.requireContext()));
                view3.requestFocus();
            }
        }
    }
}
