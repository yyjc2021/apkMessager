package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.LithoView;
import com.facebook.messaging.montage.viewer.quickreply.MontageViewerQuickRepliesOverlay;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.EHz, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30318EHz {
    public InterfaceC30115E9b A00;
    public List A01;
    public InterfaceC880948m A02;
    public InterfaceC880948m A03;
    public InterfaceC880948m A04;
    public boolean A05;
    public final C273418w A06;
    public final C273418w A07;
    public final EI0 A08;
    public final C43961wV A09;
    public final Context A0A;
    public final FbUserSession A0B;
    public final MontageViewerQuickRepliesOverlay A0C;

    public C30318EHz(Context context, FbUserSession fbUserSession, MontageViewerQuickRepliesOverlay montageViewerQuickRepliesOverlay, C43961wV c43961wV) {
        int iA0A = AbstractC165627oS.A0A(context, fbUserSession, 1);
        this.A0A = context;
        this.A09 = c43961wV;
        this.A0B = fbUserSession;
        this.A0C = montageViewerQuickRepliesOverlay;
        this.A07 = AbstractC29061Hl.A00(context, fbUserSession, 82639);
        this.A06 = AbstractC29061Hl.A00(context, fbUserSession, 67685);
        this.A01 = C17700kr.A00;
        EI0 ei0 = new EI0(this);
        this.A08 = ei0;
        if (!((C22627Aop) C273418w.A0D(this.A07)).A0B) {
            C22627Aop c22627Aop = (C22627Aop) C273418w.A0D(this.A07);
            synchronized (c22627Aop) {
                c22627Aop.A05.add(ei0);
            }
            this.A02 = AbstractC42681u7.A02(null, null, new C22589Ao8(this, null, 6), AbstractC93754aD.A10(), iA0A);
        }
        this.A03 = AbstractC42681u7.A02(null, null, new C22589Ao8(this, null, 7), AbstractC93754aD.A10(), iA0A);
    }

    public final void A00() {
        C0M4 c0m4 = this.A07.A00;
        if (((C22627Aop) c0m4.get()).A0B) {
            AbstractC42681u7.A02(null, null, new C22589Ao8(this, null, 8), AbstractC93754aD.A10(), 3);
        } else {
            C22627Aop c22627Aop = (C22627Aop) c0m4.get();
            List list = (List) c22627Aop.A08.get();
            if (list != null && (!list.isEmpty())) {
                Iterator it = c22627Aop.A05.iterator();
                while (it.hasNext()) {
                    C30318EHz c30318EHz = ((EI0) it.next()).A00;
                    c30318EHz.A01 = list;
                    c30318EHz.A05 = false;
                    AbstractC42681u7.A02(null, null, new C22589Ao8(c30318EHz, null, 11), AbstractC93754aD.A10(), 3);
                }
            } else if (!c22627Aop.A07.getAndSet(true)) {
                C30365EJx c30365EJx = (C30365EJx) C273418w.A0D(c22627Aop.A04);
                boolean z = c22627Aop.A0A;
                C30362EJu c30362EJu = new C30362EJu(c22627Aop);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                graphQlQueryParamSetA0U.A04("fetch_animated_stickers", Boolean.valueOf(z));
                graphQlQueryParamSetA0U.A03("msgr_avatar_quick_reaction");
                C84783ws c84783ws = new C84783ws(EK5.class, null, "MsgrAvatarQuickReactionQuery", null, "fbandroid", null, -1083694715, 0, 880747415L, 880747415L, false, true);
                c84783ws.A00 = graphQlQueryParamSetA0U;
                C84793wt c84793wtA00 = C84793wt.A00(c84783ws);
                ((AbstractC91064Mx) c84793wtA00).A03 = 0L;
                c84793wtA00.A04 = 0L;
                ((C95214d3) C273418w.A0D(c30365EJx.A01)).A08(c30365EJx.A00, new C30364EJw(c30362EJu, 0), new C30363EJv(c30365EJx, c30362EJu, 0), c84793wtA00);
            }
        }
        MontageViewerQuickRepliesOverlay montageViewerQuickRepliesOverlay = this.A0C;
        if (montageViewerQuickRepliesOverlay != null) {
            montageViewerQuickRepliesOverlay.A01 = new C29959E3a(this, 32);
        }
        InterfaceC880948m interfaceC880948m = this.A04;
        if (interfaceC880948m != null) {
            interfaceC880948m.ADv(null);
        }
        if (((C22627Aop) c0m4.get()).A0B) {
            this.A04 = AbstractC42681u7.A02(null, null, new C22589Ao8(this, null, 9), AbstractC93754aD.A10(), 3);
        }
    }

    public final void A01() {
        LithoView lithoView;
        List listSubList;
        if (!(!this.A01.isEmpty()) || this.A05) {
            return;
        }
        MontageViewerQuickRepliesOverlay montageViewerQuickRepliesOverlay = this.A0C;
        if (montageViewerQuickRepliesOverlay != null) {
            List list = this.A01;
            C24750yX.A0G(list, 0);
            List listA0p = AbstractC12100Xa.A0p(list, 6);
            if (listA0p.isEmpty()) {
                LithoView lithoView2 = montageViewerQuickRepliesOverlay.A09;
                C17700kr c17700kr = C17700kr.A00;
                MontageViewerQuickRepliesOverlay.A03(lithoView2, montageViewerQuickRepliesOverlay, c17700kr);
                MontageViewerQuickRepliesOverlay.A03(montageViewerQuickRepliesOverlay.A0A, montageViewerQuickRepliesOverlay, c17700kr);
            } else {
                if (listA0p.size() <= 2) {
                    MontageViewerQuickRepliesOverlay.A03(montageViewerQuickRepliesOverlay.A09, montageViewerQuickRepliesOverlay, listA0p);
                    lithoView = montageViewerQuickRepliesOverlay.A0A;
                    listSubList = C17700kr.A00;
                } else {
                    int size = listA0p.size() / 2;
                    MontageViewerQuickRepliesOverlay.A03(montageViewerQuickRepliesOverlay.A09, montageViewerQuickRepliesOverlay, listA0p.subList(0, size));
                    lithoView = montageViewerQuickRepliesOverlay.A0A;
                    listSubList = listA0p.subList(size, listA0p.size());
                }
                MontageViewerQuickRepliesOverlay.A03(lithoView, montageViewerQuickRepliesOverlay, listSubList);
                montageViewerQuickRepliesOverlay.A04 = true;
            }
        }
        this.A05 = true;
    }
}
