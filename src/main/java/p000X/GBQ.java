package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.inbox.units.InboxTrackableItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.orca.notify.mute.MuteNotificationsDialogFragment;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* loaded from: classes7.dex */
public final class GBQ {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public MuteNotificationsDialogFragment A08;

    public static final void A00(Context context, C0X0 c0x0, FbUserSession fbUserSession, InboxTrackableItem inboxTrackableItem, ThreadSummary threadSummary, FL9 fl9, GBQ gbq, String str, String str2, String str3) {
        C4HN c4hn = (C4HN) C273418w.A0D(gbq.A04);
        ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
        EnumC32452FKu enumC32452FKu = !ECH.A0Q(gbq.A06).A0C(fbUserSession, threadSummary) ? EnumC32452FKu.A03 : C18N.A1X(C273418w.A09(gbq.A03), 36315559100491626L) ? EnumC32452FKu.A04 : EnumC32452FKu.A05;
        C135306Wa c135306Wa = (C135306Wa) C273418w.A0D(gbq.A07);
        C24750yX.A0F(context);
        MuteNotificationsDialogFragment muteNotificationsDialogFragmentAM1 = c4hn.AM1(threadSummary.A0c, threadKeyA0b, fl9, enumC32452FKu, c135306Wa.A01(context, fbUserSession, threadSummary), str, str2, str3);
        gbq.A08 = muteNotificationsDialogFragmentAM1;
        if (inboxTrackableItem != null) {
            C24750yX.A0F(muteNotificationsDialogFragmentAM1);
            muteNotificationsDialogFragmentAM1.A06 = new Go9(context, inboxTrackableItem, 0);
        }
        MuteNotificationsDialogFragment muteNotificationsDialogFragment = gbq.A08;
        C24750yX.A0F(muteNotificationsDialogFragment);
        C24750yX.A0F(c0x0);
        muteNotificationsDialogFragment.A0x(c0x0, "muteNotificationsDialog");
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A01(FbUserSession fbUserSession, ThreadSummary threadSummary) {
        boolean z;
        boolean z2;
        ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
        ThreadKey threadKey = threadSummary.A0g;
        EnumC28011By enumC28011By = threadSummary.A0c;
        if (enumC28011By != EnumC28011By.A0E || threadKey == null) {
            z = false;
        } else {
            C24750yX.A0D(ThreadKey.A09);
            z = true;
            if (!threadKey.equals(ThreadKey.A09(-14L))) {
            }
        }
        Integer numA02 = EnumC28011By.A0R.A02();
        if (numA02 != null) {
            z2 = threadKeyA0b.A04 == ((long) numA02.intValue());
        }
        if (!ThreadKey.A0s(threadKeyA0b) && ((enumC28011By == null || (!enumC28011By.A03() && (enumC28011By != EnumC28011By.A09 || C18N.A1X(C273418w.A09(this.A01), 36320704471253735L)))) && !z2 && !z && threadSummary.A2W && (!ThreadKey.A0W(threadKeyA0b) || threadSummary.A1B.size() != 1))) {
            G2T g2t = (G2T) C273418w.A0D(this.A05);
            C273418w.A0G(g2t.A01);
            Capabilities capabilities = threadSummary.A13;
            if (((capabilities != null && capabilities.A00(19)) || (ECJ.A1P(g2t.A00, 98344) && C2TH.A04(threadSummary))) && !G2T.A00(fbUserSession, threadSummary, g2t)) {
                return !C2TH.A07(threadSummary) || ECJ.A1P(g2t.A00, 98344) || capabilities == null || capabilities.A00(19);
            }
        }
        return false;
    }
}
