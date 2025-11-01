package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.MontageBucket;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.model.montagemetadata.MontageMetadata;
import com.facebook.messaging.montage.viewer.contextualreplies.MontageViewerContextualRepliesView;
import com.facebook.messaging.montage.viewer.quickreply.MontageViewerQuickRepliesOverlay;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.quicklog.reliability.UserFlowLoggerImpl;
import com.facebook.user.model.UserKey;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.EHw */
/* loaded from: classes7.dex */
public final class C30316EHw {
    public final /* synthetic */ EGJ A00;

    public C30316EHw(EGJ egj) {
        this.A00 = egj;
    }

    public void A00(View view, FQX fqx, boolean z) {
        if (fqx instanceof EJS) {
            EJS ejs = (EJS) fqx;
            EGJ egj = this.A00;
            if (egj.A0Y == null) {
                egj.A1f.get();
                Context contextRequireContext = egj.requireContext();
                C0X0 childFragmentManager = egj.getChildFragmentManager();
                C24750yX.A0G(childFragmentManager, 2);
                GQE gqe = new GQE();
                gqe.A00 = contextRequireContext;
                gqe.A01 = childFragmentManager;
                gqe.A03 = (MigColorScheme) AbstractC272018e.A07(contextRequireContext, 66204);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                egj.A0Y = gqe;
            }
            egj.A1b();
            if (z && view != null) {
                GQE gqe2 = egj.A0Y;
                Preconditions.checkNotNull(gqe2);
                FbUserSession fbUserSession = egj.A0E;
                String str = ejs.A00;
                String str2 = ejs.A01;
                MontageBucket montageBucket = egj.A0S;
                Preconditions.checkNotNull(montageBucket);
                gqe2.A03(view, fbUserSession, str, str2, montageBucket.A01.A00);
                return;
            }
            GQE gqe3 = egj.A0Y;
            Preconditions.checkNotNull(gqe3);
            FbUserSession fbUserSession2 = egj.A0E;
            String str3 = ejs.A00;
            String str4 = ejs.A01;
            MontageBucket montageBucket2 = egj.A0S;
            Preconditions.checkNotNull(montageBucket2);
            long j = montageBucket2.A01.A00;
            C36152HGq c36152HGq = new C36152HGq(this, 1);
            C24750yX.A0G(fbUserSession2, 0);
            C24750yX.A0H(str3, 1, str4);
            C35514Gtd c35514Gtd = new C35514Gtd(fbUserSession2, gqe3, str3, str4, j);
            C0X0 c0x0 = gqe3.A01;
            if (c0x0 == null) {
                throw AnonymousClass001.A0O();
            }
            C32799FcA c32799FcA = new C32799FcA();
            c32799FcA.A01 = c0x0;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            MigColorScheme migColorScheme = gqe3.A03;
            C24750yX.A0G(migColorScheme, 0);
            c32799FcA.A04 = migColorScheme;
            c32799FcA.A05 = GQE.A00(gqe3);
            c32799FcA.A03 = c35514Gtd;
            c32799FcA.A00 = new GUU(c36152HGq, 6);
            D5Q d5q = new D5Q(c32799FcA);
            gqe3.A02 = d5q;
            d5q.A03();
        }
    }

    public void A01(final BTS bts, String str) {
        MontageMetadata montageMetadata;
        EGJ egj = this.A00;
        MontageCard montageCard = egj.A0T;
        if (montageCard == null || (montageMetadata = montageCard.A0A) == null || !str.equals(montageMetadata.A0I)) {
            return;
        }
        ECF.A0M(egj.A1N).A04(new Runnable() { // from class: X.EJ1
            public static final String __redex_internal_original_name = "MontageViewerPageFragment$10$$ExternalSyntheticLambda2";

            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                MontageViewerQuickRepliesOverlay montageViewerQuickRepliesOverlay;
                C30316EHw c30316EHw = this;
                BTS bts2 = bts;
                EGJ egj2 = c30316EHw.A00;
                C30313EHt c30313EHt = egj2.A0j;
                if (c30313EHt == null || egj2.A0t) {
                    return;
                }
                boolean zA0Q = C24750yX.A0Q(0, egj2.A0E, bts2);
                ImmutableCollection immutableCollection = (ImmutableCollection) bts2.A00;
                if (immutableCollection.isEmpty()) {
                    c30313EHt.A02 = null;
                    c30313EHt.A00 = null;
                    c30313EHt.A04 = false;
                    c30313EHt.A0D.A03();
                    return;
                }
                c30313EHt.A00 = bts2;
                if (c30313EHt.A02 == null) {
                    c30313EHt.A02 = C18O.A0e();
                }
                c30313EHt.A03 = !immutableCollection.isEmpty();
                ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                C4GG c4ggA0e = C18N.A0e(immutableCollection);
                while (c4ggA0e.hasNext()) {
                    Object next = c4ggA0e.next();
                    C24750yX.A0K(next, "null cannot be cast to non-null type com.facebook.messaging.montage.viewer.contextualreplies.ContextualReplySuggestion.ContextualReplyTextSuggestion");
                    builderA0x.add(next);
                }
                List listA1N = AbstractC16950jO.A1N(C1C4.A01(builderA0x));
                if (!c30313EHt.A04 && ((montageViewerQuickRepliesOverlay = c30313EHt.A0B) == null || !montageViewerQuickRepliesOverlay.A05)) {
                    c30313EHt.A0D.A04();
                }
                View viewA01 = c30313EHt.A0D.A01();
                C24750yX.A0K(viewA01, "null cannot be cast to non-null type com.facebook.messaging.montage.viewer.contextualreplies.MontageViewerContextualRepliesView");
                MontageViewerContextualRepliesView montageViewerContextualRepliesView = (MontageViewerContextualRepliesView) viewA01;
                montageViewerContextualRepliesView.setClipToPadding(false);
                montageViewerContextualRepliesView.setClipChildren(false);
                montageViewerContextualRepliesView.A0G(c30313EHt.A0A, listA1N);
                MontageViewerQuickRepliesOverlay montageViewerQuickRepliesOverlay2 = c30313EHt.A0B;
                if (montageViewerQuickRepliesOverlay2 != null) {
                    C36153HGr c36153HGr = new C36153HGr(c30313EHt, 5);
                    C59832TyO c59832TyO = new C59832TyO(c30313EHt, 8);
                    C36153HGr c36153HGr2 = new C36153HGr(c30313EHt, 6);
                    if (listA1N.isEmpty()) {
                        return;
                    }
                    ArrayList arrayListA0v = AnonymousClass001.A0v(listA1N);
                    MontageViewerContextualRepliesView montageViewerContextualRepliesView2 = montageViewerQuickRepliesOverlay2.A0D;
                    ImmutableList immutableListA0F = montageViewerContextualRepliesView2.A0F(listA1N);
                    EJT ejt = new EJT(c36153HGr, c36153HGr2, c59832TyO);
                    montageViewerContextualRepliesView2.A0G(ejt, immutableListA0F);
                    arrayListA0v.removeAll(immutableListA0F);
                    montageViewerQuickRepliesOverlay2.A0E.A0G(ejt, AbstractC12100Xa.A0m(arrayListA0v));
                    montageViewerQuickRepliesOverlay2.A06 = zA0Q;
                }
            }
        });
    }

    public void A02(FQX fqx, Integer num) {
        if (fqx instanceof EJS) {
            EJS ejs = (EJS) fqx;
            EGJ egj = this.A00;
            C30313EHt c30313EHt = egj.A0j;
            if (c30313EHt != null && num != C0RG.A01) {
                c30313EHt.A03(true);
            }
            FhG fhG = egj.A0c;
            if (fhG != null) {
                fhG.A09(C5QV.A0y, ejs.A01);
            }
        }
    }

    public void A03(List list) {
        String str;
        MontageMetadata montageMetadata;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            EJS ejs = (EJS) it.next();
            arrayListA0t.add(ejs.A01);
            arrayListA0t2.add(ejs.A00);
        }
        EGJ egj = this.A00;
        C30348EJf c30348EJf = (C30348EJf) egj.A1j.get();
        MontageCard montageCard = egj.A0T;
        if (montageCard == null || (montageMetadata = montageCard.A0A) == null || (str = montageMetadata.A0I) == null) {
            str = "";
        }
        String str2 = ((UserKey) egj.A1S.get()).f3830id;
        C0M4 c0m4 = egj.A0L;
        String strA00 = c0m4 != null ? ((EIW) c0m4.get()).A00() : "";
        int size = list.size() - 1;
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c30348EJf.A01), "stories_interactive_feedback");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A5q(EnumC30349EJg.A0E, "action");
            c62112rgA0A.A7f("thread_id", str);
            c62112rgA0A.A7f("viewer_id", str2);
            c62112rgA0A.A7f("viewer_session_id", strA00);
            c62112rgA0A.A7f("reply_bar_session_id", "");
            c62112rgA0A.A7u("smart_reply_id_list", arrayListA0t2);
            c62112rgA0A.A0E("is_smart_reply_ufi_tapped");
            c62112rgA0A.A7f(UserFlowLoggerImpl.SOURCE_ANNOTATION, "VIEWER");
            c62112rgA0A.A7u("smart_reply_list", arrayListA0t);
            c62112rgA0A.A6X("smart_reply_last_initially_visible_index", C18N.A0l(size));
            c62112rgA0A.A0E("is_after_lightweight_reaction");
            c62112rgA0A.A7f("contextual_reply_tap_obfuscation_strategy", "random");
            c62112rgA0A.A0E("is_comment_suggestion");
            c62112rgA0A.A7f("story_bucket_type", "STORY");
            c62112rgA0A.A7f("smart_reply_suggestion_type", "TEXT");
            c62112rgA0A.Beo();
        }
    }
}
