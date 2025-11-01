package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import java.util.List;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.C6h, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25710C6h extends AbstractC25831CFz {
    public static final String __redex_internal_original_name = "MemoriesThreadOptOutFragment";
    public Context A00;
    public FbUserSession A01;
    public LithoView A02;
    public C26174CWa A03;
    public final C0K4 A06 = AnonymousClass016.A00(C0RG.A0C, C29335Dqy.A00);
    public final C273418w A05 = AbstractC22354AkF.A0A();
    public final C273418w A04 = AbstractC93734aB.A0W();

    public static final void A01(C25710C6h c25710C6h, List list) {
        C27605CyS c27605CyS = new C27605CyS();
        c27605CyS.A01 = 2132025538;
        C273418w.A07(c25710C6h.A04).A06(new RunnableC28806Dh5(c25710C6h, AbstractC25831CFz.A0A(c27605CyS, c25710C6h, 163), list));
    }

    @Override // p000X.AbstractC25831CFz, p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A01 = C18P.A0L(this);
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-984069477);
        LithoView lithoViewA0Q = AbstractC22360AkL.A0Q(this);
        lithoViewA0Q.setClickable(true);
        this.A02 = lithoViewA0Q;
        C0DX.A08(1402424419, iA02);
        return lithoViewA0Q;
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(1530686825);
        super.onDestroyView();
        this.A02 = null;
        C0DX.A08(1005773022, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A00 = view.getContext();
        Executor executorA0E = C273418w.A0E(this.A05);
        Context context = this.A00;
        if (context == null) {
            str = "context";
        } else {
            C24750yX.A0G(executorA0E, 1);
            C26174CWa c26174CWa = new C26174CWa();
            c26174CWa.A01 = executorA0E;
            c26174CWa.A00 = context;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A03 = c26174CWa;
            FbUserSession fbUserSession = this.A01;
            if (fbUserSession != null) {
                C29965E3g c29965E3gA00 = C29965E3g.A00(this, 1);
                C84793wt c84793wtA0F = C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(C23634BFv.class, null, "FetchHiddenThreadsQuery", null, "fbandroid", null, -1385857732, 0, 2958949693L, 2958949693L, false, true));
                C1O9.A02(fbUserSession).ASc(C28011DIi.A00, new C30363EJv(c26174CWa, c29965E3gA00, 2), c84793wtA0F, c26174CWa.A01);
                A1d();
                return;
            }
            str = "fbUserSession";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
