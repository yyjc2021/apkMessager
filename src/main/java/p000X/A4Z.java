package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.wellbeing.unknowncontact.messagerequests.invitemodel.nux.InviteModelNuxFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* loaded from: classes5.dex */
public final class A4Z {
    public static final Capabilities A0B = Capabilities.A02;
    public C0X0 A01;
    public ThreadSummary A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A06;
    public final C273418w A07;
    public final Context A09;
    public final FbUserSession A0A;
    public final C273418w A05 = C273318u.A00(69542);
    public long A00 = -1;
    public final AbstractC63362tn A08 = new C9Ss(this);

    public A4Z(FbUserSession fbUserSession, Context context) {
        this.A09 = context;
        this.A0A = fbUserSession;
        this.A04 = C273318u.A01(context, 68380);
        this.A07 = C273318u.A01(context, 99300);
        this.A06 = AbstractC29061Hl.A00(context, fbUserSession, 66145);
        this.A03 = AbstractC29061Hl.A00(context, fbUserSession, 16751);
    }

    public static final void A00(C0X0 c0x0, ThreadSummary threadSummary, A4Z a4z, User user) {
        ThreadParticipant threadParticipantA02;
        String strValueOf;
        String strValueOf2;
        C2M9 c2m9;
        long j;
        Capabilities capabilities;
        C0M4 c0m4 = a4z.A04.A00;
        C141176j1 c141176j1 = (C141176j1) c0m4.get();
        FbUserSession fbUserSession = a4z.A0A;
        if (!C141176j1.A01(threadSummary) || (threadParticipantA02 = C2P5.A02(threadSummary)) == null) {
            return;
        }
        C2LD c2ld = user != null ? user.A0g : null;
        C2LD c2ld2 = C2LD.A06;
        if ((c2ld == c2ld2 && (capabilities = user.A0r) != null && capabilities.A00(64)) || (threadParticipantA02.A01() == c2ld2 && C141176j1.A00(threadParticipantA02))) {
            Capabilities capabilities2 = threadSummary.A13;
            if (capabilities2 == null || !capabilities2.A00(21)) {
                C0M4 c0m42 = c141176j1.A00.A00;
                FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m42);
                C28051Cd c28051Cd = C1DM.A5F;
                String str = ((FbUserSessionImpl) fbUserSession).A02;
                Long l = threadSummary.A1Y;
                if (l == null || (strValueOf = l.toString()) == null) {
                    strValueOf = String.valueOf(threadSummary.A0i.A04);
                }
                C24750yX.A0G(strValueOf, 1);
                C28081Cg c28081Cg = C28061Ce.A01;
                C28061Ce c28061Ce = C1DM.A6e;
                if (fbSharedPreferencesA0R.Ac7(c28081Cg.A03(c28061Ce, str).A06(strValueOf), false)) {
                    return;
                }
                FbSharedPreferences fbSharedPreferencesA0R2 = C18N.A0R(c0m42);
                C28061Ce c28061Ce2 = C1DM.A6f;
                long jAtr = fbSharedPreferencesA0R2.Atr(c28081Cg.A03(c28061Ce2, str), 0);
                C4A5 c4a5A03 = C1CO.A03();
                C1DO c1do = C1DO.A0A;
                if (jAtr >= C18N.A0A(c1do, c4a5A03, 72621256956314092L) || !C18N.A1V(c1do, C1CO.A03(), 72339781979671424L)) {
                    return;
                }
                CHG chg = MigBottomSheetDialogFragment.A00;
                C24750yX.A0G(c0x0, 0);
                if (C0A8.A01(c0x0)) {
                    new InviteModelNuxFragment().A0x(c0x0, "invite_model_nux_fragment");
                }
                C0M4 c0m43 = ((C141176j1) c0m4.get()).A00.A00;
                C18O.A1H(C18P.A0U(c0m43), c28081Cg.A03(c28061Ce2, str), C18N.A0R(c0m43).Atr(c28081Cg.A03(c28061Ce2, str), 0));
                C48c c48cA0U = C18P.A0U(c0m43);
                if (l == null || (strValueOf2 = l.toString()) == null) {
                    strValueOf2 = String.valueOf(threadSummary.A0i.A04);
                }
                C24750yX.A0G(strValueOf2, 1);
                C18N.A1I(c48cA0U, c28081Cg.A03(c28061Ce, str).A06(strValueOf2), true);
                C206239qM c206239qM = (C206239qM) C273418w.A0D(a4z.A05);
                EnumC198489Zf enumC198489Zf = EnumC198489Zf.A09;
                Long lValueOf = null;
                ThreadKey threadKey = threadSummary.A0i;
                if (threadKey != null && (c2m9 = threadKey.A06) != null) {
                    int iOrdinal = c2m9.ordinal();
                    if (iOrdinal == 0) {
                        j = threadKey.A02;
                    } else if (iOrdinal == 12) {
                        C4GG c4ggA0e = C18N.A0e(threadSummary.A1B);
                        while (true) {
                            if (!c4ggA0e.hasNext()) {
                                break;
                            }
                            ThreadParticipant threadParticipant = (ThreadParticipant) c4ggA0e.next();
                            String str2 = threadSummary.A1r;
                            UserKey userKey = threadParticipant.A05.A0G;
                            if (!C24750yX.areEqual(str2, userKey.f3830id)) {
                                String str3 = userKey.f3830id;
                                if (str3 != null) {
                                    j = Long.parseLong(str3);
                                }
                            }
                        }
                    }
                    lValueOf = Long.valueOf(j);
                }
                String strA0s = AbstractC93754aD.A0s(threadKey);
                C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c206239qM.A00), "mwb_actor_experience_event");
                if (c62112rgA0A.isSampled()) {
                    C62112rg.A07(c62112rgA0A, "action", 17);
                    c62112rgA0A.A5q(enumC198489Zf, "restriction_type");
                    c62112rgA0A.A7f("surface", "messenger_thread_view");
                    C9BT c9bt = new C9BT();
                    c9bt.A06("id", Long.valueOf(AbstractC93754aD.A09(lValueOf)));
                    c9bt.A03("is_fbid", true);
                    c62112rgA0A.A7h(c9bt, "other_user");
                    if (strA0s == null) {
                        strA0s = "";
                    }
                    AbstractC165617oR.A13(c62112rgA0A, strA0s);
                }
            }
        }
    }
}
