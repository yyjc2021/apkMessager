package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.rtc.incall.impl.vcl.RemoveUserInterstitialDialogFragment;
import com.facebook.user.model.UserKey;
import com.google.common.collect.SingletonImmutableSet;

/* loaded from: classes5.dex */
public abstract class ADO implements InterfaceC22112Afu {
    @Override // p000X.InterfaceC22112Afu
    public void CGv() {
        if (!(this instanceof C9RR)) {
            if (this instanceof C9RQ) {
                RemoveUserInterstitialDialogFragment removeUserInterstitialDialogFragment = ((C9RQ) this).A00;
                DialogC39082Ift dialogC39082Ift = removeUserInterstitialDialogFragment.A00;
                if (dialogC39082Ift != null) {
                    dialogC39082Ift.dismiss();
                }
                ADO ado = removeUserInterstitialDialogFragment.A02;
                if (ado != null) {
                    ado.CGv();
                    return;
                }
                return;
            }
            return;
        }
        C197319Re c197319Re = (C197319Re) ((C9RR) this).A00.A01.getValue();
        ThreadKey threadKey = AbstractC165637oT.A0m(c197319Re.A05).A05;
        if (((C8JU) C273418w.A0D(c197319Re.A08)).A01 != C0RG.A01 || threadKey == null) {
            ((C191188zH) AbstractC165627oS.A0m(c197319Re.A06)).BfP(AbstractC165637oT.A0m(c197319Re.A05).A0S ? "SAFETY_WARNING_INTERSTITIAL_OUTGOING_REJECT" : "SAFETY_WARNING_INTERSTITIAL_INCOMING_REJECT");
        } else {
            GSk gSk = (GSk) C273418w.A0D(c197319Re.A04);
            GSk.A04(AbstractC165637oT.A0m(c197319Re.A05).A0S ? FOX.A0U : FOX.A0V, c197319Re.A01, threadKey, gSk);
        }
        AbstractC165627oS.A0v(c197319Re.A03).A0n(((AbstractC191338zW) c197319Re).A01, "Cancelled group call from safety warning interstitial");
        if (C18N.A1X(C1CO.A08(), 36319441751129409L)) {
            return;
        }
        C8BY.A0H(AbstractC165627oS.A0v(c197319Re.A03));
    }

    @Override // p000X.InterfaceC22112Afu
    public void CLI() {
        if (this instanceof C9RR) {
            C197319Re c197319Re = (C197319Re) ((C9RR) this).A00.A01.getValue();
            ThreadKey threadKey = AbstractC165637oT.A0m(c197319Re.A05).A05;
            if (((C8JU) C273418w.A0D(c197319Re.A08)).A01 != C0RG.A01 || threadKey == null) {
                ((C191188zH) AbstractC165627oS.A0m(c197319Re.A06)).BfP(AbstractC165637oT.A0m(c197319Re.A05).A0S ? "SAFETY_WARNING_INTERSTITIAL_OUTGOING_ACCEPT" : "SAFETY_WARNING_INTERSTITIAL_INCOMING_ACCEPT");
            } else {
                GSk gSk = (GSk) C273418w.A0D(c197319Re.A04);
                GSk.A03(AbstractC165637oT.A0m(c197319Re.A05).A0S ? FOX.A0U : FOX.A0V, c197319Re.A01, threadKey, gSk);
            }
            if (C8r3.A0S(c197319Re)) {
                ((C8I6) C273418w.A0D(((C8JU) C273418w.A0D(c197319Re.A08)).A08)).A04.D61(true, C8I6.A05[1]);
                if (AbstractC165637oT.A0m(c197319Re.A05).A0S) {
                    AbstractC165627oS.A0v(c197319Re.A03).A0s(true);
                    return;
                }
                C1929998q c1929998q = (C1929998q) C273418w.A0D(c197319Re.A02);
                FbUserSession fbUserSession = c197319Re.A01;
                boolean z = AbstractC165637oT.A0m(c197319Re.A05).A0V;
                C62082rd c62082rd = (C62082rd) C8r3.A0N(c197319Re);
                c1929998q.A01(c62082rd != null ? c62082rd.A1Q() : null, fbUserSession, AnonymousClass993.A05, z);
                return;
            }
            return;
        }
        if (!(this instanceof C9RS)) {
            RemoveUserInterstitialDialogFragment removeUserInterstitialDialogFragment = ((C9RQ) this).A00;
            DialogC39082Ift dialogC39082Ift = removeUserInterstitialDialogFragment.A00;
            if (dialogC39082Ift != null) {
                dialogC39082Ift.dismiss();
            }
            ADO ado = removeUserInterstitialDialogFragment.A02;
            if (ado != null) {
                ado.CLI();
                return;
            }
            return;
        }
        C9RS c9rs = (C9RS) this;
        C201179gc c201179gc = c9rs.A02;
        UserKey userKey = c9rs.A03;
        FbUserSession fbUserSession2 = c9rs.A01;
        InterfaceC76673fl interfaceC76673fl = c201179gc.A00.A00.A00;
        C8JM c8jm = (C8JM) AbstractC29061Hl.A05(interfaceC76673fl, fbUserSession2, 68187);
        if (!C8JM.A0B(c8jm)) {
            C62112rg c62112rgA02 = AbstractC187008qz.A02();
            if (c62112rgA02.isSampled()) {
                AbstractC165637oT.A1B(c62112rgA02, "remove_single_guest_selected");
                C49W c49w = c8jm.A09;
                if (c49w.BV1()) {
                    C40531pn c40531pn = (C40531pn) c49w;
                    AbstractC165647oU.A10(c62112rgA02, c40531pn);
                    AbstractC165637oT.A1A(c62112rgA02, c40531pn);
                }
                C8JM.A04(c62112rgA02, c8jm);
                C8JM.A05(c62112rgA02, c8jm);
                C8JM.A03(c62112rgA02, c8jm);
                c62112rgA02.A7f("links_surface", "messenger_single_guest_removal_confirmation");
                c62112rgA02.A7a("user_ids_to_be_removed", new SingletonImmutableSet(userKey.f3830id));
                c62112rgA02.Beo();
            }
            C78343kV.A03.A05("VideoChatLinksAnalyticsLogger", "Event: %s. User: %s.", "remove_single_guest_selected", userKey.f3830id);
        }
        C8BY c8by = (C8BY) AbstractC29061Hl.A05(interfaceC76673fl, fbUserSession2, 66419);
        C273418w.A0G(c201179gc.A02);
        C273418w.A0J(c201179gc.A04, new C191138zB(c201179gc, 7), c8by.A0a(AbstractC93734aB.A0y(userKey.f3830id)));
    }
}
