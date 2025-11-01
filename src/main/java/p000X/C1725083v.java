package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.Set;

/* renamed from: X.83v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1725083v implements InterfaceC22350AkB {
    public static final Set A03;
    public static final Set A04;
    public static final Set A05;
    public final FbUserSession A00;
    public final C5TV A01;
    public final C41321rL A02;

    static {
        Set setA07 = AbstractC23750vr.A07("xma_rtc_audio", "xma_rtc_ended_audio", "xma_rtc_missed_audio", "xma_rtc_missed_group_audio", "xma_rtc_ongoing_audio");
        A05 = setA07;
        Set setA072 = AbstractC23750vr.A07("xma_rtc_video", "xma_rtc_ended_video", "xma_rtc_missed_video", "xma_rtc_missed_group_video", "xma_rtc_ongoing_video");
        A04 = setA072;
        A03 = AbstractC061104s.A00(setA072, setA07);
    }

    @NeverInline
    public C1725083v(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A01 = (C5TV) C1C7.A05(fbUserSession, 49281);
        this.A02 = (C41321rL) C272118f.A01(66086);
    }

    @Override // p000X.InterfaceC22078AfE
    public /* synthetic */ boolean Buz(View view, InterfaceC1519178w interfaceC1519178w, C113955Wf c113955Wf) {
        return AbstractC204309mp.A00(view, interfaceC1519178w, c113955Wf, this);
    }

    @Override // p000X.InterfaceC22350AkB
    public boolean Bv0(View view, C130906Du c130906Du, C113955Wf c113955Wf) {
        C24750yX.A0G(view, 0);
        C24750yX.A0H(c113955Wf, 1, c130906Du);
        Set set = A03;
        String str = c130906Du.A06;
        if (set.contains(str)) {
            C186338pp c186338pp = (C186338pp) c113955Wf.B09(C68O.A00);
            if (c186338pp != null) {
                C5TV c5tv = this.A01;
                if (c5tv.A0P() && this.A02.A0G(this.A00)) {
                    c5tv.A04();
                }
                AbstractC272018e.A05(67335);
                C2B8 c2b8 = C2B8.A0O;
                FbUserSession fbUserSession = this.A00;
                Context context = view.getContext();
                C2BJ c2bjA00 = C2B3.A00(context, fbUserSession, c2b8);
                if (c2bjA00.A0G() && C18N.A1X(C1CO.A03(), 72343308147959631L)) {
                    c2bjA00.A02();
                }
                C24750yX.A0C(context);
                ThreadKey threadKey = (ThreadKey) c186338pp.A01;
                ImmutableList immutableList = (ImmutableList) c186338pp.A00;
                String str2 = (C24750yX.areEqual(str, "xma_rtc_missed_audio") || C24750yX.areEqual(str, "xma_rtc_missed_video") || C24750yX.areEqual(str, "xma_rtc_missed_group_audio") || C24750yX.areEqual(str, "xma_rtc_missed_group_video")) ? ((AbstractC187088rA) c113955Wf).A0F ? "sc_outgoing_missed_admin_message" : "sc_incoming_missed_admin_message" : "sc_admin_message";
                C271918d c271918dA00 = C271918d.A00(66084);
                if (!threadKey.A1F()) {
                    ((C125125um) c271918dA00.get()).A04(context, fbUserSession, threadKey, immutableList, str2, true, A04.contains(str));
                    return true;
                }
                Object objA0U = AbstractC12100Xa.A0U(immutableList);
                C24750yX.A0C(objA0U);
                Long lA0g = AbstractC18180ln.A0g((String) objA0U);
                if (lA0g != null) {
                    ((C125125um) c271918dA00.get()).A05(context, fbUserSession, threadKey, str2, lA0g.longValue(), A04.contains(str));
                }
                return true;
            }
            C18960nH.A0G("RtcCallCtaHandler", "Required XmaCallMetadata metadata not set");
        }
        return false;
    }
}
