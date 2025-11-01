package p000X;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.data.viewdata.threadsettings.groupmembers.model.GroupMembersThreadSummary;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.UserKey;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class CZR {
    public Context A00;
    public LiveData A01;
    public LiveData A02;
    public LiveData A03;
    public MutableLiveData A04;
    public MutableLiveData A05;
    public FbUserSession A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C273418w A0C;
    public C273418w A0D;
    public InterfaceC76223ei A0E;

    @NeverInline
    public final GroupMembersThreadSummary A00() {
        ThreadSummary threadSummary;
        CSR csr = (CSR) this.A01.getValue();
        if (csr == null || (threadSummary = csr.A00) == null) {
            return null;
        }
        GroupMembersThreadSummary groupMembersThreadSummary = new GroupMembersThreadSummary();
        groupMembersThreadSummary.A00 = threadSummary;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return groupMembersThreadSummary;
    }

    @NeverInline
    public final ThreadKey A01() {
        Object value = this.A05.getValue();
        if (value != null) {
            return (ThreadKey) value;
        }
        throw AnonymousClass001.A0O();
    }

    public final ThreadSummary A02() {
        Object value = this.A01.getValue();
        if (value == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        ThreadSummary threadSummary = ((CSR) value).A00;
        if (threadSummary != null) {
            return threadSummary;
        }
        throw AnonymousClass001.A0P("Required value was null.");
    }

    public final ArrayList A03(FbUserSession fbUserSession, GroupMembersThreadSummary groupMembersThreadSummary, Map map) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ThreadSummary threadSummary = groupMembersThreadSummary.A00;
        EnumC28011By enumC28011By = threadSummary.A0c;
        if (enumC28011By == null) {
            throw AnonymousClass001.A0O();
        }
        boolean zA03 = enumC28011By.A03();
        C4GG c4ggA0e = C18N.A0e(threadSummary.A1B);
        while (c4ggA0e.hasNext()) {
            ThreadParticipant threadParticipantA0j = AbstractC93734aB.A0j(c4ggA0e);
            C24750yX.A0F(threadParticipantA0j);
            UserKey userKeyA00 = C2NN.A00(threadParticipantA0j);
            C113355Tl c113355Tl = (C113355Tl) C273418w.A0D(this.A08);
            ThreadSummary threadSummary2 = groupMembersThreadSummary.A00;
            C28565Dct c28565DctA01 = ((C3LJ) C273418w.A0D(this.A07)).A01(fbUserSession, c113355Tl.A02(threadSummary2, userKeyA00), threadParticipantA0j, threadSummary2, map);
            if (c28565DctA01 != null && (!zA03 || !C24750yX.areEqual(AbstractC272018e.A05(66272), C2NN.A00(threadParticipantA0j)))) {
                arrayListA0t.add(c28565DctA01);
            }
        }
        C273418w.A0G(this.A09);
        C0VB.A01(arrayListA0t);
        return arrayListA0t;
    }

    public final ArrayList A04(FbUserSession fbUserSession, GroupMembersThreadSummary groupMembersThreadSummary, Map map, boolean z, boolean z2) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        C4GG c4ggA0e = C18N.A0e(groupMembersThreadSummary.A00.A1B);
        while (c4ggA0e.hasNext()) {
            ThreadParticipant threadParticipant = (ThreadParticipant) c4ggA0e.next();
            C24750yX.A0F(threadParticipant);
            UserKey userKeyA00 = C2NN.A00(threadParticipant);
            C113355Tl c113355Tl = (C113355Tl) C273418w.A0D(this.A08);
            ThreadSummary threadSummary = groupMembersThreadSummary.A00;
            C2MG c2mgA02 = c113355Tl.A02(threadSummary, userKeyA00);
            if (z2) {
                C273418w.A0G(this.A08);
                if (c2mgA02 == C2MG.A04) {
                }
            }
            C28565Dct c28565DctA01 = ((C3LJ) C273418w.A0D(this.A07)).A01(fbUserSession, c2mgA02, threadParticipant, threadSummary, map);
            if (c28565DctA01 != null) {
                C24750yX.A0G(threadParticipant, 0);
                boolean z3 = threadParticipant.A0H;
                boolean z4 = threadParticipant.A0I;
                Integer numA03 = threadParticipant.A03();
                boolean zA1W = C18O.A1W(numA03, C0RG.A01);
                if ((z3 || z4 || zA1W) && numA03 != C0RG.A0C) {
                    AbstractC22359AkK.A1T(c28565DctA01, arrayListA0t);
                } else if (numA03 != C0RG.A0C) {
                    AbstractC22359AkK.A1T(c28565DctA01, arrayListA0t2);
                }
            }
        }
        C273418w.A0G(this.A09);
        if (z) {
            C0VB.A01(arrayListA0t);
            return arrayListA0t;
        }
        C0VB.A01(arrayListA0t2);
        return arrayListA0t2;
    }
}
