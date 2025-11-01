package p000X;

import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.data.repository.threadsummary.interfaces.ThreadSummaryDataModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.service.model.ModifyThreadParams;

/* renamed from: X.FeM, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32900FeM {
    public C37991kY A00;
    public C2NK A01;
    public C34081G3t A02;
    public ThreadSummary A03;

    public final MutableLiveData A00(FbUserSession fbUserSession, String str, String str2) {
        String str3 = str2;
        C34081G3t c34081G3t = this.A02;
        ThreadSummary threadSummary = this.A03;
        C24750yX.A0G(threadSummary, 1);
        String strA1A = AbstractC165607oQ.A1A(threadSummary.BIp().A00.A00((C47P) AbstractC272018e.A05(98420)), str);
        ThreadSummary threadSummaryA00 = C34081G3t.A00(fbUserSession, c34081G3t, threadSummary, str, str3);
        ThreadSummaryDataModel threadSummaryDataModel = AbstractC112995Rj.A00;
        MutableLiveData mutableLiveData = new MutableLiveData(new ThreadSummaryDataModel(threadSummaryA00, "", "SUCCESS"));
        C32629FSb c32629FSb = (C32629FSb) C273418w.A0D(c34081G3t.A04);
        C36194HIw c36194HIw = new C36194HIw(c34081G3t, fbUserSession, threadSummary, mutableLiveData, threadSummaryA00, str, strA1A, 0);
        ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
        InterfaceC76673fl interfaceC76673fl = c32629FSb.A00.A00.A00;
        C271918d c271918dA0W = ECF.A0W(interfaceC76673fl, 98751);
        if (C2P5.A0A(threadSummary)) {
            long j = threadKeyA0b.A02;
            if (j > -1) {
                ((C32863Fdb) c271918dA0W.get()).A00(fbUserSession, String.valueOf(j), str, str3);
            }
        }
        C463822g c463822g = (C463822g) C1C7.A03(interfaceC76673fl, fbUserSession, 65769);
        if (str2 == null) {
            str3 = "";
        }
        try {
            ModifyThreadParams.NicknamePair nicknamePair = new ModifyThreadParams.NicknamePair();
            nicknamePair.A01 = str;
            nicknamePair.A00 = str3;
            c463822g.A08(new ModifyThreadParams(threadKeyA0b, null, nicknamePair, null, null, "thread_settings", false, false, false, false));
            return mutableLiveData;
        } catch (Exception unused) {
            c36194HIw.invoke();
            return mutableLiveData;
        }
    }
}
