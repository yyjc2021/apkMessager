package p000X;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.p116ui.emoji.model.EmojiSet;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ExecutorService;

/* renamed from: X.KDy */
/* loaded from: classes8.dex */
public final class C42604KDy implements InterfaceC44559Kyf {
    public Context A00;
    public FbUserSession A01;
    public C40371pX A02;
    public C36518HWv A03;
    public HTL A04;
    public C27568Cxm A05;
    public C39198Iiw A06;
    public MigColorScheme A07;
    public String A08;
    public Set A09;
    public boolean A0A;

    public void A00(MigColorScheme migColorScheme) {
        if (this.A07 != migColorScheme) {
            this.A07 = migColorScheme;
            C39198Iiw c39198Iiw = this.A06;
            if (c39198Iiw != null) {
                c39198Iiw.A0U(migColorScheme);
            }
            Iterator it = this.A09.iterator();
            while (it.hasNext()) {
                ((C37518HsD) it.next()).A0J(migColorScheme);
            }
        }
    }

    @Override // p000X.InterfaceC44559Kyf
    public /* bridge */ /* synthetic */ String AsA(Object obj) {
        return String.valueOf(((EmojiSet) obj).A01);
    }

    @Override // p000X.InterfaceC44559Kyf
    public /* bridge */ /* synthetic */ int Auh(Object obj) {
        return ((EmojiSet) obj).A00() ? 1 : 0;
    }

    @Override // p000X.InterfaceC44559Kyf
    public /* bridge */ /* synthetic */ View BNy(View view, Object obj) {
        C37518HsD c37518HsDA0T;
        EmojiSet emojiSet = (EmojiSet) obj;
        if (!emojiSet.A00()) {
            FbUserSession fbUserSession = this.A01;
            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) emojiSet.A03.A01);
            RecyclerView recyclerView = (RecyclerView) view;
            if (recyclerView == null) {
                Context context = this.A00;
                recyclerView = new RecyclerView(context);
                C36518HWv c36518HWv = this.A03;
                recyclerView.A1G(new GridLayoutManager(context, c36518HWv.A02));
                c37518HsDA0T = this.A04.A0T(context, fbUserSession, c36518HWv);
                this.A09.add(c37518HsDA0T);
                c37518HsDA0T.A08 = this.A05;
                recyclerView.A19(c37518HsDA0T);
            } else {
                c37518HsDA0T = (C37518HsD) recyclerView.A0H;
            }
            c37518HsDA0T.A0C = immutableListCopyOf;
            c37518HsDA0T.A07();
            c37518HsDA0T.A0J(this.A07);
            return recyclerView;
        }
        C39198Iiw c39198Iiw = (C39198Iiw) view;
        this.A06 = c39198Iiw;
        if (c39198Iiw == null) {
            Context context2 = this.A00;
            C36518HWv c36518HWv2 = this.A03;
            C39198Iiw c39198Iiw2 = new C39198Iiw(context2);
            c39198Iiw2.A03 = c36518HWv2;
            Context context3 = c39198Iiw2.getContext();
            c39198Iiw2.A01 = AbstractC22358AkJ.A0N(context3);
            c39198Iiw2.A04 = (BlueServiceOperationFactory) AbstractC272018e.A05(65947);
            c39198Iiw2.A05 = AbstractC36435HSq.A0s(496);
            c39198Iiw2.A0A = (ExecutorService) C272118f.A01(16421);
            c39198Iiw2.A09 = (C7z8) C1C7.A04(c39198Iiw2.A01, 68482);
            c39198Iiw2.A0T(C01932._name_removed__res_0x7f1e01c7);
            c39198Iiw2.A00 = (RecyclerView) AbstractC07540Bh.A02(c39198Iiw2, R.id._name_removed__res_0x7f0b12bc);
            c39198Iiw2.A08 = AbstractC36436HSr.A0j(c39198Iiw2, R.id._name_removed__res_0x7f0b12bb);
            c39198Iiw2.A00.A1G(new GridLayoutManager(context3, c39198Iiw2.A03.A02));
            ImmutableList immutableList = c39198Iiw2.A09.A00;
            if (immutableList != null) {
                C39198Iiw.A00(c39198Iiw2, immutableList);
            } else {
                BlueServiceOperationFactory blueServiceOperationFactory = c39198Iiw2.A04;
                C1EZ c1ezA00 = C1ER.A00(C1EO.A00(C18N.A0G(), c39198Iiw2.A01, CallerContext.A06(C39198Iiw.class), blueServiceOperationFactory, C18M.A00(89), -1687041479), true);
                C37819Hy1 c37819Hy1 = new C37819Hy1(c39198Iiw2, 1);
                c39198Iiw2.A02 = new C475727j(c37819Hy1, c1ezA00);
                C1E6.A0E(c37819Hy1, c1ezA00, c39198Iiw2.A0A);
            }
            this.A06 = c39198Iiw2;
            C27568Cxm c27568Cxm = this.A05;
            c39198Iiw2.A07 = c27568Cxm;
            C37518HsD c37518HsD = c39198Iiw2.A06;
            if (c37518HsD != null) {
                c37518HsD.A08 = c27568Cxm;
            }
            c39198Iiw2.A0U(this.A07);
        }
        return this.A06;
    }

    @Override // p000X.InterfaceC44559Kyf
    public /* bridge */ /* synthetic */ void CeH(Object obj) {
    }
}
