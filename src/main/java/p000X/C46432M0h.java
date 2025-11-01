package p000X;

import com.facebook.rsys.syncedclock.gen.ReceivedMessagesCache;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.M0h */
/* loaded from: classes9.dex */
public final class C46432M0h extends ReceivedMessagesCache {
    public final C273418w A00;
    public final C28051Cd A01;
    public final List A02;

    public C46432M0h() {
        C28051Cd c28051CdA0K = C18O.A0K(AbstractC28041Cc.A02.A06("rtc/"), "RtcReceivedMessagesCache");
        this.A01 = c28051CdA0K;
        C273418w c273418wA0L = C18N.A0L();
        this.A00 = c273418wA0L;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        this.A02 = arrayListA0t;
        String strBGH = C273418w.A0B(c273418wA0L).BGH(c28051CdA0K);
        strBGH = strBGH == null ? "" : strBGH;
        if (strBGH.equals("")) {
            return;
        }
        arrayListA0t.addAll(AbstractC12100Xa.A0u(C18O.A0w(strBGH, ", ", 0), 50));
    }

    @Override // com.facebook.rsys.syncedclock.gen.ReceivedMessagesCache
    public ArrayList getInitialMessageIds() {
        return AnonymousClass001.A0v(this.A02);
    }

    @Override // com.facebook.rsys.syncedclock.gen.ReceivedMessagesCache
    public void writeCallback(String str, long j) {
        C24750yX.A0G(str, 0);
        List list = this.A02;
        list.add(str);
        if (list.size() > 50 && !list.isEmpty()) {
            list.remove(0);
        }
        C48c c48cA0A = C273418w.A0A(this.A00);
        c48cA0A.CkF(this.A01, C18O.A0j(", ", list, null));
        c48cA0A.commit();
    }
}
