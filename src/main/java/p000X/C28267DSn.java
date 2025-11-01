package p000X;

import androidx.lifecycle.MutableLiveData;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.Map;
import java.util.Set;

/* renamed from: X.DSn, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28267DSn implements InterfaceC76223ei {
    public final /* synthetic */ long A00;
    public final /* synthetic */ MutableLiveData A01;
    public final /* synthetic */ C177708Wo A02;

    public C28267DSn(MutableLiveData mutableLiveData, C177708Wo c177708Wo, long j) {
        this.A02 = c177708Wo;
        this.A00 = j;
        this.A01 = mutableLiveData;
    }

    @Override // p000X.InterfaceC76223ei
    public void CXC(Set set) {
        C24750yX.A0G(set, 0);
        if (set.contains("get_community_member")) {
            C177708Wo c177708Wo = this.A02;
            long j = this.A00;
            int i = c177708Wo.A00;
            MutableLiveData mutableLiveData = this.A01;
            C52742Wq c52742WqA00 = C177708Wo.A00(c177708Wo);
            C22570Anp c22570Anp = new C22570Anp(25, mutableLiveData, c177708Wo, this);
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c52742WqA00, 0);
            MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c22570Anp);
            if (interfaceExecutorC879147rA0P.CtE(new DT1(i, 1, j, c52742WqA00, mailboxFutureImplA06))) {
                return;
            }
            mailboxFutureImplA06.cancel(false);
        }
    }

    @Override // p000X.InterfaceC76223ei
    public /* synthetic */ void CXD(Set set, Map map) {
    }
}
