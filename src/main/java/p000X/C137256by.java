package p000X;

import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.quicklog.reliability.CancelReason;
import com.facebook.quicklog.reliability.UserFlowConfig;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableSet;

/* renamed from: X.6by */
/* loaded from: classes4.dex */
public final class C137256by extends AbstractC158737cT {
    public final /* synthetic */ C6SR A00;

    public C137256by(C6SR c6sr) {
        this.A00 = c6sr;
    }

    @Override // p000X.C7n9
    public void CB1() throws Resources.NotFoundException {
        C6SR c6sr = this.A00;
        EnumC84483wH enumC84483wH = EnumC84483wH.A04;
        ImmutableSet immutableSet = C6SR.A4C;
        c6sr.A0b = enumC84483wH;
        C6ZE c6ze = c6sr.A1C;
        if (c6ze != null) {
            c6ze.A03(false);
        }
        c6sr.A3S.CB1();
        C135206Vq c135206Vq = c6sr.A1F;
        C135236Vt c135236Vt = (C135236Vt) c135206Vq.A0C.get();
        FbUserSession fbUserSession = c135206Vq.A08;
        c135236Vt.A0B = false;
        LithoView lithoView = c135236Vt.A06;
        if (lithoView != null && c135236Vt.A0A) {
            lithoView.A10(C135236Vt.A01(fbUserSession, lithoView.A0A, c135236Vt));
        }
        C6V9 c6v9 = c6sr.A0q.A02;
        if (C6V9.A06(c6v9)) {
            C6V9.A02(c6v9);
        }
        c6sr.A0q.A01(false);
    }

    @Override // p000X.C7n9
    public void CBi(View view, MotionEvent motionEvent) {
        C6SR c6sr = this.A00;
        ImmutableSet immutableSet = C6SR.A4C;
        C134986Uu.A00(c6sr.A2F, "Click on Like Button");
        AbstractC93734aB.A1P(c6sr);
        C6T5 c6t5 = c6sr.A0r;
        C18Q.A0W(view, motionEvent, c6t5);
        c6t5.A05(view, motionEvent);
    }

    @Override // p000X.C7n9
    public void CTS(C5QV c5qv, Message message) {
        String str;
        String strA15;
        ParticipantInfo participantInfo;
        C6SR c6sr = this.A00;
        Fragment fragmentA0a = c6sr.getChildFragmentManager().A0a("reactions_overlay");
        if (fragmentA0a != null) {
            ((C09Z) fragmentA0a).A10();
        }
        ImmutableSet immutableSet = C6SR.A4C;
        C6ZE c6ze = c6sr.A1C;
        AnonymousClass066.A00(c6ze);
        AbstractC93734aB.A1P(c6sr);
        if (c6ze.A04()) {
            C6ZE c6ze2 = c6sr.A1C;
            User user = (User) C6SR.A03(c6sr).A05.A02("otherUser", null);
            ThreadSummary threadSummaryA0k = AbstractC93734aB.A0k(c6sr);
            if (c6ze2.A01 == null) {
                c6ze2.A01 = user;
            }
            c6ze2.A00 = threadSummaryA0k;
            if (threadSummaryA0k != null) {
                ((C1722382p) C272118f.A01(68486)).A01(C0RG.A0C);
                c6ze2.A0B.get();
                C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(1581));
                if (c62112rgA0A.isSampled()) {
                    ThreadKey threadKey = threadSummaryA0k.A0i;
                    c62112rgA0A.A7f("confirmed_thread_id", threadKey.A0y());
                    EnumC28011By enumC28011By = threadSummaryA0k.A0c;
                    c62112rgA0A.A7f("folder_type", enumC28011By != null ? String.valueOf(enumC28011By) : C24750yX.A03(EnumC28011By.A0S));
                    c62112rgA0A.A5N("is_group_thread", Boolean.valueOf(C18O.A1W(C2M9.A0D, threadKey.A06)));
                    ThreadParticipant threadParticipantA02 = C2P5.A02(threadSummaryA0k);
                    if (threadParticipantA02 == null || (participantInfo = threadParticipantA02.A05) == null || (strA15 = participantInfo.A0G.f3830id) == null) {
                        strA15 = AbstractC93734aB.A15(threadKey);
                    }
                    c62112rgA0A.A7f("sender_fbid", strA15);
                    c62112rgA0A.A7f("thread_key", threadKey.A0y());
                    c62112rgA0A.Beo();
                }
                C183838kv c183838kv = (C183838kv) c6ze2.A07.get();
                if (((AbstractC65232xP) c183838kv).A00 != 0) {
                    c183838kv.A01(CancelReason.SYSTEM_CANCELLED);
                }
                c183838kv.A00 = threadSummaryA0k;
                C0M4 c0m4 = c183838kv.A02.A00;
                ((AbstractC65232xP) c183838kv).A00 = ((UserFlowLogger) c0m4.get()).generateNewFlowId(70793944);
                ((UserFlowLogger) c0m4.get()).flowStartIfNotOngoing(((AbstractC65232xP) c183838kv).A00, new UserFlowConfig(C24750yX.A04("REPLY"), true));
                EnumC28011By enumC28011By2 = threadSummaryA0k.A0c;
                if (enumC28011By2 == null || (str = enumC28011By2.dbName) == null) {
                    str = EnumC28011By.A0S.dbName;
                }
                C24750yX.A0F(str);
                c183838kv.A02("folder_type", str);
                c183838kv.A02("thread_type", threadSummaryA0k.A0i.A06.toString());
                c6ze2.A04 = true;
                c6ze2.A0K.A01.A03();
            }
        }
        c6sr.A3B.get();
        if (c6sr.A1c && c6sr.A0g != null) {
            c6sr.A2S.get();
            AbstractC93734aB.A1P(c6sr);
        }
        C6HS c6hs = (C6HS) c6sr.A2J.get();
        FbUserSession fbUserSessionA0M = AbstractC93734aB.A0M(c6sr);
        User user2 = c6sr.A0q.A0I.A04;
        ThreadKey threadKey2 = c6sr.A0g;
        C24750yX.A0G(fbUserSessionA0M, 0);
        if (user2 != null && threadKey2 != null) {
            if (C6HS.A04(c6hs, threadKey2)) {
                C6HS.A02(fbUserSessionA0M, c6hs, threadKey2, user2, C273418w.A0B(c6hs.A05).BGH(C18O.A0K(C1DM.A46.A06("m_dot_me_partner_token"), threadKey2.toString())), "MESSAGE_SEND");
            }
            C6HS.A03(c6hs, threadKey2);
        }
        C6SR.A0J(c5qv, message, c6sr);
    }
}
