package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.customthreads.threadsettings.nicknames.SetNicknameDialogFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.service.model.ModifyThreadParams;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;

/* renamed from: X.6UM, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6UM extends C79Z implements InterfaceC162537it {
    public SetNicknameDialogFragment A00;
    public String A01;
    public final FbUserSession A02;
    public final C273418w A03 = C273518x.A00(100075);
    public final C273418w A04 = C273518x.A00(16587);
    public final EAJ A05;
    public final Context A06;
    public final C0M4 A07;
    public final C0M4 A08;
    public final InterfaceC163717ku A09;
    public final InterfaceC1519378y A0A;

    public C6UM(FbUserSession fbUserSession, InterfaceC163697ks interfaceC163697ks, InterfaceC164467mE interfaceC164467mE, EAJ eaj, InterfaceC163717ku interfaceC163717ku, InterfaceC1519378y interfaceC1519378y) {
        interfaceC163697ks.Cm5(this);
        Context context = interfaceC164467mE.getContext();
        this.A06 = context;
        this.A02 = fbUserSession;
        this.A0A = interfaceC1519378y;
        this.A09 = interfaceC163717ku;
        this.A05 = eaj;
        this.A07 = C273318u.A01(context, 98751);
        this.A08 = C273518x.A00(65727);
    }

    public static final void A00(ThreadKey threadKey, C6UM c6um, String str, String str2, String str3) {
        ThreadSummary threadSummaryA00 = InterfaceC1519378y.A00(c6um.A0A);
        String strA00 = ECE.A00(356);
        if (threadSummaryA00 == null) {
            C18N.A0I(c6um.A08).DBI(strA00, "Unable to fetch thread summary for nickname change");
            return;
        }
        ThreadKey threadKey2 = threadSummaryA00.A0i;
        if (!threadKey2.equals(threadKey)) {
            int iA00 = C1Vd.A00(C7WA.A00, C1CO.A08(), SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
            C0NH c0nhA0I = C18N.A0I(c6um.A08);
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Changing nickname for thread ");
            sbA0k.append(threadKey);
            c0nhA0I.DBJ(strA00, AnonymousClass001.A0Z(threadKey2, " while in thread ", sbA0k), iA00);
            c6um.A05.Csp(2132027585);
            return;
        }
        FbUserSession fbUserSession = c6um.A02;
        C32899FeL c32899FeL = (C32899FeL) AbstractC29061Hl.A06(fbUserSession, 100120);
        C35058Gjp c35058Gjp = new C35058Gjp(threadSummaryA00, c6um);
        ModifyThreadParams.NicknamePair nicknamePair = new ModifyThreadParams.NicknamePair();
        nicknamePair.A01 = str;
        nicknamePair.A00 = str2;
        c32899FeL.A00(null, c35058Gjp, new ModifyThreadParams(threadKey, null, nicknamePair, null, null, str3, false, false, false, false), null);
        if (C2P5.A0A(threadSummaryA00)) {
            long j = threadKey.A02;
            if (j > -1) {
                ((C32863Fdb) c6um.A07.get()).A00(fbUserSession, String.valueOf(j), str, str2);
            }
        }
    }

    @Override // p000X.InterfaceC162537it
    public void Cft(String str) {
        this.A01 = "admin_msg";
        InterfaceC1519378y interfaceC1519378y = this.A0A;
        ThreadKey threadKeyBIw = interfaceC1519378y.BIw();
        if (threadKeyBIw != null) {
            ((GSY) C273418w.A0D(this.A03)).A07(threadKeyBIw, String.valueOf(this.A01));
        }
        ThreadSummary threadSummaryA00 = InterfaceC1519378y.A00(interfaceC1519378y);
        if (threadSummaryA00 == null) {
            throw AnonymousClass001.A0O();
        }
        String strValueOf = String.valueOf(str);
        C24750yX.A0G(strValueOf, 1);
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("thread_summary", threadSummaryA00);
        bundleA0G.putString("participant_id", strValueOf);
        bundleA0G.putBoolean("use_thread_mode_color_scheme", false);
        SetNicknameDialogFragment setNicknameDialogFragment = new SetNicknameDialogFragment();
        setNicknameDialogFragment.setArguments(bundleA0G);
        this.A00 = setNicknameDialogFragment;
        setNicknameDialogFragment.A0x(this.A09.getChildFragmentManager(), ECE.A00(684));
    }
}
